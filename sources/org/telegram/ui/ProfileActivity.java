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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ax7, um3, hsa, pu5, fra, xq6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = nm.M(16.0f);
    public View A0;
    public boolean A1;
    public x29 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final gf5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public j19 B5;
    public ck7 B6;
    public final Paint C0;
    public boolean C1;
    public o29 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public ule D0;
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
    public au5 F0;
    public sp6 F1;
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
    public bxb I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public an J;
    public boolean J0;
    public boolean J1;
    public wsb J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public an K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public lc9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public j6d L2;
    public int L3;
    public int L4;
    public w61[] L5;
    public final int[] L6;
    public c63 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public c81 M5;
    public float M6;
    public c63 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public z3a O;
    public boolean O0;
    public boolean O1;
    public au5 O2;
    public int O3;
    public int O4;
    public w61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public a29 Q;
    public boolean Q0;
    public boolean Q1;
    public pie Q2;
    public int Q3;
    public int Q4;
    public final hj8 Q5;
    public float Q6;
    public e09 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public scb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public nva T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public gsa U;
    public nva U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public k29 U6;
    public boolean V;
    public nva V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public r29 V6;
    public h5b W;
    public nva W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public an5 W6;
    public vv8 X;
    public nva X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public nn0 X5;
    public int X6;
    public ic9 Y;
    public a8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final nk4 Y5;
    public Boolean Y6;
    public ic9 Z;
    public a8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public sn8[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public g09 a;
    public an5 a0;
    public a8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public u29 a6;
    public int a7;
    public ch9 b;
    public tx5 b0;
    public ImageView b1;
    public i64 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public j09 c;
    public p8a c0;
    public a8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public z19 d;
    public dz8 d0;
    public c90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public j29 e;
    public hk7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final fo0 e6;
    public int e7;
    public rt1 f;
    public e59 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public w09 f6;
    public final z65 f7;
    public n29 g0;
    public m29 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final kn0 g7;
    public String h;
    public lo h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public kf5 h5;
    public AnimatorSet h6;
    public ci0 h7;
    public p09 i0;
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
    public qi5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public bwa k5;
    public final t09 k6;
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
    public to2 m7;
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
    public yqe p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public a39 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final s09 q6;
    public q09 r;
    public af5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public lc9 s;
    public b29 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public sd0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public qu5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public an3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public p02 v5;
    public final float[] v6;
    public AnimatorSet w;
    public yqe w0;
    public boolean w1;
    public ps0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public s49 x0;
    public int x1;
    public qq0 x2;
    public int x3;
    public int x4;
    public r19 x5;
    public t19 x6;
    public Drawable y;
    public r09 y0;
    public boolean y1;
    public dxb y2;
    public int y3;
    public int y4;
    public final t09 y5;
    public float y6;
    public o49 z0;
    public boolean z1;
    public l2d z2;
    public int z3;
    public int z4;
    public final a19 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, gsa gsaVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new gf5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new sp6();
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
        this.y5 = new t09(this, (byte) 0);
        this.z5 = new a19(this);
        if (apa.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new hj8(this, (byte) 3);
        this.Y5 = new nk4(this);
        this.d6 = 1.0f;
        this.e6 = new fo0(0, new ez8(this, (byte) 7), i63.h, 380L, true);
        this.k6 = new t09(this, (byte) 1);
        this.q6 = new s09(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        z65 z65Var = new z65();
        this.f7 = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.g7 = kn0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = gsaVar;
        kn0Var.g = new oi9(0, false);
    }

    public static float D2(bwa bwaVar) {
        return (bwaVar.getScaleY() * (bwaVar.getTextOffsetY() - bwaVar.getPivotY())) + bwaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ze zeVar = new ze(3, null, activity);
        zeVar.m0 = false;
        zeVar.show();
        Utilities.e.b(new kz6(zeVar, z, activity, (byte) 17));
    }

    public static boolean L2(v92 v92Var) {
        if ((v92Var.getSubtitleTextView() instanceof bwa) && O2((bwa) v92Var.getSubtitleTextView())) {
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

    public static boolean O2(bwa bwaVar) {
        CharSequence text = bwaVar.getText();
        if (text != null && bwaVar.getMeasuredWidth() > 0 && bwaVar.getPaint().measureText(text.toString()) > (bwaVar.getMaxTextWidth() - bwaVar.getPaddingLeft()) - bwaVar.getPaddingRight()) {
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
            if (tjf.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                vm0.b(new cd0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(nva nvaVar, boolean z, boolean z2) {
        int i;
        if (nu8.B(nvaVar)) {
            nvaVar.Z(z, z2);
        } else if (nvaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            nvaVar.setVisibility(i);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, ule uleVar) {
        int u0 = yle.u0(i, uleVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        gk4 gk4Var = new gk4(9);
        gk4Var.w = str;
        if (gk4Var.c != null) {
            gk4Var.c = null;
            gk4Var.a();
        }
        gk4Var.f = u0;
        gk4Var.n = false;
        spannableStringBuilder.setSpan(gk4Var, 0, spannableStringBuilder.length(), 0);
        gk4[] gk4VarArr = (gk4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gk4.class);
        if (gk4VarArr != null) {
            for (gk4 gk4Var2 : gk4VarArr) {
                gk4Var2.getClass();
                gk4Var2.f = yle.u0(i, uleVar);
                gk4Var2.r = i;
                gk4Var2.s = uleVar;
                gk4Var2.n = true;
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
        an3 an3Var = this.u5;
        if (an3Var != null && an3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.I();
    }

    public final void A3(boolean z) {
        hub hubVar;
        l2d l2dVar = this.z2;
        if (l2dVar != null && (hubVar = l2dVar.business_location) != null) {
            if (hubVar.geo_point != null && !z) {
                d19 d19Var = new d19(3, (byte) 0);
                d19Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().C1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                hub hubVar2 = this.z2.business_location;
                tL_messageMediaGeo.geo = hubVar2.geo_point;
                tL_messageMediaGeo.address = hubVar2.address;
                tL_message.media = tL_messageMediaGeo;
                d19Var.Y0 = false;
                d19Var.O0(new dc7(t9f.w0, tL_message, false, false));
                presentFragment(d19Var);
                return;
            }
            boolean z2 = z21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        q09 q09Var = this.r;
        if (q09Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (q09Var.o(charSequence, !this.J1) && this.fragmentView != null) {
                k3(false);
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    public final float B2() {
        if (this.W != null) {
            return this.W.getVisibilityFactor() * nm.M(22.0f);
        }
        return 0.0f;
    }

    public final void B3(int i, k2d k2dVar, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        x09 x09Var = new x09(this, k2dVar.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, k2dVar);
        x09Var.b1 = new y09(this, i, chatParticipant, z, zArr);
        presentFragment(x09Var);
    }

    public final void B4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B4(boolean):void");
    }

    public final int C2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && qe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            if (j3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return nm.M(f);
        }
        return nm.M(50.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof yv1) {
                    finishFragment();
                    ((yv1) eVar).e0.R1(null, str, false, false);
                }
            }
        } else {
            an3 an3Var = new an3(null);
            an3Var.s2 = str;
            presentFragment(an3Var);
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
        ch9 ch9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ch9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.setActive(!z);
        }
        this.actionBar.H(z);
        this.b0.setVisibility(i);
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            nvaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        r09 r09Var2 = this.y0;
        if (r09Var2 != null) {
            r09Var2.setAlpha(1.0f);
        }
        o49 o49Var2 = this.z0;
        if (o49Var2 != null) {
            o49Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        q09 q09Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        q09Var.setAlpha(f);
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
            i = nm.m;
        } else {
            i = 0;
        }
        F3(Q1(), currentActionBarHeight + i);
    }

    public final void E4() {
        ImageView imageView;
        bxb bxbVar;
        if (this.n0 != null && (imageView = this.o0) != null) {
            if (this.O1 && (bxbVar = this.I2) != null && (bxbVar.flags2 & 2048) != 0) {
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
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    public final bwa F2() {
        p02 p02Var;
        bwa titleTextView;
        if (this.M1 != 2 && (p02Var = this.v5) != null && p02Var.s() != null && (titleTextView = this.v5.s().getTitleTextView()) != null) {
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
            V1 = h50.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            V1 = nm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((nm.O(8.0f) + (nm.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (mob.g(f, 1.0f, currentActionBarHeight, i) - (nm.p * 21.0f))));
        this.i2 = (nm.M(7.0f) * f) + nm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(nm.p * 11.0f)) * f) + O + nm.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.y0 != null || this.z0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = nm.m;
            } else {
                f = 0.0f;
            }
            int M = nm.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            r09 r09Var = this.y0;
            boolean z3 = false;
            if (r09Var != null) {
                float x = oq1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - r09Var.j0) <= 0.1f && Math.abs(menuPillLeft - r09Var.k0) <= 0.1f && Math.abs(x - r09Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                r09Var.j0 = right;
                r09Var.k0 = menuPillLeft;
                if (z) {
                    r09Var.q0.f(true, menuPillLeft);
                }
                r09Var.l0 = x;
                if (z2) {
                    r09Var.invalidate();
                }
            }
            o49 o49Var = this.z0;
            if (o49Var != null) {
                float x2 = oq1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - o49Var.y) > 0.1f || Math.abs(menuPillLeft - o49Var.H) > 0.1f || Math.abs(x2 - o49Var.I) > 0.1f) {
                    z3 = true;
                }
                o49Var.y = right;
                o49Var.H = menuPillLeft;
                if (z) {
                    o49Var.L.f(true, menuPillLeft);
                }
                o49Var.I = x2;
                o49Var.K = s2 + x2;
                if (z3) {
                    o49Var.invalidate();
                }
            }
        }
    }

    public final c63 G2() {
        int i;
        float f;
        c63 c63Var = this.M;
        if (c63Var == null) {
            this.y = yle.O1.getConstantState().newDrawable().mutate();
            this.L = yle.P1.getConstantState().newDrawable().mutate();
            ck7 ck7Var = this.B6;
            if (ck7Var != null) {
                boolean o = ck7Var.o(yle.I.o());
                ck7 ck7Var2 = this.B6;
                if (o) {
                    i = ck7Var2.k();
                } else {
                    i = ck7Var2.i();
                }
                if (yle.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = yle.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = nm.U0(this.i6, 1.0f, a, yle.u0(yle.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(nm.U0(this.i6, 1.0f, -1, yle.u0(yle.X5, this.D0)), mode);
            }
            c63 c63Var2 = new c63(new wo2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = c63Var2;
            return c63Var2;
        }
        return c63Var;
    }

    public final void G3() {
        g09 g09Var = this.a;
        if (g09Var != null && this.c != null && g09Var.getChildCount() > 0 && !this.H6) {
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
            vv8 vv8Var = this.X;
            if (vv8Var != null && (vv8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(so2.p(yle.u0(yle.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = nm.U0(f, 1.0f, yle.u0(yle.ii, this.D0), yle.u0(yle.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = yle.u0(yle.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = yle.u0(yle.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = yle.u0(yle.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            to2 to2Var = this.m7;
            if (to2Var != null) {
                to2Var.y = yle.u0(yle.fk, this.D0);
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
            ug4.g(e, true);
        }
    }

    public final boolean H2() {
        l2d l2dVar;
        wsb wsbVar;
        int i = 0;
        if (!this.v2 || (l2dVar = this.z2) == null || (wsbVar = l2dVar.bot_info) == null) {
            return false;
        }
        if (wsbVar.privacy_policy_url == null) {
            ArrayList<tsb> arrayList = wsbVar.commands;
            int size = arrayList.size();
            while (i < size) {
                tsb tsbVar = arrayList.get(i);
                i++;
                if ("privacy".equals(tsbVar.command)) {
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
                zb6 zb6Var = new zb6(getParentActivity(), 2, 0.6f);
                zb6Var.a = this.V4;
                zb6Var.p = -this.a.getPaddingTop();
                this.c.v0(zb6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void H4() {
        boolean z;
        l2d l2dVar;
        if (this.b1 == null) {
            return;
        }
        if (this.H2 == null && (((l2dVar = this.z2) != null && l2dVar.ttl_period > 0) || (this.y2 != null && qe2.y(13, this.I2) && this.y2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        nm.Y3(this.b1, z, 0.8f, true, this.A5);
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
            nm.a3(getParentActivity(), this.classGuid);
            nm.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.setActive(!z);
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
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            nvaVar.setVisibility(i);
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
        ofFloat.addListener(new c19(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            nm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(i63.f);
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
        dxb dxbVar;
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
        lc9 lc9Var = this.s;
        if (lc9Var != null && lc9Var.getVisibility() != 8) {
            lc9 lc9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = nm.m;
            } else {
                i2 = 0;
            }
            lc9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - nm.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (qe2.T(this.I2) && !this.I2.megagroup && (dxbVar = this.y2) != null && dxbVar.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    lc9 lc9Var3 = this.s;
                    if (z3) {
                        lc9Var3.setTag(null);
                    } else {
                        lc9Var3.setTag(0);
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
                        this.w.addListener(new s09(this, (byte) 3));
                        this.w.start();
                    } else {
                        lc9 lc9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        lc9Var4.setScaleX(f);
                        lc9 lc9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        lc9Var5.setScaleY(f2);
                        lc9 lc9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        lc9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        r09 r09Var = this.y0;
        if (r09Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - nm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = nm.m;
            } else {
                i = 0;
            }
            r09Var.m0 = measuredWidth;
            r09Var.o0 = z3;
            r09Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            r09Var.invalidate();
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = nm.m;
            }
            o49Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        if (this.h1 != 0 && getMessagesController().E0().f(this.h1)) {
            return true;
        }
        return false;
    }

    public final void J4() {
        eqa eqaVar;
        sqa sqaVar;
        od6 od6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        m29 m29Var = this.g1;
        if (m29Var != null) {
            m29Var.a(this.B6, true);
        }
        q09 q09Var = this.r;
        if (q09Var != null) {
            if (q09Var.getTag() instanceof Integer) {
                u06 = yle.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = yle.u0(yle.v8, this.D0);
            }
            this.r.setTextColor(so2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        k29 k29Var = this.U6;
        float f = -0.1f;
        if (k29Var != null) {
            k29Var.a(so2.f(this.o2, yle.q1(0.5f, yle.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = yle.u0(yle.p8, this.D0);
            }
            aVar.M(so2.f(this.i6, u04, yle.u0(yle.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            ck7 ck7Var = this.B6;
            if (ck7Var != null) {
                u05 = 1090519039;
            } else if (ck7Var != null) {
                u05 = 553648127;
            } else {
                u05 = yle.u0(yle.Z7, this.D0);
            }
            aVar2.L(so2.f(this.i6, u05, yle.u0(yle.t8, this.D0)), false);
        }
        if (this.y != null) {
            ck7 ck7Var2 = this.B6;
            if (ck7Var2 != null) {
                int g = ck7Var2.g();
                boolean o = this.B6.o(yle.I.o());
                ck7 ck7Var3 = this.B6;
                if (o) {
                    i = ck7Var3.k();
                } else {
                    i = ck7Var3.i();
                }
                int f2 = so2.f(0.4f, g, i);
                if (!yle.I.o()) {
                    f = -0.08f;
                }
                u03 = yle.a(0.1f, f, f2);
            } else {
                u03 = yle.u0(yle.ii, this.D0);
            }
            this.y.setColorFilter(nm.U0(this.i6, 1.0f, u03, yle.u0(yle.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = yle.u0(yle.ji, this.D0);
            }
            this.L.setColorFilter(nm.U0(this.i6, 1.0f, u02, yle.u0(yle.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = yle.u0(yle.ei, this.D0);
            }
            rt1Var.setTextColor(so2.f(this.o2, so2.f(this.i6, u0, yle.u0(yle.xj, this.D0)), -1));
        }
        c90 c90Var = this.d1;
        if (c90Var != null && (od6Var = (od6) c90Var.e) != null) {
            od6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = so2.f(this.W1, yle.u0(yle.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            e59Var.setColor(this.B6);
        }
        nm.e0(this.a, new hz8(this, (byte) 3));
        e09 e09Var = this.R;
        if (e09Var != null && (sqaVar = e09Var.z0) != null) {
            sqaVar.updateColors();
        }
        e09 e09Var2 = this.R;
        if (e09Var2 != null && (eqaVar = e09Var2.O) != null) {
            eqaVar.p();
        }
        K4();
        j4();
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.f(true, true);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        mk7 messagesController = getMessagesController();
        l2d l2dVar = this.z2;
        messagesController.getClass();
        return mk7.S2(l2dVar);
    }

    public final void K3() {
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            if (this.v1) {
                dz8Var.I = (byte) 6;
            } else if (this.t1) {
                dz8Var.I = (byte) 5;
            } else if (this.v2) {
                dz8Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                dz8Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (qe2.T(O0)) {
                    boolean n0 = qe2.n0(O0);
                    dz8 dz8Var2 = this.d0;
                    if (n0) {
                        dz8Var2.I = (byte) 3;
                        return;
                    } else if (qe2.c0(O0)) {
                        dz8Var2.I = (byte) 4;
                        return;
                    } else {
                        dz8Var2.I = (byte) 1;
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
                int u0 = yle.u0(yle.gi, this.D0);
                int u02 = yle.u0(yle.hi, this.D0);
                int u03 = yle.u0(yle.fi, this.D0);
                if (this.B6 != null && yle.d1(u0)) {
                    u0 = yle.a(0.05f, -0.04f, this.B6.c(false));
                    ck7 ck7Var = this.B6;
                    if (ck7Var != null) {
                        int d = ck7Var.d(yle.I.o());
                        u02 = yle.z(yle.I.o(), yle.u0(yle.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                lc9 lc9Var = this.K6;
                lc9 lc9Var2 = this.s;
                int[] iArr = this.L6;
                if (lc9Var != lc9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = lc9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    wo2 wo2Var = new wo2(mutate, yle.g0(nm.M(56.0f), u0, u02), 0, 0);
                    int M = nm.M(56.0f);
                    int M2 = nm.M(56.0f);
                    wo2Var.e = M;
                    wo2Var.f = M2;
                    this.s.setBackground(wo2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void L3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.L3(float):void");
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.R != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = nm.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = nsa.i2;
            int A = zt6.A(6.666f, di0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = di0.g(i) + currentActionBarHeight + A;
            this.m6 = g;
            this.R.p1(A, g, di0.g(this.e7), this.e7 + this.c7);
            if (!this.P5) {
                currentActionBarHeight += nm.M(44.0f);
            }
            this.n6 = currentActionBarHeight;
            r4();
            U1();
        }
    }

    public final boolean M2(v92 v92Var) {
        String str;
        p02 p02Var = this.v5;
        if (((p02Var instanceof yv1) && !((yv1) p02Var).B4) || !(v92Var.getSubtitleTextView() instanceof bwa)) {
            return false;
        }
        CharSequence text = ((bwa) v92Var.getSubtitleTextView()).getText();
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
    public final void N(float f) {
        qi5 qi5Var = this.k0;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final int N1(int i, Boolean bool) {
        int i2;
        if (this.B6 != null) {
            int u0 = yle.u0(yle.m8, this.D0);
            int f = so2.f(0.5f, this.B6.m(yle.I.o()), this.B6.n(yle.I.o()));
            if (!yle.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return yle.a(-0.2f, 0.2f, yle.q1(0.7f, f));
                }
                return f;
            }
            boolean o = yle.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = yle.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return yle.z(o, u0, f, i, i2);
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
        u29 u29Var = this.a6;
        if (u29Var != null) {
            u29Var.c(f);
        }
        t4();
    }

    @Override
    public final void O() {
        H3(false);
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            Float valueOf = Float.valueOf(this.i6);
            t09 t09Var = this.k6;
            t09Var.getClass();
            t09Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                rt1 rt1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = so2.f(this.o2, yle.u0(yle.ei, this.D0), -1);
                }
                rt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = so2.f(this.o2, yle.u0(yle.p8, this.D0), -1);
                }
                aVar2.M(i, false);
            }
        }
    }

    public final void O3(dxb dxbVar) {
        boolean z;
        dxb dxbVar2;
        dxb dxbVar3;
        this.y2 = dxbVar;
        if (dxbVar != null) {
            long j = dxbVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.setChatInfo(this.y2);
        }
        af5 af5Var = this.r0;
        if (af5Var != null && !this.t1) {
            af5Var.setChatInfo(this.y2);
        }
        r09 r09Var = this.y0;
        if (r09Var != null && (dxbVar3 = this.y2) != null) {
            r09Var.setStories(dxbVar3.stories);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = z21.a;
            if (!getMessagesController().S3() && (dxbVar2 = this.y2) != null && dxbVar2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.R(38, z);
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                dz8Var.o(3, z);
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
                    i = nm.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - nm.M(21.0f));
                this.f2 = nm.V1(0.42f, this.r6[0], l);
                this.d2 = nm.V1(this.y6, this.r6[1], l);
                this.e2 = nm.V1(translationY, this.r6[2], l);
                this.g2 = nm.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                h5b h5bVar = this.W;
                if (h5bVar != null) {
                    h5bVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                r09 r09Var = this.y0;
                if (r09Var != null) {
                    r09Var.invalidate();
                }
                o49 o49Var = this.z0;
                if (o49Var != null) {
                    o49Var.r = nm.V1(0.0f, this.r6[4], f);
                    this.z0.s = nm.V1(0.0f, this.r6[5], l);
                    o49 o49Var2 = this.z0;
                    o49Var2.w = true;
                    o49Var2.invalidate();
                }
                k29 k29Var = this.U6;
                if (k29Var != null) {
                    k29Var.setAlpha((int) nm.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * nm.M(42.0f)) - nm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                float V1 = nm.V1(y2(0), this.r6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = nm.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (nm.p * 21.0f)))) + nm.M(1.3f);
                float O = nm.O(22.7f) + floor;
                this.i2 = nm.V1(floor, this.r6[8], l);
                this.k2 = nm.V1(O, this.r6[9], l);
                float M2 = (this.y6 - nm.M(109.0f)) + nm.M(48.0f);
                float V12 = nm.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = nm.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = nm.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = nm.m;
                }
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                l3((int) this.r6[10], l, true);
                dz8 dz8Var = this.d0;
                if (dz8Var != null) {
                    dz8Var.setAlpha(nm.V1(0.0f, this.r6[3], f));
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
                hk7 hk7Var = new hk7(this.currentAccount, a());
                this.e0 = hk7Var;
                l2d l2dVar = this.z2;
                if (l2dVar != null && (document = l2dVar.saved_music) != null) {
                    ArrayList arrayList = hk7Var.c;
                    arrayList.clear();
                    hk7Var.b();
                    arrayList.add(0, hk7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((dc7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((dc7) this.e0.c.get(0));
            }
            showDialog(new j40(getParentActivity(), this.D0));
        }
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.Z6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.Z6 = tL_emojiStatusCollectible;
                an5 an5Var = this.W6;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Y6 = null;
                    this.W6 = new an5(getParentActivity(), 3);
                    this.X6 = yle.s(tL_emojiStatusCollectible.center_color | (-16777216), yle.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.W6.setPadding(nm.M(4.0f), 0, nm.M(4.0f), nm.M(2.0f));
                    this.W6.k(yle.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.W6, euh.c(24.0f, -1));
                    this.W6.x(9.33f);
                    an5 an5Var2 = this.W6;
                    Typeface o = nm.o();
                    an5Var2.L.x(o);
                    an5Var2.N.setTypeface(o);
                    this.W6.v(tL_emojiStatusCollectible.title);
                    an5 an5Var3 = this.W6;
                    an5Var3.d = -1L;
                    an5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    an5 an5Var4 = this.W6;
                    an5Var4.getClass();
                    an5Var4.H = nm.O(4.0f);
                    an5Var4.I = nm.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new tz8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < nm.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    an5 an5Var5 = this.W6;
                    Objects.requireNonNull(an5Var5);
                    nm.i3(new ni(an5Var5, (byte) 7), 6000L);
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
                    if (qe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new yv1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!i2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new yv1(bundle2), false);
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
                ml9.B0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ze zeVar = new ze(3, this.D0, getParentActivity());
                zeVar.r(200L);
                mk7.w1(this.currentAccount).S1().j(a(), new ca5(this, zeVar, (byte) 25), true, this.D0);
                return;
            case 13:
                n3(true);
                return;
            case 14:
                u3();
                return;
            case 15:
                k2d f3 = getUserConfig().f();
                if (f3 != null) {
                    h16 K = h16.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, fj6.M0(2131746031, null), new zc6(this, (byte) 28), false);
                    K.b(2131232118, fj6.M0(2131746209, null), new b09(f3, (byte) 0), false);
                    K.b(2131232131, fj6.M0(2131746151, null), new l6b(this, (byte) 1), false);
                    K.o0 = true;
                    K.d0(f - nm.M(8.0f), this.d0.getMeasuredHeight() - nm.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new ula(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof ncf) {
            this.i0.w(null, null, s);
        } else if (s instanceof rn) {
            rn rnVar = (rn) s;
            this.i0.w(null, null, rnVar);
            if (z) {
                rnVar.f(this.i0);
            }
        } else {
            au5 D = this.r0.D(0);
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
            i = nm.m;
        } else {
            i = 0;
        }
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - nm.M(21.0f));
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

    public final void R2(Context context, long j, yzb yzbVar) {
        int i = this.currentAccount;
        if (yzbVar == null) {
            bi1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            bi1.S0(context, i, yzbVar, j, this.D0);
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
            mk7.w1(i).U(this.o5, j3);
        } else {
            mk7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        v31 v31Var = new v31(getParentActivity(), this.D0);
        v31Var.h(2131623982, new String[0]);
        v31Var.b.setText(fj6.M0(2131745935, null));
        v41.b0(this).b(v31Var, 1500).j();
    }

    public final void T1() {
        ci9 ci9Var;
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
                    ci9Var = null;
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
                    g09 g09Var = this.a;
                    View I = g09Var.I(view);
                    if (I != null) {
                        ci9Var = g09Var.W(I);
                    }
                    ci9Var = (mg9) ci9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (ci9Var != null) {
                    i = ci9Var.b();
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
                    a = mvh.a((-top) / nm.M(12.0f), 0.0f, 1.0f);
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
                    mg9 mg9Var = (mg9) this.a.N(i4);
                    if (mg9Var != null && mg9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new kz8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(i63.f);
                    this.g6.addListener(new s09(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    ex7.e().k(ex7.A4, Boolean.TRUE);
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

    public final void T2(oi2[] oi2VarArr) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.o5);
        tLMethod.id = this.n5;
        tLMethod.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new bg1((byte) 6));
        oi2 oi2Var = oi2VarArr[0];
        if (oi2Var != null && oi2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        v41.b0(this).E(this.D0).j();
    }

    public final void T3(r19 r19Var) {
        if (this.x5 == r19Var) {
            return;
        }
        this.x5 = r19Var;
        nm.e0(this.a, new hz8(this, (byte) 1));
    }

    public final void U1() {
        int i;
        e09 e09Var = this.R;
        if (e09Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            e09Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        k2d b2;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        z19 z19Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i >= this.q4 && i < this.r4) {
                nc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                y7d y7dVar = E0.d;
                if (y7dVar != null && i2 < y7dVar.keys.size()) {
                    String str = E0.d.keys.get(i2).provider;
                    if (!TextUtils.equals(str, E0.d.active_provider)) {
                        y7d y7dVar2 = E0.d;
                        if (y7dVar2 != null) {
                            y7dVar2.active_provider = str;
                            E0.i();
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.provider = str;
                        ConnectionsManager.getInstance(E0.a).sendRequestTyped(tLMethod, new lc((byte) 0), new mc(E0, (byte) 3));
                    }
                }
            } else if (i == this.s4) {
                w3();
            } else if (i == this.W3) {
                k2d b22 = getMessagesController().b2(Long.valueOf(this.h1));
                l2d l2dVar = this.z2;
                if (l2dVar != null && l2dVar.starref_program != null) {
                    long e = getUserConfig().e();
                    bv0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new i3f(this, context, e, (byte) 7));
                } else if (b22 != null && b22.bot_can_edit) {
                    presentFragment(new dc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                v41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (z19Var = this.d) != null) {
                    z19Var.g(i3);
                }
            } else if (i == this.d4) {
                k2d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                cw2 cw2Var = new cw2(bundle, this.D0);
                cw2Var.S = new zz8(this, b23);
                presentFragment(cw2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) qk.f0(getParentActivity(), fj6.M0(2131751431, null), fj6.M0(2131751515, null), fj6.M0(2131751514, null), fj6.M0(2131751521, null), new hz8(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = fj6.M0(2131745740, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745761, null);
                bxb O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                oi2[] oi2VarArr = new oi2[1];
                if (O0 != null && qe2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    oi2 oi2Var = new oi2(1, this.D0, getParentActivity());
                    oi2VarArr[0] = oi2Var;
                    oi2Var.setBackgroundDrawable(yle.L0(false));
                    oi2VarArr[0].e(fj6.M0(2131753681, null), "", true, false, false);
                    oi2 oi2Var2 = oi2VarArr[0];
                    if (fj6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (fj6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    oi2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(oi2VarArr[0], euh.o(-1, -2));
                    oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(fj6.M0(2131745759, null), new ve8(this, oi2VarArr, (byte) 18));
                alertDialog$Builder.g(fj6.M0(2131752532, null), new s98((byte) 14));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    ane.X(textView2, yle.k7, null);
                }
            } else if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.B4) {
                showDialog(qk.S(getParentActivity(), this.H2, this.D0).a);
            } else if (i == this.R3) {
                r3(view, f, f2, false);
            } else if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (v41.a(this)) {
                    v41.d(this, false).j();
                }
            } else if (i == this.e4) {
                gs0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                ml9.B0(a(), this);
            } else if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                dxb dxbVar = this.y2;
                if (!isEmpty) {
                    chatParticipant = dxbVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue());
                } else {
                    chatParticipant = dxbVar.participants.participants.get(i - this.F4);
                }
                h(chatParticipant, false, false, view);
            } else if (i == this.H4) {
                v3();
            } else if (i == this.P3) {
                D3(f, f2, i, view);
            } else if (i == this.w4) {
                if (this.I2 != null) {
                    showDialog(new uq2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
                    showDialog(new uq2(this, b2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof rwb) {
                    lk6 lk6Var = new lk6(5);
                    lk6Var.p0 = -this.i1;
                    lk6Var.K0 = (rwb) this.y2.location;
                    presentFragment(lk6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                vh2 vh2Var = new vh2(bundle3);
                vh2Var.J0(this.y2);
                presentFragment(vh2Var);
            } else if (i == this.J4) {
                presentFragment(new hw0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                vh2 vh2Var2 = new vh2(bundle4);
                vh2Var2.J0(this.y2);
                presentFragment(vh2Var2);
            } else if (i == this.L4) {
                this.V0.performClick();
            } else if (i == this.M4) {
                presentFragment(new ru0(0, this.h1));
            } else if (i == this.N4) {
                presentFragment(new ru0(1, this.h1));
            } else if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new sbb(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                vh2 vh2Var3 = new vh2(bundle6);
                vh2Var3.J0(this.y2);
                presentFragment(vh2Var3);
            } else if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                j6d j6dVar = this.L2;
                privacySettingsActivity.d = j6dVar;
                if (j6dVar != null) {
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
                presentFragment(new of6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(qk.R(this, this.D0));
            } else if (i == this.v3) {
                f21.u(getParentActivity(), fj6.M0(2131743655, null));
            } else if (i == this.w3) {
                f21.u(getParentActivity(), fj6.M0(2131746314, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                ug4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = fj6.M0(2131754073, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    zeVar2.V = fj6.M0(2131689472, null);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), new ez8(this, (byte) 2));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new ng1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new v8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new l9b());
            } else if (i == this.k4) {
                presentFragment(new wfe());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                a45.c1(false, ml0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                ps0 ps0Var = this.w2;
                if (ps0Var != null) {
                    ps0Var.k(!ps0Var.f(), new zw8(this, view, (byte) 10));
                }
            } else if (i == this.botPermissionBiometry) {
                qq0 qq0Var = this.x2;
                if (qq0Var != null) {
                    qq0Var.f = true;
                    qq0Var.e = !qq0Var.e;
                    qq0Var.i();
                    ((pie) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                pie pieVar = (pie) view;
                pieVar.setChecked(!pieVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = getMessagesController().s1(this.h1);
                boolean d = pieVar.d();
                tLMethod2.enabled = d;
                l2d l2dVar2 = this.z2;
                if (l2dVar2 != null) {
                    l2dVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod2, new se7(this, r1, (byte) 16));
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
                    presentFragment(new yv1(bundle7));
                }
            } else if (i == this.Y2) {
                r29 r29Var = this.V6;
                if ((r29Var == null || !r29Var.a()) && !f2(i, view)) {
                    zie zieVar = (zie) view;
                    if (zieVar.d.getDrawable() != null) {
                        t3(zieVar.getImageView());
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
            q09 q09Var = this.r;
            if (q09Var == null) {
                alpha = 0.0f;
            } else {
                alpha = q09Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > t9f.h(this.currentAccount).n ? 1 : (this.h1 == t9f.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == t9f.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = nm.M(28.0f) * this.M6;
            q09 q09Var2 = this.r;
            if (q09Var2 != null) {
                q09Var2.setTranslationX(u2(this.Q6, this.S6));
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
        k29 k29Var = this.U6;
        if (k29Var != null) {
            k29Var.e = 1.0f - f;
            k29Var.invalidateSelf();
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
        SharedPreferences g1 = mk7.g1();
        if (!nm.S1()) {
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
    public final void W(boolean z, boolean z2) {
        qi5 qi5Var = this.k0;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(0.0f);
    }

    public final void W1() {
        boolean z;
        h5b h5bVar = this.W;
        if (h5bVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            h5bVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        o41 h;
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
                    if (j != 0 && (e = cn.e(this.currentAccount, j)) != null && (h = v41.b0(this).h(e, 1, new hz8(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(l2d l2dVar, x29 x29Var, o29 o29Var) {
        boolean z;
        this.z2 = l2dVar;
        h5b h5bVar = this.W;
        if (h5bVar != null) {
            h5bVar.set(l2dVar.stars_rating);
        }
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setStories(this.z2.stories);
        }
        o49 o49Var = this.z0;
        if (o49Var != null) {
            o49Var.c();
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setHasStories(j3());
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.setUserInfo(this.z2);
        }
        x29 x29Var2 = this.A2;
        if (x29Var2 == null) {
            this.A2 = x29Var;
        } else {
            x29Var = x29Var2;
        }
        if (x29Var == null) {
            x29Var = new x29(this.currentAccount);
            this.A2 = x29Var;
        }
        zc6 zc6Var = new zc6(this, (byte) 25);
        if (x29Var.c) {
            zc6Var.run();
        } else {
            x29Var.h.add(zc6Var);
        }
        this.A2.b(this.z2);
        o29 o29Var2 = this.C2;
        if (o29Var2 == null) {
            this.C2 = o29Var;
        } else {
            o29Var = o29Var2;
        }
        boolean z2 = true;
        if (o29Var == null) {
            o29Var = o29.c(this.currentAccount, this.z2, o29Var);
            this.C2 = o29Var;
            if (o29Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (o29Var != null) {
            zc6 zc6Var2 = new zc6(this, (byte) 20);
            if (o29Var.b) {
                zc6Var2.run();
            } else {
                o29Var.h.add(zc6Var2);
            }
        }
        nva nvaVar = this.W0;
        if (nvaVar != null) {
            koc R2 = getMessagesController().R2(this.h1);
            if (R2 != null && !(R2 instanceof loc)) {
                z2 = false;
            }
            nvaVar.R(20, z2);
            boolean H2 = H2();
            nva nvaVar2 = this.W0;
            if (H2) {
                nvaVar2.T(44);
            } else {
                nvaVar2.u(44);
            }
        }
    }

    public final void X1(int i) {
        boolean A0 = nsa.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            w61[] w61VarArr = this.L5;
            if (i > 0) {
                w61VarArr[0].i(fj6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                w61VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && mk7.w1(this.currentAccount).p5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(fj6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize z2;
        if (tL_error == null) {
            k2d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().n4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            pjd pjdVar = (pjd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 800, false, null, false);
            if (pjdVar.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = pg4.z(1000, pjdVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = pjdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                pg4.I(this.currentAccount);
                File M = pg4.M(y, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String k = mob.k(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                zt5.z().P(k, mob.k(sb2, y.location.local_id, "@50_50"), au5.m(this.currentAccount, 1, b2));
            }
            if (z2 != null && str != null) {
                pg4.I(this.currentAccount);
                new File(str).renameTo(pg4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                pg4.I(this.currentAccount);
                File M2 = pg4.M(y2, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            l2d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = pjdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
        }
        if (!nm.S1() && !this.r2 && this.i0.getImageReceiver().D() && !nm.E1()) {
            z = true;
        } else {
            z = false;
        }
        this.s2 = z;
        this.M2 = null;
        this.N2 = null;
        af5 af5Var = this.r0;
        af5Var.L0 = true;
        af5Var.O0 = this.O2;
        af5Var.u1 = null;
        af5Var.v1 = null;
        af5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(mk7.A5));
        getNotificationCenter().k(ex7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        boolean z;
        int i;
        if (this.s2) {
            if (this.t2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = nm.m;
                } else {
                    i = 0;
                }
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, i63.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), i63.h);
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
                this.a.C0(0, (int) (this.T1 - k2()), i63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, i63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, i63.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), i63.h);
        }
    }

    @Override
    public final void Y() {
        gsa gsaVar;
        e09 e09Var = this.R;
        if (e09Var != null && (gsaVar = this.U) != null) {
            e09Var.setNewMediaCounts(gsaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        d0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void Y1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Y1(boolean):void");
    }

    public final void Y2(g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(au5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                z19 z19Var = this.d;
                if (z19Var != null) {
                    z19Var.f();
                }
                k3(true);
            }
            af5 af5Var = this.r0;
            au5 e = au5.e(this.N2);
            this.O2 = e;
            af5Var.A(e, au5.e(this.M2));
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
            if (g6cVar != null) {
                tLMethod.file = g6cVar;
                tLMethod.flags |= 1;
            }
            if (g6cVar2 != null) {
                tLMethod.video = g6cVar2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod.video_emoji_markup = videoSize;
                tLMethod.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(tLMethod, new se7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        sn8[] sn8VarArr;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new u29(this.glassEngine, baseSimpleGlass);
        nn0 m = awg.m(this.D0);
        boolean z = this.P5;
        if (z) {
            e09 e09Var = this.R;
            kn0 kn0Var = this.a6.g;
            dn3 dn3Var = e09Var.G0;
            sqa sqaVar = e09Var.z0;
            if (sqaVar != null) {
                in0 c = kn0Var.c(sqaVar, m, false);
                c.s(nm.M(18.0f));
                c.r(nm.M(6.666f));
                sqaVar.setBlurredBackground(c);
                sqaVar.invalidate();
                if (dn3Var != null) {
                    in0 c2 = kn0Var.c(dn3Var, m, false);
                    c2.s(nm.M(24.0f));
                    c2.r(nm.M(7.0f));
                    dn3Var.setBlurredBackground(c2);
                    dn3Var.invalidate();
                }
                e09Var.P1 = kn0Var;
                e09Var.Q1 = m;
                eqa eqaVar = e09Var.O;
                if (eqaVar != null) {
                    eqaVar.k(kn0Var, m);
                }
            }
        }
        if (z && (sn8VarArr = this.Z5) != null) {
            for (sn8 sn8Var : sn8VarArr) {
                in0 c3 = this.a6.g.c(sn8Var, m, false);
                c3.r(nm.M(8.0f));
                c3.s(nm.M(22.0f));
                sn8Var.setBackground(c3);
            }
        }
        m29 m29Var = this.g1;
        if (m29Var != null) {
            u29 u29Var = this.a6;
            int i = m29Var.L;
            boolean z2 = m29Var.c;
            if (u29Var.j != i || u29Var.k != z2) {
                u29Var.j = i;
                u29Var.k = z2;
                u29Var.b();
            }
        }
        this.a6.c(this.b6);
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            dz8Var.setGlassFactory(this.a6.c);
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            e59Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        gva gvaVar = this.simpleActionBar;
        u29 u29Var2 = this.a6;
        kn0 kn0Var2 = u29Var2.e;
        b75 b75Var = u29Var2.f;
        gvaVar.E0 = kn0Var2;
        gvaVar.F0 = b75Var;
        gvaVar.setBackground(null);
        this.X5 = awg.m(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.Y5);
        t4();
        baseSimpleGlass.p = this.h7;
        View view = new View(getParentActivity());
        this.l6 = view;
        view.setAlpha(0.0f);
        this.B5.getViewTreeObserver().addOnPreDrawListener(new ec(this, (byte) 9));
        this.R.f(this.l6);
        View view2 = this.l6;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.S5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        j19 j19Var = this.B5;
        j19Var.addView(this.S5, j19Var.indexOfChild(this.c0), euh.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new zc6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new c90(context, this.W0.getPopupLayout().getSwipeBack(), new f09(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = yle.u0(yle.h6, this.D0);
            c90 c90Var = this.d1;
            od6 od6Var = (od6) c90Var.e;
            if (od6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fj6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) nm.P2(fj6.M0(2131753801, null), u0, new qz(c90Var, (byte) 9)));
                od6Var.setText(spannableStringBuilder);
            }
        }
        l2d l2dVar = this.z2;
        if (l2dVar == null) {
            dxb dxbVar = this.y2;
            if (dxbVar != null) {
                i = dxbVar.ttl_period;
            } else {
                i = 0;
            }
        } else {
            i = l2dVar.ttl_period;
        }
        yqe a = yqe.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, fj6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, l2d l2dVar, osb osbVar, TLRPC.TL_error tL_error) {
        String str;
        if (mob.d(psb.boolTrue, tLObject)) {
            o41 Q = v41.b0(this).Q(2131623990, 36, fj6.M0(2131746389, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = l2dVar.flags2;
        if (osbVar == null) {
            l2dVar.flags2 = i & (-33);
        } else {
            l2dVar.flags2 = i | 32;
        }
        l2dVar.birthday = osbVar;
        getMessagesStorage().r2(l2dVar, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = fj6.M0(2131746385, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131746386, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        eu2.v(null, 2131743294, v41.b0(this), 2131624012, 36);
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
            qi5 qi5Var = this.k0;
            if (z) {
                qi5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(qi5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new c19(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        qi5 qi5Var2 = this.k0;
        if (z) {
            qi5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        qi5Var2.setAlpha(0.0f);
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
            r29 r29Var = this.V6;
            if (r29Var != null) {
                r29Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            r29 r29Var2 = new r29(this, this.C2);
            this.V6 = r29Var2;
            ((FrameLayout) this.fragmentView).addView(r29Var2, euh.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        mk7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (qe2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = h36.s1;
        h36.A0(parentActivity, this, v41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            z19 z19Var = this.d;
            if (z19Var != null) {
                z19Var.f();
            }
        }
        if (eVar instanceof yv1) {
            ((yv1) eVar).nc(false, true);
        }
        return false;
    }

    public final void a4() {
        boolean z;
        dz0 dz0Var;
        qy0 qy0Var;
        int i;
        int u0;
        int i2;
        boolean z2;
        long j;
        CharSequence charSequence;
        char c;
        float f;
        float f2;
        float f3;
        Activity parentActivity = getParentActivity();
        final l2d l2dVar = this.z2;
        if (l2dVar != null && l2dVar.stars_rating != null) {
            dz0 j2 = nu8.j(getParentActivity(), false, 1, null);
            qy0 qy0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != t9f.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(l2dVar.stars_rating);
            limitPreviewView.setTranslationY(-nm.M(14.0f));
            linearLayout.addView(limitPreviewView, euh.t(-1, -2, 17, 0, 20, 0, 10));
            byte b = 8;
            if (l2dVar.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, euh.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                TextView[] textViewArr = new od6[2];
                int i4 = 0;
                while (true) {
                    i2 = i3;
                    if (i4 >= i3) {
                        break;
                    }
                    ik ikVar = new ik(parentActivity, null, b);
                    textViewArr[i4] = ikVar;
                    ikVar.setGravity(17);
                    textViewArr[i4].setTextSize(1, 12.0f);
                    ane.X(textViewArr[i4], yle.s6, null);
                    ane.G(textViewArr[i4], yle.Rc, null);
                    frameLayout.addView(textViewArr[i4], euh.e(-1, -1, 119));
                    TextView textView = textViewArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    textView.setAlpha(f);
                    TextView textView2 = textViewArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    textView2.setScaleX(f2);
                    TextView textView3 = textViewArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    textView3.setScaleY(f3);
                    i4++;
                    i3 = i2;
                    b = 8;
                }
                final mc7 mc7Var = new mc7(textViewArr, (byte) 21);
                if (a() == t9f.h(this.currentAccount).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long j3 = l2dVar.stars_rating.stars;
                gtc gtcVar = l2dVar.stars_my_pending_rating;
                qy0Var = qy0Var2;
                if (gtcVar != null) {
                    j = gtcVar.stars - j3;
                } else {
                    j = 0;
                }
                long j4 = (-j3) - j;
                int max = Math.max(1, (l2dVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
                long j5 = l2dVar.stars_my_pending_rating.stars;
                long j6 = l2dVar.stars_rating.stars;
                long j7 = j5 - j6;
                if ((j6 >= 0 || z2) && (!z2 || j4 <= 0)) {
                    charSequence = " ";
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = fj6.H(',', "StarRatingFuture", max);
                    String H2 = fj6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[0] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i2] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append(charSequence);
                    dz0Var = j2;
                    spannableStringBuilder.append((CharSequence) nm.I2(nm.S2(fj6.M0(2131744606, null), -1, i2, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            mc7 mc7Var2 = mc7Var;
                            l2d l2dVar2 = l2dVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                    mc7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                    mc7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    c = 0;
                    textViewArr[0].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r4;
                            mc7 mc7Var2 = mc7Var;
                            l2d l2dVar2 = l2dVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                    mc7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                    mc7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    textViewArr[0].setText(spannableStringBuilder);
                } else {
                    boolean z3 = z2;
                    ane.X(textViewArr[0], yle.k7, null);
                    if (!z3) {
                        charSequence = " ";
                        textViewArr[0].setText(nm.X2(fj6.a0(null, null, 2131744592, gj3.k(t9f.w0, a()))));
                        dz0Var = j2;
                    } else {
                        textViewArr[0].setText(nm.X2(fj6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                        dz0Var = j2;
                        charSequence = " ";
                    }
                    c = 0;
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = fj6.H(',', "StarRatingFuturePreview1", max);
                String H4 = fj6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[c] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append(charSequence);
                spannableStringBuilder2.append((CharSequence) nm.I2(nm.S2(fj6.M0(2131744605, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        mc7 mc7Var2 = mc7Var;
                        l2d l2dVar2 = l2dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                mc7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                mc7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                textViewArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r4;
                        mc7 mc7Var2 = mc7Var;
                        l2d l2dVar2 = l2dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_rating, l2dVar2.stars_my_pending_rating);
                                mc7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(l2dVar2.stars_my_pending_rating, l2dVar2.stars_rating);
                                mc7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                textViewArr[1].setText(spannableStringBuilder2);
            } else {
                dz0Var = j2;
                qy0Var = qy0Var2;
            }
            TextView textView4 = new TextView(parentActivity);
            textView4.setTypeface(nm.o());
            textView4.setGravity(17);
            textView4.setText(fj6.M0(2131744587, null));
            textView4.setTextSize(1, 20.0f);
            int i5 = yle.A6;
            ane.X(textView4, i5, this.D0);
            linearLayout.addView(textView4, euh.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView5 = new TextView(parentActivity);
            textView5.setGravity(17);
            if (l2dVar.id == t9f.h(this.currentAccount).e()) {
                textView5.setText(nm.X2(fj6.M0(2131744588, null)));
                i = 1;
            } else {
                i = 1;
                y69.q(null, null, 2131744618, new Object[]{gj3.k(t9f.w0, a())}, textView5);
            }
            textView5.setTextSize(i, 14.0f);
            ane.X(textView5, i5, this.D0);
            linearLayout.addView(textView5, euh.t(-1, -2, 17, 20, 0, 20, 12));
            ev8 ev8Var = new ev8(parentActivity, this.D0);
            ev8Var.a.l(fj6.M0(2131744586, null), false);
            String M0 = fj6.M0(2131744621, null);
            int i6 = yle.xi;
            ev8Var.b.setText(fj6.V(null, null, 2131744617, c2(M0, i6, this.D0)));
            ev8Var.d.setVisibility(8);
            ImageView imageView = ev8Var.c;
            imageView.setImageResource(2131231840);
            ule uleVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            ane.s(imageView, i5, uleVar, mode);
            linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ev8 ev8Var2 = new ev8(parentActivity, this.D0);
            ev8Var2.a.l(fj6.M0(2131744585, null), false);
            ev8Var2.b.setText(fj6.V(null, null, 2131744616, c2(fj6.M0(2131744621, null), i6, this.D0)));
            ev8Var2.d.setVisibility(8);
            ImageView imageView2 = ev8Var2.c;
            imageView2.setImageResource(2131231904);
            ane.s(imageView2, i5, this.D0, mode);
            linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ev8 ev8Var3 = new ev8(parentActivity, this.D0);
            ev8Var3.a.l(fj6.M0(2131744584, null), false);
            String M02 = fj6.M0(2131744619, null);
            if (yle.I.o()) {
                u0 = so2.f(0.25f, yle.u0(yle.g6, this.D0), -16777216);
            } else {
                u0 = yle.u0(yle.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            gk4 gk4Var = new gk4(9);
            gk4Var.w = M02;
            if (gk4Var.c != null) {
                gk4Var.c = null;
                gk4Var.a();
            }
            gk4Var.f = u0;
            gk4Var.n = false;
            spannableStringBuilder3.setSpan(gk4Var, 0, spannableStringBuilder3.length(), 0);
            ev8Var3.b.setText(fj6.V(null, null, 2131744615, spannableStringBuilder3));
            ev8Var3.d.setVisibility(8);
            ImageView imageView3 = ev8Var3.c;
            imageView3.setImageResource(2131231888);
            ane.s(imageView3, i5, this.D0, mode);
            linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            w61 w61Var = new w61(this.D0, parentActivity, true);
            w61Var.setOnClickListener(new w00(qy0Var, (byte) 1));
            w61Var.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
            linearLayout.addView(w61Var, euh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            dz0 dz0Var2 = dz0Var;
            dz0Var2.Q = linearLayout;
            dz0Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.b8));
        hashSet.add(Integer.valueOf(yle.ki));
        hashSet.add(Integer.valueOf(yle.ei));
        hashSet.add(Integer.valueOf(yle.ad));
        hashSet.add(Integer.valueOf(yle.Z7));
    }

    public final void b2(Context context) {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            nm.F2(gvaVar);
        }
        b19 b19Var = new b19(this, context, this.D0);
        this.simpleActionBar = b19Var;
        b19Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wh0(this, (byte) 5));
        boolean z = this.M0;
        gva gvaVar2 = this.simpleActionBar;
        if (z) {
            gvaVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(fj6.M0(2131746031, null));
        } else {
            gvaVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 6));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(k2d k2dVar, String str, boolean z, boolean z2) {
        phe.c(getParentActivity(), this.currentAccount, a(), k2dVar, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        hba[] hbaVarArr = new hba[1];
        Rect rect = nm.Q;
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            Drawable rightDrawable = rt1Var.getRightDrawable();
            rt1 rt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(rt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(rt1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.c0.getHeight() - rect.centerY())) - nm.M(i3);
        Point point = nm.q;
        int min = (int) Math.min(nm.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = mvh.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        v09 v09Var = new v09(this, this, parentActivity, valueOf, i2, this.D0, i3, hbaVarArr);
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            v09Var.setExpireDateHint(gj3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            v09Var.setSelected(l2);
        } else {
            an anVar = this.J;
            if (anVar != null) {
                Drawable drawable = anVar.f[0];
                if (drawable instanceof cn) {
                    l = Long.valueOf(((cn) drawable).h());
                    v09Var.setSelected(l);
                }
            }
            l = null;
            v09Var.setSelected(l);
        }
        v09Var.setSaveState(3);
        v09Var.x(this.J, this.f);
        w09 w09Var = new w09(this, v09Var);
        this.f6 = w09Var;
        hbaVarArr[0] = w09Var;
        int[] iArr = new int[2];
        rt1 rt1Var3 = this.f;
        if (rt1Var3 != null) {
            rt1Var3.getLocationOnScreen(iArr);
        }
        hbaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        hbaVarArr[0].a();
    }

    public final void c3() {
        mk7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        e09 e09Var = this.R;
        sqa sqaVar = e09Var.z0;
        if (e09Var.k1 != null && sqaVar != null) {
            boolean q0 = e09Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = sqaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                pnc a0 = nsa.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(nm.M(69.0f)).setDuration(180L).setInterpolator(i63.h).withEndAction(new zc6(this, (byte) 18)).start();
        v41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.R.B0()) {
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
        lr5 lr5Var;
        lr5 lr5Var2;
        LaunchActivity launchActivity;
        wv1 wv1Var;
        y24 y24Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (y24Var = wv1Var.f) != null && (y24Var == null || y24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        y30 y30Var = new y30(this, context, this.D0, (byte) 6);
        boolean z = true;
        y30Var.setForceSkipTouches(true);
        y30Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = yle.u0(yle.Z7, this.D0);
        }
        y30Var.L(u0, false);
        int i = yle.p8;
        y30Var.M(yle.u0(i, this.D0), false);
        y30Var.M(yle.u0(i, this.D0), true);
        y30Var.setCastShadows(false);
        y30Var.setAddToContainer(false);
        y30Var.setClipContent(true);
        if (!this.M0 && (((lr5Var = this.parentLayout) == null || !((ActionBarLayout) lr5Var).b) && ((nm.S1() || this.inBubbleMode) && (!nm.S1() || this.inBubbleMode || (lr5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || lr5Var2 != launchActivity.u0)))) {
            z = false;
        }
        y30Var.setOccupyStatusBar(z);
        if (this.M0) {
            y30Var.setBackButtonDrawable(new ff0(false));
            y30Var.getBackButton().setTranslationX(nm.M(2.0f));
            y30Var.e.setContentDescription(fj6.M0(2131746031, null));
            y30Var.e.setImageResource(2131232516);
            y30Var.e.setColorFilter(yle.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            y30Var.e.setOnClickListener(new jz8(this, (byte) 5));
            return y30Var;
        }
        y30Var.setBackButtonDrawable(new ff0(false));
        y30Var.getBackButton().setTranslationX(nm.M(2.0f));
        ImageView backButton = y30Var.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
        return y30Var;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        int i;
        l2d l2dVar;
        dxb dxbVar;
        int i2;
        ?? r12;
        TLRPC.Document document;
        int i3;
        Object obj;
        ule uleVar;
        int i4;
        ?? r5;
        int i5;
        int i6;
        l2d l2dVar2;
        float f;
        tyb tybVar;
        wv1 wv1Var;
        y24 y24Var;
        yle.V(context);
        ?? r0 = 0;
        yle.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (y24Var = wv1Var.f) != null && (y24Var == null || y24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new h19(this, context));
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new j19(this, context);
        kn0 kn0Var = this.g7;
        kn0Var.e(new tjf(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new w61[2];
            this.Z5 = new sn8[2];
            int i7 = 0;
            for (int i8 = 2; i7 < i8; i8 = 2) {
                sn8[] sn8VarArr = this.Z5;
                sn8 sn8Var = new sn8(context);
                sn8VarArr[i7] = sn8Var;
                in0 b = getBaseSimpleGlass().c.b(sn8Var, new bn0(yle.X5, this.D0));
                b.r(nm.M(8.0f));
                b.s(nm.M(22.0f));
                sn8Var.setBackground(b);
                this.I5[i7] = new FrameLayout(context);
                this.L5[i7] = new w61(context, this.D0);
                this.L5[i7].setRoundRadius(nm.M(19.0f));
                this.L5[i7].setUseWrapContent(true);
                this.L5[i7].setPadding(nm.M(16.0f), r0, nm.M(16.0f), r0);
                if (i7 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new to2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) fj6.L0(2131744229));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new to2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) fj6.L0(2131744224));
                    this.L5[i7].h(this.J5, r0);
                } else {
                    this.L5[i7].h(fj6.L0(2131743902), r0);
                }
                sn8Var.setOnClickListener(new v0(this, i7, (byte) 21));
                u0i.b(sn8Var, 0.02f, 1.2f);
                this.L5[i7].setStateListAnimator(null);
                sn8Var.addView(this.L5[i7], euh.e(-2, -1, 17));
                this.I5[i7].addView(sn8Var, euh.e(-2, 60, 1));
                this.H5.addView(this.I5[i7], euh.e(-1, -1, 87));
                if (i7 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i7], 1.0f);
                }
                i7++;
                r0 = 0;
            }
        }
        dxb dxbVar2 = this.y2;
        if (dxbVar2 != null && (tybVar = dxbVar2.participants) != null && tybVar.participants.size() > 5) {
            arrayList = this.G2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        if (this.A1) {
            i = 6;
        } else if (this.w1 && (((l2dVar = this.z2) != null && l2dVar.stargifts_count > 0) || ((dxbVar = this.y2) != null && dxbVar.stargifts_count > 0))) {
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
        gsa gsaVar = this.U;
        l2d l2dVar3 = this.z2;
        if (l2dVar3 != null) {
            i2 = l2dVar3.common_chats_count;
        } else {
            i2 = 0;
        }
        e09 e09Var2 = new e09(this, context, j2, gsaVar, i2, this.G2, this.y2, l2dVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = e09Var2;
        e09Var2.setLayoutParams(new oh9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new e59(context);
            n29 n29Var = new n29(context);
            this.g0 = n29Var;
            this.f0.setTrailingView(n29Var);
            u29 u29Var = this.a6;
            if (u29Var != null) {
                this.f0.setGlassFactory(u29Var.c);
            }
            this.g0.setOnClickListener(new jz8(this, (byte) 3));
            this.f0.setColor(this.B6);
            l2d l2dVar4 = this.z2;
            if (l2dVar4 != null && (document = l2dVar4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new jz8(this, (byte) 4));
            this.d0 = new dz8(context, nm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new ez8(this, (byte) 4));
        }
        mva E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && jx2.r(this.currentAccount).v(7) == null) {
            jx2.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            nva a = E.a(32, 2131232517);
            a.N();
            a.L(new s30(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(fj6.L0(2131745288));
            this.X0.setSearchFieldHint(fj6.L0(2131745288));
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
        nva a2 = E.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(fj6.L0(2131743026));
        if (this.i1 != 0) {
            this.T0 = E.a(15, 2131232448);
            boolean W = qe2.W(this.I2);
            nva nvaVar = this.T0;
            if (W) {
                nvaVar.setContentDescription(fj6.L0(2131742857));
            } else {
                nvaVar.setContentDescription(fj6.L0(2131742716));
            }
        } else {
            nva a3 = E.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(fj6.L0(2131752577));
        }
        if (this.v1) {
            nva a4 = E.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(fj6.L0(2131751258));
        } else {
            nva a5 = E.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(fj6.L0(2131751258));
        }
        nva a6 = E.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new f09(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        ane.s(imageView, yle.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        nm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, euh.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(fj6.L0(2131754834));
        this.W0.M(kn0Var, awg.h(this.resourceProvider));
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
        this.d = new z19(this, context);
        this.e = new j29(this, context);
        sd0 sd0Var = new sd0();
        this.t0 = sd0Var;
        sd0Var.p = 2.3809524f;
        sd0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        j19 j19Var = (j19) this.fragmentView;
        this.B5 = j19Var;
        j19Var.setClipChildren(r12);
        g09 g09Var = new g09(this, context, this.D0);
        this.a = g09Var;
        g09Var.setLegacySections(r12);
        this.a.z1();
        g09 g09Var2 = this.a;
        g09Var2.getClass();
        g09Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        fif fifVar = new fif(this.a, (ViewGroup) this.fragmentView, new cj5(this, (byte) 1));
        fifVar.h = true;
        i09 i09Var = new i09(this);
        this.a.setItemAnimator(i09Var);
        i09Var.e = (short) 320;
        i09Var.d = (short) 320;
        i09Var.c = (short) 320;
        i09Var.m = r12;
        i09Var.C = r12;
        i63 i63Var = i63.h;
        i09Var.o(i63Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        j09 j09Var = new j09(this);
        this.c = j09Var;
        j09Var.i1(1);
        j09 j09Var2 = this.c;
        j09Var2.r = r12;
        this.a.setLayoutManager(j09Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, euh.e(-1, -1, 51));
        this.a.setOnItemClickListener(new hu0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new m09(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            O();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            ch9 ch9Var = new ch9(context);
            this.b = ch9Var;
            ch9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new xb6(1, r12));
            ane.H(this.b, yle.Y7, this.D0);
            this.b.setAdapter(this.e);
            uleVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            ane.h(yle.X5, this.D0, this.b);
            frameLayout.addView(this.b, euh.e(-1, -1, 51));
            this.b.setOnItemClickListener(new el4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new ez8(this, (byte) 5));
            this.b.setOnScrollListener(new n09(this, r12));
            this.b.x1(1, true);
            scb scbVar = new scb(context);
            this.S = scbVar;
            scbVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            uleVar = null;
        }
        if (this.H1 != 0) {
            i4 = i3;
            bxb O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.channel = mk7.k1(O0);
                tLMethod.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(tLMethod, new qz8(this, (byte) 4));
            }
            sn8 sn8Var2 = new sn8(context, (byte) 3);
            sn8Var2.setWillNotDraw(r12);
            sn8Var2.setPadding(r12, r12, r12, nm.n);
            frameLayout.addView(sn8Var2, euh.a(-1.0f, (nm.n / nm.p) + 51.0f, 83));
            sn8Var2.setOnClickListener(new rz8(this, O0, (byte) 1));
            TextView textView = new TextView(context);
            ane.X(textView, yle.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(nm.o());
            textView.setText(fj6.L0(2131753682));
            sn8Var2.addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, nm.M(48.0f));
            this.a.setBottomGlowOffset(nm.M(48.0f));
        } else {
            i4 = i3;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        m29 m29Var = new m29(this, context);
        this.g1 = m29Var;
        m29Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(yle.U6));
        frameLayout.addView(this.g1);
        lo loVar = new lo(context);
        this.h0 = loVar;
        loVar.setPivotX(nm.M(30.0f));
        this.h0.setPivotY(nm.M(30.0f));
        this.b0 = new tx5((byte) 19, context, this);
        this.c0 = new p8a((byte) 26, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(nm.M(11.0f));
        nm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, euh.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        s49 s49Var = new s49(context);
        this.x0 = s49Var;
        s49Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, euh.e(100, 100, 51));
        this.c0.addView(this.x0, euh.c(-1.0f, -1));
        ?? k19Var = new k19(context);
        this.i0 = k19Var;
        k19Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, euh.c(-1.0f, -1));
        this.i0.setOnClickListener(new jz8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new ku(this, (byte) 12));
        qi5 qi5Var = new qi5(this, context);
        this.k0 = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, euh.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(5.0f), nm.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        yqe yqeVar = new yqe(context, uleVar);
        this.p0 = yqeVar;
        imageView4.setImageDrawable(yqeVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, euh.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new um0());
        frameLayout.addView(this.m0, euh.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        ane.s(this.n0, yle.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, euh.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, euh.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        af5 af5Var = this.r0;
        if (af5Var != null) {
            af5Var.K();
        }
        a39 a39Var = this.q0;
        if (a39Var != null) {
            a39Var.c();
        }
        this.Q = new a29(this, context);
        a39 a39Var2 = new a39(context);
        this.q0 = a39Var2;
        a39Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        g09 g09Var3 = this.a;
        p09 p09Var = this.i0;
        getClassGuid();
        this.r0 = new af5(this, context, j4, aVar, g09Var3, p09Var, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (l2dVar2 = this.z2) != null) {
            if (l2dVar2.profile_photo == null) {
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
        this.c0.addView(this.q0, euh.c(138.0f, -1));
        this.c0.addView(this.Q);
        dz8 dz8Var = this.d0;
        if (dz8Var != null) {
            this.c0.addView(dz8Var, euh.c(-1.0f, -1));
        }
        e59 e59Var = this.f0;
        if (e59Var != null) {
            this.c0.addView(e59Var, euh.c(-1.0f, -1));
            this.c0.addView(this.g0, euh.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        b29 b29Var = new b29(this, context);
        this.s0 = b29Var;
        this.c0.addView(b29Var, euh.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        rt1 rt1Var = new rt1((byte) 3, context, this);
        this.f = rt1Var;
        rt1Var.setTextColor(getThemedColor(yle.ei));
        this.f.setPadding(r12, nm.M(6.0f), r12, nm.M(4.0f));
        this.f.setTextSizePx(nm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(nm.o());
        this.f.setLeftDrawableTopPadding(-nm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, euh.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        q09 q09Var = new q09(this, context);
        this.r = q09Var;
        q09Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(yle.v8), null));
        this.r.setTextSizePx(nm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(nm.M(8.0f));
        this.r.setPivotY(nm.M(8.0f));
        this.r.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, euh.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        h5b h5bVar = new h5b(context);
        this.W = h5bVar;
        h5bVar.setLayoutParams(euh.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new ez8(this, (byte) 8));
        this.W.setOnClickListener(new jz8(this, (byte) 11));
        l2d l2dVar5 = this.z2;
        if (l2dVar5 != null) {
            this.W.set(l2dVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new r09(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        l2d l2dVar6 = this.z2;
        if (l2dVar6 != null) {
            this.y0.setStories(l2dVar6.stories);
        } else {
            dxb dxbVar3 = this.y2;
            if (dxbVar3 != null) {
                this.y0.setStories(dxbVar3.stories);
            }
        }
        p09 p09Var2 = this.i0;
        if (p09Var2 != null) {
            p09Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, euh.c(-1.0f, -1));
        o49 o49Var = new o49(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = o49Var;
        o49Var.setBubbles(this.P5);
        this.z0.setClubColor(new a09(this, r12));
        this.z0.setLensBackground(new ez8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, euh.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            p8a p8aVar = this.c0;
            r5 = 1;
            p8aVar.addView(frontLayer, p8aVar.indexOfChild(this.x0) + 1, euh.c(-1.0f, -1));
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
                this.Y = new ic9(2131623965, nm.M(56.0f), nm.M(56.0f), false, null);
                this.Z = new ic9(2131623965, nm.M(42.0f), nm.M(42.0f), false, null);
                dz8 dz8Var2 = this.d0;
                if (dz8Var2 != null) {
                    dz8Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    dz8 dz8Var3 = this.d0;
                    if (dz8Var3.J) {
                        dz8Var3.J = r12;
                        dz8Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(fj6.L0(2131754901));
                    this.s.setPadding(nm.M(2.0f), r12, r12, nm.M(2.0f));
                }
            } else {
                dz8 dz8Var4 = this.d0;
                if (dz8Var4 != 0) {
                    dz8Var4.o(r12, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(fj6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(fj6.L0(2131742966));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, euh.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new jz8(this, r12));
        k3(r12);
        if (i4 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new n09(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new kz8(this, r12));
        this.n2.setInterpolator(i63Var);
        this.n2.addListener(new s09(this, r12));
        C4();
        d0();
        an5 an5Var = new an5(getContext(), 3);
        an5Var.r(r5);
        an5Var.h = nm.M(310.0f);
        an5Var.d = 2300L;
        an5Var.a0 = r5;
        an5Var.e = r5;
        an5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        an5Var.y0 = nm.M(4.0f);
        this.a0 = an5Var;
        an5Var.setPadding(nm.M(8.0f), r12, nm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, euh.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        kf5 kf5Var = new kf5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = kf5Var;
        kf5Var.E = new u09(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(yle.c6));
        H4();
        vv8 vv8Var = new vv8(r5, context, this);
        this.X = vv8Var;
        int i9 = yle.X5;
        vv8Var.setForeground(new ColorDrawable(so2.p(getThemedColor(i9), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new jz8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, euh.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i5 = 87;
            this.B5.addView(this.H5, euh.e(-1, 60, 87));
        } else {
            i5 = 87;
        }
        dz8 dz8Var5 = this.d0;
        if (dz8Var5 != null && dz8Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(2131230915);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(nm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            if (this.actionBar.getOccupyStatusBar()) {
                i6 = nm.m;
            } else {
                i6 = r12;
            }
            layoutParams.topMargin = i6;
            layoutParams.setMarginEnd(layoutParams.width);
            layoutParams.gravity = 8388613;
            frameLayout.addView(this.S0, layoutParams);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.N5 = frameLayout2;
        ane.h(i9, this.D0, frameLayout2);
        View view = new View(context);
        ane.h(yle.X6, this.D0, view);
        this.N5.addView(view, euh.d(-1, 1.0f / nm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new w61(context, this.D0);
        this.O5.h(fj6.L0(2131745475), r12);
        this.N5.addView(this.O5, euh.d(-1, 48.0f, 119, 10.0f, (1.0f / nm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new jz8(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(nm.M(69.0f));
        this.B5.addView(this.N5, euh.e(-1, -2, i5));
        this.h7 = new ci0(this, fifVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        ez8 ez8Var = new ez8(this, (byte) 3);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view2, ez8Var);
        return this.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void d0() {
        int i;
        String str;
        int size;
        int i2;
        e09 e09Var = this.R;
        if (e09Var != null && this.r != null) {
            int closestTab = e09Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(fj6.M0(2131744932, null));
                    } else {
                        U3(fj6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(fj6.G(i2, "Photos", new Object[0]) + ", " + fj6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(fj6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(fj6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(fj6.M0(2131750749, null));
                } else {
                    U3(fj6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(fj6.M0(2131742934, null));
                } else {
                    U3(fj6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(fj6.M0(2131744934, null));
                } else {
                    U3(fj6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(fj6.M0(2131747920, null));
                } else {
                    U3(fj6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(fj6.M0(2131754875, null));
                } else {
                    U3(fj6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(fj6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !nsa.A0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(fj6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    nj7 N0 = mk7.w1(this.currentAccount).N0(a());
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
                    U3(fj6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    n3a J1 = getMessagesController().J1();
                    long a = a();
                    ArrayList arrayList = J1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            m3a m3aVar = (m3a) arrayList.get(i10);
                            if (m3aVar.a == a) {
                                i = m3aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(fj6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    eqa eqaVar = this.R.O;
                    if (eqaVar != null) {
                        i3 = eqaVar.getGiftsCount();
                    }
                    U3(fj6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(fj6.M0(2131744926, null));
                    } else {
                        U3(fj6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                e09 e09Var2 = this.R;
                if (z) {
                    U3(e09Var2.P(false));
                } else if (e09Var2.Y(closestTab) > 0) {
                    U3(fj6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(fj6.M0(2131746156, null));
                }
            }
        }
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
        ofFloat.addUpdateListener(new kz8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new s09(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(k2d k2dVar) {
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
            if (!this.r2 && !nm.S1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = nm.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    z19 z19Var = this.d;
                    if (i3 >= z19Var.e.R2) {
                        break;
                    }
                    ci9 a = z19Var.a(null, z19Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                g09 g09Var = this.a;
                g09Var.setPadding(0, g09Var.getPaddingTop(), 0, max);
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
        this.P.m(this.l1, k2dVar, 8);
    }

    public final void d4() {
        int u0;
        int u02;
        if (!this.t2) {
            q09 q09Var = this.r;
            if (q09Var != null) {
                Object tag = q09Var.getTag();
                boolean z = tag instanceof Integer;
                q09 q09Var2 = this.r;
                if (z) {
                    q09Var2.setTextColor(N1(yle.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    q09Var2.setTextColor(N1(yle.u0(yle.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = yle.u0(yle.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            z3a z3aVar = this.O;
            if (z3aVar != null) {
                z3aVar.b(yle.u0(yle.b8, this.D0));
            }
            rt1 rt1Var = this.f;
            if (rt1Var != null) {
                rt1Var.setTextColor(yle.u0(yle.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = yle.u0(yle.p8, this.D0);
                }
                aVar.M(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = yle.u0(yle.Z7, this.D0);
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
        z19 z19Var;
        boolean z;
        lr5 lr5Var;
        Object[] objArr2;
        dxb dxbVar;
        k2d b2;
        dxb dxbVar2;
        dxb dxbVar3;
        boolean z2;
        bxb bxbVar;
        Object[] objArr3;
        g09 g09Var;
        g09 g09Var2;
        mg9 mg9Var;
        if (i != ex7.K5 && i != ex7.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = mk7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (g09Var2 = this.a) != null && (mg9Var = (mg9) g09Var2.O(this.K3, false)) != null) {
                        this.d.t(mg9Var, this.K3);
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
                    if (objArr3 != null && (g09Var = this.a) != null) {
                        int childCount = g09Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof q9f) {
                                ((q9f) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == ex7.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (bxbVar = this.I2) != null && bxbVar.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != ex7.N && i != ex7.d1) {
                if (i == ex7.c0) {
                    if (this.m1) {
                        nm.h3(new zw8(this, objArr, (byte) 15));
                    }
                } else if (i == ex7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        i64 i64Var = this.b2;
                        if (i64Var != null) {
                            i64Var.k();
                        }
                    }
                } else if (i == ex7.i0) {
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
                } else if (i == ex7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        bxb bxbVar2 = this.I2;
                        if (longValue == bxbVar2.id && qe2.w(14, bxbVar2)) {
                            dxb P0 = mk7.w1(this.currentAccount).P0(l2.longValue());
                            if (P0 != null) {
                                dxb dxbVar4 = this.y2;
                                if (dxbVar4 != null) {
                                    P0.participants = dxbVar4.participants;
                                }
                                this.y2 = P0;
                            }
                            e09 e09Var = this.R;
                            if (e09Var != null) {
                                e09Var.setChatInfo(this.y2);
                            }
                            dxb dxbVar5 = this.y2;
                            if (dxbVar5 != null) {
                                y6c y6cVar = dxbVar5.call;
                                boolean z6 = this.s1;
                                if (y6cVar != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            r09 r09Var = this.y0;
                            if (r09Var != null && (dxbVar3 = this.y2) != null) {
                                r09Var.setStories(dxbVar3.stories);
                            }
                            o49 o49Var = this.z0;
                            if (o49Var != null) {
                                o49Var.c();
                            }
                            p09 p09Var = this.i0;
                            if (p09Var != null) {
                                p09Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = z21.a;
                                z3 = (getMessagesController().S3() || (dxbVar2 = this.y2) == null || !dxbVar2.stargifts_available) ? false : false;
                                this.W0.R(38, z3);
                                dz8 dz8Var = this.d0;
                                if (dz8Var != null) {
                                    dz8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == ex7.V) {
                    dxb dxbVar6 = (dxb) objArr[0];
                    if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && dxbVar6.id == b2.linked_community_id) {
                        w4(true, false);
                    }
                    bxb bxbVar3 = this.I2;
                    if (bxbVar3 != null && dxbVar6.id == bxbVar3.linked_community_id) {
                        w4(true, false);
                    }
                    if (dxbVar6.id == this.i1) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        dxb dxbVar7 = this.y2;
                        if ((dxbVar7 instanceof exb) && dxbVar6.participants == null) {
                            dxbVar6.participants = dxbVar7.participants;
                        }
                        if (dxbVar7 == null && (dxbVar6 instanceof exb)) {
                            objArr2 = 1;
                        } else {
                            objArr2 = null;
                        }
                        this.y2 = dxbVar6;
                        if (this.p1 == 0) {
                            long j = dxbVar6.migrated_from_chat_id;
                            if (j != 0) {
                                this.p1 = -j;
                                getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                            }
                        }
                        h2();
                        af5 af5Var = this.r0;
                        if (af5Var != null && !this.t1) {
                            af5Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                        if (O0 != null) {
                            this.I2 = O0;
                            Y1(true);
                        }
                        i64 i64Var2 = this.b2;
                        if (i64Var2 != null) {
                            i64Var2.k();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        r09 r09Var2 = this.y0;
                        if (r09Var2 != null && (dxbVar = this.y2) != null) {
                            r09Var2.setStories(dxbVar.stories);
                        }
                        o49 o49Var2 = this.z0;
                        if (o49Var2 != null) {
                            o49Var2.c();
                        }
                        p09 p09Var2 = this.i0;
                        if (p09Var2 != null) {
                            p09Var2.setHasStories(j3());
                        }
                        e09 e09Var2 = this.R;
                        if (e09Var2 != null) {
                            e09Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == ex7.s) {
                    removeSelfFromStack(true);
                } else if (i == ex7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (lr5Var = this.parentLayout) != null && lr5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == ex7.F0) {
                    wsb wsbVar = (wsb) objArr[0];
                    if (wsbVar.user_id == this.h1) {
                        this.J2 = wsbVar;
                        w4(false, false);
                    }
                } else if (i == ex7.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        l2d l2dVar = (l2d) objArr[1];
                        this.z2 = l2dVar;
                        h5b h5bVar = this.W;
                        if (h5bVar != null) {
                            h5bVar.set(l2dVar.stars_rating);
                        }
                        r09 r09Var3 = this.y0;
                        if (r09Var3 != null) {
                            r09Var3.setStories(this.z2.stories);
                        }
                        o49 o49Var3 = this.z0;
                        if (o49Var3 != null) {
                            o49Var3.c();
                        }
                        p09 p09Var3 = this.i0;
                        if (p09Var3 != null) {
                            p09Var3.setHasStories(j3());
                        }
                        e09 e09Var3 = this.R;
                        if (e09Var3 != null) {
                            e09Var3.setUserInfo(this.z2);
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
                            e09 e09Var4 = this.R;
                            if (e09Var4 != null) {
                                e09Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                d0();
                                gsa gsaVar = this.U;
                                if (gsaVar == null || gsaVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            x29 x29Var = new x29(this.currentAccount);
                            this.A2 = x29Var;
                            zc6 zc6Var = new zc6(this, (byte) 19);
                            if (x29Var.c) {
                                zc6Var.run();
                            } else {
                                x29Var.h.add(zc6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            o29 o29Var = this.C2;
                            o29 c = o29.c(this.currentAccount, this.z2, o29Var);
                            this.C2 = c;
                            if (c != o29Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                zc6 zc6Var2 = new zc6(this, (byte) 20);
                                if (c.b) {
                                    zc6Var2.run();
                                } else {
                                    c.h.add(zc6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            nva nvaVar = this.W0;
                            if (H2) {
                                nvaVar.T(44);
                            } else {
                                nvaVar.u(44);
                            }
                            l2d l2dVar2 = this.z2;
                            if (!l2dVar2.noforwards_my_enabled && !l2dVar2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.R(46, z4);
                            this.W0.R(47, !z4);
                        }
                    }
                } else if (i != ex7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                dc7 dc7Var = (dc7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    aec aecVar = dc7Var.k.action;
                                    if ((aecVar instanceof TLRPC.TL_messageEncryptedAction) && (aecVar.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (z19Var = this.d) != null) {
                                        z19Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == ex7.r4) {
                        g09 g09Var3 = this.a;
                        if (g09Var3 != null) {
                            g09Var3.n1();
                        }
                    } else if (i == ex7.G4) {
                        w4(false, false);
                    } else if (i == ex7.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        z19 z19Var2 = this.d;
                        if (z19Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                z19Var2.f();
                            }
                        }
                    } else if (i == ex7.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == ex7.F1) {
                        j29 j29Var = this.e;
                        if (j29Var != null) {
                            j29Var.c = j29.I(this);
                            this.e.w.clear();
                            this.e.K();
                            j29 j29Var2 = this.e;
                            j29Var2.J(j29Var2.H);
                        }
                    } else if (i == ex7.e0) {
                        B4(false);
                    } else if (i != ex7.E5 && i != ex7.O5) {
                        if (i == ex7.o3) {
                            nva nvaVar2 = this.W0;
                            if (nvaVar2 != null) {
                                koc R2 = getMessagesController().R2(this.h1);
                                if (R2 != null && !(R2 instanceof loc)) {
                                    z3 = false;
                                }
                                nvaVar2.R(20, z3);
                            }
                            i4();
                        } else if (i == ex7.o5) {
                            i4();
                        } else if (i == ex7.E3) {
                            w4(false, false);
                        } else if (i == ex7.I3) {
                            w4(false, false);
                        } else if (i == ex7.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == ex7.J3) {
                            w4(false, false);
                        } else if (i == ex7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                lr5 lr5Var2 = this.parentLayout;
                                if (lr5Var2 != null && lr5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == ex7.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                d0();
                                z19 z19Var3 = this.d;
                                if (z19Var3 != null) {
                                    z19Var3.f();
                                }
                            }
                        } else if (i == ex7.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    d0();
                                    z19 z19Var4 = this.d;
                                    if (z19Var4 != null) {
                                        z19Var4.f();
                                    }
                                    nm.h3(new zc6(this, (byte) 21));
                                    return;
                                }
                                e09 e09Var5 = this.R;
                                if (e09Var5 != null) {
                                    e09Var5.T1(true);
                                }
                            }
                        } else if (i == ex7.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                l2d c2 = getMessagesController().c2(this.h1);
                                if (c2 != null) {
                                    this.z2 = c2;
                                }
                                C4();
                                d0();
                                g09 g09Var4 = this.a;
                                if (g09Var4 != null && g09Var4.g0()) {
                                    this.a.post(new zc6(this, (byte) 22));
                                    return;
                                }
                                z19 z19Var5 = this.d;
                                if (z19Var5 != null) {
                                    z19Var5.f();
                                }
                            }
                        } else if (i == ex7.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            bxb bxbVar4 = this.I2;
                            if (bxbVar4 != null && bxbVar4.id == longValue4) {
                                String str = (String) objArr[2];
                                sp6 sp6Var = this.F1;
                                if (sp6Var != null && (chatParticipant = (TLRPC.ChatParticipant) sp6Var.f(longValue5)) != null) {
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
                                        nm.a4(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        p09 p09Var4 = this.i0;
                        if (p09Var4 != null) {
                            p09Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, this.o2));
                        }
                        r09 r09Var4 = this.y0;
                        if (r09Var4 != null) {
                            l2d l2dVar3 = this.z2;
                            if (l2dVar3 != null) {
                                r09Var4.setStories(l2dVar3.stories);
                                return;
                            }
                            dxb dxbVar8 = this.y2;
                            if (dxbVar8 != null) {
                                r09Var4.setStories(dxbVar8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (qe2.R(mk7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
            getMessagesController().S1().j(a(), new ao0((byte) 22), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        qu5 qu5Var = this.u0;
        if (qu5Var != null && qu5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        qu5 qu5Var = this.u0;
        if ((qu5Var == null || dialog != qu5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final bxb e() {
        return this.I2;
    }

    public final void e2(int i, View view) {
        boolean z;
        h16 K = h16.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, fj6.M0(2131751690, null), new zc6(this, (byte) 5), z);
        K.b(2131232131, fj6.M0(2131751258, null), new zc6(this, (byte) 6), false);
        K.b(2131232123, fj6.M0(2131745852, null), new yl7(this, i, (byte) 11), true);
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
        r09 r09Var = this.y0;
        if (r09Var != null) {
            r09Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        q09 q09Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        q09Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            nva nvaVar = this.X0;
            if (nvaVar.J.getWidth() != 0 && !nvaVar.e.isFocused()) {
                nvaVar.e.requestFocus();
                nm.J3(nvaVar.e);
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
        nva nvaVar2 = this.W0;
        if (nvaVar2 != null) {
            nvaVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.H(z2);
        nva nvaVar3 = this.W0;
        if (nvaVar3 != null) {
            nvaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        tx5 tx5Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = nm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            dz8 dz8Var = this.d0;
            boolean z = this.J1;
            dz8Var.e = z;
            if (z && this.M1 == 2 && (tx5Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * tx5Var.getHeight());
                this.d0.setAlpha(this.W1);
                dz8 dz8Var2 = this.d0;
                dz8Var2.x = nm.M(74.0f);
                dz8Var2.setTranslationY(this.a.getMeasuredWidth());
                dz8Var2.invalidate();
            } else {
                dz8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - nm.M(f);
                float min = Math.min(nm.M(74.0f), M - f2);
                dz8 dz8Var3 = this.d0;
                dz8Var3.x = min;
                dz8Var3.setTranslationY(M - min);
                dz8Var3.invalidate();
            }
            ImageView imageView = this.S0;
            if (imageView != null && imageView.getTag() != null) {
                this.d0.getClass();
                if (this.S0.getVisibility() == 0) {
                    this.S0.setVisibility(8);
                }
                if (this.S0.getTag() instanceof r7) {
                    ((r7) this.S0.getTag()).setAlpha(1.0f);
                }
            }
        }
    }

    @Override
    public final ch9 f() {
        return this.a;
    }

    @Override
    public final boolean f0() {
        return this.D1;
    }

    public final boolean f2(final int i, View view) {
        k2d f;
        String str;
        hub hubVar;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final l2d l2dVar = this.z2;
            if (l2dVar == null) {
                l2dVar = getMessagesController().c2(f.id);
            }
            if (l2dVar != null) {
                String M0 = fj6.M0(2131751690, null);
                String M02 = fj6.M0(2131743609, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = h48.s0(this.currentAccount, f, l2dVar.business_work_hours);
                        M0 = fj6.M0(2131746196, null);
                        M02 = fj6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = l2dVar.business_location.address;
                        M0 = fj6.M0(2131746191, null);
                        M02 = fj6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = faf.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = fj6.M0(2131746209, null);
                        M02 = fj6.M0(2131743080, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = fj6.M0(2131746827, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.l0(this.z2.birthday);
                        M02 = fj6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = l2dVar.about;
                    if (i == this.a3) {
                        M02 = fj6.M0(2131753675, null);
                    }
                }
                h16 K = h16.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (hubVar = l2dVar.business_location) != null) {
                    if (hubVar.geo_point != null) {
                        K.b(2131232435, fj6.M0(2131746187, null), new zc6(this, (byte) 8), false);
                    }
                    K.b(2131232228, fj6.M0(2131746189, null), new zc6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new s28(this, str, M02, (byte) 26), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, fj6.M0(2131746195, null), new zc6(this, (byte) 11), false);
                    K.b(2131232123, fj6.M0(2131746194, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131752706, null);
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                        @Override
                                        public final void u(ze zeVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131752638, null);
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, fj6.M0(2131746190, null), new zc6(this, (byte) 12), false);
                    K.b(2131232123, fj6.M0(2131746188, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final l2d l2dVar2 = l2dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = fj6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = fj6.M0(2131752706, null);
                                    alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = fj6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = fj6.M0(2131752638, null);
                                    alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            l2d l2dVar3 = l2dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    l2dVar3.business_work_hours = null;
                                                    l2dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    l2dVar3.business_location = null;
                                                    l2dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, fj6.M0(2131746151, null), new zc6(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, fj6.M0(2131746177, null), new zc6(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, fj6.M0(2131746256, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final l2d l2dVar2 = l2dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = fj6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = fj6.M0(2131753672, null);
                                        alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar2, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fj6.M0(2131746213, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = fj6.M0(2131746214, null);
                                        alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, fj6.M0(2131745852, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final l2d l2dVar2 = l2dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = fj6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = fj6.M0(2131753672, null);
                                        alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fj6.M0(2131746213, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = fj6.M0(2131746214, null);
                                        alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        bxb O0 = getMessagesController().O0(Long.valueOf(l2dVar.personal_channel_id));
                        if (O0 != null && qe2.K(O0, false) != null) {
                            K.b(2131232118, fj6.M0(2131746212, null), new zw8(this, O0, (byte) 11), false);
                        }
                        K.b(2131232131, fj6.M0(2131746215, null), new zc6(this, (byte) 9), false);
                        K.b(2131232123, fj6.M0(2131745852, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final l2d l2dVar2 = l2dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), l2dVar2.birthday, new ca5(profileActivity, l2dVar2, (byte) 24), new zc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = fj6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = fj6.M0(2131753672, null);
                                        alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = fj6.M0(2131746213, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = fj6.M0(2131746214, null);
                                        alertDialog$Builder2.j(fj6.M0(2131745852, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                l2d l2dVar3 = l2dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        l2dVar3.personal_channel_id = 0L;
                                                        l2dVar3.personal_channel_message = 0;
                                                        l2dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qz8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        l2dVar3.birthday = null;
                                                        l2dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qz8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(l2dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, fj6.M0(2131746208, null), new zc6(this, (byte) 14), false);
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
        ed7.b(getParentActivity(), this.currentAccount, a(), true, null, new zc6(this, (byte) 23), this.D0);
    }

    public final void f4() {
        int i;
        if (this.c1 != null && this.d1 != null) {
            l2d l2dVar = this.z2;
            if (l2dVar == null && this.y2 == null) {
                i = 0;
            } else if (l2dVar != null) {
                i = l2dVar.ttl_period;
            } else {
                i = this.y2.ttl_period;
            }
            this.w0.b(i);
            this.d1.F(i);
        }
    }

    public final boolean g2() {
        ci9 ci9Var;
        View view;
        if ((this.M0 || (!nm.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !nm.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                ci9Var = null;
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
                g09 g09Var = this.a;
                View I = g09Var.I(view);
                if (I != null) {
                    ci9Var = g09Var.W(I);
                }
                if (ci9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(ci9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), i63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, k2d k2dVar, rt1 rt1Var) {
        au5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            f21.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        pv8 pv8Var = new pv8(this, this.currentAccount, k2dVar, null, null, this.D0);
        rt1Var.getLocationOnScreen(new int[2]);
        pv8Var.p2 = rt1Var.m0;
        pv8Var.q2 = rt1Var.n0;
        pv8Var.t2 = rt1Var.getScaleX();
        pv8Var.r2 = rt1Var.getLeft();
        pv8Var.s2 = rt1Var.getTop();
        pv8Var.u2 = rt1Var;
        Drawable rightDrawable = rt1Var.getRightDrawable();
        an anVar = this.J;
        if (rightDrawable == anVar && anVar != null) {
            Drawable drawable = anVar.f[0];
            if (drawable instanceof cn) {
                pv8Var.t2 *= 0.98f;
                TLRPC.Document document = ((cn) drawable).e;
                if (document != null) {
                    cg0 cg0Var = new cg0(getParentActivity());
                    tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                    TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = au5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && dc7.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = au5.b(document);
                        str = "160_160";
                    }
                    au5 au5Var = b;
                    String str2 = str;
                    cg0Var.setLayerNum(7);
                    cg0Var.setRoundRadius(nm.M(4.0f));
                    cg0Var.k(au5Var, str2, au5.c(y, document), "140_140", d, document);
                    if (((cn) this.J.f[0]).c()) {
                        cg0Var.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        pv8Var.w2 = dc7.n1(document);
                    } else {
                        pv8Var.w2 = dc7.n1(document);
                    }
                    pv8Var.v2 = cg0Var;
                    pv8Var.y2 = true;
                }
            }
        }
        showDialog(pv8Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            e09 e09Var = this.R;
            if (e09Var != null && e09Var.isAttachedToWindow()) {
                M = nm.M(232.0f) - (this.a.getMeasuredHeight() - this.R.getY());
            } else {
                M = nm.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            fo0 fo0Var = this.e6;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            this.H5.setTranslationY(nm.Y1(f, nm.M(60.0f), 0));
            this.H5.setAlpha(f);
            FrameLayout frameLayout = this.H5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            o41 o41Var = o41.x;
            if (o41Var != null) {
                o41Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final an0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final ule getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        v20 v20Var = new v20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        e09 e09Var = this.R;
        if (e09Var != null) {
            arrayList.addAll(e09Var.getThemeDescriptions());
        }
        arrayList.add(new cne(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        arrayList.add(new cne(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (bne) null, yle.X7));
        arrayList.add(new cne(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.fi));
        arrayList.add(new cne(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.gi));
        arrayList.add(new cne(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.hi));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.r6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.i6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.o6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.p6));
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"detailTextView"}, (Drawable[]) null, (bne) null, yle.t6));
        int i = yle.Bi;
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.xi;
        arrayList.add(new cne(this.a, 131072, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.zi;
        arrayList.add(new cne(this.a, 196608, new Class[]{hma.class}, new String[]{"yesButton"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.a, 0, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.a, 131072, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.a, 196608, new Class[]{hma.class}, new String[]{"noButton"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.a, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, yle.h6));
        boolean z = this.j6;
        rt1 rt1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new cne(rt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bne) null, yle.xj));
            arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bne) null, yle.X5));
            return arrayList;
        }
        arrayList.add(new cne(rt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bne) null, yle.ji));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bne) null, yle.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return yle.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        ule uleVar = this.D0;
        if (uleVar != null) {
            drawable = uleVar.getDrawable(str);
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
        bxb bxbVar;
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
                k2d b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (b2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (qe2.T(this.I2)) {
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
                        z10 = qe2.w(4, this.I2);
                        if (qe2.w(25, this.I2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && qe2.h(this.I2)) {
                            z11 = true;
                        }
                        if (qe2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        bxbVar = this.I2;
                        z5 = true;
                        if (bxbVar.gigagroup) {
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
                        bxb bxbVar2 = this.I2;
                        if (!bxbVar2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!qe2.w(2, bxbVar2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        bxb bxbVar3 = this.I2;
                        z10 = bxbVar3.creator;
                        if ((qe2.w(25, bxbVar3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && qe2.h(this.I2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        bxbVar = this.I2;
                        z12 = bxbVar.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!qe2.h(bxbVar) && (!z7 || !qe2.w(25, this.I2))) {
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
                        d09 d09Var = new d09(this, channelParticipant2, b2, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof ch9) {
                            drawable = ((ch9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        h16 K = h16.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, fj6.M0(2131745124, null), new fz8(this, b2, (byte) 0), !z4);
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
                        K.l(i4, fj6.M0(i2, null), new a67(this, b2, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745070;
                        }
                        K.l(2131232064, fj6.M0(i3, null), new gz8(d09Var, (byte) 0), z10);
                        K.l(2131232291, fj6.M0(2131752483, null), new rm7(this, channelParticipant2, chatParticipant, b2, d09Var, (byte) 12), z12);
                        K.m(2131232343, new zw8(this, chatParticipant, (byte) 8), fj6.M0(2131748697, null), z13, true);
                        K.j0 = 190;
                        K.c0();
                        return z5;
                    }
                    return z14;
                }
            } else if (chatParticipant.user_id == getUserConfig().e()) {
                return false;
            } else {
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
        bxb bxbVar = this.I2;
        if (bxbVar != null && bxbVar.megagroup) {
            dxb dxbVar = this.y2;
            if ((dxbVar instanceof exb) && dxbVar.participants != null) {
                for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = this.y2.participants.participants.get(i);
                    this.F1.k(chatParticipant.user_id, chatParticipant);
                }
            }
        }
    }

    public final void h3(boolean z) {
        boolean z2;
        boolean c0 = qe2.c0(this.I2);
        bxb bxbVar = this.I2;
        if (!c0 && !z && (bxbVar == null || !bxbVar.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        qk.r(this, false, bxbVar, null, false, z2, z, !c0, new ez8(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        an5 an5Var = this.W6;
        if (an5Var != null) {
            float f = 0.0f;
            an5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-an5Var.getPaddingLeft()));
            float W1 = nm.W1(this.p2, this.q2);
            an5 an5Var2 = this.W6;
            an5Var2.setTranslationY(((this.f.getY() + (-an5Var2.getPaddingBottom())) - nm.M(24.0f)) + nm.Y1(W1, nm.M(6.0f), -nm.M(12.0f)));
            this.W6.i(so2.f(W1, this.X6, 1342177280));
            if (this.T1 >= nm.M(82.0f)) {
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
            nu8.u(animate.alpha(f), i63.g, 200L);
        }
    }

    public final boolean i2() {
        lr5 lr5Var;
        if (this.M1 != 0 && (lr5Var = this.parentLayout) != null && lr5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof yv1)) {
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
            drawable.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new jf8(drawable, drawable2, nm.M(1.0f), -nm.M(1.0f)));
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
                u0 = yle.u0(yle.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                ck7 ck7Var = this.B6;
                if (ck7Var != null) {
                    u0 = ck7Var.d(yle.I.o());
                } else {
                    u0 = yle.u0(yle.m8, this.D0);
                }
            } else {
                u0 = yle.u0(yle.X5, this.D0);
            }
            if (so2.h(u0) > 0.699999988079071d) {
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
        float f = oq1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = nm.V1(this.y6, f, this.W1);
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
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final int k2() {
        int i = 0;
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            return 0;
        }
        return nm.M(74 + ((this.T4 || this.U4) ? 25 : 25));
    }

    public final void k3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float W1;
        cg0 currentItemView;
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
        rt1 rt1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        dxb dxbVar;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float Q1 = Q1();
        p4();
        g09 g09Var = this.a;
        if (g09Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g09Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            g09 g09Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            g09Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (qe2.T(this.I2) && !this.I2.megagroup && (dxbVar = this.y2) != null && dxbVar.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.d0.o(2, z2);
            }
            I4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = nm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (mob.g(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - nm.M(21.0f));
            if (!this.J1) {
                s49 s49Var = this.x0;
                if (s49Var != null) {
                    f12 = -nm.M(29.0f);
                    ow7 ow7Var = s49Var.n;
                    if (ow7Var != null && ow7Var.c) {
                        f12 = ow7Var.e.centerY();
                    }
                } else {
                    f12 = -nm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = nm.m;
                } else {
                    i6 = 0;
                }
                this.e2 = nm.V1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - nm.M(21.0f)), Q1);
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
                float z3 = zt6.z(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = z3;
                f3 = 18.0f;
                this.f2 = (nm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, z3 * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                r09 r09Var = this.y0;
                if (r09Var != null) {
                    r09Var.invalidate();
                }
                o49 o49Var = this.z0;
                if (o49Var != null) {
                    o49Var.invalidate();
                }
                float min = Math.min(nm.O(2000.0f), Math.max(nm.O(1100.0f), Math.abs(this.m2))) / nm.O(1100.0f);
                k2();
                boolean z4 = this.s2;
                int i8 = ex7.A4;
                float[] fArr = this.q2;
                if (z4 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            nva nvaVar = this.W0;
                            if (!K2) {
                                nvaVar.T(21);
                            } else {
                                nvaVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.T(36);
                                this.W0.T(34);
                                this.W0.T(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        nva nvaVar2 = this.X0;
                        if (nvaVar2 != null) {
                            nvaVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        ex7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = nm.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        r09 r09Var2 = this.y0;
                        if (r09Var2 != null && !r09Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new qc4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(i63.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new s09(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = nm.m;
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
                            f4 = (-(1.0f - this.W1)) * nm.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(nm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - k2()) - nm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(u2(nm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f14 - k2()) - nm.O(10.0f)) - this.r.getBottom()) + f4));
                        h4();
                    }
                } else {
                    if (this.t2) {
                        this.t2 = false;
                        ex7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        nva nvaVar3 = this.W0;
                        if (nvaVar3 != null) {
                            nvaVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.T(36);
                                this.W0.T(31);
                            }
                        }
                        nva nvaVar4 = this.X0;
                        if (nvaVar4 != null) {
                            nvaVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        fArr[0] = nm.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(i63.j);
                        boolean z5 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z5) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(yle.u0(yle.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z6 = currentItemView.getImageReceiver().s() instanceof ncf;
                            p09 p09Var = this.i0;
                            if (z6) {
                                p09Var.e0 = false;
                            } else {
                                p09Var.e0 = true;
                                p09Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new s09(this, (byte) 5));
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
            boolean z7 = this.J1;
            if (z7 && this.M1 == 2) {
                float f15 = this.y6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = nm.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (nm.p * 21.0f));
                this.f.setPivotY(rt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = nm.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                r09 r09Var3 = this.y0;
                if (r09Var3 != null) {
                    r09Var3.setExpandProgress(1.0f);
                }
                o49 o49Var2 = this.z0;
                if (o49Var2 != null) {
                    o49Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(nm.V1(f15, 0.0f, this.W1));
                this.b0.setTranslationY(nm.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - nm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                p09 p09Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                p09Var2.L = f16;
                p09Var2.M = f17;
                p09Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = yle.u0(yle.p8, this.D0);
                }
                aVar.M(so2.f(this.W1, u0, -1), false);
                z3a z3aVar = this.O;
                if (z3aVar != null) {
                    z3aVar.b(so2.f(this.W1, yle.u0(yle.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = so2.f(this.W1, yle.u0(yle.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                c63 c63Var = this.M;
                if (c63Var != null) {
                    c63Var.a(this.W1);
                    this.f.invalidate();
                }
                c63 c63Var2 = this.N;
                if (c63Var2 != null) {
                    c63Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams4.width = (int) nm.V1(nm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams4.height = (int) nm.V1(nm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f <= f13) {
                if (z7) {
                    this.f2 = nm.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    s49 s49Var2 = this.x0;
                    if (s49Var2 != null) {
                        f5 = s49Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = nm.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                dz8 dz8Var = this.d0;
                if (dz8Var != null) {
                    if (this.J1) {
                        dz8Var.setAlpha(this.W1);
                    } else {
                        dz8Var.setAlpha(f6);
                    }
                }
                r09 r09Var4 = this.y0;
                if (r09Var4 != null) {
                    r09Var4.invalidate();
                }
                o49 o49Var3 = this.z0;
                if (o49Var3 != null) {
                    o49Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (o49Var3.s != l) {
                        o49Var3.s = l;
                        o49Var3.invalidate();
                    }
                }
                if (this.J1) {
                    f7 = nm.V1(y2(0), 1.12f, Q1);
                } else {
                    f7 = (0.12f * Q1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.n2;
                    s09 s09Var = this.q6;
                    valueAnimator4.removeListener(s09Var);
                    this.n2.addListener(s09Var);
                } else {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M = (((this.f2 * 100.0f) / 42.0f) * nm.M(42.0f)) - nm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + nm.M(16.0f) + M);
                    this.l0.setTranslationY(this.b0.getY() + nm.M(-10.0f) + M);
                    this.m0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                    this.m0.setTranslationY(this.b0.getY() + nm.M(26.5f) + M);
                    this.n0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                    this.n0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                    this.o0.setTranslationX(this.b0.getX() + nm.M(28.0f) + M);
                    this.o0.setTranslationY(this.b0.getY() + nm.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = nm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight());
                if (this.J1) {
                    f8 = this.W1;
                } else {
                    f8 = Q1;
                }
                float f18 = (O * f8) + floor;
                this.i2 = sh4.z(1.0f, this.W1, 0.0f, (nm.M(7.0f) * Q1) + nm.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(nm.p * 11.0f)) * Q1) + f18 + nm.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - nm.M(109.0f)) + nm.M(48.0f);
                } else {
                    f9 = -nm.O(46.0f);
                }
                k29 k29Var = this.U6;
                if (k29Var != null) {
                    k29Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.J1) {
                    f10 = nm.V1(y2(1), 1.0f, Q1);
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
                    min2 = nm.V1(z2(f9, 0, this.f), min2, Q1);
                    min3 = nm.V1(z2(f9, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        q09 q09Var = this.r;
                        q09Var.setTranslationY(((1.0f - Q1) * x2()) + q09Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (nm.S1()) {
                    i4 = nm.M(490.0f);
                } else {
                    i4 = nm.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - nm.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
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
        ck7 ck7Var = this.B6;
        if (ck7Var != null) {
            U0 = so2.f(0.25f, ck7Var.m(yle.I.o()), -1);
        } else {
            U0 = nm.U0(this.i6, 1.0f, yle.u0(yle.ii, this.D0), yle.u0(yle.xj, this.D0));
        }
        int f2 = so2.f(f, U0, -1);
        int i = yle.xj;
        int f3 = so2.f(Math.max(this.i6, this.R5), f2, yle.u0(i, this.D0));
        an anVar = this.J;
        if (anVar != null) {
            anVar.k(Integer.valueOf(f3));
        }
        an anVar2 = this.K;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(so2.f(this.i6, so2.f(f, U0, -1711276033), yle.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof ncf) {
            return ((ncf) imageReceiver.s()).a.a();
        }
        return nm.p(this.i0.getImageReceiver().m());
    }

    public final void l3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l3(int, float, boolean):void");
    }

    public final void l4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final an m2(long j) {
        if (this.K == null) {
            an anVar = new an(nm.M(17.0f), 2, this.f, false);
            this.K = anVar;
            int M = nm.M(1.0f);
            anVar.M = 0;
            anVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        an anVar2 = this.K;
        if (i != 0) {
            anVar2.j(j, false);
        } else {
            anVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (!this.t1 && qe2.c0(this.I2)) {
            dz7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new og2(notificationsController, -this.i1, new xz8(this, (byte) 0), (byte) 6));
        }
    }

    public final void n2(boolean z) {
        sp6 sp6Var;
        final int i;
        if (!this.E1 && (sp6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (sp6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final ?? tLMethod = new TLMethod();
            tLMethod.channel = getMessagesController().j1(this.i1);
            tLMethod.filter = new wwb((byte) 3);
            if (!z) {
                i2 = this.F1.m();
            }
            tLMethod.offset = i2;
            tLMethod.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.o7;
                    nm.i3(new iz8(ProfileActivity.this, tL_error, tLObject, tLMethod, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !mk7.O2(b2)) {
                if (this.n1 && !z) {
                    getMessagesController().y5(new zc6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                bxb bxbVar = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qk.r(this, false, bxbVar, b2, z2, true, false, true, new zz8(this, b2));
            } else if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (v41.a(this)) {
                    v41.d(this, false).j();
                }
            } else if (this.o1) {
                qk.g0(this, this.h1, b2, null, this.H2, false, null, new rg1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = fj6.M0(2131753646, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.a0("AreYouSureBlockContact2", null, 2131754072, jx2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(fj6.M0(2131753647, null), new ez8(this, (byte) 10));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        a29 a29Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((a29Var = this.Q) != null && (valueAnimator = a29Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        m29 m29Var = this.g1;
        if (m29Var != null) {
            m29Var.I.setTranslate(0.0f, this.e2 - m29Var.y);
            m29 m29Var2 = this.g1;
            RadialGradient radialGradient = m29Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(m29Var2.I);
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

    public final an o2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            an anVar = new an(nm.M(24.0f), 2, this.f, false);
            this.J = anVar;
            if (this.K0) {
                anVar.a();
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
            k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                l2d l2dVar = this.z2;
                if (l2dVar != null && l2dVar.video_calls_available) {
                    z2 = true;
                }
                ulf.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            oe2 i1 = getMessagesController().i1(this.i1, false, null);
            bxb bxbVar = this.I2;
            if (i1 == null) {
                j5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    z26.z0(getParentActivity(), -bxbVar.id, accountInstance, new ue8(bxbVar, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            ulf.l(bxbVar, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        s49 s49Var = this.x0;
        float f = 1.0f;
        if (z) {
            s49Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            s49 s49Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            s49Var2.setVisibility(i);
        } else {
            s49Var.setHideProgress(this.g2);
        }
        r09 r09Var = this.y0;
        if (r09Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = nm.V1(1.0f, 0.0f, nm.B1(f2, 0.0f, 0.5f));
            }
            r09Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        e09 e09Var;
        sqa sqaVar;
        if (super.onBackPressed(z)) {
            e09 e09Var2 = this.R;
            if (e09Var2 != null && (sqaVar = e09Var2.z0) != null && sqaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (e09Var2 != null && e09Var2.v0()) {
                if (z) {
                    if (this.R.j0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = fj6.M0(2131745807, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = fj6.M0(2131745808, null);
                            alertDialog$Builder.j(fj6.M0(2131751329, null), new ez8(this, (byte) 6));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (e09Var = this.R) != null && e09Var.r1) {
                if (z) {
                    e09Var.E(true);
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
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.onConfigurationChanged(configuration);
        }
        I2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - r2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 9));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        g09 g09Var = this.a;
        if (g09Var != null) {
            g09Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.S0();
        }
        gsa gsaVar = this.U;
        if (gsaVar != null) {
            gsaVar.b(this);
        }
        gsa gsaVar2 = this.U;
        if (gsaVar2 != null) {
            gsaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.s);
        getNotificationCenter().n(this, ex7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.z5);
        getNotificationCenter().n(this, ex7.F1);
        getNotificationCenter().n(this, ex7.e0);
        getNotificationCenter().n(this, ex7.E5);
        getNotificationCenter().n(this, ex7.O5);
        getNotificationCenter().n(this, ex7.o3);
        getNotificationCenter().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.E3);
        getNotificationCenter().n(this, ex7.I3);
        getNotificationCenter().n(this, ex7.g4);
        getNotificationCenter().n(this, ex7.J3);
        getNotificationCenter().n(this, ex7.A1);
        getNotificationCenter().n(this, ex7.l3);
        getNotificationCenter().n(this, ex7.M3);
        getNotificationCenter().n(this, ex7.c4);
        getNotificationCenter().n(this, ex7.d4);
        ex7.e().n(this, ex7.r4);
        af5 af5Var = this.r0;
        if (af5Var != null) {
            af5Var.K();
        }
        a39 a39Var = this.q0;
        if (a39Var != null) {
            a39Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, ex7.u1);
            getNotificationCenter().n(this, ex7.N);
            getNotificationCenter().n(this, ex7.c0);
            getNotificationCenter().n(this, ex7.a0);
            getNotificationCenter().n(this, ex7.i0);
            getNotificationCenter().n(this, ex7.F0);
            getNotificationCenter().n(this, ex7.G0);
            getNotificationCenter().n(this, ex7.m0);
            ex7.e().n(this, ex7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            ex7.e().n(this, ex7.K5);
            getNotificationCenter().n(this, ex7.v3);
            getNotificationCenter().n(this, ex7.V);
            getNotificationCenter().n(this, ex7.i1);
            getNotificationCenter().n(this, ex7.x2);
            getNotificationCenter().n(this, ex7.d1);
        }
        p09 p09Var = this.i0;
        if (p09Var != null) {
            p09Var.setImageDrawable(null);
        }
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.c();
        }
        kf5 kf5Var = this.h5;
        if (kf5Var != null) {
            kf5Var.c();
        }
        o29 o29Var = this.C2;
        if (o29Var != null && this.B2) {
            o29Var.b(true);
            this.C2 = null;
        }
        c81 c81Var = this.M5;
        if (c81Var != null) {
            this.M5 = null;
            nm.h3(c81Var);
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
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.i();
        }
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.g();
        }
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.w();
            zqa zqaVar = e09Var.M;
            if (zqaVar != null) {
                zqaVar.e = false;
                if (zqaVar.c != null) {
                    zqaVar.a.onPause();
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
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.j(i, strArr, iArr);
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
                    oe2 i1 = getMessagesController().i1(this.i1, false, null);
                    bxb bxbVar = this.I2;
                    if (i1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ulf.l(bxbVar, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                ulf.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            l2d l2dVar = this.z2;
            if (l2dVar != null && l2dVar.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            ulf.m(b2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        ulf.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        k2d b2;
        vv8 vv8Var;
        super.onResume();
        e09 e09Var = this.R;
        if (e09Var != null) {
            e09Var.U0 = true;
            isa isaVar = e09Var.n;
            if (isaVar != null) {
                isaVar.f();
            }
            bsa bsaVar = e09Var.s;
            if (bsaVar != null) {
                bsaVar.f();
            }
            csa csaVar = e09Var.r;
            if (csaVar != null) {
                csaVar.X(false);
            }
            for (int i = 0; i < e09Var.b0.length; i++) {
                e09Var.O(i);
            }
            zqa zqaVar = e09Var.M;
            if (zqaVar != null) {
                zqaVar.e = true;
                if (zqaVar.c != null) {
                    zqaVar.a.onResume();
                }
            }
        }
        I2();
        z19 z19Var = this.d;
        if (z19Var != null) {
            this.f5 = true;
            z19Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (vv8Var = this.X) != null && vv8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.k();
            setParentActivityTitle(fj6.M0(2131745018, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 9));
        }
        rt1 rt1Var = this.f;
        if (rt1Var != null) {
            setParentActivityTitle(rt1Var.getText());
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
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(yle.u0(yle.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        gva gvaVar;
        if (z && (gvaVar = this.simpleActionBar) != null) {
            gvaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        h5b h5bVar = this.W;
                        if (h5bVar != null) {
                            h5bVar.setParentExpanded(0.0f);
                        }
                        dz8 dz8Var = this.d0;
                        if (dz8Var != null) {
                            dz8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        e59 e59Var = this.f0;
                        if (e59Var != null) {
                            e59Var.setParentExpanded(0.0f);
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
            vv8 vv8Var = this.X;
            if (vv8Var != null && vv8Var.getVisibility() == 0) {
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
        vv8 vv8Var = this.X;
        if (vv8Var != null && vv8Var.getVisibility() == 0) {
            vv8 vv8Var2 = this.X;
            if (z) {
                vv8Var2.setAlpha(1.0f - f);
            } else {
                vv8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        k29 k29Var;
        ImageView imageView;
        dz8 dz8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (dz8Var = this.d0) != null) {
            ArrayList arrayList = dz8Var.a;
            if (dz8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    az8 az8Var = (az8) arrayList.get(i);
                    ic9 ic9Var = az8Var.k;
                    if (ic9Var != null) {
                        if (az8Var.a == 15) {
                            ic9Var.I(14);
                        } else {
                            ic9Var.I(0);
                        }
                        az8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.S0) != null && imageView.getTag() != null && (this.S0.getTag() instanceof r7)) {
            ((r7) this.S0.getTag()).setAlpha(1.0f);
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
                    dz8 dz8Var2 = this.d0;
                    if (dz8Var2 != null) {
                        this.r6[3] = dz8Var2.getAlpha();
                    }
                    o49 o49Var = this.z0;
                    if (o49Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = o49Var.r;
                        fArr2[5] = o49Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = k29Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    an5 an5Var = this.W6;
                    if (an5Var != null) {
                        an5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{ex7.r, ex7.s, ex7.Y, ex7.Z, ex7.G0, ex7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{ex7.r, ex7.s, ex7.Y, ex7.Z, ex7.A4}, this.b5, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.m5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, g6cVar, g6cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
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
        l2d l2dVar = this.z2;
        if (l2dVar != null && faf.c(l2dVar)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                h50.w(fj6.a0(null, null, 2131743157, gj3.s(a())), v41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            cn5.h.a();
        }
        showDialog(new x45(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            p8a p8aVar = this.c0;
            if (p8aVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                p8aVar.invalidate();
            }
        }
    }

    public final int q2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = nm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new kz6(this, z, zArr, (byte) 16), new rh(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        ex7.e().k(ex7.R4, new Object[0]);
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
                a = mvh.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = mvh.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            rt1 rt1Var = this.f;
            if (rt1Var != null) {
                rt1Var.setTextColor(this.U5);
            }
            q09 q09Var = this.r;
            if (q09Var != null) {
                q09Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                ex7.e().k(ex7.A4, Boolean.TRUE);
            }
            m29 m29Var = this.g1;
            if (m29Var != null) {
                m29Var.invalidate();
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
        e09 e09Var = this.R;
        if (e09Var != null && this.n6 != 0) {
            int i2 = 0;
            if (e09Var.isAttachedToWindow()) {
                if (this.P5) {
                    i = nm.M(44.0f);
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
        qu5 qu5Var = this.u0;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        if (k2() == 0) {
            return nm.M(168.0f);
        }
        return nm.M(152.0f);
    }

    public final void s3() {
        String str;
        l2d l2dVar;
        try {
            if (this.h1 != 0) {
                k2d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 != null) {
                    if (this.J2 != null && (l2dVar = this.z2) != null && !TextUtils.isEmpty(l2dVar.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, faf.p(b2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", faf.p(b2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                bxb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    dxb dxbVar = this.y2;
                    if (dxbVar != null && !TextUtils.isEmpty(dxbVar.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, qe2.K(O0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", qe2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, fj6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            e09 e09Var = this.R;
            int i = 0;
            if (e09Var != null && e09Var.getParent() == this.a && this.R.isAttachedToWindow()) {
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
        qu5 qu5Var = this.u0;
        if (qu5Var != null && (str = qu5Var.f) != null) {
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
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(nm.V1(z2(nm.M(2.0f), 2, this.actionBar.getBackButton()), nm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            dz8 dz8Var = this.d0;
            if (dz8Var != null) {
                dz8Var.setParentExpanded(f);
            }
            N3(f);
            e59 e59Var = this.f0;
            if (e59Var != null) {
                e59Var.setParentExpanded(f);
            }
            h5b h5bVar = this.W;
            if (h5bVar != null) {
                h5bVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(nm.M(48.0f) - (nm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            ule uleVar = this.D0;
            int[][] iArr = sd0.L;
            u0 = yle.u0(yle.U6, uleVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = yle.u0(yle.m8, this.D0);
        }
        this.g1.setBackgroundColor(so2.f(f, so2.p(i2, 0), u0));
        yqe yqeVar = this.p0;
        int f2 = so2.f(f, i2, u0);
        yqeVar.k = true;
        yqeVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            ule uleVar2 = this.D0;
            int[][] iArr2 = sd0.L;
            u02 = yle.u0(yle.a8, uleVar2);
        }
        this.actionBar.M(so2.f(this.W1, yle.u0(yle.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = yle.u0(yle.ei, this.D0);
        }
        int u04 = yle.u0(yle.u8, this.D0);
        rt1 rt1Var = this.f;
        if (rt1Var != null && this.M1 != 2) {
            rt1Var.setTextColor(so2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = yle.u0(yle.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (qe2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            ule uleVar3 = this.D0;
            int[][] iArr3 = sd0.L;
            u03 = yle.u0(yle.b8, uleVar3);
        }
        if (zArr[0]) {
            i = yle.ja;
        } else {
            i = yle.v8;
        }
        int u05 = yle.u0(i, this.D0);
        q09 q09Var = this.r;
        if (q09Var != null && this.M1 != 2) {
            q09Var.setTextColor(so2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        ule uleVar4 = this.D0;
        int[][] iArr4 = sd0.L;
        int u06 = yle.u0(yle.j8[sd0.d(j)], uleVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = sd0.c(j2);
        if (u06 != c) {
            this.t0.g(so2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(so2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        t19 t19Var = this.x6;
        if (t19Var != null) {
            t19Var.invalidate();
        }
        if (a() > 0) {
            p09 p09Var = this.i0;
            if (p09Var != null) {
                p09Var.setProgressToStoriesInsets(this.W1);
            }
            r09 r09Var = this.y0;
            if (r09Var != null) {
                r09Var.setProgressToStoriesInsets(this.W1);
            }
            o49 o49Var = this.z0;
            if (o49Var != null) {
                o49Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(lr5 lr5Var) {
        super.setParentLayout(lr5Var);
        i64 i64Var = this.b2;
        if (i64Var != null) {
            i64Var.g();
            this.b2 = null;
        }
        if (lr5Var != null && lr5Var.getParentActivity() != null) {
            this.b2 = new i64(lr5Var.getParentActivity().getWindow(), new ez8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        long j = ((bn7) arrayList.get(0)).a;
        Bundle m = eu2.m("scrollToTopOnResume", true);
        if (gj3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (gj3.D(j)) {
            m.putLong("user_id", j);
        } else if (gj3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, an3Var, null, null)) {
            return false;
        }
        ex7 notificationCenter = getNotificationCenter();
        int i3 = ex7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new yv1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(mha.b(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            oha.Z(j5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new ba9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (faf.c(this.z2)) {
                h50.w(fj6.a0(null, null, 2131743157, gj3.s(this.h1)), v41.b0(this), 2131624012, 36);
            } else {
                showDialog(new x45(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            u29 u29Var = this.a6;
            if (u29Var != null) {
                float t2 = t2();
                if (u29Var.m != t2) {
                    u29Var.m = t2;
                    u29Var.b();
                }
            }
            int f = so2.f(t2(), this.T5, yle.u0(yle.A6, this.D0));
            if (this.W5 != f) {
                this.W5 = f;
                this.simpleActionBar.e0(f, false);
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
        h5b h5bVar = this.W;
        if (h5bVar != null) {
            f4 = h5bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + sh4.z(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        ic9 ic9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
                if (b2 == null) {
                    b2 = t9f.h(this.currentAccount).f();
                }
                if (b2 != null) {
                    qu5 qu5Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qu5Var.n(z, new zc6(this, (byte) 26), new jk8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    dz8 dz8Var = this.d0;
                    if (dz8Var != null) {
                        az8 i = dz8.i(14, dz8Var.a);
                        if (i != null && (ic9Var = i.k) != null) {
                            ic9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    pie pieVar = this.Q2;
                    if (pieVar != null) {
                        pieVar.getImageView().d();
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
        e09 e09Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((e09Var = this.R) == null || !e09Var.v0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            nva nvaVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(nvaVar, z3, z);
            nva nvaVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(nvaVar2, z4, z);
            nva nvaVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(nvaVar3, z5, z);
            e09 e09Var2 = this.R;
            if (e09Var2 != null && e09Var2.h != null && e09Var2.i0(e09Var2.getClosestTab()) && !this.R.v0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            nva nvaVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(nvaVar4, z2, z7);
            e09 e09Var3 = this.R;
            if (e09Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (e09Var3.f2 != z10) {
                    e09Var3.f2 = z10;
                    e09Var3.B(z, z8);
                }
            }
        }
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
            f3 = this.W.getVisibilityFactor() * nm.M(3.0f);
        }
        return sh4.z(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = eu2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        lj5 lj5Var = new lj5(m);
        dxb dxbVar = this.y2;
        lj5Var.M = dxbVar;
        if (dxbVar != null && dxbVar.participants != null) {
            sp6 sp6Var = new sp6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                sp6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            lj5Var.N = sp6Var;
        }
        lj5Var.y = new ez8(this, (byte) 9);
        presentFragment(lj5Var);
    }

    public final void v4() {
        k2d b2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (faf.p(b2) != null) {
                z = true;
            } else {
                z = false;
            }
            a8 a8Var = this.a1;
            if (z) {
                i = 2131231922;
            } else {
                i = 2131231923;
            }
            a8Var.setIcon(i);
            a8 a8Var2 = this.a1;
            if (z) {
                i2 = 2131746151;
            } else {
                i2 = 2131746150;
            }
            a8Var2.setText(fj6.M0(i2, null));
            a8 a8Var3 = this.Z0;
            if (faf.p(b2) == null) {
                i3 = 8;
            }
            a8Var3.setVisibility(i3);
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        return false;
    }

    public final c63 w2() {
        c63 c63Var = this.N;
        if (c63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(yle.u0(yle.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            c63 c63Var2 = new c63(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = c63Var2;
            return c63Var2;
        }
        return c63Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new kc(getParentActivity(), this.currentAccount, new hz8(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            g09 g09Var = this.a;
            if (!g09Var.K) {
                return;
            }
            g09Var.post(new f18(this, z, (byte) 4));
        } else {
            l19 l19Var = new l19(this);
            l19Var.a = this.R2;
            l19Var.e(l19Var.b);
            ArrayList arrayList = l19Var.d;
            arrayList.clear();
            ArrayList arrayList2 = l19Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            l19Var.f = this.F4;
            l19Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            l19Var.e(l19Var.c);
            try {
                p88.a(l19Var, true).c(this.d);
            } catch (Exception e) {
                ug4.g(e, true);
                this.d.f();
            }
            int i = this.F6;
            if (i >= 0) {
                this.c.g1(i, this.G6 - this.a.getPaddingTop());
            }
            nm.a4(this.a);
        }
    }

    @Override
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        v92 s;
        bwa titleTextView;
        p02 p02Var = this.v5;
        if (p02Var != null && p02Var.s() != null && this.f != null && this.r != null && (titleTextView = (s = this.v5.s()).getTitleTextView()) != null && (s.getSubtitleTextView() instanceof bwa)) {
            bwa bwaVar = (bwa) s.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (tjf.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (tjf.c(bwaVar, A2, rectF)) {
                    return ((rectF.top + bwaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
                i = nm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.J1;
            if (z && this.M1 == 2 && this.b0 != null) {
                this.f0.setAlpha(this.W1);
                this.f0.f(nm.M(74.0f) + this.a.getMeasuredWidth(), k2() - nm.M(74.0f));
                return;
            }
            if (z) {
                this.f0.setAlpha(this.W1);
            }
            float f = i2;
            float M = this.T1 + f + nm.M(74.0f);
            float min = Math.min(k2(), M - f);
            this.f0.f(M - min, min - nm.M(74.0f));
        }
    }

    @Override
    public final void y() {
        this.a.E0(0);
    }

    public final float y2(int i) {
        View subtitleTextView;
        bwa bwaVar;
        p02 p02Var = this.v5;
        if (p02Var != null && !(p02Var instanceof yv1) && p02Var.s() != null) {
            v92 s = this.v5.s();
            if (i == 0) {
                subtitleTextView = s.getTitleTextView();
                bwaVar = this.f;
            } else {
                subtitleTextView = s.getSubtitleTextView();
                bwaVar = this.r;
            }
            float textSize = bwaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof bwa) && textSize > 0.0f) {
                return ((bwa) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void y3() {
        k2d b2;
        if (this.h1 != 0 && !i2() && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && !(b2 instanceof t3d)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!nm.S1() && z) {
                    ex7 notificationCenter = getNotificationCenter();
                    int i = ex7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                yv1 yv1Var = new yv1(bundle);
                zz6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.q1();
                yv1Var.ka = document;
                yv1Var.la = false;
                presentFragment(yv1Var, z);
                if (nm.S1() && !this.M0) {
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
        p02 p02Var = this.v5;
        if (p02Var != null && ((!(p02Var instanceof yv1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            v92 s = this.v5.s();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.v5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (s != null) {
                    view2 = s.getTitleTextView();
                }
            } else if (i == 1) {
                if (s != null) {
                    view2 = s.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                View A2 = A2();
                RectF rectF = this.z6;
                if (tjf.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (tjf.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        dxb dxbVar = this.y2;
        if (dxbVar != null && dxbVar.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.y2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new yv1(bundle));
            }
        }
    }

    public final void z4(boolean z) {
        int i;
        h3d h3dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        dxb dxbVar = this.y2;
        if (!(dxbVar instanceof yxb) && (!((z2 = dxbVar instanceof exb)) || dxbVar.participants_count > 200 || dxbVar.participants == null)) {
            if (z2 && dxbVar.participants_count > 200) {
                this.F2 = dxbVar.online_count;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < this.y2.participants.participants.size()) {
            k2d b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (b2 != null && (h3dVar = b2.status) != null && ((h3dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
            if (b2 != null) {
                if (b2.bot) {
                    i = -110;
                } else if (b2.self) {
                    i = 50000 + currentTime;
                } else {
                    h3d h3dVar2 = b2.status;
                    if (h3dVar2 != null) {
                        i = h3dVar2.expires;
                    }
                }
                i2 = zt6.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = zt6.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new bp1(arrayList, (byte) 1))));
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (z && this.d != null && this.F4 > 0) {
            nm.a4(this.a);
        }
        if (this.R != null && this.V4 != -1) {
            if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
                this.R.o1(this.G2, this.y2);
            }
        }
    }

    @Override
    public final void L() {
    }

    @Override
    public final void c0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
