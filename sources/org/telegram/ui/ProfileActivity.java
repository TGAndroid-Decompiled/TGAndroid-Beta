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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ss7, dl3, ola, gr5, qka, gn6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = pm.M(16.0f);
    public View A0;
    public boolean A1;
    public ux8 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final lc5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public hw8 B5;
    public wf7 B6;
    public final Paint C0;
    public boolean C1;
    public lx8 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public wue D0;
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
    public tq5 F0;
    public bm6 F1;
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
    public iqb I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public cn J;
    public boolean J0;
    public boolean J1;
    public qlb J2;
    public int J3;
    public int J4;
    public SpannableStringBuilder J5;
    public boolean J6;
    public cn K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public SpannableStringBuilder K5;
    public d79 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public led L2;
    public int L3;
    public int L4;
    public k61[] L5;
    public final int[] L6;
    public n43 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public q71 M5;
    public float M6;
    public n43 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public by9 O;
    public boolean O0;
    public boolean O1;
    public tq5 O2;
    public int O3;
    public int O4;
    public k61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public xw8 Q;
    public boolean Q0;
    public boolean Q1;
    public rre Q2;
    public int Q3;
    public int Q4;
    public final je8 Q5;
    public float Q6;
    public dv8 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public r5b S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public woa T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public nla U;
    public woa U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public hx8 U6;
    public boolean V;
    public woa V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public ox8 V6;
    public lya W;
    public woa W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public wj5 W6;
    public ti8 X;
    public woa X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public hn0 X5;
    public int X6;
    public a79 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final ej4 Y5;
    public Boolean Y6;
    public a79 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public yi8[] Z5;
    public twb Z6;
    public fv8 a;
    public wj5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public rx8 a6;
    public int a7;
    public rb9 b;
    public ju5 b0;
    public ImageView b1;
    public k44 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public iv8 c;
    public o2a c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public ww8 d;
    public du8 d0;
    public x80 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public gx8 e;
    public bg7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final zn0 e6;
    public int e7;
    public ts1 f;
    public yz8 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public vv8 f6;
    public final f45 f7;
    public kx8 g0;
    public jx8 g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public AnimatorSet g6;
    public final en0 g7;
    public String h;
    public no h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public pc5 h5;
    public AnimatorSet h6;
    public wh0 h7;
    public ov8 i0;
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
    public rf5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public kpa k5;
    public final sv8 k6;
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
    public fn2 m7;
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
    public vze p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public wx8 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final rv8 q6;
    public pv8 r;
    public fc5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public d79 s;
    public yw8 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public String s5;
    public float s6;
    public nd0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public String t5;
    public float t6;
    public hr5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public jl3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public lz1 v5;
    public final float[] v6;
    public AnimatorSet w;
    public vze w0;
    public boolean w1;
    public gs0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public mz8 x0;
    public int x1;
    public iq0 x2;
    public int x3;
    public int x4;
    public cm x5;
    public qw8 x6;
    public Drawable y;
    public qv8 y0;
    public boolean y1;
    public lqb y2;
    public int y3;
    public int y4;
    public final sv8 y5;
    public float y6;
    public iz8 z0;
    public boolean z1;
    public t8d z2;
    public int z3;
    public int z4;
    public final yv8 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, nla nlaVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new lc5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new bm6();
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
        this.y5 = new sv8(this, (byte) 0);
        this.z5 = new yv8(this);
        if (oia.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new je8(this, (byte) 4);
        this.Y5 = new ej4(this, (byte) 27);
        this.d6 = 1.0f;
        this.e6 = new zn0(0, new eu8(this, (byte) 7), t43.h, 380L, true);
        this.k6 = new sv8(this, (byte) 1);
        this.q6 = new rv8(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        f45 f45Var = new f45();
        this.f7 = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.g7 = en0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = nlaVar;
        en0Var.g = new ed9(0, false);
    }

    public static float D2(kpa kpaVar) {
        return (kpaVar.getScaleY() * (kpaVar.getTextOffsetY() - kpaVar.getPivotY())) + kpaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        bf bfVar = new bf(3, null, activity);
        bfVar.m0 = false;
        bfVar.show();
        Utilities.e.b(new pv6(bfVar, z, activity, (byte) 17));
    }

    public static org.telegram.ui.ActionBar.a K1(ProfileActivity profileActivity) {
        return profileActivity.actionBar;
    }

    public static boolean L2(o82 o82Var) {
        if ((o82Var.getSubtitleTextView() instanceof kpa) && O2((kpa) o82Var.getSubtitleTextView())) {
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

    public static boolean O2(kpa kpaVar) {
        CharSequence text = kpaVar.getText();
        if (text != null && kpaVar.getMeasuredWidth() > 0 && kpaVar.getPaint().measureText(text.toString()) > (kpaVar.getMaxTextWidth() - kpaVar.getPaddingLeft()) - kpaVar.getPaddingRight()) {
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
            if (xrf.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                pm0.b(new xc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(woa woaVar, boolean z, boolean z2) {
        int i;
        if (qp8.B(woaVar)) {
            woaVar.Z(z, z2);
        } else if (woaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            woaVar.setVisibility(i);
        }
    }

    public static org.telegram.ui.ActionBar.a U0(ProfileActivity profileActivity) {
        return profileActivity.actionBar;
    }

    public static SpannableStringBuilder c2(String str, int i, wue wueVar) {
        int u0 = ave.u0(i, wueVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        wh4 wh4Var = new wh4(9);
        wh4Var.w = str;
        if (wh4Var.c != null) {
            wh4Var.c = null;
            wh4Var.a();
        }
        wh4Var.f = u0;
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, 0, spannableStringBuilder.length(), 0);
        wh4[] wh4VarArr = (wh4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wh4.class);
        if (wh4VarArr != null) {
            for (wh4 wh4Var2 : wh4VarArr) {
                wh4Var2.getClass();
                wh4Var2.f = ave.u0(i, wueVar);
                wh4Var2.r = i;
                wh4Var2.s = wueVar;
                wh4Var2.n = true;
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
        jl3 jl3Var = this.u5;
        if (jl3Var != null && jl3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.H();
    }

    public final void A3(boolean z) {
        onb onbVar;
        t8d t8dVar = this.z2;
        if (t8dVar != null && (onbVar = t8dVar.business_location) != null) {
            if (onbVar.geo_point != null && !z) {
                bw8 bw8Var = new bw8(3, (byte) 0);
                bw8Var.setResourceProvider(this.D0);
                fac facVar = new fac();
                facVar.local_id = -1;
                facVar.peer_id = getMessagesController().C1(a());
                mfc mfcVar = new mfc();
                onb onbVar2 = this.z2.business_location;
                mfcVar.geo = onbVar2.geo_point;
                mfcVar.address = onbVar2.address;
                facVar.media = mfcVar;
                bw8Var.Y0 = false;
                bw8Var.O0(new z77(zhf.w0, facVar, false, false));
                presentFragment(bw8Var);
                return;
            }
            boolean z2 = n21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        pv8 pv8Var = this.r;
        if (pv8Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (pv8Var.o(charSequence, !this.J1) && this.fragmentView != null) {
                k3(false);
            }
        }
    }

    public final float B2() {
        if (this.W != null) {
            return this.W.getVisibilityFactor() * pm.M(22.0f);
        }
        return 0.0f;
    }

    public final void B3(int i, s8d s8dVar, ksb ksbVar, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        wv8 wv8Var = new wv8(this, s8dVar.id, this.i1, jqbVar, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, s8dVar);
        wv8Var.b1 = new xv8(this, i, ksbVar, z, zArr);
        presentFragment(wv8Var);
    }

    public final void B4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B4(boolean):void");
    }

    public final int C2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && gd2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
            if (j3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return pm.M(f);
        }
        return pm.M(50.0f);
    }

    public final void C3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().M3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof wu1) {
                    finishFragment();
                    ((wu1) eVar).e0.S1(null, str, false, false);
                }
            }
        } else {
            jl3 jl3Var = new jl3(null);
            jl3Var.s2 = str;
            presentFragment(jl3Var);
        }
    }

    public final void C4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.C4():void");
    }

    @Override
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, k1cVar, k1cVar2, dbdVar, photoSize2, photoSize, d, str, (byte) 5));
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
        rb9 rb9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        rb9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.b0.setVisibility(i);
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        woa woaVar = this.W0;
        if (woaVar != null) {
            woaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        qv8 qv8Var2 = this.y0;
        if (qv8Var2 != null) {
            qv8Var2.setAlpha(1.0f);
        }
        iz8 iz8Var2 = this.z0;
        if (iz8Var2 != null) {
            iz8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        pv8 pv8Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        pv8Var.setAlpha(f);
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
            i = pm.m;
        } else {
            i = 0;
        }
        F3(Q1(), currentActionBarHeight + i);
    }

    public final void E4() {
        ImageView imageView;
        iqb iqbVar;
        if (this.n0 != null && (imageView = this.o0) != null) {
            if (this.O1 && (iqbVar = this.I2) != null && (iqbVar.flags2 & 2048) != 0) {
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
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    public final kpa F2() {
        lz1 lz1Var;
        kpa titleTextView;
        if (this.M1 != 2 && (lz1Var = this.v5) != null && lz1Var.r() != null && (titleTextView = this.v5.r().getTitleTextView()) != null) {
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
            V1 = c50.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            V1 = pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((pm.O(8.0f) + (pm.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (loa.w(f, 1.0f, currentActionBarHeight, i) - (pm.p * 21.0f))));
        this.i2 = (pm.M(7.0f) * f) + pm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(pm.p * 11.0f)) * f) + O + pm.M(24.0f);
    }

    public final void F4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.y0 != null || this.z0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = pm.m;
            } else {
                f = 0.0f;
            }
            int M = pm.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            qv8 qv8Var = this.y0;
            boolean z3 = false;
            if (qv8Var != null) {
                float x = vp1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - qv8Var.j0) <= 0.1f && Math.abs(menuPillLeft - qv8Var.k0) <= 0.1f && Math.abs(x - qv8Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                qv8Var.j0 = right;
                qv8Var.k0 = menuPillLeft;
                if (z) {
                    qv8Var.q0.f(true, menuPillLeft);
                }
                qv8Var.l0 = x;
                if (z2) {
                    qv8Var.invalidate();
                }
            }
            iz8 iz8Var = this.z0;
            if (iz8Var != null) {
                float x2 = vp1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - iz8Var.y) > 0.1f || Math.abs(menuPillLeft - iz8Var.H) > 0.1f || Math.abs(x2 - iz8Var.I) > 0.1f) {
                    z3 = true;
                }
                iz8Var.y = right;
                iz8Var.H = menuPillLeft;
                if (z) {
                    iz8Var.L.f(true, menuPillLeft);
                }
                iz8Var.I = x2;
                iz8Var.K = s2 + x2;
                if (z3) {
                    iz8Var.invalidate();
                }
            }
        }
    }

    public final n43 G2() {
        int i;
        float f;
        n43 n43Var = this.M;
        if (n43Var == null) {
            this.y = ave.O1.getConstantState().newDrawable().mutate();
            this.L = ave.P1.getConstantState().newDrawable().mutate();
            wf7 wf7Var = this.B6;
            if (wf7Var != null) {
                boolean o = wf7Var.o(ave.I.o());
                wf7 wf7Var2 = this.B6;
                if (o) {
                    i = wf7Var2.k();
                } else {
                    i = wf7Var2.i();
                }
                if (ave.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = ave.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = pm.U0(this.i6, 1.0f, a, ave.u0(ave.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(pm.U0(this.i6, 1.0f, -1, ave.u0(ave.X5, this.D0)), mode);
            }
            n43 n43Var2 = new n43(new in2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = n43Var2;
            return n43Var2;
        }
        return n43Var;
    }

    public final void G3() {
        fv8 fv8Var = this.a;
        if (fv8Var != null && this.c != null && fv8Var.getChildCount() > 0 && !this.H6) {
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
            ti8 ti8Var = this.X;
            if (ti8Var != null && (ti8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(en2.p(ave.u0(ave.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = pm.U0(f, 1.0f, ave.u0(ave.ii, this.D0), ave.u0(ave.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = ave.u0(ave.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = ave.u0(ave.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = ave.u0(ave.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            fn2 fn2Var = this.m7;
            if (fn2Var != null) {
                fn2Var.y = ave.u0(ave.fk, this.D0);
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
            qe4.g(e, true);
        }
    }

    public final boolean H2() {
        t8d t8dVar;
        qlb qlbVar;
        int i = 0;
        if (!this.v2 || (t8dVar = this.z2) == null || (qlbVar = t8dVar.bot_info) == null) {
            return false;
        }
        if (qlbVar.privacy_policy_url == null) {
            ArrayList<nlb> arrayList = qlbVar.commands;
            int size = arrayList.size();
            while (i < size) {
                nlb nlbVar = arrayList.get(i);
                i++;
                if ("privacy".equals(nlbVar.command)) {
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
                n86 n86Var = new n86(getParentActivity(), 2, 0.6f);
                n86Var.a = this.V4;
                n86Var.p = -this.a.getPaddingTop();
                this.c.v0(n86Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void H4() {
        boolean z;
        t8d t8dVar;
        if (this.b1 == null) {
            return;
        }
        if (this.H2 == null && (((t8dVar = this.z2) != null && t8dVar.ttl_period > 0) || (this.y2 != null && gd2.y(13, this.I2) && this.y2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        pm.Y3(this.b1, z, 0.8f, true, this.A5);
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
            pm.a3(getParentActivity(), this.classGuid);
            pm.l3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.setActive(!z);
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
        woa woaVar = this.W0;
        if (woaVar != null) {
            woaVar.setVisibility(i);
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
        ofFloat.addListener(new aw8(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            pm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t43.f);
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
        lqb lqbVar;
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
        d79 d79Var = this.s;
        if (d79Var != null && d79Var.getVisibility() != 8) {
            d79 d79Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = pm.m;
            } else {
                i2 = 0;
            }
            d79Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - pm.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (gd2.T(this.I2) && !this.I2.megagroup && (lqbVar = this.y2) != null && lqbVar.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    d79 d79Var3 = this.s;
                    if (z3) {
                        d79Var3.setTag(null);
                    } else {
                        d79Var3.setTag(0);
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
                        this.w.addListener(new rv8(this, (byte) 3));
                        this.w.start();
                    } else {
                        d79 d79Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        d79Var4.setScaleX(f);
                        d79 d79Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        d79Var5.setScaleY(f2);
                        d79 d79Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        d79Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - pm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = pm.m;
            } else {
                i = 0;
            }
            qv8Var.m0 = measuredWidth;
            qv8Var.o0 = z3;
            qv8Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            qv8Var.invalidate();
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = pm.m;
            }
            iz8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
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
        sja sjaVar;
        eka ekaVar;
        aa6 aa6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            jx8Var.a(this.B6, true);
        }
        pv8 pv8Var = this.r;
        if (pv8Var != null) {
            if (pv8Var.getTag() instanceof Integer) {
                u06 = ave.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = ave.u0(ave.v8, this.D0);
            }
            this.r.setTextColor(en2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        hx8 hx8Var = this.U6;
        float f = -0.1f;
        if (hx8Var != null) {
            hx8Var.a(en2.f(this.o2, ave.q1(0.5f, ave.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = ave.u0(ave.p8, this.D0);
            }
            aVar.L(en2.f(this.i6, u04, ave.u0(ave.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            wf7 wf7Var = this.B6;
            if (wf7Var != null) {
                u05 = 1090519039;
            } else if (wf7Var != null) {
                u05 = 553648127;
            } else {
                u05 = ave.u0(ave.Z7, this.D0);
            }
            aVar2.K(en2.f(this.i6, u05, ave.u0(ave.t8, this.D0)), false);
        }
        if (this.y != null) {
            wf7 wf7Var2 = this.B6;
            if (wf7Var2 != null) {
                int g = wf7Var2.g();
                boolean o = this.B6.o(ave.I.o());
                wf7 wf7Var3 = this.B6;
                if (o) {
                    i = wf7Var3.k();
                } else {
                    i = wf7Var3.i();
                }
                int f2 = en2.f(0.4f, g, i);
                if (!ave.I.o()) {
                    f = -0.08f;
                }
                u03 = ave.a(0.1f, f, f2);
            } else {
                u03 = ave.u0(ave.ii, this.D0);
            }
            this.y.setColorFilter(pm.U0(this.i6, 1.0f, u03, ave.u0(ave.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = ave.u0(ave.ji, this.D0);
            }
            this.L.setColorFilter(pm.U0(this.i6, 1.0f, u02, ave.u0(ave.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = ave.u0(ave.ei, this.D0);
            }
            ts1Var.setTextColor(en2.f(this.o2, en2.f(this.i6, u0, ave.u0(ave.xj, this.D0)), -1));
        }
        x80 x80Var = this.d1;
        if (x80Var != null && (aa6Var = (aa6) x80Var.e) != null) {
            aa6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = en2.f(this.W1, ave.u0(ave.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            yz8Var.setColor(this.B6);
        }
        pm.e0(this.a, new gu8(this, (byte) 3));
        dv8 dv8Var = this.R;
        if (dv8Var != null && (ekaVar = dv8Var.z0) != null) {
            ekaVar.updateColors();
        }
        dv8 dv8Var2 = this.R;
        if (dv8Var2 != null && (sjaVar = dv8Var2.O) != null) {
            sjaVar.p();
        }
        K4();
        j4();
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.f(true, true);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
    }

    public final boolean K2() {
        if (this.I2 != null) {
            return getMessagesController().q2(this.I2);
        }
        gg7 messagesController = getMessagesController();
        t8d t8dVar = this.z2;
        messagesController.getClass();
        return gg7.S2(t8dVar);
    }

    public final void K3() {
        du8 du8Var = this.d0;
        if (du8Var != null) {
            if (this.v1) {
                du8Var.I = (byte) 6;
            } else if (this.t1) {
                du8Var.I = (byte) 5;
            } else if (this.v2) {
                du8Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                du8Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (gd2.T(O0)) {
                    boolean n0 = gd2.n0(O0);
                    du8 du8Var2 = this.d0;
                    if (n0) {
                        du8Var2.I = (byte) 3;
                        return;
                    } else if (gd2.c0(O0)) {
                        du8Var2.I = (byte) 4;
                        return;
                    } else {
                        du8Var2.I = (byte) 1;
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
                int u0 = ave.u0(ave.gi, this.D0);
                int u02 = ave.u0(ave.hi, this.D0);
                int u03 = ave.u0(ave.fi, this.D0);
                if (this.B6 != null && ave.d1(u0)) {
                    u0 = ave.a(0.05f, -0.04f, this.B6.c(false));
                    wf7 wf7Var = this.B6;
                    if (wf7Var != null) {
                        int d = wf7Var.d(ave.I.o());
                        u02 = ave.z(ave.I.o(), ave.u0(ave.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                d79 d79Var = this.K6;
                d79 d79Var2 = this.s;
                int[] iArr = this.L6;
                if (d79Var != d79Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = d79Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    in2 in2Var = new in2(mutate, ave.g0(pm.M(56.0f), u0, u02), 0, 0);
                    int M = pm.M(56.0f);
                    int M2 = pm.M(56.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.s.setBackground(in2Var);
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
        rf5 rf5Var = this.k0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.R != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = pm.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = tla.i2;
            int A = zo6.A(6.666f, xh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = xh0.g(i) + currentActionBarHeight + A;
            this.m6 = g;
            this.R.p1(A, g, xh0.g(this.e7), this.e7 + this.c7);
            if (!this.P5) {
                currentActionBarHeight += pm.M(44.0f);
            }
            this.n6 = currentActionBarHeight;
            r4();
            U1();
        }
    }

    public final boolean M2(o82 o82Var) {
        String str;
        lz1 lz1Var = this.v5;
        if (((lz1Var instanceof wu1) && !((wu1) lz1Var).B4) || !(o82Var.getSubtitleTextView() instanceof kpa)) {
            return false;
        }
        CharSequence text = ((kpa) o82Var.getSubtitleTextView()).getText();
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
            int u0 = ave.u0(ave.m8, this.D0);
            int f = en2.f(0.5f, this.B6.m(ave.I.o()), this.B6.n(ave.I.o()));
            if (!ave.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return ave.a(-0.2f, 0.2f, ave.q1(0.7f, f));
                }
                return f;
            }
            boolean o = ave.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = ave.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return ave.z(o, u0, f, i, i2);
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
        rx8 rx8Var = this.a6;
        if (rx8Var != null) {
            rx8Var.c(f);
        }
        t4();
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            Float valueOf = Float.valueOf(this.i6);
            sv8 sv8Var = this.k6;
            sv8Var.getClass();
            sv8Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                ts1 ts1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = en2.f(this.o2, ave.u0(ave.ei, this.D0), -1);
                }
                ts1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = en2.f(this.o2, ave.u0(ave.p8, this.D0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void O3(lqb lqbVar) {
        boolean z;
        lqb lqbVar2;
        lqb lqbVar3;
        this.y2 = lqbVar;
        if (lqbVar != null) {
            long j = lqbVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.setChatInfo(this.y2);
        }
        fc5 fc5Var = this.r0;
        if (fc5Var != null && !this.t1) {
            fc5Var.setChatInfo(this.y2);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null && (lqbVar3 = this.y2) != null) {
            qv8Var.setStories(lqbVar3.stories);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = n21.a;
            if (!getMessagesController().S3() && (lqbVar2 = this.y2) != null && lqbVar2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.R(38, z);
            du8 du8Var = this.d0;
            if (du8Var != null) {
                du8Var.o(3, z);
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
                    i = pm.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - pm.M(21.0f));
                this.f2 = pm.V1(0.42f, this.r6[0], l);
                this.d2 = pm.V1(this.y6, this.r6[1], l);
                this.e2 = pm.V1(translationY, this.r6[2], l);
                this.g2 = pm.V1(this.r6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                lya lyaVar = this.W;
                if (lyaVar != null) {
                    lyaVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                qv8 qv8Var = this.y0;
                if (qv8Var != null) {
                    qv8Var.invalidate();
                }
                iz8 iz8Var = this.z0;
                if (iz8Var != null) {
                    iz8Var.r = pm.V1(0.0f, this.r6[4], f);
                    this.z0.s = pm.V1(0.0f, this.r6[5], l);
                    iz8 iz8Var2 = this.z0;
                    iz8Var2.w = true;
                    iz8Var2.invalidate();
                }
                hx8 hx8Var = this.U6;
                if (hx8Var != null) {
                    hx8Var.setAlpha((int) pm.V1(0.0f, this.r6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * pm.M(42.0f)) - pm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                float V1 = pm.V1(y2(0), this.r6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = pm.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (pm.p * 21.0f)))) + pm.M(1.3f);
                float O = pm.O(22.7f) + floor;
                this.i2 = pm.V1(floor, this.r6[8], l);
                this.k2 = pm.V1(O, this.r6[9], l);
                float M2 = (this.y6 - pm.M(109.0f)) + pm.M(48.0f);
                float V12 = pm.V1(z2(M2, 0, this.f), this.r6[12], l);
                float V13 = pm.V1(z2(M2 + this.D5, 1, this.r) - this.D5, this.r6[13], l);
                this.f.setTranslationX(V12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.D5 + V13);
                this.r.setTranslationY(this.k2);
                this.h2 = V12;
                this.j2 = V13;
                this.f.setScaleX(V1);
                this.f.setScaleY(V1);
                float V14 = pm.V1(y2(1), 1.0f, l);
                this.r.setScaleX(V14);
                this.r.setScaleY(V14);
                this.r.setTranslationY(((1.0f - l) * x2()) + this.k2);
                h4();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = pm.m;
                }
                n4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                l3((int) this.r6[10], l, true);
                du8 du8Var = this.d0;
                if (du8Var != null) {
                    du8Var.setAlpha(pm.V1(0.0f, this.r6[3], f));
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
                bg7 bg7Var = new bg7(this.currentAccount, a());
                this.e0 = bg7Var;
                t8d t8dVar = this.z2;
                if (t8dVar != null && (document = t8dVar.saved_music) != null) {
                    ArrayList arrayList = bg7Var.c;
                    arrayList.clear();
                    bg7Var.b();
                    arrayList.add(0, bg7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((z77) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((z77) this.e0.c.get(0));
            }
            showDialog(new e40(getParentActivity(), this.D0));
        }
    }

    public final void P3(twb twbVar) {
        twb twbVar2;
        if (this.c0 != null && (twbVar2 = this.Z6) != twbVar) {
            if (twbVar2 == null || twbVar == null || twbVar2.collectible_id != twbVar.collectible_id) {
                this.Z6 = twbVar;
                wj5 wj5Var = this.W6;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                if (twbVar != null && !TextUtils.isEmpty(twbVar.slug)) {
                    this.Y6 = null;
                    this.W6 = new wj5(getParentActivity(), 3);
                    this.X6 = ave.s(twbVar.center_color | (-16777216), ave.q1(0.5f, twbVar.pattern_color | (-16777216)));
                    this.W6.setPadding(pm.M(4.0f), 0, pm.M(4.0f), pm.M(2.0f));
                    this.W6.k(ave.q1(0.5f, twbVar.text_color | (-16777216)));
                    this.c0.addView(this.W6, g2i.c(24.0f, -1));
                    this.W6.x(9.33f);
                    wj5 wj5Var2 = this.W6;
                    Typeface o = pm.o();
                    wj5Var2.L.x(o);
                    wj5Var2.N.setTypeface(o);
                    this.W6.v(twbVar.title);
                    wj5 wj5Var3 = this.W6;
                    wj5Var3.d = -1L;
                    wj5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    wj5 wj5Var4 = this.W6;
                    wj5Var4.getClass();
                    wj5Var4.H = pm.O(4.0f);
                    wj5Var4.I = pm.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new tu8(this, twbVar.slug, (byte) 1));
                    if (this.T1 < pm.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    wj5 wj5Var5 = this.W6;
                    Objects.requireNonNull(wj5Var5);
                    pm.i3(new pi(wj5Var5, (byte) 7), 6000L);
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
                    if (gd2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new wu1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!i2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new wu1(bundle2), false);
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
                bg9.A0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                bf bfVar = new bf(3, this.D0, getParentActivity());
                bfVar.r(200L);
                gg7.w1(this.currentAccount).S1().j(a(), new i75(this, bfVar, (byte) 25), true, this.D0);
                return;
            case 13:
                n3(true);
                return;
            case 14:
                u3();
                return;
            case 15:
                s8d f3 = getUserConfig().f();
                if (f3 != null) {
                    wx5 K = wx5.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, rf6.M0(2131746031, null), new l96(this, (byte) 28), false);
                    K.b(2131232118, rf6.M0(2131746209, null), new bv8(f3, (byte) 0), false);
                    K.b(2131232131, rf6.M0(2131746151, null), new nza(this, (byte) 1), false);
                    K.o0 = true;
                    K.d0(f - pm.M(8.0f), this.d0.getMeasuredHeight() - pm.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new jfa(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof qkf) {
            this.i0.w(null, null, s);
        } else if (s instanceof tn) {
            tn tnVar = (tn) s;
            this.i0.w(null, null, tnVar);
            if (z) {
                tnVar.f(this.i0);
            }
        } else {
            tq5 D = this.r0.D(0);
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
            i = pm.m;
        } else {
            i = 0;
        }
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - pm.M(21.0f));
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

    public final void R2(Context context, long j, iub iubVar) {
        int i = this.currentAccount;
        if (iubVar == null) {
            mh1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            mh1.S0(context, i, iubVar, j, this.D0);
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
            gg7.w1(i).U(this.o5, j3);
        } else {
            gg7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        j31 j31Var = new j31(getParentActivity(), this.D0);
        j31Var.h(2131623982, new String[0]);
        j31Var.b.setText(rf6.M0(2131745935, null));
        j41.b0(this).b(j31Var, 1500).j();
    }

    @Override
    public final void T() {
        H3(false);
    }

    public final void T1() {
        rc9 rc9Var;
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
                    rc9Var = null;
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
                    fv8 fv8Var = this.a;
                    View I = fv8Var.I(view);
                    if (I != null) {
                        rc9Var = fv8Var.W(I);
                    }
                    rc9Var = (bb9) rc9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (rc9Var != null) {
                    i = rc9Var.b();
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
                    a = o3i.a((-top) / pm.M(12.0f), 0.0f, 1.0f);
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
                    bb9 bb9Var = (bb9) this.a.N(i4);
                    if (bb9Var != null && bb9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new ku8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(t43.f);
                    this.g6.addListener(new rv8(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    ws7.e().k(ws7.A4, Boolean.TRUE);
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

    public final void T2(bh2[] bh2VarArr) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.o5);
        tLMethod.id = this.n5;
        tLMethod.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mf1((byte) 6));
        bh2 bh2Var = bh2VarArr[0];
        if (bh2Var != null && bh2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        j41.b0(this).E(this.D0).j();
    }

    public final void T3(cm cmVar) {
        if (this.x5 == cmVar) {
            return;
        }
        this.x5 = cmVar;
        pm.e0(this.a, new gu8(this, (byte) 1));
    }

    public final void U1() {
        int i;
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            dv8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        s8d b2;
        ksb ksbVar;
        int M;
        int M2;
        ww8 ww8Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i >= this.q4 && i < this.r4) {
                oc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                agd agdVar = (agd) E0.h;
                if (agdVar != null && i2 < agdVar.keys.size()) {
                    String str = ((agd) E0.h).keys.get(i2).provider;
                    if (!TextUtils.equals(str, ((agd) E0.h).active_provider)) {
                        agd agdVar2 = (agd) E0.h;
                        if (agdVar2 != null) {
                            agdVar2.active_provider = str;
                            E0.i();
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.provider = str;
                        ConnectionsManager.getInstance(E0.a).sendRequestTyped(tLMethod, new mc((byte) 0), new nc(E0, (byte) 3));
                    }
                }
            } else if (i == this.s4) {
                w3();
            } else if (i == this.W3) {
                s8d b22 = getMessagesController().b2(Long.valueOf(this.h1));
                t8d t8dVar = this.z2;
                if (t8dVar != null && t8dVar.starref_program != null) {
                    long e = getUserConfig().e();
                    qu0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new qbf(this, context, e, (byte) 7));
                } else if (b22 != null && b22.bot_can_edit) {
                    presentFragment(new fc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().J(j, this.j1, z);
                j41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (ww8Var = this.d) != null) {
                    ww8Var.g(i3);
                }
            } else if (i == this.d4) {
                s8d b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                nu2 nu2Var = new nu2(bundle, this.D0);
                nu2Var.S = new zu8(this, b23);
                presentFragment(nu2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) sk.f0(getParentActivity(), rf6.M0(2131751431, null), rf6.M0(2131751515, null), rf6.M0(2131751514, null), rf6.M0(2131751521, null), new gu8(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = rf6.M0(2131745740, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131745761, null);
                iqb O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                bh2[] bh2VarArr = new bh2[1];
                if (O0 != null && gd2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    bh2 bh2Var = new bh2(1, this.D0, getParentActivity());
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackgroundDrawable(ave.L0(false));
                    bh2VarArr[0].e(rf6.M0(2131753681, null), "", true, false, false);
                    bh2 bh2Var2 = bh2VarArr[0];
                    if (rf6.a0) {
                        M = pm.M(16.0f);
                    } else {
                        M = pm.M(8.0f);
                    }
                    if (rf6.a0) {
                        M2 = pm.M(8.0f);
                    } else {
                        M2 = pm.M(16.0f);
                    }
                    bh2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(bh2VarArr[0], g2i.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(rf6.M0(2131745759, null), new ga8(this, bh2VarArr, (byte) 17));
                alertDialog$Builder.g(rf6.M0(2131752532, null), new h58((byte) 14));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    bwe.X(textView2, ave.k7, null);
                }
            } else if (i == this.C4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.B4) {
                showDialog(sk.S(getParentActivity(), this.H2, this.D0).a);
            } else if (i == this.R3) {
                r3(view, f, f2, false);
            } else if (i == this.W4) {
                getMessagesController().y5(null, this.h1);
                if (j41.a(this)) {
                    j41.d(this, false).j();
                }
            } else if (i == this.e4) {
                y3h.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                bg9.A0(a(), this);
            } else if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                lqb lqbVar = this.y2;
                if (!isEmpty) {
                    ksbVar = lqbVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue());
                } else {
                    ksbVar = lqbVar.participants.participants.get(i - this.F4);
                }
                n(ksbVar, false, false, view);
            } else if (i == this.H4) {
                v3();
            } else if (i == this.P3) {
                D3(f, f2, i, view);
            } else if (i == this.w4) {
                if (this.I2 != null) {
                    showDialog(new fp2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
                    showDialog(new fp2(this, b2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof ypb) {
                    vg6 vg6Var = new vg6(5);
                    vg6Var.p0 = -this.i1;
                    vg6Var.K0 = (ypb) this.y2.location;
                    presentFragment(vg6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                ig2 ig2Var = new ig2(bundle3);
                ig2Var.J0(this.y2);
                presentFragment(ig2Var);
            } else if (i == this.J4) {
                presentFragment(new wv0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                ig2 ig2Var2 = new ig2(bundle4);
                ig2Var2.J0(this.y2);
                presentFragment(ig2Var2);
            } else if (i == this.L4) {
                this.V0.performClick();
            } else if (i == this.M4) {
                presentFragment(new gu0(0, this.h1));
            } else if (i == this.N4) {
                presentFragment(new gu0(1, this.h1));
            } else if (i == this.O4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new t4b(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                ig2 ig2Var3 = new ig2(bundle6);
                ig2Var3.J0(this.y2);
                presentFragment(ig2Var3);
            } else if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                led ledVar = this.L2;
                privacySettingsActivity.d = ledVar;
                if (ledVar != null) {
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
                presentFragment(new ac6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(sk.R(this, this.D0));
            } else if (i == this.v3) {
                j4h.u(getParentActivity(), rf6.M0(2131743653, null));
            } else if (i == this.w3) {
                j4h.u(getParentActivity(), rf6.M0(2131746314, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                qe4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = rf6.M0(2131754073, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.X = M02;
                    bfVar2.V = rf6.M0(2131689472, null);
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), new eu8(this, (byte) 2));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new yf1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new x8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new n2b());
            } else if (i == this.k4) {
                presentFragment(new zoe());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                i15.c1(false, gl0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                gs0 gs0Var = this.w2;
                if (gs0Var != null) {
                    gs0Var.k(!gs0Var.f(), new as8(this, view, (byte) 10));
                }
            } else if (i == this.botPermissionBiometry) {
                iq0 iq0Var = this.x2;
                if (iq0Var != null) {
                    iq0Var.f = true;
                    iq0Var.e = !iq0Var.e;
                    iq0Var.i();
                    ((rre) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                rre rreVar = (rre) view;
                rreVar.setChecked(!rreVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = getMessagesController().s1(this.h1);
                boolean d = rreVar.d();
                tLMethod2.enabled = d;
                t8d t8dVar2 = this.z2;
                if (t8dVar2 != null) {
                    t8dVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod2, new pa7(this, r1, (byte) 16));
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
                    presentFragment(new wu1(bundle7));
                }
            } else if (i == this.Y2) {
                ox8 ox8Var = this.V6;
                if ((ox8Var == null || !ox8Var.a()) && !f2(i, view)) {
                    bse bseVar = (bse) view;
                    if (bseVar.d.getDrawable() != null) {
                        t3(bseVar.getImageView());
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

    @Override
    public final void V(boolean z, boolean z2) {
        rf5 rf5Var = this.k0;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(0.0f);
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
            pv8 pv8Var = this.r;
            if (pv8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = pv8Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > zhf.h(this.currentAccount).n ? 1 : (this.h1 == zhf.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == zhf.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = pm.M(28.0f) * this.M6;
            pv8 pv8Var2 = this.r;
            if (pv8Var2 != null) {
                pv8Var2.setTranslationX(u2(this.Q6, this.S6));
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
        hx8 hx8Var = this.U6;
        if (hx8Var != null) {
            hx8Var.e = 1.0f - f;
            hx8Var.invalidateSelf();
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
        SharedPreferences g1 = gg7.g1();
        if (!pm.S1()) {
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

    public final void W1() {
        boolean z;
        lya lyaVar = this.W;
        if (lyaVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            lyaVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        c41 h;
        if (this.N2 == null) {
            int i = 0;
            if (this.t1 && !getMessagesController().R3()) {
                ArrayList m = getMessagesController().m4.m(this.i1);
                if (m != null) {
                    fyb fybVar = null;
                    while (fybVar == null) {
                        if (i < m.size()) {
                            fyb fybVar2 = (fyb) m.get(i);
                            if (fybVar2 != null && fybVar2.id == this.j1) {
                                fybVar = fybVar2;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                    long j = fybVar.icon_emoji_id;
                    if (j != 0 && (e = en.e(this.currentAccount, j)) != null && (h = j41.b0(this).h(e, 1, new gu8(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(t8d t8dVar, ux8 ux8Var, lx8 lx8Var) {
        boolean z;
        this.z2 = t8dVar;
        lya lyaVar = this.W;
        if (lyaVar != null) {
            lyaVar.set(t8dVar.stars_rating);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setStories(this.z2.stories);
        }
        iz8 iz8Var = this.z0;
        if (iz8Var != null) {
            iz8Var.c();
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setHasStories(j3());
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.setUserInfo(this.z2);
        }
        ux8 ux8Var2 = this.A2;
        if (ux8Var2 == null) {
            this.A2 = ux8Var;
        } else {
            ux8Var = ux8Var2;
        }
        if (ux8Var == null) {
            ux8Var = new ux8(this.currentAccount);
            this.A2 = ux8Var;
        }
        l96 l96Var = new l96(this, (byte) 25);
        if (ux8Var.c) {
            l96Var.run();
        } else {
            ux8Var.h.add(l96Var);
        }
        this.A2.b(this.z2);
        lx8 lx8Var2 = this.C2;
        if (lx8Var2 == null) {
            this.C2 = lx8Var;
        } else {
            lx8Var = lx8Var2;
        }
        boolean z2 = true;
        if (lx8Var == null) {
            lx8Var = lx8.c(this.currentAccount, this.z2, lx8Var);
            this.C2 = lx8Var;
            if (lx8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (lx8Var != null) {
            l96 l96Var2 = new l96(this, (byte) 20);
            if (lx8Var.b) {
                l96Var2.run();
            } else {
                lx8Var.h.add(l96Var2);
            }
        }
        woa woaVar = this.W0;
        if (woaVar != null) {
            nrc R2 = getMessagesController().R2(this.h1);
            if (R2 != null && !(R2 instanceof orc)) {
                z2 = false;
            }
            woaVar.R(20, z2);
            boolean H2 = H2();
            woa woaVar2 = this.W0;
            if (H2) {
                woaVar2.T(44);
            } else {
                woaVar2.u(44);
            }
        }
    }

    @Override
    public final void X() {
        nla nlaVar;
        dv8 dv8Var = this.R;
        if (dv8Var != null && (nlaVar = this.U) != null) {
            dv8Var.setNewMediaCounts(nlaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        g0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void X1(int i) {
        boolean A0 = tla.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            k61[] k61VarArr = this.L5;
            if (i > 0) {
                k61VarArr[0].i(rf6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                k61VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && gg7.w1(this.currentAccount).p5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(rf6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(jxb jxbVar, TLObject tLObject, String str) {
        boolean z;
        dbd z2;
        if (jxbVar == null) {
            s8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().n4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 800, false, null, false);
            if (jsdVar.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = le4.z(1000, jsdVar.photo.video_sizes);
            }
            ?? tLObject2 = new TLObject();
            b2.photo = tLObject2;
            tLObject2.photo_id = jsdVar.photo.id;
            if (y != null) {
                tLObject2.photo_small = y.location;
            }
            if (y2 != null) {
                tLObject2.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                le4.I(this.currentAccount);
                File M = le4.M(y, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String l = loa.l(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.m(this.currentAccount, 1, b2));
            }
            if (z2 != null && str != null) {
                le4.I(this.currentAccount);
                new File(str).renameTo(le4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                le4.I(this.currentAccount);
                File M2 = le4.M(y2, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            t8d c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = jsdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
        }
        if (!pm.S1() && !this.r2 && this.i0.getImageReceiver().D() && !pm.E1()) {
            z = true;
        } else {
            z = false;
        }
        this.s2 = z;
        this.M2 = null;
        this.N2 = null;
        fc5 fc5Var = this.r0;
        fc5Var.L0 = true;
        fc5Var.O0 = this.O2;
        fc5Var.u1 = null;
        fc5Var.v1 = null;
        fc5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(gg7.A5));
        getNotificationCenter().k(ws7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void X3(View view, float f) {
        boolean z;
        int i;
        if (this.s2) {
            if (this.t2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = pm.m;
                } else {
                    i = 0;
                }
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, t43.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), t43.h);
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
                this.a.C0(0, (int) (this.T1 - k2()), t43.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, t43.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, t43.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), t43.h);
        }
    }

    public final void Y1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Y1(boolean):void");
    }

    public final void Y2(k1c k1cVar, k1c k1cVar2, dbd dbdVar, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.n(tq5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                ww8 ww8Var = this.d;
                if (ww8Var != null) {
                    ww8Var.f();
                }
                k3(true);
            }
            fc5 fc5Var = this.r0;
            tq5 e = tq5.e(this.N2);
            this.O2 = e;
            fc5Var.A(e, tq5.e(this.M2));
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
            if (k1cVar != null) {
                tLMethod.file = k1cVar;
                tLMethod.flags |= 1;
            }
            if (k1cVar2 != null) {
                tLMethod.video = k1cVar2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (dbdVar != null) {
                tLMethod.video_emoji_markup = dbdVar;
                tLMethod.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(tLMethod, new pa7(this, str, (byte) 17));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        yi8[] yi8VarArr;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new rx8(this.glassEngine, baseSimpleGlass);
        hn0 m = u3h.m(this.D0);
        boolean z = this.P5;
        if (z) {
            dv8 dv8Var = this.R;
            en0 en0Var = this.a6.g;
            ml3 ml3Var = dv8Var.G0;
            eka ekaVar = dv8Var.z0;
            if (ekaVar != null) {
                cn0 c = en0Var.c(ekaVar, m, false);
                c.s(pm.M(18.0f));
                c.r(pm.M(6.666f));
                ekaVar.setBlurredBackground(c);
                ekaVar.invalidate();
                if (ml3Var != null) {
                    cn0 c2 = en0Var.c(ml3Var, m, false);
                    c2.s(pm.M(24.0f));
                    c2.r(pm.M(7.0f));
                    ml3Var.setBlurredBackground(c2);
                    ml3Var.invalidate();
                }
                dv8Var.P1 = en0Var;
                dv8Var.Q1 = m;
                sja sjaVar = dv8Var.O;
                if (sjaVar != null) {
                    sjaVar.k(en0Var, m);
                }
            }
        }
        if (z && (yi8VarArr = this.Z5) != null) {
            for (yi8 yi8Var : yi8VarArr) {
                cn0 c3 = this.a6.g.c(yi8Var, m, false);
                c3.r(pm.M(8.0f));
                c3.s(pm.M(22.0f));
                yi8Var.setBackground(c3);
            }
        }
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            rx8 rx8Var = this.a6;
            int i = jx8Var.L;
            boolean z2 = jx8Var.c;
            if (rx8Var.j != i || rx8Var.k != z2) {
                rx8Var.j = i;
                rx8Var.k = z2;
                rx8Var.b();
            }
        }
        this.a6.c(this.b6);
        du8 du8Var = this.d0;
        if (du8Var != null) {
            du8Var.setGlassFactory(this.a6.c);
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            yz8Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        poa poaVar = this.simpleActionBar;
        rx8 rx8Var2 = this.a6;
        en0 en0Var2 = rx8Var2.e;
        h45 h45Var = rx8Var2.f;
        poaVar.E0 = en0Var2;
        poaVar.F0 = h45Var;
        poaVar.setBackground(null);
        this.X5 = u3h.m(this.D0);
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
        hw8 hw8Var = this.B5;
        hw8Var.addView(this.S5, hw8Var.indexOfChild(this.c0), g2i.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new l96(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new x80(context, this.W0.getPopupLayout().getSwipeBack(), new ev8(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = ave.u0(ave.h6, this.D0);
            x80 x80Var = this.d1;
            aa6 aa6Var = (aa6) x80Var.e;
            if (aa6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) rf6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) pm.P2(rf6.M0(2131753801, null), u0, new mz(x80Var, (byte) 9)));
                aa6Var.setText(spannableStringBuilder);
            }
        }
        t8d t8dVar = this.z2;
        if (t8dVar == null) {
            lqb lqbVar = this.y2;
            if (lqbVar != null) {
                i = lqbVar.ttl_period;
            } else {
                i = 0;
            }
        } else {
            i = t8dVar.ttl_period;
        }
        vze a = vze.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, rf6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, t8d t8dVar, elb elbVar, jxb jxbVar) {
        String str;
        if (loa.d(flb.boolTrue, tLObject)) {
            c41 Q = j41.b0(this).Q(2131623990, 36, rf6.M0(2131746389, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = t8dVar.flags2;
        if (elbVar == null) {
            t8dVar.flags2 = i & (-33);
        } else {
            t8dVar.flags2 = i | 32;
        }
        t8dVar.birthday = elbVar;
        getMessagesStorage().r2(t8dVar, false);
        if (jxbVar != null && (str = jxbVar.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = rf6.M0(2131746385, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131746386, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        os2.v(null, 2131743292, j41.b0(this), 2131624012, 36);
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
            rf5 rf5Var = this.k0;
            if (z) {
                rf5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(rf5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new aw8(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        rf5 rf5Var2 = this.k0;
        if (z) {
            rf5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        rf5Var2.setAlpha(0.0f);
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
            ox8 ox8Var = this.V6;
            if (ox8Var != null) {
                ox8Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            ox8 ox8Var2 = new ox8(this, this.C2);
            this.V6 = ox8Var2;
            ((FrameLayout) this.fragmentView).addView(ox8Var2, g2i.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, jxb jxbVar) {
        boolean z2;
        zArr[0] = false;
        if (jxbVar == null || !"INVITE_REQUEST_SENT".equals(jxbVar.text)) {
            return true;
        }
        gg7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (gd2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = wz5.s1;
        wz5.z0(parentActivity, this, j41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            ww8 ww8Var = this.d;
            if (ww8Var != null) {
                ww8Var.f();
            }
        }
        if (eVar instanceof wu1) {
            ((wu1) eVar).nc(false, true);
        }
        return false;
    }

    public final void a4() {
        boolean z;
        sy0 sy0Var;
        fy0 fy0Var;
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
        final t8d t8dVar = this.z2;
        if (t8dVar != null && t8dVar.stars_rating != null) {
            sy0 j2 = qp8.j(getParentActivity(), false, 1, null);
            fy0 fy0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != zhf.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(t8dVar.stars_rating);
            limitPreviewView.setTranslationY(-pm.M(14.0f));
            linearLayout.addView(limitPreviewView, g2i.t(-1, -2, 17, 0, 20, 0, 10));
            byte b = 8;
            if (t8dVar.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, g2i.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                TextView[] textViewArr = new aa6[2];
                int i4 = 0;
                while (true) {
                    i2 = i3;
                    if (i4 >= i3) {
                        break;
                    }
                    kk kkVar = new kk(parentActivity, null, b);
                    textViewArr[i4] = kkVar;
                    kkVar.setGravity(17);
                    textViewArr[i4].setTextSize(1, 12.0f);
                    bwe.X(textViewArr[i4], ave.s6, null);
                    bwe.G(textViewArr[i4], ave.Rc, null);
                    frameLayout.addView(textViewArr[i4], g2i.e(-1, -1, 119));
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
                final i87 i87Var = new i87(textViewArr, (byte) 21);
                if (a() == zhf.h(this.currentAccount).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long j3 = t8dVar.stars_rating.stars;
                dyc dycVar = t8dVar.stars_my_pending_rating;
                fy0Var = fy0Var2;
                if (dycVar != null) {
                    j = dycVar.stars - j3;
                } else {
                    j = 0;
                }
                long j4 = (-j3) - j;
                int max = Math.max(1, (t8dVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
                long j5 = t8dVar.stars_my_pending_rating.stars;
                long j6 = t8dVar.stars_rating.stars;
                long j7 = j5 - j6;
                if ((j6 >= 0 || z2) && (!z2 || j4 <= 0)) {
                    charSequence = " ";
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = rf6.H(',', "StarRatingFuture", max);
                    String H2 = rf6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[0] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i2] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append(charSequence);
                    sy0Var = j2;
                    spannableStringBuilder.append((CharSequence) pm.I2(pm.S2(rf6.M0(2131744604, null), -1, i2, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            i87 i87Var2 = i87Var;
                            t8d t8dVar2 = t8dVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                    i87Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                    i87Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    c = 0;
                    textViewArr[0].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r4;
                            i87 i87Var2 = i87Var;
                            t8d t8dVar2 = t8dVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                    i87Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                    i87Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    textViewArr[0].setText(spannableStringBuilder);
                } else {
                    boolean z3 = z2;
                    bwe.X(textViewArr[0], ave.k7, null);
                    if (!z3) {
                        charSequence = " ";
                        textViewArr[0].setText(pm.X2(rf6.a0(null, null, 2131744590, nth.k(zhf.w0, a()))));
                        sy0Var = j2;
                    } else {
                        textViewArr[0].setText(pm.X2(rf6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                        sy0Var = j2;
                        charSequence = " ";
                    }
                    c = 0;
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = rf6.H(',', "StarRatingFuturePreview1", max);
                String H4 = rf6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[c] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append(charSequence);
                spannableStringBuilder2.append((CharSequence) pm.I2(pm.S2(rf6.M0(2131744603, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        i87 i87Var2 = i87Var;
                        t8d t8dVar2 = t8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                i87Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                i87Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                textViewArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r4;
                        i87 i87Var2 = i87Var;
                        t8d t8dVar2 = t8dVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_rating, t8dVar2.stars_my_pending_rating);
                                i87Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(t8dVar2.stars_my_pending_rating, t8dVar2.stars_rating);
                                i87Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                textViewArr[1].setText(spannableStringBuilder2);
            } else {
                sy0Var = j2;
                fy0Var = fy0Var2;
            }
            TextView textView4 = new TextView(parentActivity);
            textView4.setTypeface(pm.o());
            textView4.setGravity(17);
            textView4.setText(rf6.M0(2131744585, null));
            textView4.setTextSize(1, 20.0f);
            int i5 = ave.A6;
            bwe.X(textView4, i5, this.D0);
            linearLayout.addView(textView4, g2i.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView5 = new TextView(parentActivity);
            textView5.setGravity(17);
            if (t8dVar.id == zhf.h(this.currentAccount).e()) {
                textView5.setText(pm.X2(rf6.M0(2131744586, null)));
                i = 1;
            } else {
                i = 1;
                dd8.p(null, null, 2131744616, new Object[]{nth.k(zhf.w0, a())}, textView5);
            }
            textView5.setTextSize(i, 14.0f);
            bwe.X(textView5, i5, this.D0);
            linearLayout.addView(textView5, g2i.t(-1, -2, 17, 20, 0, 20, 12));
            hq8 hq8Var = new hq8(parentActivity, this.D0);
            hq8Var.a.l(rf6.M0(2131744584, null), false);
            String M0 = rf6.M0(2131744619, null);
            int i6 = ave.xi;
            hq8Var.b.setText(rf6.V(null, null, 2131744615, c2(M0, i6, this.D0)));
            hq8Var.d.setVisibility(8);
            ImageView imageView = hq8Var.c;
            imageView.setImageResource(2131231840);
            wue wueVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            bwe.s(imageView, i5, wueVar, mode);
            linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hq8 hq8Var2 = new hq8(parentActivity, this.D0);
            hq8Var2.a.l(rf6.M0(2131744583, null), false);
            hq8Var2.b.setText(rf6.V(null, null, 2131744614, c2(rf6.M0(2131744619, null), i6, this.D0)));
            hq8Var2.d.setVisibility(8);
            ImageView imageView2 = hq8Var2.c;
            imageView2.setImageResource(2131231904);
            bwe.s(imageView2, i5, this.D0, mode);
            linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hq8 hq8Var3 = new hq8(parentActivity, this.D0);
            hq8Var3.a.l(rf6.M0(2131744582, null), false);
            String M02 = rf6.M0(2131744617, null);
            if (ave.I.o()) {
                u0 = en2.f(0.25f, ave.u0(ave.g6, this.D0), -16777216);
            } else {
                u0 = ave.u0(ave.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            wh4 wh4Var = new wh4(9);
            wh4Var.w = M02;
            if (wh4Var.c != null) {
                wh4Var.c = null;
                wh4Var.a();
            }
            wh4Var.f = u0;
            wh4Var.n = false;
            spannableStringBuilder3.setSpan(wh4Var, 0, spannableStringBuilder3.length(), 0);
            hq8Var3.b.setText(rf6.V(null, null, 2131744613, spannableStringBuilder3));
            hq8Var3.d.setVisibility(8);
            ImageView imageView3 = hq8Var3.c;
            imageView3.setImageResource(2131231888);
            bwe.s(imageView3, i5, this.D0, mode);
            linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            k61 k61Var = new k61(this.D0, parentActivity, true);
            k61Var.setOnClickListener(new s00(fy0Var, (byte) 1));
            k61Var.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
            linearLayout.addView(k61Var, g2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            sy0 sy0Var2 = sy0Var;
            sy0Var2.Q = linearLayout;
            sy0Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.di));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.b8));
        hashSet.add(Integer.valueOf(ave.ki));
        hashSet.add(Integer.valueOf(ave.ei));
        hashSet.add(Integer.valueOf(ave.ad));
        hashSet.add(Integer.valueOf(ave.Z7));
    }

    public final void b2(Context context) {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            pm.F2(poaVar);
        }
        zv8 zv8Var = new zv8(this, context, this.D0);
        this.simpleActionBar = zv8Var;
        zv8Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new qh0(this, (byte) 5));
        boolean z = this.M0;
        poa poaVar2 = this.simpleActionBar;
        if (z) {
            poaVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(rf6.M0(2131746031, null));
        } else {
            poaVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 8));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(s8d s8dVar, String str, boolean z, boolean z2) {
        sqe.c(getParentActivity(), this.currentAccount, a(), s8dVar, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        h5a[] h5aVarArr = new h5a[1];
        Rect rect = pm.Q;
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            Drawable rightDrawable = ts1Var.getRightDrawable();
            ts1 ts1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ts1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ts1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.c0.getHeight() - rect.centerY())) - pm.M(i3);
        Point point = pm.q;
        int min = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = o3i.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        uv8 uv8Var = new uv8(this, this, parentActivity, valueOf, i2, this.D0, i3, h5aVarArr);
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            uv8Var.setExpireDateHint(nth.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            uv8Var.setSelected(l2);
        } else {
            cn cnVar = this.J;
            if (cnVar != null) {
                Drawable drawable = cnVar.f[0];
                if (drawable instanceof en) {
                    l = Long.valueOf(((en) drawable).h());
                    uv8Var.setSelected(l);
                }
            }
            l = null;
            uv8Var.setSelected(l);
        }
        uv8Var.setSaveState(3);
        uv8Var.x(this.J, this.f);
        vv8 vv8Var = new vv8(this, uv8Var);
        this.f6 = vv8Var;
        h5aVarArr[0] = vv8Var;
        int[] iArr = new int[2];
        ts1 ts1Var3 = this.f;
        if (ts1Var3 != null) {
            ts1Var3.getLocationOnScreen(iArr);
        }
        h5aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        h5aVarArr[0].a();
    }

    public final void c3() {
        gg7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        dv8 dv8Var = this.R;
        eka ekaVar = dv8Var.z0;
        if (dv8Var.k1 != null && ekaVar != null) {
            boolean q0 = dv8Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = ekaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                lqc a0 = tla.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(pm.M(69.0f)).setDuration(180L).setInterpolator(t43.h).withEndAction(new l96(this, (byte) 18)).start();
        j41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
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
        fo5 fo5Var;
        fo5 fo5Var2;
        LaunchActivity launchActivity;
        uu1 uu1Var;
        e14 e14Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wu1) && (uu1Var = ((wu1) lastFragment).Na) != null && (e14Var = uu1Var.f) != null && (e14Var == null || e14Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        t30 t30Var = new t30(this, context, this.D0, (byte) 6);
        boolean z = true;
        t30Var.setForceSkipTouches(true);
        t30Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = ave.u0(ave.Z7, this.D0);
        }
        t30Var.K(u0, false);
        int i = ave.p8;
        t30Var.L(ave.u0(i, this.D0), false);
        t30Var.L(ave.u0(i, this.D0), true);
        t30Var.setCastShadows(false);
        t30Var.setAddToContainer(false);
        t30Var.setClipContent(true);
        if (!this.M0 && (((fo5Var = this.parentLayout) == null || !((ActionBarLayout) fo5Var).b) && ((pm.S1() || this.inBubbleMode) && (!pm.S1() || this.inBubbleMode || (fo5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || fo5Var2 != launchActivity.u0)))) {
            z = false;
        }
        t30Var.setOccupyStatusBar(z);
        if (this.M0) {
            t30Var.setBackButtonDrawable(new ze0(false));
            t30Var.getBackButton().setTranslationX(pm.M(2.0f));
            t30Var.e.setContentDescription(rf6.M0(2131746031, null));
            t30Var.e.setImageResource(2131232516);
            t30Var.e.setColorFilter(ave.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            t30Var.e.setOnClickListener(new ju8(this, (byte) 5));
            return t30Var;
        }
        t30Var.setBackButtonDrawable(new ze0(false));
        t30Var.getBackButton().setTranslationX(pm.M(2.0f));
        ImageView backButton = t30Var.getBackButton();
        backButton.setOnLongClickListener(new u0(this, backButton, (byte) 8));
        return t30Var;
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList;
        int i;
        t8d t8dVar;
        lqb lqbVar;
        int i2;
        ?? r12;
        TLRPC.Document document;
        int i3;
        Object obj;
        wue wueVar;
        int i4;
        ?? r5;
        int i5;
        int i6;
        t8d t8dVar2;
        float f;
        rsb rsbVar;
        uu1 uu1Var;
        e14 e14Var;
        ave.V(context);
        ?? r0 = 0;
        ave.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof wu1) && (uu1Var = ((wu1) lastFragment).Na) != null && (e14Var = uu1Var.f) != null && (e14Var == null || e14Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new fw8(this, context));
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new hw8(this, context);
        en0 en0Var = this.g7;
        en0Var.e(new xrf(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new k61[2];
            this.Z5 = new yi8[2];
            int i7 = 0;
            for (int i8 = 2; i7 < i8; i8 = 2) {
                yi8[] yi8VarArr = this.Z5;
                yi8 yi8Var = new yi8(context);
                yi8VarArr[i7] = yi8Var;
                cn0 b = getBaseSimpleGlass().c.b(yi8Var, new vm0(ave.X5, this.D0));
                b.r(pm.M(8.0f));
                b.s(pm.M(22.0f));
                yi8Var.setBackground(b);
                this.I5[i7] = new FrameLayout(context);
                this.L5[i7] = new k61(context, this.D0);
                this.L5[i7].setRoundRadius(pm.M(19.0f));
                this.L5[i7].setUseWrapContent(true);
                this.L5[i7].setPadding(pm.M(16.0f), r0, pm.M(16.0f), r0);
                if (i7 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new fn2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) rf6.L0(2131744227));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new fn2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) rf6.L0(2131744222));
                    this.L5[i7].h(this.J5, r0);
                } else {
                    this.L5[i7].h(rf6.L0(2131743900), r0);
                }
                yi8Var.setOnClickListener(new v0(this, i7, (byte) 21));
                u8i.b(yi8Var, 0.02f, 1.2f);
                this.L5[i7].setStateListAnimator(null);
                yi8Var.addView(this.L5[i7], g2i.e(-2, -1, 17));
                this.I5[i7].addView(yi8Var, g2i.e(-2, 60, 1));
                this.H5.addView(this.I5[i7], g2i.e(-1, -1, 87));
                if (i7 == 1 || !getMessagesController().p5()) {
                    M3(this.I5[i7], 1.0f);
                }
                i7++;
                r0 = 0;
            }
        }
        lqb lqbVar2 = this.y2;
        if (lqbVar2 != null && (rsbVar = lqbVar2.participants) != null && rsbVar.participants.size() > 5) {
            arrayList = this.G2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        if (this.A1) {
            i = 6;
        } else if (this.w1 && (((t8dVar = this.z2) != null && t8dVar.stargifts_count > 0) || ((lqbVar = this.y2) != null && lqbVar.stargifts_count > 0))) {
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
        nla nlaVar = this.U;
        t8d t8dVar3 = this.z2;
        if (t8dVar3 != null) {
            i2 = t8dVar3.common_chats_count;
        } else {
            i2 = 0;
        }
        dv8 dv8Var2 = new dv8(this, context, j2, nlaVar, i2, this.G2, this.y2, t8dVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = dv8Var2;
        dv8Var2.setLayoutParams(new dc9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new yz8(context);
            kx8 kx8Var = new kx8(context);
            this.g0 = kx8Var;
            this.f0.setTrailingView(kx8Var);
            rx8 rx8Var = this.a6;
            if (rx8Var != null) {
                this.f0.setGlassFactory(rx8Var.c);
            }
            this.g0.setOnClickListener(new ju8(this, (byte) 3));
            this.f0.setColor(this.B6);
            t8d t8dVar4 = this.z2;
            if (t8dVar4 != null && (document = t8dVar4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new ju8(this, (byte) 4));
            this.d0 = new du8(context, pm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new eu8(this, (byte) 4));
        }
        voa E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && uv2.r(this.currentAccount).v(7) == null) {
            uv2.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            woa a = E.a(32, 2131232517);
            a.N();
            a.L(new n30(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(rf6.L0(2131745288));
            this.X0.setSearchFieldHint(rf6.L0(2131745288));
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
        woa a2 = E.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(rf6.L0(2131743024));
        if (this.i1 != 0) {
            this.T0 = E.a(15, 2131232448);
            boolean W = gd2.W(this.I2);
            woa woaVar = this.T0;
            if (W) {
                woaVar.setContentDescription(rf6.L0(2131742855));
            } else {
                woaVar.setContentDescription(rf6.L0(2131742714));
            }
        } else {
            woa a3 = E.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(rf6.L0(2131752577));
        }
        if (this.v1) {
            woa a4 = E.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(rf6.L0(2131751258));
        } else {
            woa a5 = E.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(rf6.L0(2131751258));
        }
        woa a6 = E.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new ev8(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        bwe.s(imageView, ave.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        pm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, g2i.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(rf6.L0(2131754834));
        this.W0.M(en0Var, u3h.h(this.resourceProvider));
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
        this.d = new ww8(this, context);
        this.e = new gx8(this, context);
        nd0 nd0Var = new nd0();
        this.t0 = nd0Var;
        nd0Var.p = 2.3809524f;
        nd0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        hw8 hw8Var = (hw8) this.fragmentView;
        this.B5 = hw8Var;
        hw8Var.setClipChildren(r12);
        fv8 fv8Var = new fv8(this, context, this.D0);
        this.a = fv8Var;
        fv8Var.setLegacySections(r12);
        this.a.z1();
        fv8 fv8Var2 = this.a;
        fv8Var2.getClass();
        fv8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        iqf iqfVar = new iqf(this.a, (ViewGroup) this.fragmentView, new dg5(this, (byte) 1));
        iqfVar.h = true;
        hv8 hv8Var = new hv8(this);
        this.a.setItemAnimator(hv8Var);
        hv8Var.e = (short) 320;
        hv8Var.d = (short) 320;
        hv8Var.c = (short) 320;
        hv8Var.m = r12;
        hv8Var.C = r12;
        t43 t43Var = t43.h;
        hv8Var.o(t43Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        iv8 iv8Var = new iv8(this);
        this.c = iv8Var;
        iv8Var.i1(1);
        iv8 iv8Var2 = this.c;
        iv8Var2.r = r12;
        this.a.setLayoutManager(iv8Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, g2i.e(-1, -1, 51));
        this.a.setOnItemClickListener(new wt0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new kv8(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            T();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            rb9 rb9Var = new rb9(context);
            this.b = rb9Var;
            rb9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new l86(1, r12));
            bwe.H(this.b, ave.Y7, this.D0);
            this.b.setAdapter(this.e);
            wueVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            bwe.h(ave.X5, this.D0, this.b);
            frameLayout.addView(this.b, g2i.e(-1, -1, 51));
            this.b.setOnItemClickListener(new si4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new eu8(this, (byte) 5));
            this.b.setOnScrollListener(new lv8(this, r12));
            this.b.x1(1, true);
            r5b r5bVar = new r5b(context);
            this.S = r5bVar;
            r5bVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            wueVar = null;
        }
        if (this.H1 != 0) {
            i4 = i3;
            iqb O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.channel = gg7.k1(O0);
                tLMethod.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(tLMethod, new qu8(this, (byte) 4));
            }
            yi8 yi8Var2 = new yi8(context, (byte) 3);
            yi8Var2.setWillNotDraw(r12);
            yi8Var2.setPadding(r12, r12, r12, pm.n);
            frameLayout.addView(yi8Var2, g2i.a(-1.0f, (pm.n / pm.p) + 51.0f, 83));
            yi8Var2.setOnClickListener(new su8(this, O0, r12));
            TextView textView = new TextView(context);
            bwe.X(textView, ave.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(pm.o());
            textView.setText(rf6.L0(2131753682));
            yi8Var2.addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, pm.M(48.0f));
            this.a.setBottomGlowOffset(pm.M(48.0f));
        } else {
            i4 = i3;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        jx8 jx8Var = new jx8(this, context);
        this.g1 = jx8Var;
        jx8Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(ave.U6));
        frameLayout.addView(this.g1);
        no noVar = new no(context);
        this.h0 = noVar;
        noVar.setPivotX(pm.M(30.0f));
        this.h0.setPivotY(pm.M(30.0f));
        this.b0 = new ju5((byte) 19, context, this);
        this.c0 = new o2a((byte) 26, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(pm.M(11.0f));
        pm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, g2i.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        mz8 mz8Var = new mz8(context);
        this.x0 = mz8Var;
        mz8Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, g2i.e(100, 100, 51));
        this.c0.addView(this.x0, g2i.c(-1.0f, -1));
        ?? iw8Var = new iw8(context);
        this.i0 = iw8Var;
        iw8Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, g2i.c(-1.0f, -1));
        this.i0.setOnClickListener(new ju8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new lu(this, (byte) 12));
        rf5 rf5Var = new rf5(this, context);
        this.k0 = rf5Var;
        rf5Var.setSize(pm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, g2i.c(-1.0f, -1));
        ImageView imageView2 = new ImageView(context);
        this.l0 = imageView2;
        imageView2.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(5.0f), pm.M(5.0f));
        ImageView imageView3 = this.l0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        this.l0.setAlpha(0.0f);
        this.l0.setScaleX(0.85f);
        this.l0.setScaleY(0.85f);
        ImageView imageView4 = this.l0;
        vze vzeVar = new vze(context, wueVar);
        this.p0 = vzeVar;
        imageView4.setImageDrawable(vzeVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, g2i.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new om0());
        frameLayout.addView(this.m0, g2i.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        bwe.s(this.n0, ave.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, g2i.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, g2i.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        fc5 fc5Var = this.r0;
        if (fc5Var != null) {
            fc5Var.K();
        }
        wx8 wx8Var = this.q0;
        if (wx8Var != null) {
            wx8Var.c();
        }
        this.Q = new xw8(this, context);
        wx8 wx8Var2 = new wx8(context);
        this.q0 = wx8Var2;
        wx8Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        fv8 fv8Var3 = this.a;
        ov8 ov8Var = this.i0;
        getClassGuid();
        this.r0 = new fc5(this, context, j4, aVar, fv8Var3, ov8Var, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (t8dVar2 = this.z2) != null) {
            if (t8dVar2.profile_photo == null) {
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
        this.c0.addView(this.q0, g2i.c(138.0f, -1));
        this.c0.addView(this.Q);
        du8 du8Var = this.d0;
        if (du8Var != null) {
            this.c0.addView(du8Var, g2i.c(-1.0f, -1));
        }
        yz8 yz8Var = this.f0;
        if (yz8Var != null) {
            this.c0.addView(yz8Var, g2i.c(-1.0f, -1));
            this.c0.addView(this.g0, g2i.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        yw8 yw8Var = new yw8(this, context);
        this.s0 = yw8Var;
        this.c0.addView(yw8Var, g2i.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        ts1 ts1Var = new ts1((byte) 3, context, this);
        this.f = ts1Var;
        ts1Var.setTextColor(getThemedColor(ave.ei));
        this.f.setPadding(r12, pm.M(6.0f), r12, pm.M(4.0f));
        this.f.setTextSizePx(pm.M(17.5f));
        this.f.setGravity(3);
        this.f.setTypeface(pm.o());
        this.f.setLeftDrawableTopPadding(-pm.M(1.3f));
        this.f.setPivotX(0.0f);
        this.f.setPivotY(0.0f);
        this.f.setScrollNonFitText(true);
        this.f.setFocusable(true);
        this.f.setEllipsizeByGradient(true);
        this.c0.addView(this.f, g2i.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        pv8 pv8Var = new pv8(this, context);
        this.r = pv8Var;
        pv8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(ave.v8), null));
        this.r.setTextSizePx(pm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(pm.M(8.0f));
        this.r.setPivotY(pm.M(8.0f));
        this.r.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, g2i.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        lya lyaVar = new lya(context);
        this.W = lyaVar;
        lyaVar.setLayoutParams(g2i.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new eu8(this, (byte) 8));
        this.W.setOnClickListener(new ju8(this, (byte) 11));
        t8d t8dVar5 = this.z2;
        if (t8dVar5 != null) {
            this.W.set(t8dVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new qv8(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        t8d t8dVar6 = this.z2;
        if (t8dVar6 != null) {
            this.y0.setStories(t8dVar6.stories);
        } else {
            lqb lqbVar3 = this.y2;
            if (lqbVar3 != null) {
                this.y0.setStories(lqbVar3.stories);
            }
        }
        ov8 ov8Var2 = this.i0;
        if (ov8Var2 != null) {
            ov8Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, g2i.c(-1.0f, -1));
        iz8 iz8Var = new iz8(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = iz8Var;
        iz8Var.setBubbles(this.P5);
        this.z0.setClubColor(new av8(this, r12));
        this.z0.setLensBackground(new eu8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, g2i.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            o2a o2aVar = this.c0;
            r5 = 1;
            o2aVar.addView(frontLayer, o2aVar.indexOfChild(this.x0) + 1, g2i.c(-1.0f, -1));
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
                this.Y = new a79(2131623965, pm.M(56.0f), pm.M(56.0f), false, null);
                this.Z = new a79(2131623965, pm.M(42.0f), pm.M(42.0f), false, null);
                du8 du8Var2 = this.d0;
                if (du8Var2 != null) {
                    du8Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    du8 du8Var3 = this.d0;
                    if (du8Var3.J) {
                        du8Var3.J = r12;
                        du8Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(rf6.L0(2131754901));
                    this.s.setPadding(pm.M(2.0f), r12, r12, pm.M(2.0f));
                }
            } else {
                du8 du8Var4 = this.d0;
                if (du8Var4 != 0) {
                    du8Var4.o(r12, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(rf6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(rf6.L0(2131742964));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, g2i.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new ju8(this, r12));
        k3(r12);
        if (i4 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new lv8(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new ku8(this, r12));
        this.n2.setInterpolator(t43Var);
        this.n2.addListener(new rv8(this, r12));
        C4();
        g0();
        wj5 wj5Var = new wj5(getContext(), 3);
        wj5Var.r(r5);
        wj5Var.h = pm.M(310.0f);
        wj5Var.d = 2300L;
        wj5Var.a0 = r5;
        wj5Var.e = r5;
        wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        wj5Var.y0 = pm.M(4.0f);
        this.a0 = wj5Var;
        wj5Var.setPadding(pm.M(8.0f), r12, pm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, g2i.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        pc5 pc5Var = new pc5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = pc5Var;
        pc5Var.E = new tv8(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(ave.c6));
        H4();
        ti8 ti8Var = new ti8((byte) 2, context, this);
        this.X = ti8Var;
        int i9 = ave.X5;
        ti8Var.setForeground(new ColorDrawable(en2.p(getThemedColor(i9), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new ju8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, g2i.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i5 = 87;
            this.B5.addView(this.H5, g2i.e(-1, 60, 87));
        } else {
            i5 = 87;
        }
        du8 du8Var5 = this.d0;
        if (du8Var5 != null && du8Var5.k()) {
            this.S0 = new ImageView(context);
            this.S0.setScaleType(scaleType);
            this.S0.setImageResource(2131230915);
            this.S0.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(pm.M(48.0f), org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            if (this.actionBar.getOccupyStatusBar()) {
                i6 = pm.m;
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
        bwe.h(i9, this.D0, frameLayout2);
        View view = new View(context);
        bwe.h(ave.X6, this.D0, view);
        this.N5.addView(view, g2i.d(-1, 1.0f / pm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new k61(context, this.D0);
        this.O5.h(rf6.L0(2131745475), r12);
        this.N5.addView(this.O5, g2i.d(-1, 48.0f, 119, 10.0f, (1.0f / pm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new ju8(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(pm.M(69.0f));
        this.B5.addView(this.N5, g2i.e(-1, -2, i5));
        this.h7 = new wh0(this, iqfVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        eu8 eu8Var = new eu8(this, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view2, eu8Var);
        return this.fragmentView;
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
        ofFloat.addUpdateListener(new ku8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new rv8(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(s8d s8dVar) {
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
            if (!this.r2 && !pm.S1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = pm.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    ww8 ww8Var = this.d;
                    if (i3 >= ww8Var.e.R2) {
                        break;
                    }
                    rc9 a = ww8Var.a(null, ww8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                fv8 fv8Var = this.a;
                fv8Var.setPadding(0, fv8Var.getPaddingTop(), 0, max);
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
        this.P.m(this.l1, s8dVar, 8);
    }

    public final void d4() {
        int u0;
        int u02;
        if (!this.t2) {
            pv8 pv8Var = this.r;
            if (pv8Var != null) {
                Object tag = pv8Var.getTag();
                boolean z = tag instanceof Integer;
                pv8 pv8Var2 = this.r;
                if (z) {
                    pv8Var2.setTextColor(N1(ave.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    pv8Var2.setTextColor(N1(ave.u0(ave.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = ave.u0(ave.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            by9 by9Var = this.O;
            if (by9Var != null) {
                by9Var.b(ave.u0(ave.b8, this.D0));
            }
            ts1 ts1Var = this.f;
            if (ts1Var != null) {
                ts1Var.setTextColor(ave.u0(ave.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = ave.u0(ave.p8, this.D0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = ave.u0(ave.Z7, this.D0);
                }
                aVar2.K(u0, false);
            }
        }
        j4();
        J4();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksb ksbVar;
        ww8 ww8Var;
        boolean z;
        fo5 fo5Var;
        Object[] objArr2;
        lqb lqbVar;
        s8d b2;
        lqb lqbVar2;
        lqb lqbVar3;
        boolean z2;
        iqb iqbVar;
        Object[] objArr3;
        fv8 fv8Var;
        fv8 fv8Var2;
        bb9 bb9Var;
        if (i != ws7.K5 && i != ws7.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = gg7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (fv8Var2 = this.a) != null && (bb9Var = (bb9) fv8Var2.O(this.K3, false)) != null) {
                        this.d.t(bb9Var, this.K3);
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
                    if (objArr3 != null && (fv8Var = this.a) != null) {
                        int childCount = fv8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof whf) {
                                ((whf) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == ws7.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (iqbVar = this.I2) != null && iqbVar.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != ws7.N && i != ws7.d1) {
                if (i == ws7.c0) {
                    if (this.m1) {
                        pm.h3(new as8(this, objArr, (byte) 15));
                    }
                } else if (i == ws7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        k44 k44Var = this.b2;
                        if (k44Var != null) {
                            k44Var.j();
                        }
                    }
                } else if (i == ws7.i0) {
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
                } else if (i == ws7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        iqb iqbVar2 = this.I2;
                        if (longValue == iqbVar2.id && gd2.w(14, iqbVar2)) {
                            lqb P0 = gg7.w1(this.currentAccount).P0(l2.longValue());
                            if (P0 != null) {
                                lqb lqbVar4 = this.y2;
                                if (lqbVar4 != null) {
                                    P0.participants = lqbVar4.participants;
                                }
                                this.y2 = P0;
                            }
                            dv8 dv8Var = this.R;
                            if (dv8Var != null) {
                                dv8Var.setChatInfo(this.y2);
                            }
                            lqb lqbVar5 = this.y2;
                            if (lqbVar5 != null) {
                                c2c c2cVar = lqbVar5.call;
                                boolean z6 = this.s1;
                                if (c2cVar != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            qv8 qv8Var = this.y0;
                            if (qv8Var != null && (lqbVar3 = this.y2) != null) {
                                qv8Var.setStories(lqbVar3.stories);
                            }
                            iz8 iz8Var = this.z0;
                            if (iz8Var != null) {
                                iz8Var.c();
                            }
                            ov8 ov8Var = this.i0;
                            if (ov8Var != null) {
                                ov8Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = n21.a;
                                z3 = (getMessagesController().S3() || (lqbVar2 = this.y2) == null || !lqbVar2.stargifts_available) ? false : false;
                                this.W0.R(38, z3);
                                du8 du8Var = this.d0;
                                if (du8Var != null) {
                                    du8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == ws7.V) {
                    lqb lqbVar6 = (lqb) objArr[0];
                    if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && lqbVar6.id == b2.linked_community_id) {
                        w4(true, false);
                    }
                    iqb iqbVar3 = this.I2;
                    if (iqbVar3 != null && lqbVar6.id == iqbVar3.linked_community_id) {
                        w4(true, false);
                    }
                    if (lqbVar6.id == this.i1) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        lqb lqbVar7 = this.y2;
                        if ((lqbVar7 instanceof mqb) && lqbVar6.participants == null) {
                            lqbVar6.participants = lqbVar7.participants;
                        }
                        if (lqbVar7 == null && (lqbVar6 instanceof mqb)) {
                            objArr2 = 1;
                        } else {
                            objArr2 = null;
                        }
                        this.y2 = lqbVar6;
                        if (this.p1 == 0) {
                            long j = lqbVar6.migrated_from_chat_id;
                            if (j != 0) {
                                this.p1 = -j;
                                getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                            }
                        }
                        h2();
                        fc5 fc5Var = this.r0;
                        if (fc5Var != null && !this.t1) {
                            fc5Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                        if (O0 != null) {
                            this.I2 = O0;
                            Y1(true);
                        }
                        k44 k44Var2 = this.b2;
                        if (k44Var2 != null) {
                            k44Var2.j();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        qv8 qv8Var2 = this.y0;
                        if (qv8Var2 != null && (lqbVar = this.y2) != null) {
                            qv8Var2.setStories(lqbVar.stories);
                        }
                        iz8 iz8Var2 = this.z0;
                        if (iz8Var2 != null) {
                            iz8Var2.c();
                        }
                        ov8 ov8Var2 = this.i0;
                        if (ov8Var2 != null) {
                            ov8Var2.setHasStories(j3());
                        }
                        dv8 dv8Var2 = this.R;
                        if (dv8Var2 != null) {
                            dv8Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == ws7.s) {
                    removeSelfFromStack(true);
                } else if (i == ws7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (fo5Var = this.parentLayout) != null && fo5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == ws7.F0) {
                    qlb qlbVar = (qlb) objArr[0];
                    if (qlbVar.user_id == this.h1) {
                        this.J2 = qlbVar;
                        w4(false, false);
                    }
                } else if (i == ws7.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        t8d t8dVar = (t8d) objArr[1];
                        this.z2 = t8dVar;
                        lya lyaVar = this.W;
                        if (lyaVar != null) {
                            lyaVar.set(t8dVar.stars_rating);
                        }
                        qv8 qv8Var3 = this.y0;
                        if (qv8Var3 != null) {
                            qv8Var3.setStories(this.z2.stories);
                        }
                        iz8 iz8Var3 = this.z0;
                        if (iz8Var3 != null) {
                            iz8Var3.c();
                        }
                        ov8 ov8Var3 = this.i0;
                        if (ov8Var3 != null) {
                            ov8Var3.setHasStories(j3());
                        }
                        dv8 dv8Var3 = this.R;
                        if (dv8Var3 != null) {
                            dv8Var3.setUserInfo(this.z2);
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
                            dv8 dv8Var4 = this.R;
                            if (dv8Var4 != null) {
                                dv8Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                g0();
                                nla nlaVar = this.U;
                                if (nlaVar == null || nlaVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            ux8 ux8Var = new ux8(this.currentAccount);
                            this.A2 = ux8Var;
                            l96 l96Var = new l96(this, (byte) 19);
                            if (ux8Var.c) {
                                l96Var.run();
                            } else {
                                ux8Var.h.add(l96Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            lx8 lx8Var = this.C2;
                            lx8 c = lx8.c(this.currentAccount, this.z2, lx8Var);
                            this.C2 = c;
                            if (c != lx8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                l96 l96Var2 = new l96(this, (byte) 20);
                                if (c.b) {
                                    l96Var2.run();
                                } else {
                                    c.h.add(l96Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            woa woaVar = this.W0;
                            if (H2) {
                                woaVar.T(44);
                            } else {
                                woaVar.u(44);
                            }
                            t8d t8dVar2 = this.z2;
                            if (!t8dVar2.noforwards_my_enabled && !t8dVar2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.R(46, z4);
                            this.W0.R(47, !z4);
                        }
                    }
                } else if (i != ws7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                z77 z77Var = (z77) arrayList.get(i7);
                                if (this.H2 != null) {
                                    gac gacVar = z77Var.k.action;
                                    if ((gacVar instanceof TLRPC.TL_messageEncryptedAction) && (gacVar.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (ww8Var = this.d) != null) {
                                        ww8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == ws7.r4) {
                        fv8 fv8Var3 = this.a;
                        if (fv8Var3 != null) {
                            fv8Var3.n1();
                        }
                    } else if (i == ws7.G4) {
                        w4(false, false);
                    } else if (i == ws7.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        ww8 ww8Var2 = this.d;
                        if (ww8Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                ww8Var2.f();
                            }
                        }
                    } else if (i == ws7.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == ws7.F1) {
                        gx8 gx8Var = this.e;
                        if (gx8Var != null) {
                            gx8Var.c = gx8.I(this);
                            this.e.w.clear();
                            this.e.K();
                            gx8 gx8Var2 = this.e;
                            gx8Var2.J(gx8Var2.H);
                        }
                    } else if (i == ws7.e0) {
                        B4(false);
                    } else if (i != ws7.E5 && i != ws7.O5) {
                        if (i == ws7.o3) {
                            woa woaVar2 = this.W0;
                            if (woaVar2 != null) {
                                nrc R2 = getMessagesController().R2(this.h1);
                                if (R2 != null && !(R2 instanceof orc)) {
                                    z3 = false;
                                }
                                woaVar2.R(20, z3);
                            }
                            i4();
                        } else if (i == ws7.o5) {
                            i4();
                        } else if (i == ws7.E3) {
                            w4(false, false);
                        } else if (i == ws7.I3) {
                            w4(false, false);
                        } else if (i == ws7.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == ws7.J3) {
                            w4(false, false);
                        } else if (i == ws7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                fo5 fo5Var2 = this.parentLayout;
                                if (fo5Var2 != null && fo5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == ws7.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                g0();
                                ww8 ww8Var3 = this.d;
                                if (ww8Var3 != null) {
                                    ww8Var3.f();
                                }
                            }
                        } else if (i == ws7.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    g0();
                                    ww8 ww8Var4 = this.d;
                                    if (ww8Var4 != null) {
                                        ww8Var4.f();
                                    }
                                    pm.h3(new l96(this, (byte) 21));
                                    return;
                                }
                                dv8 dv8Var5 = this.R;
                                if (dv8Var5 != null) {
                                    dv8Var5.T1(true);
                                }
                            }
                        } else if (i == ws7.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                t8d c2 = getMessagesController().c2(this.h1);
                                if (c2 != null) {
                                    this.z2 = c2;
                                }
                                C4();
                                g0();
                                fv8 fv8Var4 = this.a;
                                if (fv8Var4 != null && fv8Var4.g0()) {
                                    this.a.post(new l96(this, (byte) 22));
                                    return;
                                }
                                ww8 ww8Var5 = this.d;
                                if (ww8Var5 != null) {
                                    ww8Var5.f();
                                }
                            }
                        } else if (i == ws7.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            iqb iqbVar4 = this.I2;
                            if (iqbVar4 != null && iqbVar4.id == longValue4) {
                                String str = (String) objArr[2];
                                bm6 bm6Var = this.F1;
                                if (bm6Var != null && (ksbVar = (ksb) bm6Var.f(longValue5)) != null) {
                                    gkb.a(ksbVar, longValue5, str);
                                }
                                TLRPC.ChannelParticipant channelParticipant = this.K2;
                                if (channelParticipant != null && channelParticipant.user_id == longValue5) {
                                    channelParticipant.rank = str;
                                }
                                while (true) {
                                    ArrayList arrayList2 = this.c5;
                                    if (i3 < arrayList2.size()) {
                                        gkb.a((ksb) arrayList2.get(i3), longValue5, str);
                                        i3++;
                                    } else {
                                        pm.a4(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        ov8 ov8Var4 = this.i0;
                        if (ov8Var4 != null) {
                            ov8Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, this.o2));
                        }
                        qv8 qv8Var4 = this.y0;
                        if (qv8Var4 != null) {
                            t8d t8dVar3 = this.z2;
                            if (t8dVar3 != null) {
                                qv8Var4.setStories(t8dVar3.stories);
                                return;
                            }
                            lqb lqbVar8 = this.y2;
                            if (lqbVar8 != null) {
                                qv8Var4.setStories(lqbVar8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (gd2.R(gg7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
            getMessagesController().S1().j(a(), new un0((byte) 22), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        hr5 hr5Var = this.u0;
        if (hr5Var != null && hr5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        hr5 hr5Var = this.u0;
        if ((hr5Var == null || dialog != hr5Var.c) && super.dismissDialogOnPause(dialog)) {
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

    public final void e2(int i, View view) {
        boolean z;
        wx5 K = wx5.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, rf6.M0(2131751690, null), new l96(this, (byte) 5), z);
        K.b(2131232131, rf6.M0(2131751258, null), new l96(this, (byte) 6), false);
        K.b(2131232123, rf6.M0(2131745852, null), new uh7(this, i, (byte) 11), true);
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
        qv8 qv8Var = this.y0;
        if (qv8Var != null) {
            qv8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        pv8 pv8Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        pv8Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            woa woaVar = this.X0;
            if (woaVar.J.getWidth() != 0 && !woaVar.e.isFocused()) {
                woaVar.e.requestFocus();
                pm.J3(woaVar.e);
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
        woa woaVar2 = this.W0;
        if (woaVar2 != null) {
            woaVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        woa woaVar3 = this.W0;
        if (woaVar3 != null) {
            woaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        ju5 ju5Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = pm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            du8 du8Var = this.d0;
            boolean z = this.J1;
            du8Var.e = z;
            if (z && this.M1 == 2 && (ju5Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * ju5Var.getHeight());
                this.d0.setAlpha(this.W1);
                du8 du8Var2 = this.d0;
                du8Var2.x = pm.M(74.0f);
                du8Var2.setTranslationY(this.a.getMeasuredWidth());
                du8Var2.invalidate();
            } else {
                du8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - pm.M(f);
                float min = Math.min(pm.M(74.0f), M - f2);
                du8 du8Var3 = this.d0;
                du8Var3.x = min;
                du8Var3.setTranslationY(M - min);
                du8Var3.invalidate();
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
    public final rb9 f() {
        return this.a;
    }

    public final boolean f2(final int i, View view) {
        s8d f;
        String str;
        onb onbVar;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final t8d t8dVar = this.z2;
            if (t8dVar == null) {
                t8dVar = getMessagesController().c2(f.id);
            }
            if (t8dVar != null) {
                String M0 = rf6.M0(2131751690, null);
                String M02 = rf6.M0(2131743607, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = xz7.t0(this.currentAccount, f, t8dVar.business_work_hours);
                        M0 = rf6.M0(2131746196, null);
                        M02 = rf6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = t8dVar.business_location.address;
                        M0 = rf6.M0(2131746191, null);
                        M02 = rf6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = iif.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = rf6.M0(2131746209, null);
                        M02 = rf6.M0(2131743078, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = rf6.M0(2131746827, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.k0(this.z2.birthday);
                        M02 = rf6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = t8dVar.about;
                    if (i == this.a3) {
                        M02 = rf6.M0(2131753675, null);
                    }
                }
                wx5 K = wx5.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (onbVar = t8dVar.business_location) != null) {
                    if (onbVar.geo_point != null) {
                        K.b(2131232435, rf6.M0(2131746187, null), new l96(this, (byte) 8), false);
                    }
                    K.b(2131232228, rf6.M0(2131746189, null), new l96(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new ky7(this, str, M02, (byte) 26), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, rf6.M0(2131746195, null), new l96(this, (byte) 11), false);
                    K.b(2131232123, rf6.M0(2131746194, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131752706, null);
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                        @Override
                                        public final void q(bf bfVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131752638, null);
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() {
                                        @Override
                                        public final void q(bf bfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, rf6.M0(2131746190, null), new l96(this, (byte) 12), false);
                    K.b(2131232123, rf6.M0(2131746188, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final t8d t8dVar2 = t8dVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = rf6.M0(2131752705, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M03;
                                    bfVar.X = rf6.M0(2131752706, null);
                                    alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                        @Override
                                        public final void q(bf bfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = rf6.M0(2131752637, null);
                                    bf bfVar2 = alertDialog$Builder2.a;
                                    bfVar2.V = M04;
                                    bfVar2.X = rf6.M0(2131752638, null);
                                    alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() {
                                        @Override
                                        public final void q(bf bfVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            t8d t8dVar3 = t8dVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    t8dVar3.business_work_hours = null;
                                                    t8dVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    t8dVar3.business_location = null;
                                                    t8dVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                    profileActivity.showDialog(bfVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, rf6.M0(2131746151, null), new l96(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, rf6.M0(2131746177, null), new l96(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, rf6.M0(2131746256, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final t8d t8dVar2 = t8dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = rf6.M0(2131753671, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M03;
                                        bfVar.X = rf6.M0(2131753672, null);
                                        alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar2, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = rf6.M0(2131746213, null);
                                        bf bfVar2 = alertDialog$Builder2.a;
                                        bfVar2.V = M04;
                                        bfVar2.X = rf6.M0(2131746214, null);
                                        alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar22, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, rf6.M0(2131745852, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final t8d t8dVar2 = t8dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = rf6.M0(2131753671, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M03;
                                        bfVar.X = rf6.M0(2131753672, null);
                                        alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar22, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = rf6.M0(2131746213, null);
                                        bf bfVar2 = alertDialog$Builder2.a;
                                        bfVar2.V = M04;
                                        bfVar2.X = rf6.M0(2131746214, null);
                                        alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar22, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        iqb O0 = getMessagesController().O0(Long.valueOf(t8dVar.personal_channel_id));
                        if (O0 != null && gd2.K(false, O0) != null) {
                            K.b(2131232118, rf6.M0(2131746212, null), new as8(this, O0, (byte) 11), false);
                        }
                        K.b(2131232131, rf6.M0(2131746215, null), new l96(this, (byte) 9), false);
                        K.b(2131232123, rf6.M0(2131745852, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final t8d t8dVar2 = t8dVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((sy0) sk.l(profileActivity.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), t8dVar2.birthday, new i75(profileActivity, t8dVar2, (byte) 24), new l96(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = rf6.M0(2131753671, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M03;
                                        bfVar.X = rf6.M0(2131753672, null);
                                        alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar22, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = rf6.M0(2131746213, null);
                                        bf bfVar2 = alertDialog$Builder2.a;
                                        bfVar2.V = M04;
                                        bfVar2.X = rf6.M0(2131746214, null);
                                        alertDialog$Builder2.j(rf6.M0(2131745852, null), new te() {
                                            @Override
                                            public final void q(bf bfVar22, int i2) {
                                                byte b2 = r3;
                                                t8d t8dVar3 = t8dVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        t8dVar3.personal_channel_id = 0L;
                                                        t8dVar3.personal_channel_message = 0;
                                                        t8dVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new qu8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        t8dVar3.birthday = null;
                                                        t8dVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new qu8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().r2(t8dVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                        profileActivity.showDialog(bfVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, rf6.M0(2131746208, null), new l96(this, (byte) 14), false);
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
        a97.b(getParentActivity(), this.currentAccount, a(), true, null, new l96(this, (byte) 23), this.D0);
    }

    public final void f4() {
        int i;
        if (this.c1 != null && this.d1 != null) {
            t8d t8dVar = this.z2;
            if (t8dVar == null && this.y2 == null) {
                i = 0;
            } else if (t8dVar != null) {
                i = t8dVar.ttl_period;
            } else {
                i = this.y2.ttl_period;
            }
            this.w0.b(i);
            this.d1.L(i);
        }
    }

    @Override
    public final iqb g() {
        return this.I2;
    }

    @Override
    public final void g0() {
        int i;
        String str;
        int size;
        int i2;
        dv8 dv8Var = this.R;
        if (dv8Var != null && this.r != null) {
            int closestTab = dv8Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(rf6.M0(2131744932, null));
                    } else {
                        U3(rf6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(rf6.G(i2, "Photos", new Object[0]) + ", " + rf6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(rf6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(rf6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(rf6.M0(2131750749, null));
                } else {
                    U3(rf6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(rf6.M0(2131742932, null));
                } else {
                    U3(rf6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(rf6.M0(2131744934, null));
                } else {
                    U3(rf6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(rf6.M0(2131747920, null));
                } else {
                    U3(rf6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(rf6.M0(2131754875, null));
                } else {
                    U3(rf6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(rf6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !tla.A0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(rf6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    hf7 N0 = gg7.w1(this.currentAccount).N0(a());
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
                    U3(rf6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    px9 J1 = getMessagesController().J1();
                    long a = a();
                    ArrayList arrayList = J1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            ox9 ox9Var = (ox9) arrayList.get(i10);
                            if (ox9Var.a == a) {
                                i = ox9Var.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(rf6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    sja sjaVar = this.R.O;
                    if (sjaVar != null) {
                        i3 = sjaVar.getGiftsCount();
                    }
                    U3(rf6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(rf6.M0(2131744926, null));
                    } else {
                        U3(rf6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                dv8 dv8Var2 = this.R;
                if (z) {
                    U3(dv8Var2.P(false));
                } else if (dv8Var2.Y(closestTab) > 0) {
                    U3(rf6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(rf6.M0(2131746156, null));
                }
            }
        }
    }

    public final boolean g2() {
        rc9 rc9Var;
        View view;
        if ((this.M0 || (!pm.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !pm.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                rc9Var = null;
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
                fv8 fv8Var = this.a;
                View I = fv8Var.I(view);
                if (I != null) {
                    rc9Var = fv8Var.W(I);
                }
                if (rc9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(rc9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t43.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(rwb rwbVar, s8d s8dVar, ts1 ts1Var) {
        tq5 c;
        String str;
        if (rwbVar instanceof twb) {
            j4h.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((twb) rwbVar).slug);
            return;
        }
        sq8 sq8Var = new sq8(this, this.currentAccount, s8dVar, null, null, this.D0);
        ts1Var.getLocationOnScreen(new int[2]);
        sq8Var.p2 = ts1Var.m0;
        sq8Var.q2 = ts1Var.n0;
        sq8Var.t2 = ts1Var.getScaleX();
        sq8Var.r2 = ts1Var.getLeft();
        sq8Var.s2 = ts1Var.getTop();
        sq8Var.u2 = ts1Var;
        Drawable rightDrawable = ts1Var.getRightDrawable();
        cn cnVar = this.J;
        if (rightDrawable == cnVar && cnVar != null) {
            Drawable drawable = cnVar.f[0];
            if (drawable instanceof en) {
                sq8Var.t2 *= 0.98f;
                TLRPC.Document document = ((en) drawable).e;
                if (document != null) {
                    wf0 wf0Var = new wf0(getParentActivity());
                    ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                    TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        c = tq5.c(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && z77.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        c = tq5.c(document);
                        str = "160_160";
                    }
                    tq5 tq5Var = c;
                    String str2 = str;
                    wf0Var.setLayerNum(7);
                    wf0Var.setRoundRadius(pm.M(4.0f));
                    wf0Var.k(tq5Var, str2, tq5.d(y, document), "140_140", d, document);
                    if (((en) this.J.f[0]).c()) {
                        wf0Var.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        sq8Var.w2 = z77.o1(document);
                    } else {
                        sq8Var.w2 = z77.o1(document);
                    }
                    sq8Var.v2 = wf0Var;
                    sq8Var.y2 = true;
                }
            }
        }
        showDialog(sq8Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            dv8 dv8Var = this.R;
            if (dv8Var != null && dv8Var.isAttachedToWindow()) {
                M = pm.M(232.0f) - (this.a.getMeasuredHeight() - this.R.getY());
            } else {
                M = pm.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            zn0 zn0Var = this.e6;
            zn0Var.a(z, true);
            float f = zn0Var.e;
            this.H5.setTranslationY(pm.Y1(f, pm.M(60.0f), 0));
            this.H5.setAlpha(f);
            FrameLayout frameLayout = this.H5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            c41 c41Var = c41.x;
            if (c41Var != null) {
                c41Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final um0 getItemOptionsGlassColors() {
        return this.Q5;
    }

    @Override
    public final wue getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        q20 q20Var = new q20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            arrayList.addAll(dv8Var.getThemeDescriptions());
        }
        arrayList.add(new dwe(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        arrayList.add(new dwe(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (cwe) null, ave.X7));
        arrayList.add(new dwe(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.fi));
        arrayList.add(new dwe(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.gi));
        arrayList.add(new dwe(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.hi));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.r6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.i6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.o6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.p6));
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"detailTextView"}, (Drawable[]) null, (cwe) null, ave.t6));
        int i = ave.Bi;
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.xi;
        arrayList.add(new dwe(this.a, 131072, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.zi;
        arrayList.add(new dwe(this.a, 196608, new Class[]{wfa.class}, new String[]{"yesButton"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.a, 0, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.a, 131072, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.a, 196608, new Class[]{wfa.class}, new String[]{"noButton"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.a, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.a, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, q20Var, ave.h6));
        boolean z = this.j6;
        ts1 ts1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new dwe(ts1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (cwe) null, ave.xj));
            arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (cwe) null, ave.X5));
            return arrayList;
        }
        arrayList.add(new dwe(ts1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (cwe) null, ave.ji));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (cwe) null, ave.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return ave.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        wue wueVar = this.D0;
        if (wueVar != null) {
            drawable = wueVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final boolean h0() {
        return this.D1;
    }

    public final void h2() {
        iqb iqbVar = this.I2;
        if (iqbVar != null && iqbVar.megagroup) {
            lqb lqbVar = this.y2;
            if ((lqbVar instanceof mqb) && lqbVar.participants != null) {
                for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                    ksb ksbVar = this.y2.participants.participants.get(i);
                    this.F1.k(ksbVar.user_id, ksbVar);
                }
            }
        }
    }

    public final void h3(boolean z) {
        boolean z2;
        boolean c0 = gd2.c0(this.I2);
        iqb iqbVar = this.I2;
        if (!c0 && !z && (iqbVar == null || !iqbVar.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        sk.r(this, false, iqbVar, null, false, z2, z, !c0, new eu8(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        wj5 wj5Var = this.W6;
        if (wj5Var != null) {
            float f = 0.0f;
            wj5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-wj5Var.getPaddingLeft()));
            float W1 = pm.W1(this.p2, this.q2);
            wj5 wj5Var2 = this.W6;
            wj5Var2.setTranslationY(((this.f.getY() + (-wj5Var2.getPaddingBottom())) - pm.M(24.0f)) + pm.Y1(W1, pm.M(6.0f), -pm.M(12.0f)));
            this.W6.i(en2.f(W1, this.X6, 1342177280));
            if (this.T1 >= pm.M(82.0f)) {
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
            qp8.u(animate.alpha(f), t43.g, 200L);
        }
    }

    public final boolean i2() {
        fo5 fo5Var;
        if (this.M1 != 0 && (fo5Var = this.parentLayout) != null && fo5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof wu1)) {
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
            drawable.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new sa8(drawable, drawable2, pm.M(1.0f), -pm.M(1.0f)));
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
                u0 = ave.u0(ave.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                wf7 wf7Var = this.B6;
                if (wf7Var != null) {
                    u0 = wf7Var.d(ave.I.o());
                } else {
                    u0 = ave.u0(ave.m8, this.D0);
                }
            } else {
                u0 = ave.u0(ave.X5, this.D0);
            }
            if (en2.h(u0) > 0.699999988079071d) {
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
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j2() {
        if (this.a == null) {
            return;
        }
        float f = vp1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = pm.V1(this.y6, f, this.W1);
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

    public final int k2() {
        int i = 0;
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            return 0;
        }
        return pm.M(74 + ((this.T4 || this.U4) ? 25 : 25));
    }

    public final void k3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float W1;
        wf0 currentItemView;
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
        ts1 ts1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        lqb lqbVar;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float Q1 = Q1();
        p4();
        fv8 fv8Var = this.a;
        if (fv8Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fv8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            fv8 fv8Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            fv8Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (gd2.T(this.I2) && !this.I2.megagroup && (lqbVar = this.y2) != null && lqbVar.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.d0.o(2, z2);
            }
            I4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = pm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (loa.w(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - pm.M(21.0f));
            if (!this.J1) {
                mz8 mz8Var = this.x0;
                if (mz8Var != null) {
                    f12 = -pm.M(29.0f);
                    gs7 gs7Var = mz8Var.n;
                    if (gs7Var != null && gs7Var.c) {
                        f12 = gs7Var.e.centerY();
                    }
                } else {
                    f12 = -pm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = pm.m;
                } else {
                    i6 = 0;
                }
                this.e2 = pm.V1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - pm.M(21.0f)), Q1);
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
                float z3 = zo6.z(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = z3;
                f3 = 18.0f;
                this.f2 = (pm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, z3 * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                qv8 qv8Var = this.y0;
                if (qv8Var != null) {
                    qv8Var.invalidate();
                }
                iz8 iz8Var = this.z0;
                if (iz8Var != null) {
                    iz8Var.invalidate();
                }
                float min = Math.min(pm.O(2000.0f), Math.max(pm.O(1100.0f), Math.abs(this.m2))) / pm.O(1100.0f);
                k2();
                boolean z4 = this.s2;
                int i8 = ws7.A4;
                float[] fArr = this.q2;
                if (z4 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            woa woaVar = this.W0;
                            if (!K2) {
                                woaVar.T(21);
                            } else {
                                woaVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.T(36);
                                this.W0.T(34);
                                this.W0.T(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        woa woaVar2 = this.X0;
                        if (woaVar2 != null) {
                            woaVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        ws7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = pm.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        qv8 qv8Var2 = this.y0;
                        if (qv8Var2 != null && !qv8Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new pa4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(t43.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new rv8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = pm.m;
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
                            f4 = (-(1.0f - this.W1)) * pm.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(pm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - k2()) - pm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(u2(pm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(v2((((f14 - k2()) - pm.O(10.0f)) - this.r.getBottom()) + f4));
                        h4();
                    }
                } else {
                    if (this.t2) {
                        this.t2 = false;
                        ws7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        woa woaVar3 = this.W0;
                        if (woaVar3 != null) {
                            woaVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.T(36);
                                this.W0.T(31);
                            }
                        }
                        woa woaVar4 = this.X0;
                        if (woaVar4 != null) {
                            woaVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        fArr[0] = pm.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(t43.j);
                        boolean z5 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z5) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(ave.u0(ave.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z6 = currentItemView.getImageReceiver().s() instanceof qkf;
                            ov8 ov8Var = this.i0;
                            if (z6) {
                                ov8Var.e0 = false;
                            } else {
                                ov8Var.e0 = true;
                                ov8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new rv8(this, (byte) 5));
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
                    i5 = pm.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (pm.p * 21.0f));
                this.f.setPivotY(ts1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = pm.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                qv8 qv8Var3 = this.y0;
                if (qv8Var3 != null) {
                    qv8Var3.setExpandProgress(1.0f);
                }
                iz8 iz8Var2 = this.z0;
                if (iz8Var2 != null) {
                    iz8Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) pm.V1(C2(), 0.0f, this.W1));
                this.b0.setTranslationX(pm.V1(f15, 0.0f, this.W1));
                this.b0.setTranslationY(pm.V1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - pm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                ov8 ov8Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                ov8Var2.L = f16;
                ov8Var2.M = f17;
                ov8Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = ave.u0(ave.p8, this.D0);
                }
                aVar.L(en2.f(this.W1, u0, -1), false);
                by9 by9Var = this.O;
                if (by9Var != null) {
                    by9Var.b(en2.f(this.W1, ave.u0(ave.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = en2.f(this.W1, ave.u0(ave.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                n43 n43Var = this.M;
                if (n43Var != null) {
                    n43Var.a(this.W1);
                    this.f.invalidate();
                }
                n43 n43Var2 = this.N;
                if (n43Var2 != null) {
                    n43Var2.a(this.W1);
                    this.f.invalidate();
                }
                k4(this.W1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams4.width = (int) pm.V1(pm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams4.height = (int) pm.V1(pm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                h4();
            } else if (f <= f13) {
                if (z7) {
                    this.f2 = pm.Y1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    mz8 mz8Var2 = this.x0;
                    if (mz8Var2 != null) {
                        f5 = mz8Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = pm.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                du8 du8Var = this.d0;
                if (du8Var != null) {
                    if (this.J1) {
                        du8Var.setAlpha(this.W1);
                    } else {
                        du8Var.setAlpha(f6);
                    }
                }
                qv8 qv8Var4 = this.y0;
                if (qv8Var4 != null) {
                    qv8Var4.invalidate();
                }
                iz8 iz8Var3 = this.z0;
                if (iz8Var3 != null) {
                    iz8Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (iz8Var3.s != l) {
                        iz8Var3.s = l;
                        iz8Var3.invalidate();
                    }
                }
                if (this.J1) {
                    f7 = pm.V1(y2(0), 1.12f, Q1);
                } else {
                    f7 = (0.12f * Q1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.n2;
                    rv8 rv8Var = this.q6;
                    valueAnimator4.removeListener(rv8Var);
                    this.n2.addListener(rv8Var);
                } else {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    j2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M = (((this.f2 * 100.0f) / 42.0f) * pm.M(42.0f)) - pm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + pm.M(16.0f) + M);
                    this.l0.setTranslationY(this.b0.getY() + pm.M(-10.0f) + M);
                    this.m0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                    this.m0.setTranslationY(this.b0.getY() + pm.M(26.5f) + M);
                    this.n0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                    this.n0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                    this.o0.setTranslationX(this.b0.getX() + pm.M(28.0f) + M);
                    this.o0.setTranslationY(this.b0.getY() + pm.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = pm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight());
                if (this.J1) {
                    f8 = this.W1;
                } else {
                    f8 = Q1;
                }
                float f18 = (O * f8) + floor;
                this.i2 = of4.A(1.0f, this.W1, 0.0f, (pm.M(7.0f) * Q1) + pm.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(pm.p * 11.0f)) * Q1) + f18 + pm.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - pm.M(109.0f)) + pm.M(48.0f);
                } else {
                    f9 = -pm.O(46.0f);
                }
                hx8 hx8Var = this.U6;
                if (hx8Var != null) {
                    hx8Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.J1) {
                    f10 = pm.V1(y2(1), 1.0f, Q1);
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
                    min2 = pm.V1(z2(f9, 0, this.f), min2, Q1);
                    min3 = pm.V1(z2(f9, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(u2(min3, this.R6 * Q1));
                    this.r.setTranslationY(v2(this.k2));
                    if (this.J1) {
                        pv8 pv8Var = this.r;
                        pv8Var.setTranslationY(((1.0f - Q1) * x2()) + pv8Var.getTranslationY());
                    }
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (pm.S1()) {
                    i4 = pm.M(490.0f);
                } else {
                    i4 = pm.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - pm.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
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
        wf7 wf7Var = this.B6;
        if (wf7Var != null) {
            U0 = en2.f(0.25f, wf7Var.m(ave.I.o()), -1);
        } else {
            U0 = pm.U0(this.i6, 1.0f, ave.u0(ave.ii, this.D0), ave.u0(ave.xj, this.D0));
        }
        int f2 = en2.f(f, U0, -1);
        int i = ave.xj;
        int f3 = en2.f(Math.max(this.i6, this.R5), f2, ave.u0(i, this.D0));
        cn cnVar = this.J;
        if (cnVar != null) {
            cnVar.k(Integer.valueOf(f3));
        }
        cn cnVar2 = this.K;
        if (cnVar2 != null) {
            cnVar2.k(Integer.valueOf(en2.f(this.i6, en2.f(f, U0, -1711276033), ave.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof qkf) {
            return ((qkf) imageReceiver.s()).a.a();
        }
        return pm.p(this.i0.getImageReceiver().m());
    }

    public final void l3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.l3(int, float, boolean):void");
    }

    public final void l4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public final cn m2(long j) {
        if (this.K == null) {
            cn cnVar = new cn(pm.M(17.0f), 2, this.f, false);
            this.K = cnVar;
            int M = pm.M(1.0f);
            cnVar.M = 0;
            cnVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        cn cnVar2 = this.K;
        if (i != 0) {
            cnVar2.j(j, false);
        } else {
            cnVar2.g(null, false);
        }
        j4();
        return this.K;
    }

    public final void m4() {
        if (!this.t1 && gd2.c0(this.I2)) {
            vu7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new bf2(notificationsController, -this.i1, new xu8(this, (byte) 0), (byte) 6));
        }
    }

    @Override
    public final boolean n(ksb ksbVar, boolean z, boolean z2, View view) {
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
        iqb iqbVar;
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
                s8d b2 = getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                if (b2 != null) {
                    long j = ksbVar.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (gd2.T(this.I2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        str = channelParticipant.rank;
                        z8 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z8 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z4 = z3;
                        getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                        z10 = gd2.w(4, this.I2);
                        if (gd2.w(25, this.I2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && gd2.h(this.I2)) {
                            z11 = true;
                        }
                        if (gd2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        iqbVar = this.I2;
                        z5 = true;
                        if (iqbVar.gigagroup) {
                            z12 = false;
                        } else {
                            z12 = z9;
                        }
                        z6 = channelParticipant instanceof TLRPC.TL_channelParticipantAdmin;
                    } else {
                        z4 = z3;
                        z5 = true;
                        str = ksbVar.rank;
                        z6 = ksbVar instanceof msb;
                        if (!z6 && !(ksbVar instanceof osb)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z8 = ksbVar instanceof osb;
                        iqb iqbVar2 = this.I2;
                        if (!iqbVar2.creator && (!(ksbVar instanceof lsb) || (!gd2.w(2, iqbVar2) && ksbVar.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        iqb iqbVar3 = this.I2;
                        z10 = iqbVar3.creator;
                        if ((gd2.w(25, iqbVar3) && (!z7 || ((!z8 && ksbVar.inviter_id == getUserConfig().e()) || z4))) || (z4 && gd2.h(this.I2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        iqbVar = this.I2;
                        z12 = iqbVar.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!gd2.h(iqbVar) && (!z7 || !gd2.w(25, this.I2))) {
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
                        hu8 hu8Var = new hu8(this, channelParticipant2, b2, ksbVar, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof rb9) {
                            drawable = ((rb9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        wx5 K = wx5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, rf6.M0(2131745124, null), new iu8(this, b2, (byte) 0), !z4);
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
                        K.l(i4, rf6.M0(i2, null), new d27(this, b2, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745070;
                        }
                        K.l(2131232064, rf6.M0(i3, null), new ke8(hu8Var, (byte) 27), z10);
                        K.l(2131232291, rf6.M0(2131752483, null), new li7(this, channelParticipant2, ksbVar, b2, hu8Var, (byte) 12), z12);
                        K.m(2131232343, new as8(this, ksbVar, (byte) 8), rf6.M0(2131748697, null), z13, true);
                        K.j0 = 190;
                        K.c0();
                        return z5;
                    }
                    return z14;
                }
            } else if (ksbVar.user_id != getUserConfig().e()) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ksbVar.user_id);
                bundle.putBoolean("preload_messages", true);
                presentFragment(new ProfileActivity(bundle, null));
                return true;
            }
        }
        return false;
    }

    public final void n2(boolean z) {
        bm6 bm6Var;
        final int i;
        if (!this.E1 && (bm6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (bm6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final ?? tLMethod = new TLMethod();
            tLMethod.channel = getMessagesController().j1(this.i1);
            tLMethod.filter = new dqb((byte) 3);
            if (!z) {
                i2 = this.F1.m();
            }
            tLMethod.offset = i2;
            tLMethod.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, jxb jxbVar) {
                    RectF rectF = ProfileActivity.o7;
                    pm.i3(new fu8(ProfileActivity.this, jxbVar, tLObject, tLMethod, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !gg7.O2(b2)) {
                if (this.n1 && !z) {
                    getMessagesController().y5(new l96(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                iqb iqbVar = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sk.r(this, false, iqbVar, b2, z2, true, false, true, new zu8(this, b2));
            } else if (this.n1) {
                getMessagesController().y5(null, this.h1);
                if (j41.a(this)) {
                    j41.d(this, false).j();
                }
            } else if (this.o1) {
                sk.g0(this, this.h1, b2, null, this.H2, false, null, new bg1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = rf6.M0(2131753646, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.a0("AreYouSureBlockContact2", null, 2131754072, uv2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(rf6.M0(2131753647, null), new eu8(this, (byte) 10));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        xw8 xw8Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((xw8Var = this.Q) != null && (valueAnimator = xw8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        jx8 jx8Var = this.g1;
        if (jx8Var != null) {
            jx8Var.I.setTranslate(0.0f, this.e2 - jx8Var.y);
            jx8 jx8Var2 = this.g1;
            RadialGradient radialGradient = jx8Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(jx8Var2.I);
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

    public final cn o2(rwb rwbVar, boolean z) {
        if (this.J == null) {
            cn cnVar = new cn(pm.M(24.0f), 2, this.f, false);
            this.J = cnVar;
            if (this.K0) {
                cnVar.a();
            }
        }
        if (this.J.d()) {
            z = false;
        }
        this.I = null;
        if (rwbVar instanceof swb) {
            swb swbVar = (swb) rwbVar;
            if ((swbVar.flags & 1) != 0 && swbVar.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(w2(), z);
                this.J.m(false, z);
            } else {
                this.J.j(swbVar.document_id, z);
                this.J.m(false, z);
            }
        } else if (rwbVar instanceof twb) {
            twb twbVar = (twb) rwbVar;
            if ((twbVar.flags & 1) != 0 && twbVar.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(w2(), z);
                this.J.m(false, z);
            } else {
                this.I = Long.valueOf(twbVar.collectible_id);
                this.J.j(twbVar.document_id, z);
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
            s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                t8d t8dVar = this.z2;
                if (t8dVar != null && t8dVar.video_calls_available) {
                    z2 = true;
                }
                pei.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            ed2 i1 = getMessagesController().i1(this.i1, false, null);
            iqb iqbVar = this.I2;
            if (i1 == null) {
                l5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    oz5.y0(getParentActivity(), -iqbVar.id, accountInstance, new da8(iqbVar, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            pei.l(iqbVar, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        mz8 mz8Var = this.x0;
        float f = 1.0f;
        if (z) {
            mz8Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            mz8 mz8Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            mz8Var2.setVisibility(i);
        } else {
            mz8Var.setHideProgress(this.g2);
        }
        qv8 qv8Var = this.y0;
        if (qv8Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = pm.V1(1.0f, 0.0f, pm.B1(f2, 0.0f, 0.5f));
            }
            qv8Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        dv8 dv8Var;
        eka ekaVar;
        if (super.onBackPressed(z)) {
            dv8 dv8Var2 = this.R;
            if (dv8Var2 != null && (ekaVar = dv8Var2.z0) != null && ekaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (dv8Var2 != null && dv8Var2.v0()) {
                if (z) {
                    if (this.R.j0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = rf6.M0(2131745807, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = rf6.M0(2131745808, null);
                            alertDialog$Builder.j(rf6.M0(2131751329, null), new eu8(this, (byte) 6));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (dv8Var = this.R) != null && dv8Var.r1) {
                if (z) {
                    dv8Var.E(true);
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
            undoView.d(true, 0);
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
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.onConfigurationChanged(configuration);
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
        fv8 fv8Var = this.a;
        if (fv8Var != null) {
            fv8Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.S0();
        }
        nla nlaVar = this.U;
        if (nlaVar != null) {
            nlaVar.b(this);
        }
        nla nlaVar2 = this.U;
        if (nlaVar2 != null) {
            nlaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.s);
        getNotificationCenter().n(this, ws7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.z5);
        getNotificationCenter().n(this, ws7.F1);
        getNotificationCenter().n(this, ws7.e0);
        getNotificationCenter().n(this, ws7.E5);
        getNotificationCenter().n(this, ws7.O5);
        getNotificationCenter().n(this, ws7.o3);
        getNotificationCenter().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.I3);
        getNotificationCenter().n(this, ws7.g4);
        getNotificationCenter().n(this, ws7.J3);
        getNotificationCenter().n(this, ws7.A1);
        getNotificationCenter().n(this, ws7.l3);
        getNotificationCenter().n(this, ws7.M3);
        getNotificationCenter().n(this, ws7.c4);
        getNotificationCenter().n(this, ws7.d4);
        ws7.e().n(this, ws7.r4);
        fc5 fc5Var = this.r0;
        if (fc5Var != null) {
            fc5Var.K();
        }
        wx8 wx8Var = this.q0;
        if (wx8Var != null) {
            wx8Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, ws7.u1);
            getNotificationCenter().n(this, ws7.N);
            getNotificationCenter().n(this, ws7.c0);
            getNotificationCenter().n(this, ws7.a0);
            getNotificationCenter().n(this, ws7.i0);
            getNotificationCenter().n(this, ws7.F0);
            getNotificationCenter().n(this, ws7.G0);
            getNotificationCenter().n(this, ws7.m0);
            ws7.e().n(this, ws7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            ws7.e().n(this, ws7.K5);
            getNotificationCenter().n(this, ws7.v3);
            getNotificationCenter().n(this, ws7.V);
            getNotificationCenter().n(this, ws7.i1);
            getNotificationCenter().n(this, ws7.x2);
            getNotificationCenter().n(this, ws7.d1);
        }
        ov8 ov8Var = this.i0;
        if (ov8Var != null) {
            ov8Var.setImageDrawable(null);
        }
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.c();
        }
        pc5 pc5Var = this.h5;
        if (pc5Var != null) {
            pc5Var.c();
        }
        lx8 lx8Var = this.C2;
        if (lx8Var != null && this.B2) {
            lx8Var.b(true);
            this.C2 = null;
        }
        q71 q71Var = this.M5;
        if (q71Var != null) {
            this.M5 = null;
            pm.h3(q71Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.P;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.i();
        }
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.g();
        }
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.w();
            kka kkaVar = dv8Var.M;
            if (kkaVar != null) {
                kkaVar.e = false;
                if (kkaVar.c != null) {
                    kkaVar.a.onPause();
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
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.j(i, strArr, iArr);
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
                    ed2 i1 = getMessagesController().i1(this.i1, false, null);
                    iqb iqbVar = this.I2;
                    if (i1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    pei.l(iqbVar, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                pei.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            t8d t8dVar = this.z2;
            if (t8dVar != null && t8dVar.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            pei.m(b2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        pei.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        s8d b2;
        ti8 ti8Var;
        super.onResume();
        dv8 dv8Var = this.R;
        if (dv8Var != null) {
            dv8Var.U0 = true;
            pla plaVar = dv8Var.n;
            if (plaVar != null) {
                plaVar.f();
            }
            ila ilaVar = dv8Var.s;
            if (ilaVar != null) {
                ilaVar.f();
            }
            jla jlaVar = dv8Var.r;
            if (jlaVar != null) {
                jlaVar.X(false);
            }
            for (int i = 0; i < dv8Var.b0.length; i++) {
                dv8Var.O(i);
            }
            kka kkaVar = dv8Var.M;
            if (kkaVar != null) {
                kkaVar.e = true;
                if (kkaVar.c != null) {
                    kkaVar.a.onResume();
                }
            }
        }
        I2();
        ww8 ww8Var = this.d;
        if (ww8Var != null) {
            this.f5 = true;
            ww8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (ti8Var = this.X) != null && ti8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.k();
            setParentActivityTitle(rf6.M0(2131745018, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        ts1 ts1Var = this.f;
        if (ts1Var != null) {
            setParentActivityTitle(ts1Var.getText());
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
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(ave.u0(ave.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        poa poaVar;
        if (z && (poaVar = this.simpleActionBar) != null) {
            poaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        lya lyaVar = this.W;
                        if (lyaVar != null) {
                            lyaVar.setParentExpanded(0.0f);
                        }
                        du8 du8Var = this.d0;
                        if (du8Var != null) {
                            du8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        yz8 yz8Var = this.f0;
                        if (yz8Var != null) {
                            yz8Var.setParentExpanded(0.0f);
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
            ti8 ti8Var = this.X;
            if (ti8Var != null && ti8Var.getVisibility() == 0) {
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
        ti8 ti8Var = this.X;
        if (ti8Var != null && ti8Var.getVisibility() == 0) {
            ti8 ti8Var2 = this.X;
            if (z) {
                ti8Var2.setAlpha(1.0f - f);
            } else {
                ti8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        hx8 hx8Var;
        ImageView imageView;
        du8 du8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (du8Var = this.d0) != null) {
            ArrayList arrayList = du8Var.a;
            if (du8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    au8 au8Var = (au8) arrayList.get(i);
                    a79 a79Var = au8Var.k;
                    if (a79Var != null) {
                        if (au8Var.a == 15) {
                            a79Var.I(14);
                        } else {
                            a79Var.I(0);
                        }
                        au8Var.k.start();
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
                    du8 du8Var2 = this.d0;
                    if (du8Var2 != null) {
                        this.r6[3] = du8Var2.getAlpha();
                    }
                    iz8 iz8Var = this.z0;
                    if (iz8Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = iz8Var.r;
                        fArr2[5] = iz8Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = hx8Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    wj5 wj5Var = this.W6;
                    if (wj5Var != null) {
                        wj5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{ws7.r, ws7.s, ws7.Y, ws7.Z, ws7.G0, ws7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{ws7.r, ws7.s, ws7.Y, ws7.Z, ws7.A4}, this.b5, true);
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
        t8d t8dVar = this.z2;
        if (t8dVar != null && iif.c(t8dVar)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                c50.w(rf6.a0(null, null, 2131743155, nth.s(a())), j41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            yj5.h.a();
        }
        showDialog(new d25(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            o2a o2aVar = this.c0;
            if (o2aVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                o2aVar.invalidate();
            }
        }
    }

    public final int q2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = pm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void q3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new pv6(this, z, zArr, (byte) 16), new th(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        ws7.e().k(ws7.R4, new Object[0]);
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
                a = o3i.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = o3i.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            ts1 ts1Var = this.f;
            if (ts1Var != null) {
                ts1Var.setTextColor(this.U5);
            }
            pv8 pv8Var = this.r;
            if (pv8Var != null) {
                pv8Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                ws7.e().k(ws7.A4, Boolean.TRUE);
            }
            jx8 jx8Var = this.g1;
            if (jx8Var != null) {
                jx8Var.invalidate();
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
        dv8 dv8Var = this.R;
        if (dv8Var != null && this.n6 != 0) {
            int i2 = 0;
            if (dv8Var.isAttachedToWindow()) {
                if (this.P5) {
                    i = pm.M(44.0f);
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
        hr5 hr5Var = this.u0;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
    }

    public final int s2() {
        if (k2() == 0) {
            return pm.M(168.0f);
        }
        return pm.M(152.0f);
    }

    public final void s3() {
        String str;
        t8d t8dVar;
        try {
            if (this.h1 != 0) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 != null) {
                    if (this.J2 != null && (t8dVar = this.z2) != null && !TextUtils.isEmpty(t8dVar.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, iif.p(b2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", iif.p(b2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    lqb lqbVar = this.y2;
                    if (lqbVar != null && !TextUtils.isEmpty(lqbVar.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, gd2.K(false, O0));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", gd2.K(false, O0));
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
            startActivityForResult(Intent.createChooser(intent, rf6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            dv8 dv8Var = this.R;
            int i = 0;
            if (dv8Var != null && dv8Var.getParent() == this.a && this.R.isAttachedToWindow()) {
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
        hr5 hr5Var = this.u0;
        if (hr5Var != null && (str = hr5Var.f) != null) {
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
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(pm.V1(z2(pm.M(2.0f), 2, this.actionBar.getBackButton()), pm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            du8 du8Var = this.d0;
            if (du8Var != null) {
                du8Var.setParentExpanded(f);
            }
            N3(f);
            yz8 yz8Var = this.f0;
            if (yz8Var != null) {
                yz8Var.setParentExpanded(f);
            }
            lya lyaVar = this.W;
            if (lyaVar != null) {
                lyaVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(pm.M(48.0f) - (pm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            wue wueVar = this.D0;
            int[][] iArr = nd0.L;
            u0 = ave.u0(ave.U6, wueVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = ave.u0(ave.m8, this.D0);
        }
        this.g1.setBackgroundColor(en2.f(f, en2.p(i2, 0), u0));
        vze vzeVar = this.p0;
        int f2 = en2.f(f, i2, u0);
        vzeVar.k = true;
        vzeVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            wue wueVar2 = this.D0;
            int[][] iArr2 = nd0.L;
            u02 = ave.u0(ave.a8, wueVar2);
        }
        this.actionBar.L(en2.f(this.W1, ave.u0(ave.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = ave.u0(ave.ei, this.D0);
        }
        int u04 = ave.u0(ave.u8, this.D0);
        ts1 ts1Var = this.f;
        if (ts1Var != null && this.M1 != 2) {
            ts1Var.setTextColor(en2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = ave.u0(ave.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (gd2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            wue wueVar3 = this.D0;
            int[][] iArr3 = nd0.L;
            u03 = ave.u0(ave.b8, wueVar3);
        }
        if (zArr[0]) {
            i = ave.ja;
        } else {
            i = ave.v8;
        }
        int u05 = ave.u0(i, this.D0);
        pv8 pv8Var = this.r;
        if (pv8Var != null && this.M1 != 2) {
            pv8Var.setTextColor(en2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        wue wueVar4 = this.D0;
        int[][] iArr4 = nd0.L;
        int u06 = ave.u0(ave.j8[nd0.d(j)], wueVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = nd0.c(j2);
        if (u06 != c) {
            this.t0.g(en2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(en2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qw8 qw8Var = this.x6;
        if (qw8Var != null) {
            qw8Var.invalidate();
        }
        if (a() > 0) {
            ov8 ov8Var = this.i0;
            if (ov8Var != null) {
                ov8Var.setProgressToStoriesInsets(this.W1);
            }
            qv8 qv8Var = this.y0;
            if (qv8Var != null) {
                qv8Var.setProgressToStoriesInsets(this.W1);
            }
            iz8 iz8Var = this.z0;
            if (iz8Var != null) {
                iz8Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(fo5 fo5Var) {
        super.setParentLayout(fo5Var);
        k44 k44Var = this.b2;
        if (k44Var != null) {
            k44Var.g();
            this.b2 = null;
        }
        if (fo5Var != null && fo5Var.getParentActivity() != null) {
            this.b2 = new k44(fo5Var.getParentActivity().getWindow(), new eu8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        long j = ((vi7) arrayList.get(0)).a;
        Bundle m = os2.m("scrollToTopOnResume", true);
        if (nth.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (nth.D(j)) {
            m.putLong("user_id", j);
        } else if (nth.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, jl3Var, null, null)) {
            return false;
        }
        ws7 notificationCenter = getNotificationCenter();
        int i3 = ws7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new wu1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(fba.c(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            hba.Z(l5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new t49(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (iif.c(this.z2)) {
                c50.w(rf6.a0(null, null, 2131743155, nth.s(this.h1)), j41.b0(this), 2131624012, 36);
            } else {
                showDialog(new d25(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            rx8 rx8Var = this.a6;
            if (rx8Var != null) {
                float t2 = t2();
                if (rx8Var.m != t2) {
                    rx8Var.m = t2;
                    rx8Var.b();
                }
            }
            int f = en2.f(t2(), this.T5, ave.u0(ave.A6, this.D0));
            if (this.W5 != f) {
                this.W5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int j = this.Y5.j();
            if (this.c6 != j) {
                this.c6 = j;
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
        lya lyaVar = this.W;
        if (lyaVar != null) {
            f4 = lyaVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + of4.A(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        a79 a79Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
                if (b2 == null) {
                    b2 = zhf.h(this.currentAccount).f();
                }
                if (b2 != null) {
                    hr5 hr5Var = this.u0;
                    q9d q9dVar = b2.photo;
                    if (q9dVar != null && q9dVar.photo_big != null && !(q9dVar instanceof s9d)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hr5Var.n(z, new l96(this, (byte) 26), new of8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    du8 du8Var = this.d0;
                    if (du8Var != null) {
                        au8 i = du8.i(14, du8Var.a);
                        if (i != null && (a79Var = i.k) != null) {
                            a79Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    rre rreVar = this.Q2;
                    if (rreVar != null) {
                        rreVar.getImageView().d();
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
        dv8 dv8Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((dv8Var = this.R) == null || !dv8Var.v0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            woa woaVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(woaVar, z3, z);
            woa woaVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(woaVar2, z4, z);
            woa woaVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(woaVar3, z5, z);
            dv8 dv8Var2 = this.R;
            if (dv8Var2 != null && dv8Var2.h != null && dv8Var2.i0(dv8Var2.getClosestTab()) && !this.R.v0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            woa woaVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(woaVar4, z2, z7);
            dv8 dv8Var3 = this.R;
            if (dv8Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (dv8Var3.f2 != z10) {
                    dv8Var3.f2 = z10;
                    dv8Var3.B(z, z8);
                }
            }
        }
    }

    @Override
    public final void v() {
        this.a.E0(0);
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
            f3 = this.W.getVisibilityFactor() * pm.M(3.0f);
        }
        return of4.A(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = os2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        mg5 mg5Var = new mg5(m);
        lqb lqbVar = this.y2;
        mg5Var.M = lqbVar;
        if (lqbVar != null && lqbVar.participants != null) {
            bm6 bm6Var = new bm6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                bm6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            mg5Var.N = bm6Var;
        }
        mg5Var.y = new eu8(this, (byte) 9);
        presentFragment(mg5Var);
    }

    public final void v4() {
        s8d b2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (iif.p(b2) != null) {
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
                i2 = 2131746151;
            } else {
                i2 = 2131746150;
            }
            c8Var2.setText(rf6.M0(i2, null));
            c8 c8Var3 = this.Z0;
            if (iif.p(b2) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public final n43 w2() {
        n43 n43Var = this.N;
        if (n43Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(ave.u0(ave.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            n43 n43Var2 = new n43(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = n43Var2;
            return n43Var2;
        }
        return n43Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new lc(getParentActivity(), this.currentAccount, new gu8(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            fv8 fv8Var = this.a;
            if (!fv8Var.K) {
                return;
            }
            fv8Var.post(new xw7(this, z, (byte) 4));
        } else {
            jw8 jw8Var = new jw8(this);
            jw8Var.a = this.R2;
            jw8Var.e(jw8Var.b);
            ArrayList arrayList = jw8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = jw8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            jw8Var.f = this.F4;
            jw8Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            jw8Var.e(jw8Var.c);
            try {
                f48.a(jw8Var, true).c(this.d);
            } catch (Exception e) {
                qe4.g(e, true);
                this.d.f();
            }
            int i = this.F6;
            if (i >= 0) {
                this.c.g1(i, this.G6 - this.a.getPaddingTop());
            }
            pm.a4(this.a);
        }
    }

    @Override
    public final boolean x() {
        return this.w6;
    }

    public final float x2() {
        o82 r;
        kpa titleTextView;
        lz1 lz1Var = this.v5;
        if (lz1Var != null && lz1Var.r() != null && this.f != null && this.r != null && (titleTextView = (r = this.v5.r()).getTitleTextView()) != null && (r.getSubtitleTextView() instanceof kpa)) {
            kpa kpaVar = (kpa) r.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (xrf.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (xrf.c(kpaVar, A2, rectF)) {
                    return ((rectF.top + kpaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
                i = pm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.J1;
            if (z && this.M1 == 2 && this.b0 != null) {
                this.f0.setAlpha(this.W1);
                this.f0.f(pm.M(74.0f) + this.a.getMeasuredWidth(), k2() - pm.M(74.0f));
                return;
            }
            if (z) {
                this.f0.setAlpha(this.W1);
            }
            float f = i2;
            float M = this.T1 + f + pm.M(74.0f);
            float min = Math.min(k2(), M - f);
            this.f0.f(M - min, min - pm.M(74.0f));
        }
    }

    public final float y2(int i) {
        View subtitleTextView;
        kpa kpaVar;
        lz1 lz1Var = this.v5;
        if (lz1Var != null && !(lz1Var instanceof wu1) && lz1Var.r() != null) {
            o82 r = this.v5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                kpaVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                kpaVar = this.r;
            }
            float textSize = kpaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof kpa) && textSize > 0.0f) {
                return ((kpa) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void y3() {
        s8d b2;
        if (this.h1 != 0 && !i2() && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && !(b2 instanceof fad)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!pm.S1() && z) {
                    ws7 notificationCenter = getNotificationCenter();
                    int i = ws7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                wu1 wu1Var = new wu1(bundle);
                cw6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.q1();
                wu1Var.ka = document;
                wu1Var.la = false;
                presentFragment(wu1Var, z);
                if (pm.S1() && !this.M0) {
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
        lz1 lz1Var = this.v5;
        if (lz1Var != null && ((!(lz1Var instanceof wu1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            o82 r = this.v5.r();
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
                if (xrf.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (xrf.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        lqb lqbVar = this.y2;
        if (lqbVar != null && lqbVar.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.y2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new wu1(bundle));
            }
        }
    }

    public final void z4(boolean z) {
        int i;
        t9d t9dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        lqb lqbVar = this.y2;
        if (!(lqbVar instanceof lrb) && (!((z2 = lqbVar instanceof mqb)) || lqbVar.participants_count > 200 || lqbVar.participants == null)) {
            if (z2 && lqbVar.participants_count > 200) {
                this.F2 = lqbVar.online_count;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < this.y2.participants.participants.size()) {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (b2 != null && (t9dVar = b2.status) != null && ((t9dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
            if (b2 != null) {
                if (b2.bot) {
                    i = -110;
                } else if (b2.self) {
                    i = 50000 + currentTime;
                } else {
                    t9d t9dVar2 = b2.status;
                    if (t9dVar2 != null) {
                        i = t9dVar2.expires;
                    }
                }
                i2 = zo6.h(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = zo6.h(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new ko1(arrayList, (byte) 1))));
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (z && this.d != null && this.F4 > 0) {
            pm.a4(this.a);
        }
        if (this.R != null && this.V4 != -1) {
            if ((this.G2.size() > 5 || this.e5 == 2) && this.e5 != 1) {
                this.R.o1(this.G2, this.y2);
            }
        }
    }

    @Override
    public final void K() {
    }

    @Override
    public final void b0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
