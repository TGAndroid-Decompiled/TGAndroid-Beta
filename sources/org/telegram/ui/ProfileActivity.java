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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements r28, yp3, t0b, h06, qza, ow6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = cn.M(16.0f);
    public View A0;
    public boolean A1;
    public f99 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final r69 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public p79 B5;
    public sp7 B6;
    public final Paint C0;
    public boolean C1;
    public w89 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public z6c D0;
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
    public tz5 F0;
    public jv6 F1;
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
    public yi9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public d81[] L5;
    public final int[] L6;
    public e93 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public k91 M5;
    public float M6;
    public e93 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public cba O;
    public boolean O0;
    public boolean O1;
    public tz5 O2;
    public int O3;
    public int O4;
    public d81 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public i89 Q;
    public boolean Q0;
    public boolean Q1;
    public w3c Q2;
    public int Q3;
    public int Q4;
    public final dv8 Q5;
    public float Q6;
    public g69 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public plb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public c4b T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public s0b U;
    public c4b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public s89 U6;
    public boolean V;
    public c4b V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public z89 V6;
    public zdb W;
    public c4b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ss5 W6;
    public a79 X;
    public c4b X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public mo0 X5;
    public int X6;
    public vi9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final ap8 Y5;
    public Boolean Y6;
    public vi9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public s79[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public i69 a;
    public ss5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public c99 a6;
    public int a7;
    public un9 b;
    public ff6 b0;
    public ImageView b1;
    public ba4 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public l69 c;
    public xfa c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public h89 d;
    public g59 d0;
    public u90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public r89 e;
    public xp7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final ep0 e6;
    public int e7;
    public iv1 f;
    public mb9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public c79 f6;
    public final eb5 f7;
    public v89 g0;
    public u89 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final jo0 g7;
    public String h;
    public ap h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public z69 h5;
    public AnimatorSet h6;
    public yi0 h7;
    public t69 i0;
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
    public eo5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public q4b k5;
    public final y69 k6;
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
    public nr2 m7;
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
    public hcc p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public i99 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final x69 q6;
    public v69 r;
    public u69 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public yi9 s;
    public j89 s0;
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
    public i06 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public eq3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public o22 v5;
    public final float[] v6;
    public AnimatorSet w;
    public hcc w0;
    public boolean w1;
    public rt0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public ab9 x0;
    public int x1;
    public sr0 x2;
    public int x3;
    public int x4;
    public z79 x5;
    public b89 x6;
    public Drawable y;
    public w69 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public final y69 y5;
    public float y6;
    public wa9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public final g79 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, s0b s0bVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new r69(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new jv6();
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
        this.y5 = new y69(this, (byte) 0);
        this.z5 = new g79(this);
        if (xwa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new dv8(this, (byte) 3);
        this.Y5 = new ap8(this, (byte) 6);
        this.d6 = 1.0f;
        this.e6 = new ep0(0, new h59(this, (byte) 7), k93.h, 380L, true);
        this.k6 = new y69(this, (byte) 1);
        this.q6 = new x69(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        eb5 eb5Var = new eb5();
        this.f7 = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.g7 = jo0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = s0bVar;
        jo0Var.g = new hp9(0, false);
    }

    public static float D2(q4b q4bVar) {
        return (q4bVar.getScaleY() * (q4bVar.getTextOffsetY() - q4bVar.getPivotY())) + q4bVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ef efVar = new ef(3, null, activity);
        efVar.m0 = false;
        efVar.show();
        Utilities.e.b(new r47(efVar, z, activity, (byte) 17));
    }

    public static boolean L2(cc2 cc2Var) {
        if ((cc2Var.getSubtitleTextView() instanceof q4b) && O2((q4b) cc2Var.getSubtitleTextView())) {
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

    public static boolean O2(q4b q4bVar) {
        CharSequence text = q4bVar.getText();
        if (text != null && q4bVar.getMeasuredWidth() > 0 && q4bVar.getPaint().measureText(text.toString()) > (q4bVar.getMaxTextWidth() - q4bVar.getPaddingLeft()) - q4bVar.getPaddingRight()) {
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
            if (r4d.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                un0.b(new ud0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(c4b c4bVar, boolean z, boolean z2) {
        int i;
        if (k09.B(c4bVar)) {
            c4bVar.Y(z, z2);
        } else if (c4bVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            c4bVar.setVisibility(i);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, z6c z6cVar) {
        int u0 = d7c.u0(i, z6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        co4 co4Var = new co4(9);
        co4Var.w = str;
        if (co4Var.c != null) {
            co4Var.c = null;
            co4Var.a();
        }
        co4Var.f = u0;
        co4Var.n = false;
        spannableStringBuilder.setSpan(co4Var, 0, spannableStringBuilder.length(), 0);
        co4[] co4VarArr = (co4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co4.class);
        if (co4VarArr != null) {
            for (co4 co4Var2 : co4VarArr) {
                co4Var2.getClass();
                co4Var2.f = d7c.u0(i, z6cVar);
                co4Var2.r = i;
                co4Var2.s = z6cVar;
                co4Var2.n = true;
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
        eq3 eq3Var = this.u5;
        if (eq3Var != null && eq3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.H();
    }

    public final void A3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                j79 j79Var = new j79(3, (byte) 0);
                j79Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().C1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                j79Var.Y0 = false;
                j79Var.O0(new qh7(yuc.w0, tL_message, false, false));
                presentFragment(j79Var);
                return;
            }
            boolean z2 = e41.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        v69 v69Var = this.r;
        if (v69Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (v69Var.o(charSequence, !this.J1) && this.fragmentView != null) {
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
        d79 d79Var = new d79(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        d79Var.b1 = new e79(this, i, chatParticipant, z, zArr);
        presentFragment(d79Var);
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
        if (this.i1 != 0 && fh2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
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
            getMessagesController().N3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof wx1) {
                    finishFragment();
                    ((wx1) eVar).e0.R1(null, str, false, false);
                }
            }
        } else {
            eq3 eq3Var = new eq3(null);
            eq3Var.s2 = str;
            presentFragment(eq3Var);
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
        un9 un9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        un9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            wa9Var.setActive(!z);
        }
        this.actionBar.H(z);
        this.b0.setVisibility(i);
        w69 w69Var = this.y0;
        if (w69Var != null) {
            w69Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        c4b c4bVar = this.W0;
        if (c4bVar != null) {
            c4bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        w69 w69Var2 = this.y0;
        if (w69Var2 != null) {
            w69Var2.setAlpha(1.0f);
        }
        wa9 wa9Var2 = this.z0;
        if (wa9Var2 != null) {
            wa9Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        v69 v69Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        v69Var.setAlpha(f);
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
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    public final q4b F2() {
        o22 o22Var;
        q4b titleTextView;
        if (this.M1 != 2 && (o22Var = this.v5) != null && o22Var.r() != null && (titleTextView = this.v5.r().getTitleTextView()) != null) {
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
        float O = ((cn.O(8.0f) + (cn.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (bxb.f(f, 1.0f, currentActionBarHeight, i) - (cn.p * 21.0f))));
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
            w69 w69Var = this.y0;
            boolean z3 = false;
            if (w69Var != null) {
                float x = bs1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - w69Var.j0) <= 0.1f && Math.abs(menuPillLeft - w69Var.k0) <= 0.1f && Math.abs(x - w69Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                w69Var.j0 = right;
                w69Var.k0 = menuPillLeft;
                if (z) {
                    w69Var.q0.f(true, menuPillLeft);
                }
                w69Var.l0 = x;
                if (z2) {
                    w69Var.invalidate();
                }
            }
            wa9 wa9Var = this.z0;
            if (wa9Var != null) {
                float x2 = bs1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - wa9Var.y) > 0.1f || Math.abs(menuPillLeft - wa9Var.H) > 0.1f || Math.abs(x2 - wa9Var.I) > 0.1f) {
                    z3 = true;
                }
                wa9Var.y = right;
                wa9Var.H = menuPillLeft;
                if (z) {
                    wa9Var.L.f(true, menuPillLeft);
                }
                wa9Var.I = x2;
                wa9Var.K = s2 + x2;
                if (z3) {
                    wa9Var.invalidate();
                }
            }
        }
    }

    public final e93 G2() {
        int i;
        float f;
        e93 e93Var = this.M;
        if (e93Var == null) {
            this.y = d7c.O1.getConstantState().newDrawable().mutate();
            this.L = d7c.P1.getConstantState().newDrawable().mutate();
            sp7 sp7Var = this.B6;
            if (sp7Var != null) {
                boolean o = sp7Var.o(d7c.I.o());
                sp7 sp7Var2 = this.B6;
                if (o) {
                    i = sp7Var2.k();
                } else {
                    i = sp7Var2.i();
                }
                if (d7c.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = d7c.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = cn.U0(this.i6, 1.0f, a, d7c.u0(d7c.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(cn.U0(this.i6, 1.0f, -1, d7c.u0(d7c.X5, this.D0)), mode);
            }
            e93 e93Var2 = new e93(new qr2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = e93Var2;
            return e93Var2;
        }
        return e93Var;
    }

    public final void G3() {
        i69 i69Var = this.a;
        if (i69Var != null && this.c != null && i69Var.getChildCount() > 0 && !this.H6) {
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
            a79 a79Var = this.X;
            if (a79Var != null && (a79Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(mr2.p(d7c.u0(d7c.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = cn.U0(f, 1.0f, d7c.u0(d7c.ii, this.D0), d7c.u0(d7c.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = d7c.u0(d7c.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = d7c.u0(d7c.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = d7c.u0(d7c.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            nr2 nr2Var = this.m7;
            if (nr2Var != null) {
                nr2Var.y = d7c.u0(d7c.fk, this.D0);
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
            rk4.g(e, true);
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
                di6 di6Var = new di6(getParentActivity(), 2, 0.6f);
                di6Var.a = this.V4;
                di6Var.p = -this.a.getPaddingTop();
                this.c.v0(di6Var);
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
        if (this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && fh2.y(13, this.I2) && this.y2.ttl_period > 0))) {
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
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            wa9Var.setActive(!z);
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
        aVar.H(z2);
        int i2 = 8;
        if (this.Y1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        c4b c4bVar = this.W0;
        if (c4bVar != null) {
            c4bVar.setVisibility(i);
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
        ofFloat.addListener(new i79(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            cn.Y2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(k93.f);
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
        yi9 yi9Var = this.s;
        if (yi9Var != null && yi9Var.getVisibility() != 8) {
            yi9 yi9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = cn.m;
            } else {
                i2 = 0;
            }
            yi9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - cn.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (fh2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    yi9 yi9Var3 = this.s;
                    if (z3) {
                        yi9Var3.setTag(null);
                    } else {
                        yi9Var3.setTag(0);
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
                        this.w.addListener(new x69(this, (byte) 3));
                        this.w.start();
                    } else {
                        yi9 yi9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        yi9Var4.setScaleX(f);
                        yi9 yi9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        yi9Var5.setScaleY(f2);
                        yi9 yi9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        yi9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        w69 w69Var = this.y0;
        if (w69Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - cn.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            w69Var.m0 = measuredWidth;
            w69Var.o0 = z3;
            w69Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            w69Var.invalidate();
        }
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = cn.m;
            }
            wa9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final boolean J2() {
        if (this.h1 != 0 && getMessagesController().E0().f(this.h1)) {
            return true;
        }
        return false;
    }

    public final void J4() {
        dya dyaVar;
        yya yyaVar;
        tj6 tj6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        u89 u89Var = this.g1;
        if (u89Var != null) {
            u89Var.a(this.B6, true);
        }
        v69 v69Var = this.r;
        if (v69Var != null) {
            if (v69Var.getTag() instanceof Integer) {
                u06 = d7c.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = d7c.u0(d7c.v8, this.D0);
            }
            this.r.setTextColor(mr2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        s89 s89Var = this.U6;
        float f = -0.1f;
        if (s89Var != null) {
            s89Var.a(mr2.f(this.o2, d7c.q1(0.5f, d7c.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = d7c.u0(d7c.p8, this.D0);
            }
            aVar.M(mr2.f(this.i6, u04, d7c.u0(d7c.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            sp7 sp7Var = this.B6;
            if (sp7Var != null) {
                u05 = 1090519039;
            } else if (sp7Var != null) {
                u05 = 553648127;
            } else {
                u05 = d7c.u0(d7c.Z7, this.D0);
            }
            aVar2.L(mr2.f(this.i6, u05, d7c.u0(d7c.t8, this.D0)), false);
        }
        if (this.y != null) {
            sp7 sp7Var2 = this.B6;
            if (sp7Var2 != null) {
                int g = sp7Var2.g();
                boolean o = this.B6.o(d7c.I.o());
                sp7 sp7Var3 = this.B6;
                if (o) {
                    i = sp7Var3.k();
                } else {
                    i = sp7Var3.i();
                }
                int f2 = mr2.f(0.4f, g, i);
                if (!d7c.I.o()) {
                    f = -0.08f;
                }
                u03 = d7c.a(0.1f, f, f2);
            } else {
                u03 = d7c.u0(d7c.ii, this.D0);
            }
            this.y.setColorFilter(cn.U0(this.i6, 1.0f, u03, d7c.u0(d7c.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = d7c.u0(d7c.ji, this.D0);
            }
            this.L.setColorFilter(cn.U0(this.i6, 1.0f, u02, d7c.u0(d7c.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        iv1 iv1Var = this.f;
        if (iv1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = d7c.u0(d7c.ei, this.D0);
            }
            iv1Var.setTextColor(mr2.f(this.o2, mr2.f(this.i6, u0, d7c.u0(d7c.xj, this.D0)), -1));
        }
        u90 u90Var = this.d1;
        if (u90Var != null && (tj6Var = (tj6) u90Var.e) != null) {
            tj6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = mr2.f(this.W1, d7c.u0(d7c.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        mb9 mb9Var = this.f0;
        if (mb9Var != null) {
            mb9Var.setColor(this.B6);
        }
        cn.e0(this.a, new j59(this, (byte) 3));
        g69 g69Var = this.R;
        if (g69Var != null && (yyaVar = g69Var.z0) != null) {
            yyaVar.updateColors();
        }
        g69 g69Var2 = this.R;
        if (g69Var2 != null && (dyaVar = g69Var2.O) != null) {
            dyaVar.p();
        }
        K4();
        j4();
        w69 w69Var = this.y0;
        if (w69Var != null) {
            w69Var.f(true, true);
        }
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            wa9Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        cq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return cq7.U2(userFull);
    }

    public final void K3() {
        g59 g59Var = this.d0;
        if (g59Var != null) {
            if (this.v1) {
                g59Var.I = (byte) 6;
            } else if (this.t1) {
                g59Var.I = (byte) 5;
            } else if (this.v2) {
                g59Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                g59Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (fh2.T(O0)) {
                    boolean n0 = fh2.n0(O0);
                    g59 g59Var2 = this.d0;
                    if (n0) {
                        g59Var2.I = (byte) 3;
                        return;
                    } else if (fh2.c0(O0)) {
                        g59Var2.I = (byte) 4;
                        return;
                    } else {
                        g59Var2.I = (byte) 1;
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
                int u0 = d7c.u0(d7c.gi, this.D0);
                int u02 = d7c.u0(d7c.hi, this.D0);
                int u03 = d7c.u0(d7c.fi, this.D0);
                if (this.B6 != null && d7c.d1(u0)) {
                    u0 = d7c.a(0.05f, -0.04f, this.B6.c(false));
                    sp7 sp7Var = this.B6;
                    if (sp7Var != null) {
                        int d = sp7Var.d(d7c.I.o());
                        u02 = d7c.z(d7c.I.o(), d7c.u0(d7c.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                yi9 yi9Var = this.K6;
                yi9 yi9Var2 = this.s;
                int[] iArr = this.L6;
                if (yi9Var != yi9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = yi9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    qr2 qr2Var = new qr2(mutate, d7c.g0(cn.M(56.0f), u0, u02), 0, 0);
                    int M = cn.M(56.0f);
                    int M2 = cn.M(56.0f);
                    qr2Var.e = M;
                    qr2Var.f = M2;
                    this.s.setBackground(qr2Var);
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
        eo5 eo5Var = this.k0;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(f);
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
            int[] iArr = a1b.i2;
            int z = jz6.z(6.666f, zi0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = zi0.g(i) + currentActionBarHeight + z;
            this.m6 = g;
            this.R.o1(z, g, zi0.g(this.e7), this.e7 + this.c7);
            if (!this.P5) {
                currentActionBarHeight += cn.M(44.0f);
            }
            this.n6 = currentActionBarHeight;
            r4();
            U1();
        }
    }

    public final boolean M2(cc2 cc2Var) {
        String str;
        o22 o22Var = this.v5;
        if (((o22Var instanceof wx1) && !((wx1) o22Var).B4) || !(cc2Var.getSubtitleTextView() instanceof q4b)) {
            return false;
        }
        CharSequence text = ((q4b) cc2Var.getSubtitleTextView()).getText();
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
            int u0 = d7c.u0(d7c.m8, this.D0);
            int f = mr2.f(0.5f, this.B6.m(d7c.I.o()), this.B6.n(d7c.I.o()));
            if (!d7c.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return d7c.a(-0.2f, 0.2f, d7c.q1(0.7f, f));
                }
                return f;
            }
            boolean o = d7c.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = d7c.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return d7c.z(o, u0, f, i, i2);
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
        c99 c99Var = this.a6;
        if (c99Var != null) {
            c99Var.c(f);
        }
        t4();
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            Float valueOf = Float.valueOf(this.i6);
            y69 y69Var = this.k6;
            y69Var.getClass();
            y69Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                iv1 iv1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = mr2.f(this.o2, d7c.u0(d7c.ei, this.D0), -1);
                }
                iv1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = mr2.f(this.o2, d7c.u0(d7c.p8, this.D0), -1);
                }
                aVar2.M(i, false);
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
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.setChatInfo(this.y2);
        }
        u69 u69Var = this.r0;
        if (u69Var != null && !this.t1) {
            u69Var.setChatInfo(this.y2);
        }
        w69 w69Var = this.y0;
        if (w69Var != null && (chatFull3 = this.y2) != null) {
            w69Var.setStories(chatFull3.stories);
        }
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            wa9Var.c();
        }
        t69 t69Var = this.i0;
        if (t69Var != null) {
            t69Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = e41.a;
            if (!getMessagesController().T3() && (chatFull2 = this.y2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.Q(38, z);
            g59 g59Var = this.d0;
            if (g59Var != null) {
                g59Var.o(3, z);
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
                zdb zdbVar = this.W;
                if (zdbVar != null) {
                    zdbVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                w69 w69Var = this.y0;
                if (w69Var != null) {
                    w69Var.invalidate();
                }
                wa9 wa9Var = this.z0;
                if (wa9Var != null) {
                    wa9Var.r = cn.V1(0.0f, this.r6[4], f);
                    this.z0.s = cn.V1(0.0f, this.r6[5], l);
                    wa9 wa9Var2 = this.z0;
                    wa9Var2.w = true;
                    wa9Var2.invalidate();
                }
                s89 s89Var = this.U6;
                if (s89Var != null) {
                    s89Var.setAlpha((int) cn.V1(0.0f, this.r6[6], l));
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
                g59 g59Var = this.d0;
                if (g59Var != null) {
                    g59Var.setAlpha(cn.V1(0.0f, this.r6[3], f));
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
                xp7 xp7Var = new xp7(this.currentAccount, a());
                this.e0 = xp7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = xp7Var.c;
                    arrayList.clear();
                    xp7Var.b();
                    arrayList.add(0, xp7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((qh7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((qh7) this.e0.c.get(0));
            }
            showDialog(new a50(getParentActivity(), this.D0));
        }
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.Z6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.Z6 = tL_emojiStatusCollectible;
                ss5 ss5Var = this.W6;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Y6 = null;
                    this.W6 = new ss5(getParentActivity(), 3);
                    this.X6 = d7c.s(tL_emojiStatusCollectible.center_color | (-16777216), d7c.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.W6.setPadding(cn.M(4.0f), 0, cn.M(4.0f), cn.M(2.0f));
                    this.W6.k(d7c.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.W6, eff.c(24.0f, -1));
                    this.W6.x(9.33f);
                    ss5 ss5Var2 = this.W6;
                    Typeface o = cn.o();
                    ss5Var2.L.x(o);
                    ss5Var2.N.setTypeface(o);
                    this.W6.v(tL_emojiStatusCollectible.title);
                    ss5 ss5Var3 = this.W6;
                    ss5Var3.d = -1L;
                    ss5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    ss5 ss5Var4 = this.W6;
                    ss5Var4.getClass();
                    ss5Var4.H = cn.O(4.0f);
                    ss5Var4.I = cn.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new v59(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < cn.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    ss5 ss5Var5 = this.W6;
                    Objects.requireNonNull(ss5Var5);
                    cn.h3(new pi(ss5Var5, (byte) 7), 6000L);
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
                    if (fh2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new wx1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!i2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new wx1(bundle2), false);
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
                gs9.B0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ef efVar = new ef(3, this.D0, getParentActivity());
                efVar.r(200L);
                cq7.w1(this.currentAccount).S1().j(a(), new fe5(this, efVar, (byte) 26), true, this.D0);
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
                    d76 K = d76.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, uo6.M0(2131746064, null), new dj6(this, (byte) 28), false);
                    K.b(2131232118, uo6.M0(2131746242, null), new d69(f3, (byte) 0), false);
                    K.b(2131232131, uo6.M0(2131746184, null), new cfb(this, (byte) 1), false);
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
                presentFragment(new rta(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof vxc) {
            this.i0.w(null, null, s);
        } else if (s instanceof ho) {
            ho hoVar = (ho) s;
            this.i0.w(null, null, hoVar);
            if (z) {
                hoVar.f(this.i0);
            }
        } else {
            tz5 D = this.r0.D(0);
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
            pj1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            pj1.S0(context, i, connectedbotstarref, j, this.D0);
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
            cq7.w1(i).U(this.o5, j3);
        } else {
            cq7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        b51 b51Var = new b51(getParentActivity(), this.D0);
        b51Var.h(2131623982, new String[0]);
        b51Var.b.setText(uo6.M0(2131745968, null));
        b61.b0(this).b(b51Var, 1500).j();
    }

    public final void T1() {
        vo9 vo9Var;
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
                    vo9Var = null;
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
                    i69 i69Var = this.a;
                    View I = i69Var.I(view);
                    if (I != null) {
                        vo9Var = i69Var.W(I);
                    }
                    vo9Var = (en9) vo9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (vo9Var != null) {
                    i = vo9Var.b();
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
                    a = igf.a((-top) / cn.M(12.0f), 0.0f, 1.0f);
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
                    en9 en9Var = (en9) this.a.N(i4);
                    if (en9Var != null && en9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new m59(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(k93.f);
                    this.g6.addListener(new x69(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    v28.e().k(v28.A4, Boolean.TRUE);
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

    public final void T2(hl2[] hl2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().s1(this.h1);
        tL_messages_reportReaction.peer = getMessagesController().n1(this.o5);
        tL_messages_reportReaction.id = this.n5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new jj2((byte) 4));
        hl2 hl2Var = hl2VarArr[0];
        if (hl2Var != null && hl2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        b61.b0(this).E(this.D0).j();
    }

    public final void T3(z79 z79Var) {
        if (this.x5 == z79Var) {
            return;
        }
        this.x5 = z79Var;
        cn.e0(this.a, new j59(this, (byte) 1));
    }

    @Override
    public final void U(boolean z, boolean z2) {
        eo5 eo5Var = this.k0;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(0.0f);
    }

    public final void U1() {
        int i;
        g69 g69Var = this.R;
        if (g69Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            g69Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User b2;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        h89 h89Var;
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
                        TLMethod_agent_setActiveProvider tLMethod_agent_setActiveProvider = new TLMethod_agent_setActiveProvider();
                        tLMethod_agent_setActiveProvider.provider = str;
                        ConnectionsManager.getInstance(E0.a).sendRequestTyped(tLMethod_agent_setActiveProvider, new oc((byte) 0), new pc(E0, (byte) 2));
                    }
                }
            } else if (i == this.s4) {
                w3();
            } else if (i == this.W3) {
                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    fw0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new moc(this, context, e, (byte) 7));
                } else if (b22 != null && b22.bot_can_edit) {
                    presentFragment(new fc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                b61.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (h89Var = this.d) != null) {
                    h89Var.g(i3);
                }
            } else if (i == this.d4) {
                TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                zy2 zy2Var = new zy2(bundle, this.D0);
                zy2Var.S = new b69(this, b23);
                presentFragment(zy2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) el.f0(getParentActivity(), uo6.M0(2131751431, null), uo6.M0(2131751515, null), uo6.M0(2131751514, null), uo6.M0(2131751521, null), new j59(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = uo6.M0(2131745773, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131745794, null);
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                hl2[] hl2VarArr = new hl2[1];
                if (O0 != null && fh2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    hl2 hl2Var = new hl2(1, this.D0, getParentActivity());
                    hl2VarArr[0] = hl2Var;
                    hl2Var.setBackgroundDrawable(d7c.L0(false));
                    hl2VarArr[0].e(uo6.M0(2131753681, null), "", true, false, false);
                    hl2 hl2Var2 = hl2VarArr[0];
                    if (uo6.a0) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(8.0f);
                    }
                    if (uo6.a0) {
                        M2 = cn.M(8.0f);
                    } else {
                        M2 = cn.M(16.0f);
                    }
                    hl2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(hl2VarArr[0], eff.o(-1, -2));
                    hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(uo6.M0(2131745792, null), new nk8(this, hl2VarArr, (byte) 16));
                alertDialog$Builder.g(uo6.M0(2131752532, null), new qe8((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    f8c.X(textView2, d7c.k7, null);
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
                getMessagesController().z5(null, this.h1);
                if (b61.a(this)) {
                    b61.d(this, false).j();
                }
            } else if (i == this.e4) {
                it0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                gs9.B0(a(), this);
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
                    showDialog(new ot2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
                    showDialog(new ot2(this, b2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                    bq6 bq6Var = new bq6(5);
                    bq6Var.p0 = -this.i1;
                    bq6Var.K0 = (TLRPC.TL_channelLocation) this.y2.location;
                    presentFragment(bq6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                ok2 ok2Var = new ok2(bundle3);
                ok2Var.J0(this.y2);
                presentFragment(ok2Var);
            } else if (i == this.J4) {
                presentFragment(new lx0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                ok2 ok2Var2 = new ok2(bundle4);
                ok2Var2.J0(this.y2);
                presentFragment(ok2Var2);
            } else if (i == this.L4) {
                this.V0.performClick();
            } else if (i == this.M4) {
                presentFragment(new vv0(0, this.h1));
            } else if (i == this.N4) {
                presentFragment(new vv0(1, this.h1));
            } else if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new mkb(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                ok2 ok2Var3 = new ok2(bundle6);
                ok2Var3.J0(this.y2);
                presentFragment(ok2Var3);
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
                presentFragment(new ul6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(el.R(this, this.D0));
            } else if (i == this.v3) {
                k31.u(getParentActivity(), uo6.M0(2131743689, null));
            } else if (i == this.w3) {
                k31.u(getParentActivity(), uo6.M0(2131746347, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                rk4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = uo6.M0(2131754073, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.X = M02;
                    efVar2.V = uo6.M0(2131689472, null);
                    alertDialog$Builder2.j(uo6.M0(2131747396, null), new h59(this, (byte) 2));
                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                    showDialog(efVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new yh1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new x8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new eib());
            } else if (i == this.k4) {
                presentFragment(new x0c());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                e85.c1(false, km0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                rt0 rt0Var = this.w2;
                if (rt0Var != null) {
                    rt0Var.k(!rt0Var.f(), new x39(this, view, (byte) 5));
                }
            } else if (i == this.botPermissionBiometry) {
                sr0 sr0Var = this.x2;
                if (sr0Var != null) {
                    sr0Var.f = true;
                    sr0Var.e = !sr0Var.e;
                    sr0Var.i();
                    ((w3c) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                w3c w3cVar = (w3c) view;
                w3cVar.setChecked(!w3cVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = getMessagesController().s1(this.h1);
                boolean d = w3cVar.d();
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new ao7(this, r1, (byte) 15));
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
                    presentFragment(new wx1(bundle7));
                }
            } else if (i == this.Y2) {
                z89 z89Var = this.V6;
                if ((z89Var == null || !z89Var.a()) && !f2(i, view)) {
                    g4c g4cVar = (g4c) view;
                    if (g4cVar.d.getDrawable() != null) {
                        t3(g4cVar.getImageView());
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
            v69 v69Var = this.r;
            if (v69Var == null) {
                alpha = 0.0f;
            } else {
                alpha = v69Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > yuc.h(this.currentAccount).n ? 1 : (this.h1 == yuc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == yuc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = cn.M(28.0f) * this.M6;
            v69 v69Var2 = this.r;
            if (v69Var2 != null) {
                v69Var2.setTranslationX(u2(this.Q6, this.S6));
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
        s89 s89Var = this.U6;
        if (s89Var != null) {
            s89Var.e = 1.0f - f;
            s89Var.invalidateSelf();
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
        SharedPreferences g1 = cq7.g1();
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
            if (g1.getBoolean("view_animations", true)) {
                this.M1 = i;
            } else if (i == 2) {
                this.q1 = true;
            }
        }
    }

    @Override
    public final void W() {
        s0b s0bVar;
        g69 g69Var = this.R;
        if (g69Var != null && (s0bVar = this.U) != null) {
            g69Var.setNewMediaCounts(s0bVar.c);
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
        zdb zdbVar = this.W;
        if (zdbVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            zdbVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        u51 h;
        if (this.N2 == null) {
            int i = 0;
            if (this.t1 && !getMessagesController().S3()) {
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
                    if (j != 0 && (e = rn.e(this.currentAccount, j)) != null && (h = b61.b0(this).h(e, 1, new j59(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(TLRPC.UserFull userFull, f99 f99Var, w89 w89Var) {
        boolean z;
        this.z2 = userFull;
        zdb zdbVar = this.W;
        if (zdbVar != null) {
            zdbVar.set(userFull.stars_rating);
        }
        w69 w69Var = this.y0;
        if (w69Var != null) {
            w69Var.setStories(this.z2.stories);
        }
        wa9 wa9Var = this.z0;
        if (wa9Var != null) {
            wa9Var.c();
        }
        t69 t69Var = this.i0;
        if (t69Var != null) {
            t69Var.setHasStories(j3());
        }
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.setUserInfo(this.z2);
        }
        f99 f99Var2 = this.A2;
        if (f99Var2 == null) {
            this.A2 = f99Var;
        } else {
            f99Var = f99Var2;
        }
        if (f99Var == null) {
            f99Var = new f99(this.currentAccount);
            this.A2 = f99Var;
        }
        dj6 dj6Var = new dj6(this, (byte) 25);
        if (f99Var.c) {
            dj6Var.run();
        } else {
            f99Var.h.add(dj6Var);
        }
        this.A2.b(this.z2);
        w89 w89Var2 = this.C2;
        if (w89Var2 == null) {
            this.C2 = w89Var;
        } else {
            w89Var = w89Var2;
        }
        boolean z2 = true;
        if (w89Var == null) {
            w89Var = w89.c(this.currentAccount, this.z2, w89Var);
            this.C2 = w89Var;
            if (w89Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (w89Var != null) {
            dj6 dj6Var2 = new dj6(this, (byte) 20);
            if (w89Var.b) {
                dj6Var2.run();
            } else {
                w89Var.h.add(dj6Var2);
            }
        }
        c4b c4bVar = this.W0;
        if (c4bVar != null) {
            TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
            if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            c4bVar.Q(20, z2);
            boolean H2 = H2();
            c4b c4bVar2 = this.W0;
            if (H2) {
                c4bVar2.S(44);
            } else {
                c4bVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean z0 = a1b.z0(this.R.getClosestTab());
        if (i == this.a7 && z0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = z0;
        if (z0) {
            d81[] d81VarArr = this.L5;
            if (i > 0) {
                d81VarArr[0].i(uo6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                d81VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && cq7.w1(this.currentAccount).q5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(uo6.G(i, "ArchiveStories", new Object[0]), true, true);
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
                getMessagesController().o4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = mk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = mk4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                mk4.I(this.currentAccount);
                File M = mk4.M(y, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String j = bxb.j(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@50_50"), tz5.m(this.currentAccount, 1, b2));
            }
            if (z2 != null && str != null) {
                mk4.I(this.currentAccount);
                new File(str).renameTo(mk4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                mk4.I(this.currentAccount);
                File M2 = mk4.M(y2, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(c2, false);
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
        u69 u69Var = this.r0;
        u69Var.L0 = true;
        u69Var.O0 = this.O2;
        u69Var.u1 = null;
        u69Var.v1 = null;
        u69Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(cq7.A5));
        getNotificationCenter().k(v28.l0, new Object[0]);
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
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, k93.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), k93.h);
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
                this.a.C0(0, (int) (this.T1 - k2()), k93.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, k93.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, k93.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), k93.h);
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
            this.i0.m(tz5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                h89 h89Var = this.d;
                if (h89Var != null) {
                    h89Var.f();
                }
                k3(true);
            }
            u69 u69Var = this.r0;
            tz5 e = tz5.e(this.N2);
            this.O2 = e;
            u69Var.A(e, tz5.e(this.M2));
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
            this.D6 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ao7(this, str, (byte) 16));
        }
        this.actionBar.z().requestLayout();
    }

    public final void Y3() {
        s79[] s79VarArr;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new c99(this.glassEngine, baseSimpleGlass);
        mo0 m = che.m(this.D0);
        boolean z = this.P5;
        if (z) {
            g69 g69Var = this.R;
            jo0 jo0Var = this.a6.g;
            hq3 hq3Var = g69Var.G0;
            yya yyaVar = g69Var.z0;
            if (yyaVar != null) {
                ho0 c = jo0Var.c(yyaVar, m, false);
                c.s(cn.M(18.0f));
                c.r(cn.M(6.666f));
                yyaVar.setBlurredBackground(c);
                yyaVar.invalidate();
                if (hq3Var != null) {
                    ho0 c2 = jo0Var.c(hq3Var, m, false);
                    c2.s(cn.M(24.0f));
                    c2.r(cn.M(7.0f));
                    hq3Var.setBlurredBackground(c2);
                    hq3Var.invalidate();
                }
                g69Var.P1 = jo0Var;
                g69Var.Q1 = m;
                dya dyaVar = g69Var.O;
                if (dyaVar != null) {
                    dyaVar.k(jo0Var, m);
                }
            }
        }
        if (z && (s79VarArr = this.Z5) != null) {
            for (s79 s79Var : s79VarArr) {
                ho0 c3 = this.a6.g.c(s79Var, m, false);
                c3.r(cn.M(8.0f));
                c3.s(cn.M(22.0f));
                s79Var.setBackground(c3);
            }
        }
        u89 u89Var = this.g1;
        if (u89Var != null) {
            c99 c99Var = this.a6;
            int i = u89Var.L;
            boolean z2 = u89Var.c;
            if (c99Var.j != i || c99Var.k != z2) {
                c99Var.j = i;
                c99Var.k = z2;
                c99Var.b();
            }
        }
        this.a6.c(this.b6);
        g59 g59Var = this.d0;
        if (g59Var != null) {
            g59Var.setGlassFactory(this.a6.c);
        }
        mb9 mb9Var = this.f0;
        if (mb9Var != null) {
            mb9Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        v3b v3bVar = this.simpleActionBar;
        c99 c99Var2 = this.a6;
        jo0 jo0Var2 = c99Var2.e;
        gb5 gb5Var = c99Var2.f;
        v3bVar.E0 = jo0Var2;
        v3bVar.F0 = gb5Var;
        v3bVar.setBackground(null);
        this.X5 = che.m(this.D0);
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
        p79 p79Var = this.B5;
        p79Var.addView(this.S5, p79Var.indexOfChild(this.c0), eff.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new dj6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new u90(context, this.W0.getPopupLayout().getSwipeBack(), new h69(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = d7c.u0(d7c.h6, this.D0);
            u90 u90Var = this.d1;
            tj6 tj6Var = (tj6) u90Var.e;
            if (tj6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) uo6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) cn.O2(uo6.M0(2131753801, null), u0, new h00(u90Var, (byte) 9)));
                tj6Var.setText(spannableStringBuilder);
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
        hcc a = hcc.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, uo6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            u51 Q = b61.b0(this).Q(2131623990, 36, uo6.M0(2131746422, null));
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
                String M0 = uo6.M0(2131746418, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131746419, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                showDialog(efVar);
                return;
            }
            return;
        }
        yw2.v(null, 2131743328, b61.b0(this), 2131624012, 36);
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
            eo5 eo5Var = this.k0;
            if (z) {
                eo5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new i79(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        eo5 eo5Var2 = this.k0;
        if (z) {
            eo5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        eo5Var2.setAlpha(0.0f);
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
            z89 z89Var = this.V6;
            if (z89Var != null) {
                z89Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            z89 z89Var2 = new z89(this, this.C2);
            this.V6 = z89Var2;
            ((FrameLayout) this.fragmentView).addView(z89Var2, eff.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        cq7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (fh2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = i96.s1;
        i96.A0(parentActivity, this, b61.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            h89 h89Var = this.d;
            if (h89Var != null) {
                h89Var.f();
            }
        }
        if (eVar instanceof wx1) {
            ((wx1) eVar).ic(false, true);
        }
        return false;
    }

    public final void a4() {
        boolean z;
        h01 h01Var;
        uz0 uz0Var;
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
            h01 j2 = k09.j(getParentActivity(), false, 1, null);
            uz0 uz0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != yuc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-cn.M(14.0f));
            linearLayout.addView(limitPreviewView, eff.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, eff.t(-1, -2, 17, 40, -12, 40, 20));
                int i2 = 2;
                tj6[] tj6VarArr = new tj6[2];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i2;
                    byte b4 = b3;
                    a51 a51Var = new a51(parentActivity, null, (byte) 6);
                    tj6VarArr[i3] = a51Var;
                    a51Var.setGravity(17);
                    tj6VarArr[i3].setTextSize(1, 12.0f);
                    f8c.X(tj6VarArr[i3], d7c.s6, null);
                    f8c.G(tj6VarArr[i3], d7c.Rc, null);
                    frameLayout.addView(tj6VarArr[i3], eff.e(-1, -1, 119));
                    tj6 tj6Var = tj6VarArr[i3];
                    if (i3 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    tj6Var.setAlpha(f);
                    tj6 tj6Var2 = tj6VarArr[i3];
                    if (i3 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    tj6Var2.setScaleX(f2);
                    tj6 tj6Var3 = tj6VarArr[i3];
                    if (i3 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    tj6Var3.setScaleY(f3);
                    i3++;
                    i2 = i4;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i5 = i2;
                final bi7 bi7Var = new bi7(tj6VarArr, (byte) 21);
                if (a() == yuc.h(this.currentAccount).e()) {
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
                    objArr = tj6VarArr;
                    h01Var = j2;
                    f8c.X(tj6VarArr[b5], d7c.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(cn.W2(uo6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                    } else {
                        CheckedTextView checkedTextView = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = im3.k(yuc.w0, a());
                        checkedTextView.setText(cn.W2(uo6.a0(null, null, 2131744625, objArr2)));
                    }
                    uz0Var = uz0Var2;
                    b2 = b5;
                } else {
                    h01Var = j2;
                    objArr = tj6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = uo6.H(',', "StarRatingFuture", max);
                    String H2 = uo6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i5] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    uz0Var = uz0Var2;
                    spannableStringBuilder.append((CharSequence) cn.H2(cn.R2(uo6.M0(2131744639, null), -1, i5, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            bi7 bi7Var2 = bi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    bi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    bi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            bi7 bi7Var2 = bi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    bi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    bi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = uo6.H(',', "StarRatingFuturePreview1", max);
                String H4 = uo6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cn.H2(cn.R2(uo6.M0(2131744638, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        bi7 bi7Var2 = bi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                bi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                bi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        bi7 bi7Var2 = bi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                bi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                bi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                h01Var = j2;
                uz0Var = uz0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setText(uo6.M0(2131744620, null));
            textView.setTextSize(1, 20.0f);
            int i6 = d7c.A6;
            f8c.X(textView, i6, this.D0);
            linearLayout.addView(textView, eff.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == yuc.h(this.currentAccount).e()) {
                textView2.setText(cn.W2(uo6.M0(2131744621, null)));
                i = 1;
            } else {
                i = 1;
                hd9.q(null, null, 2131744651, new Object[]{im3.k(yuc.w0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            f8c.X(textView2, i6, this.D0);
            linearLayout.addView(textView2, eff.t(-1, -2, 17, 20, 0, 20, 12));
            b19 b19Var = new b19(parentActivity, this.D0);
            b19Var.a.l(uo6.M0(2131744619, null), false);
            String M0 = uo6.M0(2131744654, null);
            int i7 = d7c.xi;
            b19Var.b.setText(uo6.V(null, null, 2131744650, c2(M0, i7, this.D0)));
            b19Var.d.setVisibility(8);
            ImageView imageView = b19Var.c;
            imageView.setImageResource(2131231840);
            z6c z6cVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            f8c.s(imageView, i6, z6cVar, mode);
            linearLayout.addView(b19Var, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            b19 b19Var2 = new b19(parentActivity, this.D0);
            b19Var2.a.l(uo6.M0(2131744618, null), false);
            b19Var2.b.setText(uo6.V(null, null, 2131744649, c2(uo6.M0(2131744654, null), i7, this.D0)));
            b19Var2.d.setVisibility(8);
            ImageView imageView2 = b19Var2.c;
            imageView2.setImageResource(2131231904);
            f8c.s(imageView2, i6, this.D0, mode);
            linearLayout.addView(b19Var2, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            b19 b19Var3 = new b19(parentActivity, this.D0);
            b19Var3.a.l(uo6.M0(2131744617, null), false);
            String M02 = uo6.M0(2131744652, null);
            if (d7c.I.o()) {
                u0 = mr2.f(0.25f, d7c.u0(d7c.g6, this.D0), -16777216);
            } else {
                u0 = d7c.u0(d7c.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            co4 co4Var = new co4(9);
            co4Var.w = M02;
            if (co4Var.c != null) {
                co4Var.c = null;
                co4Var.a();
            }
            co4Var.f = u0;
            co4Var.n = false;
            spannableStringBuilder3.setSpan(co4Var, 0, spannableStringBuilder3.length(), 0);
            b19Var3.b.setText(uo6.V(null, null, 2131744648, spannableStringBuilder3));
            b19Var3.d.setVisibility(8);
            ImageView imageView3 = b19Var3.c;
            imageView3.setImageResource(2131231888);
            f8c.s(imageView3, i6, this.D0, mode);
            linearLayout.addView(b19Var3, eff.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            d81 d81Var = new d81(this.D0, parentActivity, true);
            d81Var.setOnClickListener(new n10(uz0Var, (byte) 1));
            d81Var.i(ndb.k2(uo6.M0(2131743337, null)), false, true);
            linearLayout.addView(d81Var, eff.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h01 h01Var2 = h01Var;
            h01Var2.Q = linearLayout;
            h01Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.di));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.b8));
        hashSet.add(Integer.valueOf(d7c.ki));
        hashSet.add(Integer.valueOf(d7c.ei));
        hashSet.add(Integer.valueOf(d7c.ad));
        hashSet.add(Integer.valueOf(d7c.Z7));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            cn.F2(v3bVar);
        }
        h79 h79Var = new h79(this, context, this.D0);
        this.simpleActionBar = h79Var;
        h79Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new si0(this, (byte) 5));
        boolean z = this.M0;
        v3b v3bVar2 = this.simpleActionBar;
        if (z) {
            v3bVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(uo6.M0(2131746064, null));
        } else {
            v3bVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 3));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(TLRPC.User user, String str, boolean z, boolean z2) {
        v2c.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        oia[] oiaVarArr = new oia[1];
        Rect rect = cn.Q;
        iv1 iv1Var = this.f;
        if (iv1Var != null) {
            Drawable rightDrawable = iv1Var.getRightDrawable();
            iv1 iv1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(iv1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(iv1Var2.getRightDrawable().getBounds());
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
        int b = igf.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        b79 b79Var = new b79(this, this, parentActivity, valueOf, i2, this.D0, i3, oiaVarArr);
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            b79Var.setExpireDateHint(im3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            b79Var.setSelected(l2);
        } else {
            pn pnVar = this.J;
            if (pnVar != null) {
                Drawable drawable = pnVar.f[0];
                if (drawable instanceof rn) {
                    l = Long.valueOf(((rn) drawable).h());
                    b79Var.setSelected(l);
                }
            }
            l = null;
            b79Var.setSelected(l);
        }
        b79Var.setSaveState(3);
        b79Var.x(this.J, this.f);
        c79 c79Var = new c79(this, b79Var);
        this.f6 = c79Var;
        oiaVarArr[0] = c79Var;
        int[] iArr = new int[2];
        iv1 iv1Var3 = this.f;
        if (iv1Var3 != null) {
            iv1Var3.getLocationOnScreen(iArr);
        }
        oiaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        oiaVarArr[0].a();
    }

    @Override
    public final void c0() {
        int i;
        String str;
        int size;
        int i2;
        g69 g69Var = this.R;
        if (g69Var != null && this.r != null) {
            int closestTab = g69Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(uo6.M0(2131744965, null));
                    } else {
                        U3(uo6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(uo6.G(i2, "Photos", new Object[0]) + ", " + uo6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(uo6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(uo6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(uo6.M0(2131750749, null));
                } else {
                    U3(uo6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(uo6.M0(2131742969, null));
                } else {
                    U3(uo6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(uo6.M0(2131744967, null));
                } else {
                    U3(uo6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(uo6.M0(2131747953, null));
                } else {
                    U3(uo6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(uo6.M0(2131754875, null));
                } else {
                    U3(uo6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(uo6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !a1b.z0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(uo6.G(this.R.X(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    dp7 N0 = cq7.w1(this.currentAccount).N0(a());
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
                    U3(uo6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    qaa J1 = getMessagesController().J1();
                    long a = a();
                    ArrayList arrayList = J1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            paa paaVar = (paa) arrayList.get(i10);
                            if (paaVar.a == a) {
                                i = paaVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(uo6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    dya dyaVar = this.R.O;
                    if (dyaVar != null) {
                        i3 = dyaVar.getGiftsCount();
                    }
                    U3(uo6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(uo6.M0(2131744959, null));
                    } else {
                        U3(uo6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                g69 g69Var2 = this.R;
                if (z) {
                    U3(g69Var2.P(false));
                } else if (g69Var2.X(closestTab) > 0) {
                    U3(uo6.G(this.R.X(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(uo6.M0(2131746189, null));
                }
            }
        }
    }

    public final void c3() {
        cq7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        g69 g69Var = this.R;
        yya yyaVar = g69Var.z0;
        if (g69Var.k1 != null && yyaVar != null) {
            boolean p0 = g69Var.p0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = yyaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Z = a1b.Z(num.intValue(), p0);
                if (Z != null) {
                    arrayList.add(Z);
                }
            }
        }
        this.R.S1(true);
        this.N5.animate().translationY(cn.M(69.0f)).setDuration(180L).setInterpolator(k93.h).withEndAction(new dj6(this, (byte) 18)).start();
        b61.b0(this).Q(2131623990, 36, "Tab order changed.").j();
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
        dx5 dx5Var;
        dx5 dx5Var2;
        LaunchActivity launchActivity;
        ux1 ux1Var;
        f64 f64Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wx1) && (ux1Var = ((wx1) lastFragment).Ma) != null && (f64Var = ux1Var.f) != null && (f64Var == null || f64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        p40 p40Var = new p40(this, context, this.D0, (byte) 5);
        boolean z = true;
        p40Var.setForceSkipTouches(true);
        p40Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = d7c.u0(d7c.Z7, this.D0);
        }
        p40Var.L(u0, false);
        int i = d7c.p8;
        p40Var.M(d7c.u0(i, this.D0), false);
        p40Var.M(d7c.u0(i, this.D0), true);
        p40Var.setCastShadows(false);
        p40Var.setAddToContainer(false);
        p40Var.setClipContent(true);
        if (!this.M0 && (((dx5Var = this.parentLayout) == null || !((ActionBarLayout) dx5Var).b) && ((cn.S1() || this.inBubbleMode) && (!cn.S1() || this.inBubbleMode || (dx5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || dx5Var2 != launchActivity.u0)))) {
            z = false;
        }
        p40Var.setOccupyStatusBar(z);
        if (this.M0) {
            p40Var.setBackButtonDrawable(new ag0(false));
            p40Var.getBackButton().setTranslationX(cn.M(2.0f));
            p40Var.e.setContentDescription(uo6.M0(2131746064, null));
            p40Var.e.setImageResource(2131232516);
            p40Var.e.setColorFilter(d7c.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            p40Var.e.setOnClickListener(new l59(this, (byte) 5));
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
        ux1 ux1Var;
        f64 f64Var;
        d7c.V(context);
        ?? r0 = 0;
        d7c.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wx1) && (ux1Var = ((wx1) lastFragment).Ma) != null && (f64Var = ux1Var.f) != null && (f64Var == null || f64Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new n79(this, context));
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.R0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new p79(this, context);
        jo0 jo0Var = this.g7;
        jo0Var.e(new r4d(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new d81[2];
            this.Z5 = new s79[2];
            int i6 = 0;
            for (int i7 = 2; i6 < i7; i7 = 2) {
                s79[] s79VarArr = this.Z5;
                s79 s79Var = new s79(context);
                s79VarArr[i6] = s79Var;
                ho0 b = getBaseSimpleGlass().c.b(s79Var, new ao0(d7c.X5, this.D0));
                b.r(cn.M(8.0f));
                b.s(cn.M(22.0f));
                s79Var.setBackground(b);
                this.I5[i6] = new FrameLayout(context);
                this.L5[i6] = new d81(context, this.D0);
                this.L5[i6].setRoundRadius(cn.M(19.0f));
                this.L5[i6].setUseWrapContent(true);
                this.L5[i6].setPadding(cn.M(16.0f), r0, cn.M(16.0f), r0);
                if (i6 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new nr2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) uo6.L0(2131744262));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new nr2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) uo6.L0(2131744257));
                    this.L5[i6].h(this.J5, r0);
                } else {
                    this.L5[i6].h(uo6.L0(2131743936), r0);
                }
                s79Var.setOnClickListener(new v0(this, i6, (byte) 21));
                slf.b(s79Var, 0.02f, 1.2f);
                this.L5[i6].setStateListAnimator(null);
                s79Var.addView(this.L5[i6], eff.e(-2, -1, 17));
                this.I5[i6].addView(s79Var, eff.e(-2, 60, 1));
                this.H5.addView(this.I5[i6], eff.e(-1, -1, 87));
                if (i6 == 1 || !getMessagesController().q5()) {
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
        s0b s0bVar = this.U;
        TLRPC.UserFull userFull3 = this.z2;
        if (userFull3 != null) {
            i2 = userFull3.common_chats_count;
        } else {
            i2 = 0;
        }
        g69 g69Var2 = new g69(this, context, j2, s0bVar, i2, this.G2, this.y2, userFull3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = g69Var2;
        g69Var2.setLayoutParams(new ho9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new mb9(context);
            v89 v89Var = new v89(context);
            this.g0 = v89Var;
            this.f0.setTrailingView(v89Var);
            c99 c99Var = this.a6;
            if (c99Var != null) {
                this.f0.setGlassFactory(c99Var.c);
            }
            this.g0.setOnClickListener(new l59(this, (byte) 3));
            this.f0.setColor(this.B6);
            TLRPC.UserFull userFull4 = this.z2;
            if (userFull4 != null && (document = userFull4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new l59(this, (byte) 4));
            this.d0 = new g59(context, cn.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new h59(this, (byte) 4));
        }
        b4b F = this.simpleActionBar.F();
        if (this.h1 == getUserConfig().n && !this.v1 && h03.r(this.currentAccount).v(7) == null) {
            h03.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            c4b a = F.a(32, 2131232517);
            a.M();
            a.K(new j40(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(uo6.L0(2131745321));
            this.X0.setSearchFieldHint(uo6.L0(2131745321));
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
        c4b a2 = F.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(uo6.L0(2131743060));
        if (this.i1 != 0) {
            this.T0 = F.a(15, 2131232448);
            boolean W = fh2.W(this.I2);
            c4b c4bVar = this.T0;
            if (W) {
                c4bVar.setContentDescription(uo6.L0(2131742892));
            } else {
                c4bVar.setContentDescription(uo6.L0(2131742751));
            }
        } else {
            c4b a3 = F.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(uo6.L0(2131752577));
        }
        if (this.v1) {
            c4b a4 = F.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(uo6.L0(2131751258));
        } else {
            c4b a5 = F.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(uo6.L0(2131751258));
        }
        c4b a6 = F.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new h69(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        f8c.s(imageView, d7c.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        cn.U3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, eff.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(uo6.L0(2131754834));
        this.W0.L(jo0Var, che.h(this.resourceProvider));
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
        this.d = new h89(this, context);
        this.e = new r89(this, context);
        le0 le0Var = new le0();
        this.t0 = le0Var;
        le0Var.p = 2.3809524f;
        le0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        p79 p79Var = (p79) this.fragmentView;
        this.B5 = p79Var;
        p79Var.setClipChildren(r12);
        i69 i69Var = new i69(this, context, this.D0);
        this.a = i69Var;
        i69Var.setLegacySections(r12);
        this.a.z1();
        i69 i69Var2 = this.a;
        i69Var2.getClass();
        i69Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m);
        this.a.setVerticalScrollBarEnabled(r12);
        e3d e3dVar = new e3d(this.a, (ViewGroup) this.fragmentView, new qo5(this, (byte) 1));
        e3dVar.h = true;
        k69 k69Var = new k69(this);
        this.a.setItemAnimator(k69Var);
        k69Var.e = (short) 320;
        k69Var.d = (short) 320;
        k69Var.c = (short) 320;
        k69Var.m = r12;
        k69Var.C = r12;
        k93 k93Var = k93.h;
        k69Var.o(k93Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        l69 l69Var = new l69(this);
        this.c = l69Var;
        l69Var.i1(1);
        l69 l69Var2 = this.c;
        l69Var2.r = r12;
        this.a.setLayoutManager(l69Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, eff.e(-1, -1, 51));
        this.a.setOnItemClickListener(new lv0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new o69(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            N();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            un9 un9Var = new un9(context);
            this.b = un9Var;
            un9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new bi6(1, r12));
            f8c.H(this.b, d7c.Y7, this.D0);
            this.b.setAdapter(this.e);
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            f8c.h(d7c.X5, this.D0, this.b);
            frameLayout.addView(this.b, eff.e(-1, -1, 51));
            this.b.setOnItemClickListener(new cp4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new h59(this, (byte) 5));
            this.b.setOnScrollListener(new p69(this, r12));
            this.b.x1(1, true);
            plb plbVar = new plb(context);
            this.S = plbVar;
            plbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        }
        if (this.H1 != 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = cq7.k1(O0);
                obj2 = obj;
                tLMethod_channels_getParticipant.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(tLMethod_channels_getParticipant, new s59(this, (byte) 4));
            } else {
                obj2 = obj;
            }
            b6 b6Var = new b6(context, (byte) 29);
            b6Var.setWillNotDraw(r12);
            b6Var.setPadding(r12, r12, r12, cn.n);
            frameLayout.addView(b6Var, eff.a(-1.0f, (cn.n / cn.p) + 51.0f, 83));
            b6Var.setOnClickListener(new t59(this, O0, (byte) 1));
            TextView textView = new TextView(context);
            f8c.X(textView, d7c.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(cn.o());
            textView.setText(uo6.L0(2131753682));
            b6Var.addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, cn.M(48.0f));
            this.a.setBottomGlowOffset(cn.M(48.0f));
        } else {
            obj2 = obj;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        u89 u89Var = new u89(this, context);
        this.g1 = u89Var;
        u89Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(d7c.U6));
        frameLayout.addView(this.g1);
        ap apVar = new ap(context);
        this.h0 = apVar;
        apVar.setPivotX(cn.M(30.0f));
        this.h0.setPivotY(cn.M(30.0f));
        this.b0 = new ff6((byte) 16, context, this);
        this.c0 = new xfa((byte) 24, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.p0(cn.M(11.0f));
        cn.U3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, eff.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        ab9 ab9Var = new ab9(context);
        this.x0 = ab9Var;
        ab9Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, eff.e(100, 100, 51));
        this.c0.addView(this.x0, eff.c(-1.0f, -1));
        ?? r79Var = new r79(context);
        this.i0 = r79Var;
        r79Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, eff.c(-1.0f, -1));
        this.i0.setOnClickListener(new l59(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new av(this, (byte) 12));
        eo5 eo5Var = new eo5(this, context);
        this.k0 = eo5Var;
        eo5Var.setSize(cn.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, eff.c(-1.0f, -1));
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
        hcc hccVar = new hcc(context, null);
        this.p0 = hccVar;
        imageView4.setImageDrawable(hccVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, eff.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new tn0());
        frameLayout.addView(this.m0, eff.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        f8c.s(this.n0, d7c.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, eff.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, eff.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        u69 u69Var = this.r0;
        if (u69Var != null) {
            u69Var.K();
        }
        i99 i99Var = this.q0;
        if (i99Var != null) {
            i99Var.c();
        }
        this.Q = new i89(this, context);
        i99 i99Var2 = new i99(context);
        this.q0 = i99Var2;
        i99Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        i69 i69Var3 = this.a;
        t69 t69Var = this.i0;
        getClassGuid();
        this.r0 = new u69(this, context, j3, aVar, i69Var3, t69Var, this.Q, this.q0);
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
        this.c0.addView(this.q0, eff.c(138.0f, -1));
        this.c0.addView(this.Q);
        g59 g59Var = this.d0;
        if (g59Var != null) {
            this.c0.addView(g59Var, eff.c(-1.0f, -1));
        }
        mb9 mb9Var = this.f0;
        if (mb9Var != null) {
            this.c0.addView(mb9Var, eff.c(-1.0f, -1));
            this.c0.addView(this.g0, eff.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        j89 j89Var = new j89(this, context);
        this.s0 = j89Var;
        this.c0.addView(j89Var, eff.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        iv1 iv1Var = new iv1((byte) 3, context, this);
        this.f = iv1Var;
        iv1Var.setTextColor(getThemedColor(d7c.ei));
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
        this.c0.addView(this.f, eff.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        v69 v69Var = new v69(this, context);
        this.r = v69Var;
        v69Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(d7c.v8), null));
        this.r.setTextSizePx(cn.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(cn.M(8.0f));
        this.r.setPivotY(cn.M(8.0f));
        this.r.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, eff.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        zdb zdbVar = new zdb(context);
        this.W = zdbVar;
        zdbVar.setLayoutParams(eff.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new h59(this, (byte) 8));
        this.W.setOnClickListener(new l59(this, (byte) 11));
        TLRPC.UserFull userFull5 = this.z2;
        if (userFull5 != null) {
            this.W.set(userFull5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new w69(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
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
        t69 t69Var2 = this.i0;
        if (t69Var2 != null) {
            t69Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, eff.c(-1.0f, -1));
        wa9 wa9Var = new wa9(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = wa9Var;
        wa9Var.setBubbles(this.P5);
        this.z0.setClubColor(new c69(this, (byte) 0));
        this.z0.setLensBackground(new h59(this, (byte) 12));
        this.c0.addView(this.z0, 0, eff.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            xfa xfaVar = this.c0;
            r5 = 1;
            xfaVar.addView(frontLayer, xfaVar.indexOfChild(this.x0) + 1, eff.c(-1.0f, -1));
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
                this.Y = new vi9(2131623965, cn.M(56.0f), cn.M(56.0f), false, null);
                this.Z = new vi9(2131623965, cn.M(42.0f), cn.M(42.0f), false, null);
                g59 g59Var2 = this.d0;
                if (g59Var2 != null) {
                    g59Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    g59 g59Var3 = this.d0;
                    if (g59Var3.J) {
                        g59Var3.J = false;
                        g59Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(uo6.L0(2131754901));
                    this.s.setPadding(cn.M(2.0f), 0, 0, cn.M(2.0f));
                }
            } else {
                g59 g59Var4 = this.d0;
                if (g59Var4 != 0) {
                    g59Var4.o(0, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(uo6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(uo6.L0(2131743001));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, eff.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new l59(this, (byte) 0));
        k3(false);
        if (i3 != -1 && obj2 != null) {
            this.s.setTag(0);
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new p69(this, r5));
        UndoView undoView = new UndoView(context, null, false, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new m59(this, (byte) 0));
        this.n2.setInterpolator(k93Var);
        this.n2.addListener(new x69(this, (byte) 0));
        C4();
        c0();
        ss5 ss5Var = new ss5(getContext(), 3);
        ss5Var.r(r5);
        ss5Var.h = cn.M(310.0f);
        ss5Var.d = 2300L;
        ss5Var.a0 = r5;
        ss5Var.e = r5;
        ss5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ss5Var.y0 = cn.M(4.0f);
        this.a0 = ss5Var;
        ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, eff.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        z69 z69Var = new z69(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout);
        this.h5 = z69Var;
        z69Var.E = new r29(this, (byte) r5);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(0);
        this.C0.setColor(getThemedColor(d7c.c6));
        H4();
        a79 a79Var = new a79((byte) 0, context, this);
        this.X = a79Var;
        int i8 = d7c.X5;
        a79Var.setForeground(new ColorDrawable(mr2.p(getThemedColor(i8), 100)));
        this.X.setFocusable(false);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new l59(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, eff.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i4 = 87;
            this.B5.addView(this.H5, eff.e(-1, 60, 87));
        } else {
            i4 = 87;
        }
        g59 g59Var5 = this.d0;
        if (g59Var5 != null && g59Var5.k()) {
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
        f8c.h(i8, this.D0, frameLayout2);
        View view = new View(context);
        f8c.h(d7c.X6, this.D0, view);
        this.N5.addView(view, eff.d(-1, 1.0f / cn.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new d81(context, this.D0);
        this.O5.h(uo6.L0(2131745508), false);
        this.N5.addView(this.O5, eff.d(-1, 48.0f, 119, 10.0f, (1.0f / cn.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new l59(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(cn.M(69.0f));
        this.B5.addView(this.N5, eff.e(-1, -2, i4));
        this.h7 = new yi0(this, e3dVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        h59 h59Var = new h59(this, (byte) 3);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view2, h59Var);
        return this.fragmentView;
    }

    @Override
    public final un9 d() {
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
        ofFloat.addUpdateListener(new m59(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new x69(this, (byte) 6));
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
                    h89 h89Var = this.d;
                    if (i3 >= h89Var.e.R2) {
                        break;
                    }
                    vo9 a = h89Var.a(null, h89Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                i69 i69Var = this.a;
                i69Var.setPadding(0, i69Var.getPaddingTop(), 0, max);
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
            v69 v69Var = this.r;
            if (v69Var != null) {
                Object tag = v69Var.getTag();
                boolean z = tag instanceof Integer;
                v69 v69Var2 = this.r;
                if (z) {
                    v69Var2.setTextColor(N1(d7c.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    v69Var2.setTextColor(N1(d7c.u0(d7c.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = d7c.u0(d7c.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            cba cbaVar = this.O;
            if (cbaVar != null) {
                cbaVar.b(d7c.u0(d7c.b8, this.D0));
            }
            iv1 iv1Var = this.f;
            if (iv1Var != null) {
                iv1Var.setTextColor(d7c.u0(d7c.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = d7c.u0(d7c.p8, this.D0);
                }
                aVar.M(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = d7c.u0(d7c.Z7, this.D0);
                }
                aVar2.L(u0, false);
            }
        }
        j4();
        J4();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        h89 h89Var;
        boolean z;
        dx5 dx5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        i69 i69Var;
        i69 i69Var2;
        en9 en9Var;
        if (i != v28.K5 && i != v28.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = cq7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (i69Var2 = this.a) != null && (en9Var = (en9) i69Var2.O(this.K3, false)) != null) {
                        this.d.t(en9Var, this.K3);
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
                    if (objArr3 != null && (i69Var = this.a) != null) {
                        int childCount = i69Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof vuc) {
                                ((vuc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == v28.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (chat = this.I2) != null && chat.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != v28.N && i != v28.d1) {
                if (i == v28.c0) {
                    if (this.m1) {
                        cn.g3(new x39(this, objArr, (byte) 10));
                    }
                } else if (i == v28.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        ba4 ba4Var = this.b2;
                        if (ba4Var != null) {
                            ba4Var.j();
                        }
                    }
                } else if (i == v28.i0) {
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
                } else if (i == v28.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.I2;
                        if (longValue == chat2.id && fh2.w(14, chat2)) {
                            TLRPC.ChatFull P0 = cq7.w1(this.currentAccount).P0(l2.longValue());
                            if (P0 != null) {
                                TLRPC.ChatFull chatFull4 = this.y2;
                                if (chatFull4 != null) {
                                    P0.participants = chatFull4.participants;
                                }
                                this.y2 = P0;
                            }
                            g69 g69Var = this.R;
                            if (g69Var != null) {
                                g69Var.setChatInfo(this.y2);
                            }
                            TLRPC.ChatFull chatFull5 = this.y2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.s1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            w69 w69Var = this.y0;
                            if (w69Var != null && (chatFull3 = this.y2) != null) {
                                w69Var.setStories(chatFull3.stories);
                            }
                            wa9 wa9Var = this.z0;
                            if (wa9Var != null) {
                                wa9Var.c();
                            }
                            t69 t69Var = this.i0;
                            if (t69Var != null) {
                                t69Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = e41.a;
                                z3 = (getMessagesController().T3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.W0.Q(38, z3);
                                g59 g59Var = this.d0;
                                if (g59Var != null) {
                                    g59Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == v28.V) {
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
                        u69 u69Var = this.r0;
                        if (u69Var != null && !this.t1) {
                            u69Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                        if (O0 != null) {
                            this.I2 = O0;
                            Y1(true);
                        }
                        ba4 ba4Var2 = this.b2;
                        if (ba4Var2 != null) {
                            ba4Var2.j();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        w69 w69Var2 = this.y0;
                        if (w69Var2 != null && (chatFull = this.y2) != null) {
                            w69Var2.setStories(chatFull.stories);
                        }
                        wa9 wa9Var2 = this.z0;
                        if (wa9Var2 != null) {
                            wa9Var2.c();
                        }
                        t69 t69Var2 = this.i0;
                        if (t69Var2 != null) {
                            t69Var2.setHasStories(j3());
                        }
                        g69 g69Var2 = this.R;
                        if (g69Var2 != null) {
                            g69Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == v28.s) {
                    removeSelfFromStack(true);
                } else if (i == v28.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (dx5Var = this.parentLayout) != null && dx5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == v28.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.h1) {
                        this.J2 = botInfo;
                        w4(false, false);
                    }
                } else if (i == v28.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.z2 = userFull;
                        zdb zdbVar = this.W;
                        if (zdbVar != null) {
                            zdbVar.set(userFull.stars_rating);
                        }
                        w69 w69Var3 = this.y0;
                        if (w69Var3 != null) {
                            w69Var3.setStories(this.z2.stories);
                        }
                        wa9 wa9Var3 = this.z0;
                        if (wa9Var3 != null) {
                            wa9Var3.c();
                        }
                        t69 t69Var3 = this.i0;
                        if (t69Var3 != null) {
                            t69Var3.setHasStories(j3());
                        }
                        g69 g69Var3 = this.R;
                        if (g69Var3 != null) {
                            g69Var3.setUserInfo(this.z2);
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
                            g69 g69Var4 = this.R;
                            if (g69Var4 != null) {
                                g69Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                c0();
                                s0b s0bVar = this.U;
                                if (s0bVar == null || s0bVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            f99 f99Var = new f99(this.currentAccount);
                            this.A2 = f99Var;
                            dj6 dj6Var = new dj6(this, (byte) 19);
                            if (f99Var.c) {
                                dj6Var.run();
                            } else {
                                f99Var.h.add(dj6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            w89 w89Var = this.C2;
                            w89 c = w89.c(this.currentAccount, this.z2, w89Var);
                            this.C2 = c;
                            if (c != w89Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                dj6 dj6Var2 = new dj6(this, (byte) 20);
                                if (c.b) {
                                    dj6Var2.run();
                                } else {
                                    c.h.add(dj6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            c4b c4bVar = this.W0;
                            if (H2) {
                                c4bVar.S(44);
                            } else {
                                c4bVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.z2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.Q(46, z4);
                            this.W0.Q(47, !z4);
                        }
                    }
                } else if (i != v28.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                qh7 qh7Var = (qh7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    TLRPC.MessageAction messageAction = qh7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (h89Var = this.d) != null) {
                                        h89Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == v28.r4) {
                        i69 i69Var3 = this.a;
                        if (i69Var3 != null) {
                            i69Var3.n1();
                        }
                    } else if (i == v28.G4) {
                        w4(false, false);
                    } else if (i == v28.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        h89 h89Var2 = this.d;
                        if (h89Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                h89Var2.f();
                            }
                        }
                    } else if (i == v28.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == v28.F1) {
                        r89 r89Var = this.e;
                        if (r89Var != null) {
                            r89Var.c = r89.I(this);
                            this.e.w.clear();
                            this.e.K();
                            r89 r89Var2 = this.e;
                            r89Var2.J(r89Var2.H);
                        }
                    } else if (i == v28.e0) {
                        B4(false);
                    } else if (i != v28.E5 && i != v28.O5) {
                        if (i == v28.o3) {
                            c4b c4bVar2 = this.W0;
                            if (c4bVar2 != null) {
                                TL_account.RequirementToContact T2 = getMessagesController().T2(this.h1);
                                if (T2 != null && !(T2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                c4bVar2.Q(20, z3);
                            }
                            i4();
                        } else if (i == v28.o5) {
                            i4();
                        } else if (i == v28.E3) {
                            w4(false, false);
                        } else if (i == v28.I3) {
                            w4(false, false);
                        } else if (i == v28.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == v28.J3) {
                            w4(false, false);
                        } else if (i == v28.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                dx5 dx5Var2 = this.parentLayout;
                                if (dx5Var2 != null && dx5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == v28.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                c0();
                                h89 h89Var3 = this.d;
                                if (h89Var3 != null) {
                                    h89Var3.f();
                                }
                            }
                        } else if (i == v28.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    c0();
                                    h89 h89Var4 = this.d;
                                    if (h89Var4 != null) {
                                        h89Var4.f();
                                    }
                                    cn.g3(new dj6(this, (byte) 21));
                                    return;
                                }
                                g69 g69Var5 = this.R;
                                if (g69Var5 != null) {
                                    g69Var5.S1(true);
                                }
                            }
                        } else if (i == v28.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                TLRPC.UserFull c2 = getMessagesController().c2(this.h1);
                                if (c2 != null) {
                                    this.z2 = c2;
                                }
                                C4();
                                c0();
                                i69 i69Var4 = this.a;
                                if (i69Var4 != null && i69Var4.g0()) {
                                    this.a.post(new dj6(this, (byte) 22));
                                    return;
                                }
                                h89 h89Var5 = this.d;
                                if (h89Var5 != null) {
                                    h89Var5.f();
                                }
                            }
                        } else if (i == v28.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.I2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                jv6 jv6Var = this.F1;
                                if (jv6Var != null && (chatParticipant = (TLRPC.ChatParticipant) jv6Var.f(longValue5)) != null) {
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
                        t69 t69Var4 = this.i0;
                        if (t69Var4 != null) {
                            t69Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) cn.V1(C2(), 0.0f, this.o2));
                        }
                        w69 w69Var4 = this.y0;
                        if (w69Var4 != null) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null) {
                                w69Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.y2;
                            if (chatFull8 != null) {
                                w69Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (fh2.R(cq7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
            getMessagesController().S1().j(a(), new zo0((byte) 21), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        i06 i06Var = this.u0;
        if (i06Var != null && i06Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        i06 i06Var = this.u0;
        if ((i06Var == null || dialog != i06Var.c) && super.dismissDialogOnPause(dialog)) {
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
        d76 K = d76.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, uo6.M0(2131751690, null), new dj6(this, (byte) 5), z);
        K.b(2131232131, uo6.M0(2131751258, null), new dj6(this, (byte) 6), false);
        K.b(2131232123, uo6.M0(2131745885, null), new pr7(this, i, (byte) 11), true);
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
        w69 w69Var = this.y0;
        if (w69Var != null) {
            w69Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        v69 v69Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        v69Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            c4b c4bVar = this.X0;
            if (c4bVar.J.getWidth() != 0 && !c4bVar.e.isFocused()) {
                c4bVar.e.requestFocus();
                cn.I3(c4bVar.e);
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
        c4b c4bVar2 = this.W0;
        if (c4bVar2 != null) {
            c4bVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.H(z2);
        c4b c4bVar3 = this.W0;
        if (c4bVar3 != null) {
            c4bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        ff6 ff6Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            g59 g59Var = this.d0;
            boolean z = this.J1;
            g59Var.e = z;
            if (z && this.M1 == 2 && (ff6Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * ff6Var.getHeight());
                this.d0.setAlpha(this.W1);
                g59 g59Var2 = this.d0;
                g59Var2.x = cn.M(74.0f);
                g59Var2.setTranslationY(this.a.getMeasuredWidth());
                g59Var2.invalidate();
            } else {
                g59Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - cn.M(f);
                float min = Math.min(cn.M(74.0f), M - f2);
                g59 g59Var3 = this.d0;
                g59Var3.x = min;
                g59Var3.setTranslationY(M - min);
                g59Var3.invalidate();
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
                userFull = getMessagesController().c2(f.id);
            }
            if (userFull != null) {
                String M0 = uo6.M0(2131751690, null);
                String M02 = uo6.M0(2131743643, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = o98.r0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = uo6.M0(2131746229, null);
                        M02 = uo6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = userFull.business_location.address;
                        M0 = uo6.M0(2131746224, null);
                        M02 = uo6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = lvc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = uo6.M0(2131746242, null);
                        M02 = uo6.M0(2131743114, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = uo6.M0(2131746860, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.k0(this.z2.birthday);
                        M02 = uo6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.a3) {
                        M02 = uo6.M0(2131753675, null);
                    }
                }
                d76 K = d76.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232435, uo6.M0(2131746220, null), new dj6(this, (byte) 8), false);
                    }
                    K.b(2131232228, uo6.M0(2131746222, null), new dj6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new m98(this, str, M02, (byte) 23), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, uo6.M0(2131746228, null), new dj6(this, (byte) 11), false);
                    K.b(2131232123, uo6.M0(2131746227, null), new Runnable(this) {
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
                                    String M03 = uo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = uo6.M0(2131752706, null);
                                    alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new s59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new s59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = uo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = uo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(uo6.M0(2131745885, null), new we() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new s59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new s59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, uo6.M0(2131746223, null), new dj6(this, (byte) 12), false);
                    K.b(2131232123, uo6.M0(2131746221, null), new Runnable(this) {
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
                                    String M03 = uo6.M0(2131752705, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M03;
                                    efVar.X = uo6.M0(2131752706, null);
                                    alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new s59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new s59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = uo6.M0(2131752637, null);
                                    ef efVar2 = alertDialog$Builder2.a;
                                    efVar2.V = M04;
                                    efVar2.X = uo6.M0(2131752638, null);
                                    alertDialog$Builder2.j(uo6.M0(2131745885, null), new we() {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new s59(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new s59(profileActivity2, (byte) 1));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                    profileActivity.showDialog(efVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, uo6.M0(2131746184, null), new dj6(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, uo6.M0(2131746210, null), new dj6(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, uo6.M0(2131746289, null), new Runnable(this) {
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
                                        profileActivity.showDialog((h01) el.l(profileActivity.getParentActivity(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), userFull2.birthday, new fe5(profileActivity, userFull2, (byte) 25), new dj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = uo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = uo6.M0(2131753672, null);
                                        alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = uo6.M0(2131746246, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = uo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, uo6.M0(2131745885, null), new Runnable(this) {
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
                                        profileActivity.showDialog((h01) el.l(profileActivity.getParentActivity(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), userFull2.birthday, new fe5(profileActivity, userFull2, (byte) 25), new dj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = uo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = uo6.M0(2131753672, null);
                                        alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = uo6.M0(2131746246, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = uo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(userFull.personal_channel_id));
                        if (O0 != null && fh2.K(O0, false) != null) {
                            K.b(2131232118, uo6.M0(2131746245, null), new x39(this, O0, (byte) 6), false);
                        }
                        K.b(2131232131, uo6.M0(2131746248, null), new dj6(this, (byte) 9), false);
                        K.b(2131232123, uo6.M0(2131745885, null), new Runnable(this) {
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
                                        profileActivity.showDialog((h01) el.l(profileActivity.getParentActivity(), uo6.M0(2131751161, null), uo6.M0(2131751166, null), userFull2.birthday, new fe5(profileActivity, userFull2, (byte) 25), new dj6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = uo6.M0(2131753671, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M03;
                                        efVar.X = uo6.M0(2131753672, null);
                                        alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = uo6.M0(2131746246, null);
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M04;
                                        efVar2.X = uo6.M0(2131746247, null);
                                        alertDialog$Builder2.j(uo6.M0(2131745885, null), new we() {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updatePersonalChannel, new s59(profileActivity2, (byte) 2));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new s59(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().p2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                        profileActivity.showDialog(efVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, uo6.M0(2131746241, null), new dj6(this, (byte) 14), false);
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
        ui7.b(getParentActivity(), this.currentAccount, a(), true, null, new dj6(this, (byte) 23), this.D0);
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
        vo9 vo9Var;
        View view;
        if ((this.M0 || (!cn.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !cn.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                vo9Var = null;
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
                i69 i69Var = this.a;
                View I = i69Var.I(view);
                if (I != null) {
                    vo9Var = i69Var.W(I);
                }
                if (vo9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(vo9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), k93.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, iv1 iv1Var) {
        tz5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            k31.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        n19 n19Var = new n19(this, this.currentAccount, user, null, null, this.D0);
        iv1Var.getLocationOnScreen(new int[2]);
        n19Var.p2 = iv1Var.m0;
        n19Var.q2 = iv1Var.n0;
        n19Var.t2 = iv1Var.getScaleX();
        n19Var.r2 = iv1Var.getLeft();
        n19Var.s2 = iv1Var.getTop();
        n19Var.u2 = iv1Var;
        Drawable rightDrawable = iv1Var.getRightDrawable();
        pn pnVar = this.J;
        if (rightDrawable == pnVar && pnVar != null) {
            Drawable drawable = pnVar.f[0];
            if (drawable instanceof rn) {
                n19Var.t2 *= 0.98f;
                TLRPC.Document document = ((rn) drawable).e;
                if (document != null) {
                    yg0 yg0Var = new yg0(getParentActivity());
                    jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = tz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && qh7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = tz5.b(document);
                        str = "160_160";
                    }
                    tz5 tz5Var = b;
                    String str2 = str;
                    yg0Var.setLayerNum(7);
                    yg0Var.setRoundRadius(cn.M(4.0f));
                    yg0Var.k(tz5Var, str2, tz5.c(y, document), "140_140", d, document);
                    if (((rn) this.J.f[0]).c()) {
                        yg0Var.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        n19Var.w2 = qh7.m1(document);
                    } else {
                        n19Var.w2 = qh7.m1(document);
                    }
                    n19Var.v2 = yg0Var;
                    n19Var.y2 = true;
                }
            }
        }
        showDialog(n19Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            g69 g69Var = this.R;
            if (g69Var != null && g69Var.isAttachedToWindow()) {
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
            ep0 ep0Var = this.e6;
            ep0Var.a(z, true);
            float f = ep0Var.e;
            this.H5.setTranslationY(cn.Y1(f, cn.M(60.0f), 0));
            this.H5.setAlpha(f);
            FrameLayout frameLayout = this.H5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            u51 u51Var = u51.x;
            if (u51Var != null) {
                u51Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final zn0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final z6c getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        m30 m30Var = new m30(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        g69 g69Var = this.R;
        if (g69Var != null) {
            arrayList.addAll(g69Var.getThemeDescriptions());
        }
        arrayList.add(new h8c(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        arrayList.add(new h8c(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (g8c) null, d7c.X7));
        arrayList.add(new h8c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.fi));
        arrayList.add(new h8c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.gi));
        arrayList.add(new h8c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hi));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.r6));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.i6));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.o6));
        arrayList.add(new h8c(this.a, 262144, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.p6));
        arrayList.add(new h8c(this.a, 0, new Class[]{eua.class}, new String[]{"detailTextView"}, (Drawable[]) null, (g8c) null, d7c.t6));
        int i = d7c.Bi;
        arrayList.add(new h8c(this.a, 0, new Class[]{eua.class}, new String[]{"yesButton"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.xi;
        arrayList.add(new h8c(this.a, 131072, new Class[]{eua.class}, new String[]{"yesButton"}, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.zi;
        arrayList.add(new h8c(this.a, 196608, new Class[]{eua.class}, new String[]{"yesButton"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.a, 0, new Class[]{eua.class}, new String[]{"noButton"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.a, 131072, new Class[]{eua.class}, new String[]{"noButton"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.a, 196608, new Class[]{eua.class}, new String[]{"noButton"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.a, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        arrayList.add(new h8c(this.a, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, m30Var, d7c.h6));
        boolean z = this.j6;
        iv1 iv1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new h8c(iv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (g8c) null, d7c.xj));
            arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (g8c) null, d7c.X5));
            return arrayList;
        }
        arrayList.add(new h8c(iv1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (g8c) null, d7c.ji));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (g8c) null, d7c.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return d7c.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        z6c z6cVar = this.D0;
        if (z6cVar != null) {
            drawable = z6cVar.getDrawable(str);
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (b2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (fh2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z8 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z8 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z4 = z3;
                        getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                        z10 = fh2.w(4, this.I2);
                        if (fh2.w(25, this.I2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && fh2.h(this.I2)) {
                            z11 = true;
                        }
                        if (fh2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        chat = this.I2;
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
                        TLRPC.Chat chat2 = this.I2;
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!fh2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.I2;
                        z10 = chat3.creator;
                        if ((fh2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && fh2.h(this.I2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.I2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!fh2.h(chat) && (!z7 || !fh2.w(25, this.I2))) {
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
                        f69 f69Var = new f69(this, channelParticipant2, b2, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof un9) {
                            drawable = ((un9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        d76 K = d76.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, uo6.M0(2131745157, null), new i59(this, b2, (byte) 0), !z4);
                        if (!z4 && (z10 || z11 || z12 || z13)) {
                            K.k();
                        }
                        if (!z7 && TextUtils.isEmpty(str2)) {
                            i = 2131231913;
                        } else {
                            i = 2131231911;
                        }
                        int i4 = i;
                        if (z7) {
                            i2 = 2131751225;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751198;
                        }
                        K.l(i4, uo6.M0(i2, null), new hb7(this, b2, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745103;
                        }
                        K.l(2131232064, uo6.M0(i3, null), new uo8(f69Var, (byte) 27), z10);
                        K.l(2131232291, uo6.M0(2131752483, null), new fz7(this, channelParticipant2, chatParticipant, b2, f69Var, (byte) 11), z12);
                        K.m(2131232343, new x39(this, chatParticipant, (byte) 3), uo6.M0(2131748697, null), z13, true);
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
        boolean c0 = fh2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        el.r(this, false, chat, null, false, z2, z, !c0, new h59(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        ss5 ss5Var = this.W6;
        if (ss5Var != null) {
            float f = 0.0f;
            ss5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ss5Var.getPaddingLeft()));
            float W1 = cn.W1(this.p2, this.q2);
            ss5 ss5Var2 = this.W6;
            ss5Var2.setTranslationY(((this.f.getY() + (-ss5Var2.getPaddingBottom())) - cn.M(24.0f)) + cn.Y1(W1, cn.M(6.0f), -cn.M(12.0f)));
            this.W6.i(mr2.f(W1, this.X6, 1342177280));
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
            k09.u(animate.alpha(f), k93.g, 200L);
        }
    }

    public final boolean i2() {
        dx5 dx5Var;
        if (this.M1 != 0 && (dx5Var = this.parentLayout) != null && dx5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof wx1)) {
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
            drawable.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(mr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new zk8(drawable, drawable2, cn.M(1.0f), -cn.M(1.0f)));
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
            if (aVar != null && aVar.E()) {
                u0 = d7c.u0(d7c.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                sp7 sp7Var = this.B6;
                if (sp7Var != null) {
                    u0 = sp7Var.d(d7c.I.o());
                } else {
                    u0 = d7c.u0(d7c.m8, this.D0);
                }
            } else {
                u0 = d7c.u0(d7c.X5, this.D0);
            }
            if (mr2.h(u0) > 0.699999988079071d) {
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
        float f = bs1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = cn.V1(this.y6, f, this.W1);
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
    public final jb5 k() {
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
        iv1 iv1Var;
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
        i69 i69Var = this.a;
        if (i69Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i69Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            i69 i69Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            i69Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (fh2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0) {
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
            float translationY = this.actionBar.getTranslationY() + (bxb.f(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - cn.M(21.0f));
            if (!this.J1) {
                ab9 ab9Var = this.x0;
                if (ab9Var != null) {
                    f12 = -cn.M(29.0f);
                    f28 f28Var = ab9Var.n;
                    if (f28Var != null && f28Var.c) {
                        f12 = f28Var.e.centerY();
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
                float y = jz6.y(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = y;
                f3 = 18.0f;
                this.f2 = (cn.V1(2.2857144f, 3.2857144f, Math.min(1.0f, y * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                w69 w69Var = this.y0;
                if (w69Var != null) {
                    w69Var.invalidate();
                }
                wa9 wa9Var = this.z0;
                if (wa9Var != null) {
                    wa9Var.invalidate();
                }
                float min = Math.min(cn.O(2000.0f), Math.max(cn.O(1100.0f), Math.abs(this.m2))) / cn.O(1100.0f);
                k2();
                boolean z3 = this.s2;
                int i8 = v28.A4;
                float[] fArr = this.q2;
                if (z3 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            c4b c4bVar = this.W0;
                            if (!K2) {
                                c4bVar.S(21);
                            } else {
                                c4bVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        c4b c4bVar2 = this.X0;
                        if (c4bVar2 != null) {
                            c4bVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        v28.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = cn.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        w69 w69Var2 = this.y0;
                        if (w69Var2 != null && !w69Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new kg4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(k93.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new x69(this, (byte) 4));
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
                        v28.e().k(i8, Boolean.TRUE);
                        u4(true);
                        c4b c4bVar3 = this.W0;
                        if (c4bVar3 != null) {
                            c4bVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        c4b c4bVar4 = this.X0;
                        if (c4bVar4 != null) {
                            c4bVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        fArr[0] = cn.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(k93.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z4) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(d7c.u0(d7c.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof vxc;
                            t69 t69Var = this.i0;
                            if (z5) {
                                t69Var.e0 = false;
                            } else {
                                t69Var.e0 = true;
                                t69Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new x69(this, (byte) 5));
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
                this.f.setPivotY(iv1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = cn.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                w69 w69Var3 = this.y0;
                if (w69Var3 != null) {
                    w69Var3.setExpandProgress(1.0f);
                }
                wa9 wa9Var2 = this.z0;
                if (wa9Var2 != null) {
                    wa9Var2.setExpandProgress(1.0f);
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
                t69 t69Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                t69Var2.L = f16;
                t69Var2.M = f17;
                t69Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = d7c.u0(d7c.p8, this.D0);
                }
                aVar.M(mr2.f(this.W1, u0, -1), false);
                cba cbaVar = this.O;
                if (cbaVar != null) {
                    cbaVar.b(mr2.f(this.W1, d7c.u0(d7c.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = mr2.f(this.W1, d7c.u0(d7c.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                e93 e93Var = this.M;
                if (e93Var != null) {
                    e93Var.a(this.W1);
                    this.f.invalidate();
                }
                e93 e93Var2 = this.N;
                if (e93Var2 != null) {
                    e93Var2.a(this.W1);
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
                    ab9 ab9Var2 = this.x0;
                    if (ab9Var2 != null) {
                        f5 = ab9Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = cn.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                g59 g59Var = this.d0;
                if (g59Var != null) {
                    if (this.J1) {
                        g59Var.setAlpha(this.W1);
                    } else {
                        g59Var.setAlpha(f6);
                    }
                }
                w69 w69Var4 = this.y0;
                if (w69Var4 != null) {
                    w69Var4.invalidate();
                }
                wa9 wa9Var3 = this.z0;
                if (wa9Var3 != null) {
                    wa9Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (wa9Var3.s != l) {
                        wa9Var3.s = l;
                        wa9Var3.invalidate();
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
                    x69 x69Var = this.q6;
                    valueAnimator4.removeListener(x69Var);
                    this.n2.addListener(x69Var);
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
                this.i2 = pl4.z(1.0f, this.W1, 0.0f, (cn.M(7.0f) * Q1) + cn.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(cn.p * 11.0f)) * Q1) + f18 + cn.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - cn.M(109.0f)) + cn.M(48.0f);
                } else {
                    f9 = -cn.O(46.0f);
                }
                s89 s89Var = this.U6;
                if (s89Var != null) {
                    s89Var.setAlpha((int) (255.0f * Q1));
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
                        v69 v69Var = this.r;
                        v69Var.setTranslationY(((1.0f - Q1) * x2()) + v69Var.getTranslationY());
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
        sp7 sp7Var = this.B6;
        if (sp7Var != null) {
            U0 = mr2.f(0.25f, sp7Var.m(d7c.I.o()), -1);
        } else {
            U0 = cn.U0(this.i6, 1.0f, d7c.u0(d7c.ii, this.D0), d7c.u0(d7c.xj, this.D0));
        }
        int f2 = mr2.f(f, U0, -1);
        int i = d7c.xj;
        int f3 = mr2.f(Math.max(this.i6, this.R5), f2, d7c.u0(i, this.D0));
        pn pnVar = this.J;
        if (pnVar != null) {
            pnVar.k(Integer.valueOf(f3));
        }
        pn pnVar2 = this.K;
        if (pnVar2 != null) {
            pnVar2.k(Integer.valueOf(mr2.f(this.i6, mr2.f(f, U0, -1711276033), d7c.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof vxc) {
            return ((vxc) imageReceiver.s()).a.a();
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
        if (!this.t1 && fh2.c0(this.I2)) {
            t48 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new gj2(notificationsController, -this.i1, new z59(this, (byte) 0), (byte) 6));
        }
    }

    public final void n2(boolean z) {
        jv6 jv6Var;
        final int i;
        if (!this.E1 && (jv6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (jv6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
            tLMethod_channels_getParticipants.channel = getMessagesController().j1(this.i1);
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
                    cn.h3(new k59(ProfileActivity.this, tL_error, tLObject, tLMethod_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !cq7.O2(b2)) {
                if (this.n1 && !z) {
                    getMessagesController().z5(new dj6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                el.r(this, false, chat, b2, z2, true, false, true, new b69(this, b2));
            } else if (this.n1) {
                getMessagesController().z5(null, this.h1);
                if (b61.a(this)) {
                    b61.d(this, false).j();
                }
            } else if (this.o1) {
                el.g0(this, this.h1, b2, null, this.H2, false, null, new ci1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = uo6.M0(2131753646, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(uo6.a0("AreYouSureBlockContact2", null, 2131754072, h03.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(uo6.M0(2131753647, null), new h59(this, (byte) 10));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        i89 i89Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((i89Var = this.Q) != null && (valueAnimator = i89Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        u89 u89Var = this.g1;
        if (u89Var != null) {
            u89Var.I.setTranslate(0.0f, this.e2 - u89Var.y);
            u89 u89Var2 = this.g1;
            RadialGradient radialGradient = u89Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(u89Var2.I);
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
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                t6d.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            dh2 i1 = getMessagesController().i1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (i1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    a96.z0(getParentActivity(), -chat.id, accountInstance, new jk8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            t6d.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        ab9 ab9Var = this.x0;
        float f = 1.0f;
        if (z) {
            ab9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            ab9 ab9Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            ab9Var2.setVisibility(i);
        } else {
            ab9Var.setHideProgress(this.g2);
        }
        w69 w69Var = this.y0;
        if (w69Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = cn.V1(1.0f, 0.0f, cn.B1(f2, 0.0f, 0.5f));
            }
            w69Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        g69 g69Var;
        yya yyaVar;
        if (super.onBackPressed(z)) {
            g69 g69Var2 = this.R;
            if (g69Var2 != null && (yyaVar = g69Var2.z0) != null && yyaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (g69Var2 != null && g69Var2.u0()) {
                if (z) {
                    if (this.R.i0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = uo6.M0(2131745840, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = uo6.M0(2131745841, null);
                            alertDialog$Builder.j(uo6.M0(2131751329, null), new h59(this, (byte) 6));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (g69Var = this.R) != null && g69Var.r1) {
                if (z) {
                    g69Var.E(true);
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
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.onConfigurationChanged(configuration);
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
        i69 i69Var = this.a;
        if (i69Var != null) {
            i69Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.R0();
        }
        s0b s0bVar = this.U;
        if (s0bVar != null) {
            s0bVar.b(this);
        }
        s0b s0bVar2 = this.U;
        if (s0bVar2 != null) {
            s0bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.s);
        getNotificationCenter().n(this, v28.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v28.z5);
        getNotificationCenter().n(this, v28.F1);
        getNotificationCenter().n(this, v28.e0);
        getNotificationCenter().n(this, v28.E5);
        getNotificationCenter().n(this, v28.O5);
        getNotificationCenter().n(this, v28.o3);
        getNotificationCenter().n(this, v28.o5);
        getNotificationCenter().n(this, v28.E3);
        getNotificationCenter().n(this, v28.I3);
        getNotificationCenter().n(this, v28.g4);
        getNotificationCenter().n(this, v28.J3);
        getNotificationCenter().n(this, v28.A1);
        getNotificationCenter().n(this, v28.l3);
        getNotificationCenter().n(this, v28.M3);
        getNotificationCenter().n(this, v28.c4);
        getNotificationCenter().n(this, v28.d4);
        v28.e().n(this, v28.r4);
        u69 u69Var = this.r0;
        if (u69Var != null) {
            u69Var.K();
        }
        i99 i99Var = this.q0;
        if (i99Var != null) {
            i99Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, v28.u1);
            getNotificationCenter().n(this, v28.N);
            getNotificationCenter().n(this, v28.c0);
            getNotificationCenter().n(this, v28.a0);
            getNotificationCenter().n(this, v28.i0);
            getNotificationCenter().n(this, v28.F0);
            getNotificationCenter().n(this, v28.G0);
            getNotificationCenter().n(this, v28.m0);
            v28.e().n(this, v28.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            v28.e().n(this, v28.K5);
            getNotificationCenter().n(this, v28.v3);
            getNotificationCenter().n(this, v28.V);
            getNotificationCenter().n(this, v28.i1);
            getNotificationCenter().n(this, v28.x2);
            getNotificationCenter().n(this, v28.d1);
        }
        t69 t69Var = this.i0;
        if (t69Var != null) {
            t69Var.setImageDrawable(null);
        }
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.c();
        }
        z69 z69Var = this.h5;
        if (z69Var != null) {
            z69Var.c();
        }
        w89 w89Var = this.C2;
        if (w89Var != null && this.B2) {
            w89Var.b(true);
            this.C2 = null;
        }
        k91 k91Var = this.M5;
        if (k91Var != null) {
            this.M5 = null;
            cn.g3(k91Var);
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
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.i();
        }
        ba4 ba4Var = this.b2;
        if (ba4Var != null) {
            ba4Var.h();
        }
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.w();
            iza izaVar = g69Var.M;
            if (izaVar != null) {
                izaVar.e = false;
                if (izaVar.c != null) {
                    izaVar.a.onPause();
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
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.j(i, strArr, iArr);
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
                    dh2 i1 = getMessagesController().i1(this.i1, false, null);
                    TLRPC.Chat chat = this.I2;
                    if (i1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    t6d.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                t6d.h(getParentActivity(), null, i);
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
            t6d.m(b2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        t6d.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User b2;
        a79 a79Var;
        super.onResume();
        g69 g69Var = this.R;
        if (g69Var != null) {
            g69Var.U0 = true;
            u0b u0bVar = g69Var.n;
            if (u0bVar != null) {
                u0bVar.f();
            }
            n0b n0bVar = g69Var.s;
            if (n0bVar != null) {
                n0bVar.f();
            }
            o0b o0bVar = g69Var.r;
            if (o0bVar != null) {
                o0bVar.X(false);
            }
            for (int i = 0; i < g69Var.b0.length; i++) {
                g69Var.O(i);
            }
            iza izaVar = g69Var.M;
            if (izaVar != null) {
                izaVar.e = true;
                if (izaVar.c != null) {
                    izaVar.a.onResume();
                }
            }
        }
        I2();
        h89 h89Var = this.d;
        if (h89Var != null) {
            this.f5 = true;
            h89Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (a79Var = this.X) != null && a79Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.k();
            setParentActivityTitle(uo6.M0(2131745051, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        iv1 iv1Var = this.f;
        if (iv1Var != null) {
            setParentActivityTitle(iv1Var.getText());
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
        ba4 ba4Var = this.b2;
        if (ba4Var != null) {
            ba4Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(d7c.u0(d7c.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        v3b v3bVar;
        if (z && (v3bVar = this.simpleActionBar) != null) {
            v3bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        zdb zdbVar = this.W;
                        if (zdbVar != null) {
                            zdbVar.setParentExpanded(0.0f);
                        }
                        g59 g59Var = this.d0;
                        if (g59Var != null) {
                            g59Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        mb9 mb9Var = this.f0;
                        if (mb9Var != null) {
                            mb9Var.setParentExpanded(0.0f);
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
            a79 a79Var = this.X;
            if (a79Var != null && a79Var.getVisibility() == 0) {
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
        a79 a79Var = this.X;
        if (a79Var != null && a79Var.getVisibility() == 0) {
            a79 a79Var2 = this.X;
            if (z) {
                a79Var2.setAlpha(1.0f - f);
            } else {
                a79Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        s89 s89Var;
        ImageView imageView;
        g59 g59Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (g59Var = this.d0) != null) {
            ArrayList arrayList = g59Var.a;
            if (g59Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    d59 d59Var = (d59) arrayList.get(i);
                    vi9 vi9Var = d59Var.k;
                    if (vi9Var != null) {
                        if (d59Var.a == 15) {
                            vi9Var.I(14);
                        } else {
                            vi9Var.I(0);
                        }
                        d59Var.k.start();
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
                    g59 g59Var2 = this.d0;
                    if (g59Var2 != null) {
                        this.r6[3] = g59Var2.getAlpha();
                    }
                    wa9 wa9Var = this.z0;
                    if (wa9Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = wa9Var.r;
                        fArr2[5] = wa9Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = s89Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    ss5 ss5Var = this.W6;
                    if (ss5Var != null) {
                        ss5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{v28.r, v28.s, v28.Y, v28.Z, v28.G0, v28.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{v28.r, v28.s, v28.Y, v28.Z, v28.A4}, this.b5, true);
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
        if (userFull != null && lvc.c(userFull)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                y50.w(uo6.a0(null, null, 2131743191, im3.s(a())), b61.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            us5.h.a();
        }
        showDialog(new b95(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            xfa xfaVar = this.c0;
            if (xfaVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                xfaVar.invalidate();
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
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new r47(this, z, zArr, (byte) 16), new vh(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        v28.e().k(v28.R4, new Object[0]);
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
                a = igf.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = igf.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            iv1 iv1Var = this.f;
            if (iv1Var != null) {
                iv1Var.setTextColor(this.U5);
            }
            v69 v69Var = this.r;
            if (v69Var != null) {
                v69Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                v28.e().k(v28.A4, Boolean.TRUE);
            }
            u89 u89Var = this.g1;
            if (u89Var != null) {
                u89Var.invalidate();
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
        g69 g69Var = this.R;
        if (g69Var != null && this.n6 != 0) {
            int i2 = 0;
            if (g69Var.isAttachedToWindow()) {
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
        i06 i06Var = this.u0;
        if (i06Var != null) {
            i06Var.f = bundle.getString("path");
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 != null) {
                    if (this.J2 != null && (userFull = this.z2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, lvc.p(b2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", lvc.p(b2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    TLRPC.ChatFull chatFull = this.y2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, fh2.K(O0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", fh2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, uo6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            g69 g69Var = this.R;
            int i = 0;
            if (g69Var != null && g69Var.getParent() == this.a && this.R.isAttachedToWindow()) {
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
        i06 i06Var = this.u0;
        if (i06Var != null && (str = i06Var.f) != null) {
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
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(cn.V1(z2(cn.M(2.0f), 2, this.actionBar.getBackButton()), cn.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            g59 g59Var = this.d0;
            if (g59Var != null) {
                g59Var.setParentExpanded(f);
            }
            N3(f);
            mb9 mb9Var = this.f0;
            if (mb9Var != null) {
                mb9Var.setParentExpanded(f);
            }
            zdb zdbVar = this.W;
            if (zdbVar != null) {
                zdbVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(cn.M(48.0f) - (cn.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (fh2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            z6c z6cVar = this.D0;
            int[][] iArr = le0.L;
            u0 = d7c.u0(d7c.U6, z6cVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = d7c.u0(d7c.m8, this.D0);
        }
        this.g1.setBackgroundColor(mr2.f(f, mr2.p(i2, 0), u0));
        hcc hccVar = this.p0;
        int f2 = mr2.f(f, i2, u0);
        hccVar.k = true;
        hccVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (fh2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            z6c z6cVar2 = this.D0;
            int[][] iArr2 = le0.L;
            u02 = d7c.u0(d7c.a8, z6cVar2);
        }
        this.actionBar.M(mr2.f(this.W1, d7c.u0(d7c.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = d7c.u0(d7c.ei, this.D0);
        }
        int u04 = d7c.u0(d7c.u8, this.D0);
        iv1 iv1Var = this.f;
        if (iv1Var != null && this.M1 != 2) {
            iv1Var.setTextColor(mr2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = d7c.u0(d7c.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (fh2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            z6c z6cVar3 = this.D0;
            int[][] iArr3 = le0.L;
            u03 = d7c.u0(d7c.b8, z6cVar3);
        }
        if (zArr[0]) {
            i = d7c.ja;
        } else {
            i = d7c.v8;
        }
        int u05 = d7c.u0(i, this.D0);
        v69 v69Var = this.r;
        if (v69Var != null && this.M1 != 2) {
            v69Var.setTextColor(mr2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        z6c z6cVar4 = this.D0;
        int[][] iArr4 = le0.L;
        int u06 = d7c.u0(d7c.j8[le0.d(j)], z6cVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = le0.c(j2);
        if (u06 != c) {
            this.t0.g(mr2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(mr2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        b89 b89Var = this.x6;
        if (b89Var != null) {
            b89Var.invalidate();
        }
        if (a() > 0) {
            t69 t69Var = this.i0;
            if (t69Var != null) {
                t69Var.setProgressToStoriesInsets(this.W1);
            }
            w69 w69Var = this.y0;
            if (w69Var != null) {
                w69Var.setProgressToStoriesInsets(this.W1);
            }
            wa9 wa9Var = this.z0;
            if (wa9Var != null) {
                wa9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(dx5 dx5Var) {
        super.setParentLayout(dx5Var);
        ba4 ba4Var = this.b2;
        if (ba4Var != null) {
            ba4Var.h();
            this.b2 = null;
        }
        if (dx5Var != null && dx5Var.getParentActivity() != null) {
            this.b2 = new ba4(dx5Var.getParentActivity().getWindow(), new h59(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        long j = ((ps7) arrayList.get(0)).a;
        Bundle m = yw2.m("scrollToTopOnResume", true);
        if (im3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (im3.D(j)) {
            m.putLong("user_id", j);
        } else if (im3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, eq3Var, null, null)) {
            return false;
        }
        v28 notificationCenter = getNotificationCenter();
        int i3 = v28.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new wx1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(cpa.g(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            epa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new ng9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (lvc.c(this.z2)) {
                y50.w(uo6.a0(null, null, 2131743191, im3.s(this.h1)), b61.b0(this), 2131624012, 36);
            } else {
                showDialog(new b95(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            c99 c99Var = this.a6;
            if (c99Var != null) {
                float t2 = t2();
                if (c99Var.m != t2) {
                    c99Var.m = t2;
                    c99Var.b();
                }
            }
            int f = mr2.f(t2(), this.T5, d7c.u0(d7c.A6, this.D0));
            if (this.W5 != f) {
                this.W5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int i = this.Y5.i();
            if (this.c6 != i) {
                this.c6 = i;
                this.simpleActionBar.h0();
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
        zdb zdbVar = this.W;
        if (zdbVar != null) {
            f4 = zdbVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + pl4.z(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        vi9 vi9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
                if (b2 == null) {
                    b2 = yuc.h(this.currentAccount).f();
                }
                if (b2 != null) {
                    i06 i06Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i06Var.n(z, new dj6(this, (byte) 26), new fq8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    g59 g59Var = this.d0;
                    if (g59Var != null) {
                        d59 i = g59.i(14, g59Var.a);
                        if (i != null && (vi9Var = i.k) != null) {
                            vi9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    w3c w3cVar = this.Q2;
                    if (w3cVar != null) {
                        w3cVar.getImageView().d();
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
        g69 g69Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((g69Var = this.R) == null || !g69Var.u0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            c4b c4bVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(c4bVar, z3, z);
            c4b c4bVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(c4bVar2, z4, z);
            c4b c4bVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(c4bVar3, z5, z);
            g69 g69Var2 = this.R;
            if (g69Var2 != null && g69Var2.h != null && g69Var2.h0(g69Var2.getClosestTab()) && !this.R.u0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            c4b c4bVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(c4bVar4, z2, z7);
            g69 g69Var3 = this.R;
            if (g69Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (g69Var3.f2 != z10) {
                    g69Var3.f2 = z10;
                    g69Var3.B(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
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
        return pl4.z(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = yw2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        ap5 ap5Var = new ap5(m);
        TLRPC.ChatFull chatFull = this.y2;
        ap5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            jv6 jv6Var = new jv6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                jv6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            ap5Var.N = jv6Var;
        }
        ap5Var.y = new h59(this, (byte) 9);
        presentFragment(ap5Var);
    }

    public final void v4() {
        TLRPC.User b2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (lvc.p(b2) != null) {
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
            c8Var2.setText(uo6.M0(i2, null));
            c8 c8Var3 = this.Z0;
            if (lvc.p(b2) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final e93 w2() {
        e93 e93Var = this.N;
        if (e93Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(d7c.u0(d7c.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            e93 e93Var2 = new e93(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = e93Var2;
            return e93Var2;
        }
        return e93Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new nc(getParentActivity(), this.currentAccount, new j59(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            i69 i69Var = this.a;
            if (!i69Var.K) {
                return;
            }
            i69Var.post(new mj8((byte) 2, this, z));
        } else {
            t79 t79Var = new t79(this);
            t79Var.a = this.R2;
            t79Var.e(t79Var.b);
            ArrayList arrayList = t79Var.d;
            arrayList.clear();
            ArrayList arrayList2 = t79Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            t79Var.f = this.F4;
            t79Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            t79Var.e(t79Var.c);
            try {
                wd8.a(t79Var, true).c(this.d);
            } catch (Exception e) {
                rk4.g(e, true);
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
        cc2 r;
        q4b titleTextView;
        o22 o22Var = this.v5;
        if (o22Var != null && o22Var.r() != null && this.f != null && this.r != null && (titleTextView = (r = this.v5.r()).getTitleTextView()) != null && (r.getSubtitleTextView() instanceof q4b)) {
            q4b q4bVar = (q4b) r.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (r4d.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (r4d.c(q4bVar, A2, rectF)) {
                    return ((rectF.top + q4bVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        q4b q4bVar;
        o22 o22Var = this.v5;
        if (o22Var != null && !(o22Var instanceof wx1) && o22Var.r() != null) {
            cc2 r = this.v5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                q4bVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                q4bVar = this.r;
            }
            float textSize = q4bVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof q4b) && textSize > 0.0f) {
                return ((q4b) subtitleTextView).getPaint().getTextSize() / textSize;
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
                if (!cn.S1() && z) {
                    v28 notificationCenter = getNotificationCenter();
                    int i = v28.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                wx1 wx1Var = new wx1(bundle);
                i57 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.q1();
                wx1Var.ja = document;
                wx1Var.ka = false;
                presentFragment(wx1Var, z);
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
        o22 o22Var = this.v5;
        if (o22Var != null && ((!(o22Var instanceof wx1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            cc2 r = this.v5.r();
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
                if (r4d.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (r4d.c((View) view.getParent(), this.fragmentView, rectF)) {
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
                presentFragment(new wx1(bundle));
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
                i2 = jz6.f(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = jz6.f(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new nq1(arrayList, (byte) 1))));
        } catch (Exception e) {
            rk4.g(e, true);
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
