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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements uv7, tm3, oqa, nu5, mpa, cq6 {
    public static final RectF o7 = new RectF();
    public static final int p7 = nm.M(16.0f);
    public View A0;
    public boolean A1;
    public g19 A2;
    public int A3;
    public int A4;
    public boolean A5;
    public float A6;
    public final ef5 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public sz8 B5;
    public xi7 B6;
    public final Paint C0;
    public boolean C1;
    public x09 C2;
    public int C3;
    public int C4;
    public float C5;
    public final SparseIntArray C6;
    public wie D0;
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
    public yt5 F0;
    public xo6 F1;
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
    public tub I2;
    public int I3;
    public int I4;
    public FrameLayout[] I5;
    public boolean I6;
    public an J;
    public boolean J0;
    public boolean J1;
    public oqb J2;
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
    public sa9 K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public p3d L2;
    public int L3;
    public int L4;
    public v61[] L5;
    public final int[] L6;
    public b63 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public b81 M5;
    public float M6;
    public b63 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public FrameLayout N5;
    public CharSequence N6;
    public e2a O;
    public boolean O0;
    public boolean O1;
    public yt5 O2;
    public int O3;
    public int O4;
    public v61 O5;
    public CharSequence O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public int P4;
    public final boolean P5;
    public boolean P6;
    public j09 Q;
    public boolean Q0;
    public boolean Q1;
    public tfe Q2;
    public int Q3;
    public int Q4;
    public final ph8 Q5;
    public float Q6;
    public my8 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public float R5;
    public float R6;
    public zab S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public View S5;
    public float S6;
    public boolean T;
    public tta T0;
    public float T1;
    public int T2;
    public int T3;
    public boolean T4;
    public int T5;
    public float T6;
    public nqa U;
    public tta U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public int U5;
    public t09 U6;
    public boolean V;
    public tta V0;
    public float V1;
    public int V2;
    public int V3;
    public int V4;
    public int V5;
    public a19 V6;
    public o3b W;
    public tta W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public int W5;
    public ym5 W6;
    public cu8 X;
    public tta X0;
    public int X1;
    public int X2;
    public int X3;
    public int X4;
    public nn0 X5;
    public int X6;
    public pa9 Y;
    public a8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public final mk4 Y5;
    public Boolean Y6;
    public pa9 Z;
    public a8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public boolean Z4;
    public am8[] Z5;
    public TLRPC.TL_emojiStatusCollectible Z6;
    public oy8 a;
    public ym5 a0;
    public a8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public d19 a6;
    public int a7;
    public kf9 b;
    public sx5 b0;
    public ImageView b1;
    public h64 b2;
    public int b3;
    public int b4;
    public int b5;
    public float b6;
    public boolean b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public sy8 c;
    public u6a c0;
    public a8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public final ArrayList c5;
    public int c6;
    public int c7;
    public i09 d;
    public mx8 d0;
    public c90 d1;
    public float d2;
    public int d3;
    public int d4;
    public final ArrayList d5;
    public float d6;
    public int d7;
    public s09 e;
    public bj7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public byte e5;
    public final fo0 e6;
    public int e7;
    public pt1 f;
    public m39 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public boolean f5;
    public fz8 f6;
    public final y65 f7;
    public w09 g0;
    public v09 g1;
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
    public if5 h5;
    public AnimatorSet h6;
    public ci0 h7;
    public yy8 i0;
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
    public oi5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public hua k5;
    public final cz8 k6;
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
    public so2 m7;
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
    public xne p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public boolean p5;
    public boolean p6;
    public j19 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public boolean q5;
    public final bz8 q6;
    public zy8 r;
    public ye5 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public String r5;
    public float[] r6;
    public sa9 s;
    public k09 s0;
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
    public ou5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public zm3 u5;
    public final float[] u6;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public o02 v5;
    public final float[] v6;
    public AnimatorSet w;
    public xne w0;
    public boolean w1;
    public ps0 w2;
    public int w3;
    public int w4;
    public final HashSet w5;
    public boolean w6;
    public Drawable x;
    public a39 x0;
    public int x1;
    public qq0 x2;
    public int x3;
    public int x4;
    public a09 x5;
    public c09 x6;
    public Drawable y;
    public az8 y0;
    public boolean y1;
    public vub y2;
    public int y3;
    public int y4;
    public final cz8 y5;
    public float y6;
    public w29 z0;
    public boolean z1;
    public rzc z2;
    public int z3;
    public int z4;
    public final jz8 z5;
    public final RectF z6;

    public ProfileActivity(Bundle bundle, nqa nqaVar) {
        super(bundle);
        boolean z;
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new ef5(this, (byte) 1);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new xo6();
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
        this.y5 = new cz8(this, (byte) 0);
        this.z5 = new jz8(this);
        if (fna.o() >= 2) {
            z = true;
        } else {
            z = false;
        }
        this.P5 = z;
        this.Q5 = new ph8(this, (byte) 3);
        this.Y5 = new mk4(this);
        this.d6 = 1.0f;
        this.e6 = new fo0(0, new nx8(this, (byte) 7), h63.h, 380L, true);
        this.k6 = new cz8(this, (byte) 1);
        this.q6 = new bz8(this, (byte) 2);
        this.r6 = null;
        this.u6 = new float[2];
        this.v6 = new float[2];
        this.z6 = new RectF();
        this.C6 = new SparseIntArray();
        this.E6 = null;
        this.F6 = -1;
        this.L6 = new int[3];
        this.M6 = -1.0f;
        y65 y65Var = new y65();
        this.f7 = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.g7 = kn0Var;
        this.i7 = new Paint();
        this.n7 = new int[7];
        this.U = nqaVar;
        kn0Var.g = new wg9(0, false);
    }

    public static float D2(hua huaVar) {
        return (huaVar.getScaleY() * (huaVar.getTextOffsetY() - huaVar.getPivotY())) + huaVar.getPivotY();
    }

    public static void J3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ze zeVar = new ze(3, null, activity);
        zeVar.m0 = false;
        zeVar.show();
        Utilities.e.b(new dy6(zeVar, z, activity, (byte) 17));
    }

    public static boolean L2(u92 u92Var) {
        if ((u92Var.getSubtitleTextView() instanceof hua) && O2((hua) u92Var.getSubtitleTextView())) {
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

    public static boolean O2(hua huaVar) {
        CharSequence text = huaVar.getText();
        if (text != null && huaVar.getMeasuredWidth() > 0 && huaVar.getPaint().measureText(text.toString()) > (huaVar.getMaxTextWidth() - huaVar.getPaddingLeft()) - huaVar.getPaddingRight()) {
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
            if (wff.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                vm0.b(new cd0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void S3(tta ttaVar, boolean z, boolean z2) {
        int i;
        if (vs8.B(ttaVar)) {
            ttaVar.Y(z, z2);
        } else if (ttaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            ttaVar.setVisibility(i);
        }
    }

    public static SpannableStringBuilder c2(String str, int i, wie wieVar) {
        int u0 = aje.u0(i, wieVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        fk4 fk4Var = new fk4(9);
        fk4Var.w = str;
        if (fk4Var.c != null) {
            fk4Var.c = null;
            fk4Var.a();
        }
        fk4Var.f = u0;
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, 0, spannableStringBuilder.length(), 0);
        fk4[] fk4VarArr = (fk4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fk4.class);
        if (fk4VarArr != null) {
            for (fk4 fk4Var2 : fk4VarArr) {
                fk4Var2.getClass();
                fk4Var2.f = aje.u0(i, wieVar);
                fk4Var2.r = i;
                fk4Var2.s = wieVar;
                fk4Var2.n = true;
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
        zm3 zm3Var = this.u5;
        if (zm3Var != null && zm3Var.getFragmentView() != null) {
            return this.u5.getFragmentView();
        }
        return this.v5.I();
    }

    public final void A3(boolean z) {
        zrb zrbVar;
        rzc rzcVar = this.z2;
        if (rzcVar != null && (zrbVar = rzcVar.business_location) != null) {
            if (zrbVar.geo_point != null && !z) {
                mz8 mz8Var = new mz8(3, (byte) 0);
                mz8Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().C1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                zrb zrbVar2 = this.z2.business_location;
                tL_messageMediaGeo.geo = zrbVar2.geo_point;
                tL_messageMediaGeo.address = zrbVar2.address;
                tL_message.media = tL_messageMediaGeo;
                mz8Var.Y0 = false;
                mz8Var.O0(new xa7(b6f.w0, tL_message, false, false));
                presentFragment(mz8Var);
                return;
            }
            boolean z2 = y21.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void A4() {
        CharSequence charSequence;
        zy8 zy8Var = this.r;
        if (zy8Var != null) {
            if ((!this.j6 || (charSequence = this.o6) == null) && (!this.P6 || (charSequence = this.O6) == null)) {
                charSequence = this.N6;
            }
            if (zy8Var.o(charSequence, !this.J1) && this.fragmentView != null) {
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

    public final void B3(int i, qzc qzcVar, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        gz8 gz8Var = new gz8(this, qzcVar.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, qzcVar);
        gz8Var.b1 = new hz8(this, i, chatParticipant, z, zArr);
        presentFragment(gz8Var);
    }

    public final void B4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.B4(boolean):void");
    }

    public final int C2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && pe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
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
            getMessagesController().O3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof yv1) {
                    finishFragment();
                    ((yv1) eVar).e0.R1(null, str, false, false);
                }
            }
        } else {
            zm3 zm3Var = new zm3(null);
            zm3Var.s2 = str;
            presentFragment(zm3Var);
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
        kf9 kf9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        kf9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        w29 w29Var = this.z0;
        if (w29Var != null) {
            w29Var.setActive(!z);
        }
        this.actionBar.H(z);
        this.b0.setVisibility(i);
        az8 az8Var = this.y0;
        if (az8Var != null) {
            az8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        tta ttaVar = this.W0;
        if (ttaVar != null) {
            ttaVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        az8 az8Var2 = this.y0;
        if (az8Var2 != null) {
            az8Var2.setAlpha(1.0f);
        }
        w29 w29Var2 = this.z0;
        if (w29Var2 != null) {
            w29Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        zy8 zy8Var = this.r;
        if (this.j6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        zy8Var.setAlpha(f);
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
        tub tubVar;
        if (this.n0 != null && (imageView = this.o0) != null) {
            if (this.O1 && (tubVar = this.I2) != null && (tubVar.flags2 & 2048) != 0) {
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
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    public final hua F2() {
        o02 o02Var;
        hua titleTextView;
        if (this.M1 != 2 && (o02Var = this.v5) != null && o02Var.s() != null && (titleTextView = this.v5.s().getTitleTextView()) != null) {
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
        float O = ((nm.O(8.0f) + (nm.M(42.0f) * V1)) * f) + ((float) Math.floor(translationY + (emb.g(f, 1.0f, currentActionBarHeight, i) - (nm.p * 21.0f))));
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
            az8 az8Var = this.y0;
            boolean z3 = false;
            if (az8Var != null) {
                float x = mq1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - az8Var.j0) <= 0.1f && Math.abs(menuPillLeft - az8Var.k0) <= 0.1f && Math.abs(x - az8Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                az8Var.j0 = right;
                az8Var.k0 = menuPillLeft;
                if (z) {
                    az8Var.q0.f(true, menuPillLeft);
                }
                az8Var.l0 = x;
                if (z2) {
                    az8Var.invalidate();
                }
            }
            w29 w29Var = this.z0;
            if (w29Var != null) {
                float x2 = mq1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int s2 = s2();
                if (Math.abs(right - w29Var.y) > 0.1f || Math.abs(menuPillLeft - w29Var.H) > 0.1f || Math.abs(x2 - w29Var.I) > 0.1f) {
                    z3 = true;
                }
                w29Var.y = right;
                w29Var.H = menuPillLeft;
                if (z) {
                    w29Var.L.f(true, menuPillLeft);
                }
                w29Var.I = x2;
                w29Var.K = s2 + x2;
                if (z3) {
                    w29Var.invalidate();
                }
            }
        }
    }

    public final b63 G2() {
        int i;
        float f;
        b63 b63Var = this.M;
        if (b63Var == null) {
            this.y = aje.O1.getConstantState().newDrawable().mutate();
            this.L = aje.P1.getConstantState().newDrawable().mutate();
            xi7 xi7Var = this.B6;
            if (xi7Var != null) {
                boolean o = xi7Var.o(aje.I.o());
                xi7 xi7Var2 = this.B6;
                if (o) {
                    i = xi7Var2.k();
                } else {
                    i = xi7Var2.i();
                }
                if (aje.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = aje.a(0.1f, f, i);
                Drawable drawable = this.y;
                int U0 = nm.U0(this.i6, 1.0f, a, aje.u0(aje.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(U0, mode);
                this.L.setColorFilter(nm.U0(this.i6, 1.0f, -1, aje.u0(aje.X5, this.D0)), mode);
            }
            b63 b63Var2 = new b63(new vo2(this.y, this.L), getParentActivity().getDrawable(2131232833));
            this.M = b63Var2;
            return b63Var2;
        }
        return b63Var;
    }

    public final void G3() {
        oy8 oy8Var = this.a;
        if (oy8Var != null && this.c != null && oy8Var.getChildCount() > 0 && !this.H6) {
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
            cu8 cu8Var = this.X;
            if (cu8Var != null && (cu8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(ro2.p(aje.u0(aje.X5, this.D0), 100));
            }
            float f = this.i6;
            Drawable drawable = this.H;
            int[] iArr = this.n7;
            if (drawable != null) {
                int U0 = nm.U0(f, 1.0f, aje.u0(aje.ii, this.D0), aje.u0(aje.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (U0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(U0, mode));
                }
                iArr[6] = U0;
            }
            Drawable drawable2 = this.j7;
            if (drawable2 != null) {
                int u0 = aje.u0(aje.P6, this.D0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (u0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u0, mode2));
                }
                iArr[3] = u0;
            }
            Drawable drawable3 = this.k7;
            if (drawable3 != null) {
                int u02 = aje.u0(aje.p8, this.D0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (u02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(u02, mode3));
                }
                iArr[4] = u02;
            }
            Drawable drawable4 = this.l7;
            if (drawable4 != null) {
                int u03 = aje.u0(aje.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u03, mode4));
                }
                iArr[5] = u03;
            }
            so2 so2Var = this.m7;
            if (so2Var != null) {
                so2Var.y = aje.u0(aje.fk, this.D0);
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
            tg4.g(e, true);
        }
    }

    public final boolean H2() {
        rzc rzcVar;
        oqb oqbVar;
        int i = 0;
        if (!this.v2 || (rzcVar = this.z2) == null || (oqbVar = rzcVar.bot_info) == null) {
            return false;
        }
        if (oqbVar.privacy_policy_url == null) {
            ArrayList<lqb> arrayList = oqbVar.commands;
            int size = arrayList.size();
            while (i < size) {
                lqb lqbVar = arrayList.get(i);
                i++;
                if ("privacy".equals(lqbVar.command)) {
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
                vb6 vb6Var = new vb6(getParentActivity(), 2, 0.6f);
                vb6Var.a = this.V4;
                vb6Var.p = -this.a.getPaddingTop();
                this.c.v0(vb6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void H4() {
        boolean z;
        rzc rzcVar;
        if (this.b1 == null) {
            return;
        }
        if (this.H2 == null && (((rzcVar = this.z2) != null && rzcVar.ttl_period > 0) || (this.y2 != null && pe2.y(13, this.I2) && this.y2.ttl_period > 0))) {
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
        w29 w29Var = this.z0;
        if (w29Var != null) {
            w29Var.setActive(!z);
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
        tta ttaVar = this.W0;
        if (ttaVar != null) {
            ttaVar.setVisibility(i);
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
        ofFloat.addListener(new lz8(this, z, (byte) 0));
        if (!z) {
            this.g5 = true;
            G3();
            nm.Z2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(h63.f);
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
        vub vubVar;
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
        sa9 sa9Var = this.s;
        if (sa9Var != null && sa9Var.getVisibility() != 8) {
            sa9 sa9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = nm.m;
            } else {
                i2 = 0;
            }
            sa9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - nm.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (pe2.T(this.I2) && !this.I2.megagroup && (vubVar = this.y2) != null && vubVar.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    sa9 sa9Var3 = this.s;
                    if (z3) {
                        sa9Var3.setTag(null);
                    } else {
                        sa9Var3.setTag(0);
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
                        this.w.addListener(new bz8(this, (byte) 3));
                        this.w.start();
                    } else {
                        sa9 sa9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        sa9Var4.setScaleX(f);
                        sa9 sa9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        sa9Var5.setScaleY(f2);
                        sa9 sa9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        sa9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        az8 az8Var = this.y0;
        if (az8Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - nm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = nm.m;
            } else {
                i = 0;
            }
            az8Var.m0 = measuredWidth;
            az8Var.o0 = z3;
            az8Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            az8Var.invalidate();
        }
        w29 w29Var = this.z0;
        if (w29Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = nm.m;
            }
            w29Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    public final boolean J2() {
        if (this.h1 != 0 && getMessagesController().E0().f(this.h1)) {
            return true;
        }
        return false;
    }

    public final void J4() {
        loa loaVar;
        zoa zoaVar;
        kd6 kd6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.C6.clear();
        v09 v09Var = this.g1;
        if (v09Var != null) {
            v09Var.a(this.B6, true);
        }
        zy8 zy8Var = this.r;
        if (zy8Var != null) {
            if (zy8Var.getTag() instanceof Integer) {
                u06 = aje.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = aje.u0(aje.v8, this.D0);
            }
            this.r.setTextColor(ro2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        t09 t09Var = this.U6;
        float f = -0.1f;
        if (t09Var != null) {
            t09Var.a(ro2.f(this.o2, aje.q1(0.5f, aje.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.B6 != null) {
                u04 = -1;
            } else {
                u04 = aje.u0(aje.p8, this.D0);
            }
            aVar.M(ro2.f(this.i6, u04, aje.u0(aje.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            xi7 xi7Var = this.B6;
            if (xi7Var != null) {
                u05 = 1090519039;
            } else if (xi7Var != null) {
                u05 = 553648127;
            } else {
                u05 = aje.u0(aje.Z7, this.D0);
            }
            aVar2.L(ro2.f(this.i6, u05, aje.u0(aje.t8, this.D0)), false);
        }
        if (this.y != null) {
            xi7 xi7Var2 = this.B6;
            if (xi7Var2 != null) {
                int g = xi7Var2.g();
                boolean o = this.B6.o(aje.I.o());
                xi7 xi7Var3 = this.B6;
                if (o) {
                    i = xi7Var3.k();
                } else {
                    i = xi7Var3.i();
                }
                int f2 = ro2.f(0.4f, g, i);
                if (!aje.I.o()) {
                    f = -0.08f;
                }
                u03 = aje.a(0.1f, f, f2);
            } else {
                u03 = aje.u0(aje.ii, this.D0);
            }
            this.y.setColorFilter(nm.U0(this.i6, 1.0f, u03, aje.u0(aje.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.B6 != null) {
                u02 = -1;
            } else {
                u02 = aje.u0(aje.ji, this.D0);
            }
            this.L.setColorFilter(nm.U0(this.i6, 1.0f, u02, aje.u0(aje.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            if (this.B6 != null) {
                u0 = -1;
            } else {
                u0 = aje.u0(aje.ei, this.D0);
            }
            pt1Var.setTextColor(ro2.f(this.o2, ro2.f(this.i6, u0, aje.u0(aje.xj, this.D0)), -1));
        }
        c90 c90Var = this.d1;
        if (c90Var != null && (kd6Var = (kd6) c90Var.e) != null) {
            kd6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.B6 == null) {
                i2 = ro2.f(this.W1, aje.u0(aje.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        m39 m39Var = this.f0;
        if (m39Var != null) {
            m39Var.setColor(this.B6);
        }
        nm.e0(this.a, new px8(this, (byte) 3));
        my8 my8Var = this.R;
        if (my8Var != null && (zoaVar = my8Var.z0) != null) {
            zoaVar.updateColors();
        }
        my8 my8Var2 = this.R;
        if (my8Var2 != null && (loaVar = my8Var2.O) != null) {
            loaVar.p();
        }
        K4();
        j4();
        az8 az8Var = this.y0;
        if (az8Var != null) {
            az8Var.f(true, true);
        }
        w29 w29Var = this.z0;
        if (w29Var != null) {
            w29Var.c();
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
        gj7 messagesController = getMessagesController();
        rzc rzcVar = this.z2;
        messagesController.getClass();
        return gj7.U2(rzcVar);
    }

    public final void K3() {
        mx8 mx8Var = this.d0;
        if (mx8Var != null) {
            if (this.v1) {
                mx8Var.I = (byte) 6;
            } else if (this.t1) {
                mx8Var.I = (byte) 5;
            } else if (this.v2) {
                mx8Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                mx8Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                tub O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (pe2.T(O0)) {
                    boolean n0 = pe2.n0(O0);
                    mx8 mx8Var2 = this.d0;
                    if (n0) {
                        mx8Var2.I = (byte) 3;
                        return;
                    } else if (pe2.c0(O0)) {
                        mx8Var2.I = (byte) 4;
                        return;
                    } else {
                        mx8Var2.I = (byte) 1;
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
                int u0 = aje.u0(aje.gi, this.D0);
                int u02 = aje.u0(aje.hi, this.D0);
                int u03 = aje.u0(aje.fi, this.D0);
                if (this.B6 != null && aje.d1(u0)) {
                    u0 = aje.a(0.05f, -0.04f, this.B6.c(false));
                    xi7 xi7Var = this.B6;
                    if (xi7Var != null) {
                        int d = xi7Var.d(aje.I.o());
                        u02 = aje.z(aje.I.o(), aje.u0(aje.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                sa9 sa9Var = this.K6;
                sa9 sa9Var2 = this.s;
                int[] iArr = this.L6;
                if (sa9Var != sa9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.K6 = sa9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231207).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    vo2 vo2Var = new vo2(mutate, aje.g0(nm.M(56.0f), u0, u02), 0, 0);
                    int M = nm.M(56.0f);
                    int M2 = nm.M(56.0f);
                    vo2Var.e = M;
                    vo2Var.f = M2;
                    this.s.setBackground(vo2Var);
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
            int[] iArr = uqa.i2;
            int A = ss6.A(6.666f, di0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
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

    public final boolean M2(u92 u92Var) {
        String str;
        o02 o02Var = this.v5;
        if (((o02Var instanceof yv1) && !((yv1) o02Var).B4) || !(u92Var.getSubtitleTextView() instanceof hua)) {
            return false;
        }
        CharSequence text = ((hua) u92Var.getSubtitleTextView()).getText();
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
        oi5 oi5Var = this.k0;
        if (oi5Var == null) {
            return;
        }
        oi5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final int N1(int i, Boolean bool) {
        int i2;
        if (this.B6 != null) {
            int u0 = aje.u0(aje.m8, this.D0);
            int f = ro2.f(0.5f, this.B6.m(aje.I.o()), this.B6.n(aje.I.o()));
            if (!aje.d1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return aje.a(-0.2f, 0.2f, aje.q1(0.7f, f));
                }
                return f;
            }
            boolean o = aje.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = aje.q1(0.7f, f);
            } else {
                i2 = f;
            }
            return aje.z(o, u0, f, i, i2);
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
        d19 d19Var = this.a6;
        if (d19Var != null) {
            d19Var.c(f);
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
            cz8 cz8Var = this.k6;
            cz8Var.getClass();
            cz8Var.a(aVar, valueOf);
            if (this.i6 <= 0.0f && this.o2 > 0.0f) {
                pt1 pt1Var = this.f;
                int i = -1;
                if (this.B6 != null) {
                    f = -1;
                } else {
                    f = ro2.f(this.o2, aje.u0(aje.ei, this.D0), -1);
                }
                pt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 == null) {
                    i = ro2.f(this.o2, aje.u0(aje.p8, this.D0), -1);
                }
                aVar2.M(i, false);
            }
        }
    }

    public final void O3(vub vubVar) {
        boolean z;
        vub vubVar2;
        vub vubVar3;
        this.y2 = vubVar;
        if (vubVar != null) {
            long j = vubVar.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().h0(this.p1, this.classGuid, this.j1);
            }
        }
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.setChatInfo(this.y2);
        }
        ye5 ye5Var = this.r0;
        if (ye5Var != null && !this.t1) {
            ye5Var.setChatInfo(this.y2);
        }
        az8 az8Var = this.y0;
        if (az8Var != null && (vubVar3 = this.y2) != null) {
            az8Var.setStories(vubVar3.stories);
        }
        w29 w29Var = this.z0;
        if (w29Var != null) {
            w29Var.c();
        }
        yy8 yy8Var = this.i0;
        if (yy8Var != null) {
            yy8Var.setHasStories(j3());
        }
        h2();
        if (this.i1 != 0) {
            boolean z2 = y21.a;
            if (!getMessagesController().U3() && (vubVar2 = this.y2) != null && vubVar2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.Q(38, z);
            mx8 mx8Var = this.d0;
            if (mx8Var != null) {
                mx8Var.o(3, z);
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
                o3b o3bVar = this.W;
                if (o3bVar != null) {
                    o3bVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                az8 az8Var = this.y0;
                if (az8Var != null) {
                    az8Var.invalidate();
                }
                w29 w29Var = this.z0;
                if (w29Var != null) {
                    w29Var.r = nm.V1(0.0f, this.r6[4], f);
                    this.z0.s = nm.V1(0.0f, this.r6[5], l);
                    w29 w29Var2 = this.z0;
                    w29Var2.w = true;
                    w29Var2.invalidate();
                }
                t09 t09Var = this.U6;
                if (t09Var != null) {
                    t09Var.setAlpha((int) nm.V1(0.0f, this.r6[6], l));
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
                mx8 mx8Var = this.d0;
                if (mx8Var != null) {
                    mx8Var.setAlpha(nm.V1(0.0f, this.r6[3], f));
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
                bj7 bj7Var = new bj7(this.currentAccount, a());
                this.e0 = bj7Var;
                rzc rzcVar = this.z2;
                if (rzcVar != null && (document = rzcVar.saved_music) != null) {
                    ArrayList arrayList = bj7Var.c;
                    arrayList.clear();
                    bj7Var.b();
                    arrayList.add(0, bj7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((xa7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((xa7) this.e0.c.get(0));
            }
            showDialog(new j40(getParentActivity(), this.D0));
        }
    }

    public final void P3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.Z6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.Z6 = tL_emojiStatusCollectible;
                ym5 ym5Var = this.W6;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.Y6 = null;
                    this.W6 = new ym5(getParentActivity(), 3);
                    this.X6 = aje.s(tL_emojiStatusCollectible.center_color | (-16777216), aje.q1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.W6.setPadding(nm.M(4.0f), 0, nm.M(4.0f), nm.M(2.0f));
                    this.W6.k(aje.q1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.W6, nqh.c(24.0f, -1));
                    this.W6.x(9.33f);
                    ym5 ym5Var2 = this.W6;
                    Typeface o = nm.o();
                    ym5Var2.L.x(o);
                    ym5Var2.N.setTypeface(o);
                    this.W6.v(tL_emojiStatusCollectible.title);
                    ym5 ym5Var3 = this.W6;
                    ym5Var3.d = -1L;
                    ym5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    ym5 ym5Var4 = this.W6;
                    ym5Var4.getClass();
                    ym5Var4.H = nm.O(4.0f);
                    ym5Var4.I = nm.O(2.66f);
                    this.W6.t();
                    this.W6.s(16.0f);
                    this.W6.y();
                    this.W6.setOnClickListener(new by8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < nm.M(82.0f)) {
                        this.Y6 = Boolean.FALSE;
                        this.W6.setAlpha(0.0f);
                    }
                    h4();
                    ym5 ym5Var5 = this.W6;
                    Objects.requireNonNull(ym5Var5);
                    nm.i3(new ni(ym5Var5, (byte) 7), 6000L);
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
                    if (pe2.c0(getMessagesController().O0(Long.valueOf(this.i1)))) {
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
                uj9.B0(a(), this);
                return;
            case 9:
                h3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ze zeVar = new ze(3, this.D0, getParentActivity());
                zeVar.r(200L);
                gj7.w1(this.currentAccount).S1().j(a(), new aa5(this, zeVar, (byte) 26), true, this.D0);
                return;
            case 13:
                n3(true);
                return;
            case 14:
                u3();
                return;
            case 15:
                qzc f3 = getUserConfig().f();
                if (f3 != null) {
                    g16 K = g16.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232335, ki6.M0(2131746064, null), new vc6(this, (byte) 28), false);
                    K.b(2131232118, ki6.M0(2131746242, null), new jy8(f3, (byte) 0), false);
                    K.b(2131232131, ki6.M0(2131746184, null), new s4b(this, (byte) 1), false);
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
                presentFragment(new zja(null));
                return;
            default:
                return;
        }
    }

    public final void Q3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof w8f) {
            this.i0.w(null, null, s);
        } else if (s instanceof rn) {
            rn rnVar = (rn) s;
            this.i0.w(null, null, rnVar);
            if (z) {
                rnVar.f(this.i0);
            }
        } else {
            yt5 D = this.r0.D(0);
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

    public final void R2(Context context, long j, qxb qxbVar) {
        int i = this.currentAccount;
        if (qxbVar == null) {
            ai1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            ai1.S0(context, i, qxbVar, j, this.D0);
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
            gj7.w1(i).U(this.o5, j3);
        } else {
            gj7.w1(i).g0(this.o5, this.n5, j3);
        }
        this.n5 = 0;
        w4(false, false);
        u31 u31Var = new u31(getParentActivity(), this.D0);
        u31Var.h(2131623982, new String[0]);
        u31Var.b.setText(ki6.M0(2131745968, null));
        u41.b0(this).b(u31Var, 1500).j();
    }

    public final void T1() {
        kg9 kg9Var;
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
                    kg9Var = null;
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
                    oy8 oy8Var = this.a;
                    View I = oy8Var.I(view);
                    if (I != null) {
                        kg9Var = oy8Var.W(I);
                    }
                    kg9Var = (ue9) kg9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (kg9Var != null) {
                    i = kg9Var.b();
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
                    a = trh.a((-top) / nm.M(12.0f), 0.0f, 1.0f);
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
                    ue9 ue9Var = (ue9) this.a.N(i4);
                    if (ue9Var != null && ue9Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new sx8(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.g6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.g6.setInterpolator(h63.f);
                    this.g6.addListener(new bz8(this, (byte) 1));
                    this.g6.setDuration(150L);
                    this.g6.start();
                    yv7.e().k(yv7.A4, Boolean.TRUE);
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

    public final void T2(ni2[] ni2VarArr) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.o5);
        tLMethod.id = this.n5;
        tLMethod.reaction_peer = getMessagesController().n1(this.h1);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ag1((byte) 6));
        ni2 ni2Var = ni2VarArr[0];
        if (ni2Var != null && ni2Var.b()) {
            getMessagesController().e0(-this.o5, getMessagesController().b2(Long.valueOf(this.h1)));
        }
        this.n5 = 0;
        w4(false, false);
        u41.b0(this).E(this.D0).j();
    }

    public final void T3(a09 a09Var) {
        if (this.x5 == a09Var) {
            return;
        }
        this.x5 = a09Var;
        nm.e0(this.a, new px8(this, (byte) 1));
    }

    public final void U1() {
        int i;
        my8 my8Var = this.R;
        if (my8Var != null) {
            if (!this.j6 && this.i6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            my8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(Context context, long j, View view, int i, float f, float f2) {
        qzc b2;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        i09 i09Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i >= this.q4 && i < this.r4) {
                nc E0 = getMessagesController().E0();
                int i2 = i - this.q4;
                e5d e5dVar = E0.d;
                if (e5dVar != null && i2 < e5dVar.keys.size()) {
                    String str = E0.d.keys.get(i2).provider;
                    if (!TextUtils.equals(str, E0.d.active_provider)) {
                        e5d e5dVar2 = E0.d;
                        if (e5dVar2 != null) {
                            e5dVar2.active_provider = str;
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
                qzc b22 = getMessagesController().b2(Long.valueOf(this.h1));
                rzc rzcVar = this.z2;
                if (rzcVar != null && rzcVar.starref_program != null) {
                    long e = getUserConfig().e();
                    bv0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new wze(this, context, e, (byte) 7));
                } else if (b22 != null && b22.bot_can_edit) {
                    presentFragment(new dc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().t2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                u41.A(this, z, null).j();
                m4();
                int i3 = this.U3;
                if (i3 >= 0 && (i09Var = this.d) != null) {
                    i09Var.g(i3);
                }
            } else if (i == this.d4) {
                qzc b23 = getMessagesController().b2(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b23.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.r5);
                bundle.putString("first_name_card", this.s5);
                bundle.putString("last_name_card", this.t5);
                bw2 bw2Var = new bw2(bundle, this.D0);
                bw2Var.S = new hy8(this, b23);
                presentFragment(bw2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) qk.f0(getParentActivity(), ki6.M0(2131751431, null), ki6.M0(2131751515, null), ki6.M0(2131751514, null), ki6.M0(2131751521, null), new px8(this, (byte) 2), this.D0, false).d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = ki6.M0(2131745773, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745794, null);
                tub O0 = getMessagesController().O0(Long.valueOf(-this.o5));
                ni2[] ni2VarArr = new ni2[1];
                if (O0 != null && pe2.w(2, O0)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    ni2 ni2Var = new ni2(1, this.D0, getParentActivity());
                    ni2VarArr[0] = ni2Var;
                    ni2Var.setBackgroundDrawable(aje.L0(false));
                    ni2VarArr[0].e(ki6.M0(2131753681, null), "", true, false, false);
                    ni2 ni2Var2 = ni2VarArr[0];
                    if (ki6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    ni2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(ni2VarArr[0], nqh.o(-1, -2));
                    ni2VarArr[0].setOnClickListener(new si(ni2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ki6.M0(2131745792, null), new ed8(this, ni2VarArr, (byte) 17));
                alertDialog$Builder.g(ki6.M0(2131752532, null), new q78((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    cke.X(textView2, aje.k7, null);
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
                getMessagesController().A5(null, this.h1);
                if (u41.a(this)) {
                    u41.d(this, false).j();
                }
            } else if (i == this.e4) {
                gs0.a(this, this.currentAccount, getMessagesController().b2(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            } else if (i == this.Y3) {
                u3();
            } else if (i == this.Z3) {
                uj9.B0(a(), this);
            } else if (i >= this.F4 && i < this.G4) {
                boolean isEmpty = this.G2.isEmpty();
                vub vubVar = this.y2;
                if (!isEmpty) {
                    chatParticipant = vubVar.participants.participants.get(((Integer) this.G2.get(i - this.F4)).intValue());
                } else {
                    chatParticipant = vubVar.participants.participants.get(i - this.F4);
                }
                h(chatParticipant, false, false, view);
            } else if (i == this.H4) {
                v3();
            } else if (i == this.P3) {
                D3(f, f2, i, view);
            } else if (i == this.w4) {
                if (this.I2 != null) {
                    showDialog(new tq2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
                    showDialog(new tq2(this, b2.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof jub) {
                    qj6 qj6Var = new qj6(5);
                    qj6Var.p0 = -this.i1;
                    qj6Var.K0 = (jub) this.y2.location;
                    presentFragment(qj6Var);
                }
            } else if (i == this.X4) {
                q3(false);
            } else if (i == this.I4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                uh2 uh2Var = new uh2(bundle3);
                uh2Var.J0(this.y2);
                presentFragment(uh2Var);
            } else if (i == this.J4) {
                presentFragment(new hw0(this.i1));
            } else if (i == this.K4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                uh2 uh2Var2 = new uh2(bundle4);
                uh2Var2.J0(this.y2);
                presentFragment(uh2Var2);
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
                presentFragment(new z9b(bundle5));
            } else if (i == this.R4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                uh2 uh2Var3 = new uh2(bundle6);
                uh2Var3.J0(this.y2);
                presentFragment(uh2Var3);
            } else if (i == this.j3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.l3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                p3d p3dVar = this.L2;
                privacySettingsActivity.d = p3dVar;
                if (p3dVar != null) {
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
                presentFragment(new kf6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(qk.R(this, this.D0));
            } else if (i == this.v3) {
                e21.u(getParentActivity(), ki6.M0(2131743689, null));
            } else if (i == this.w3) {
                e21.u(getParentActivity(), ki6.M0(2131746347, null));
            } else if (i == this.z3) {
                J3(getParentActivity(), false);
            } else if (i == this.A3) {
                J3(getParentActivity(), true);
            } else if (i == this.B3) {
                tg4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M02 = ki6.M0(2131754073, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    zeVar2.V = ki6.M0(2131689472, null);
                    alertDialog$Builder2.j(ki6.M0(2131747396, null), new nx8(this, (byte) 2));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    showDialog(zeVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new mg1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new v8(3));
            } else if (i == this.S2) {
                u3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new s7b());
            } else if (i == this.k4) {
                presentFragment(new ade());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                z35.c1(false, ml0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                ps0 ps0Var = this.w2;
                if (ps0Var != null) {
                    ps0Var.k(!ps0Var.f(), new fw8(this, view, (byte) 5));
                }
            } else if (i == this.botPermissionBiometry) {
                qq0 qq0Var = this.x2;
                if (qq0Var != null) {
                    qq0Var.f = true;
                    qq0Var.e = !qq0Var.e;
                    qq0Var.i();
                    ((tfe) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                tfe tfeVar = (tfe) view;
                tfeVar.setChecked(!tfeVar.d());
                if (this.z4 > 0) {
                    getConnectionsManager().cancelRequest(this.z4, true);
                }
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = getMessagesController().s1(this.h1);
                boolean d = tfeVar.d();
                tLMethod2.enabled = d;
                rzc rzcVar2 = this.z2;
                if (rzcVar2 != null) {
                    rzcVar2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(tLMethod2, new eh7(this, r1, (byte) 15));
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
                a19 a19Var = this.V6;
                if ((a19Var == null || !a19Var.a()) && !f2(i, view)) {
                    dge dgeVar = (dge) view;
                    if (dgeVar.d.getDrawable() != null) {
                        t3(dgeVar.getImageView());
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
        oi5 oi5Var = this.k0;
        if (oi5Var == null) {
            return;
        }
        oi5Var.setProgress(0.0f);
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
            zy8 zy8Var = this.r;
            if (zy8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = zy8Var.getAlpha();
            }
            this.M6 = alpha;
        } else {
            int i = (this.h1 > b6f.h(this.currentAccount).n ? 1 : (this.h1 == b6f.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.C5;
            if (i == 0) {
                this.M6 = (1.0f - f3) * f2;
            } else {
                this.M6 = f2 * f3;
            }
        }
        if (this.h1 == b6f.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.E5) {
            this.D5 = nm.M(28.0f) * this.M6;
            zy8 zy8Var2 = this.r;
            if (zy8Var2 != null) {
                zy8Var2.setTranslationX(u2(this.Q6, this.S6));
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
        t09 t09Var = this.U6;
        if (t09Var != null) {
            t09Var.e = 1.0f - f;
            t09Var.invalidateSelf();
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
        SharedPreferences g1 = gj7.g1();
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

    public final void W1() {
        boolean z;
        o3b o3bVar = this.W;
        if (o3bVar != null) {
            if (!this.j6 && this.p6) {
                z = true;
            } else {
                z = false;
            }
            o3bVar.setVisibility(z);
        }
    }

    public final void W2() {
        TLRPC.Document e;
        n41 h;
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
                    if (j != 0 && (e = cn.e(this.currentAccount, j)) != null && (h = u41.b0(this).h(e, 1, new px8(this, (byte) 4))) != null) {
                        h.j();
                    }
                }
            } else if (g2()) {
            } else {
                x3(false);
            }
        }
    }

    public final void W3(rzc rzcVar, g19 g19Var, x09 x09Var) {
        boolean z;
        this.z2 = rzcVar;
        o3b o3bVar = this.W;
        if (o3bVar != null) {
            o3bVar.set(rzcVar.stars_rating);
        }
        az8 az8Var = this.y0;
        if (az8Var != null) {
            az8Var.setStories(this.z2.stories);
        }
        w29 w29Var = this.z0;
        if (w29Var != null) {
            w29Var.c();
        }
        yy8 yy8Var = this.i0;
        if (yy8Var != null) {
            yy8Var.setHasStories(j3());
        }
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.setUserInfo(this.z2);
        }
        g19 g19Var2 = this.A2;
        if (g19Var2 == null) {
            this.A2 = g19Var;
        } else {
            g19Var = g19Var2;
        }
        if (g19Var == null) {
            g19Var = new g19(this.currentAccount);
            this.A2 = g19Var;
        }
        vc6 vc6Var = new vc6(this, (byte) 25);
        if (g19Var.c) {
            vc6Var.run();
        } else {
            g19Var.h.add(vc6Var);
        }
        this.A2.b(this.z2);
        x09 x09Var2 = this.C2;
        if (x09Var2 == null) {
            this.C2 = x09Var;
        } else {
            x09Var = x09Var2;
        }
        boolean z2 = true;
        if (x09Var == null) {
            x09Var = x09.c(this.currentAccount, this.z2, x09Var);
            this.C2 = x09Var;
            if (x09Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (x09Var != null) {
            vc6 vc6Var2 = new vc6(this, (byte) 20);
            if (x09Var.b) {
                vc6Var2.run();
            } else {
                x09Var.h.add(vc6Var2);
            }
        }
        tta ttaVar = this.W0;
        if (ttaVar != null) {
            slc T2 = getMessagesController().T2(this.h1);
            if (T2 != null && !(T2 instanceof tlc)) {
                z2 = false;
            }
            ttaVar.Q(20, z2);
            boolean H2 = H2();
            tta ttaVar2 = this.W0;
            if (H2) {
                ttaVar2.S(44);
            } else {
                ttaVar2.u(44);
            }
        }
    }

    @Override
    public final void X() {
        nqa nqaVar;
        my8 my8Var = this.R;
        if (my8Var != null && (nqaVar = this.U) != null) {
            my8Var.setNewMediaCounts(nqaVar.c);
        }
        if (this.d != null) {
            w4(false, false);
        }
        d0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void X1(int i) {
        boolean A0 = uqa.A0(this.R.getClosestTab());
        if (i == this.a7 && A0 == this.b7) {
            return;
        }
        this.a7 = i;
        this.b7 = A0;
        if (A0) {
            v61[] v61VarArr = this.L5;
            if (i > 0) {
                v61VarArr[0].i(ki6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                v61VarArr[0].i(this.K5, true, true);
            }
        } else if (i <= 0 && gj7.w1(this.currentAccount).r5()) {
            this.L5[0].i(this.J5, true, true);
        } else {
            this.L5[0].i(ki6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize z2;
        if (tL_error == null) {
            qzc b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().p4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            vgd vgdVar = (vgd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
            TLRPC.PhotoSize y = og4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(arrayList, 800, false, null, false);
            if (vgdVar.photo.video_sizes.isEmpty()) {
                z2 = null;
            } else {
                z2 = og4.z(1000, vgdVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = vgdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.M2 != null) {
                og4.I(this.currentAccount);
                File M = og4.M(y, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.M2, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String k = emb.k(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                xt5.z().P(k, emb.k(sb2, y.location.local_id, "@50_50"), yt5.m(this.currentAccount, 1, b2));
            }
            if (z2 != null && str != null) {
                og4.I(this.currentAccount);
                new File(str).renameTo(og4.M(z2, "mp4", true, true));
            } else if (y2 != null && this.N2 != null) {
                og4.I(this.currentAccount);
                File M2 = og4.M(y2, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.N2, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            rzc c2 = getMessagesController().c2(this.h1);
            if (c2 != null) {
                c2.profile_photo = vgdVar.photo;
                getMessagesStorage().q2(c2, false);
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
        ye5 ye5Var = this.r0;
        ye5Var.L0 = true;
        ye5Var.O0 = this.O2;
        ye5Var.u1 = null;
        ye5Var.v1 = null;
        ye5Var.setCreateThumbFromParent(false);
        B4(true);
        Z3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(gj7.A5));
        getNotificationCenter().k(yv7.l0, new Object[0]);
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
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - k2()) + currentActionBarHeight + i, h63.h);
                return;
            }
            this.a.C0(0, view.getTop() - r2(), h63.h);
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
                this.a.C0(0, (int) (this.T1 - k2()), h63.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < k2() * 0.6f) {
                this.a.C0(0, (int) this.T1, h63.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, h63.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - r2(), h63.h);
        }
    }

    public final void Y1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Y1(boolean):void");
    }

    public final void Y2(p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (p3cVar == null && p3cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(yt5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                C4();
                i09 i09Var = this.d;
                if (i09Var != null) {
                    i09Var.f();
                }
                k3(true);
            }
            ye5 ye5Var = this.r0;
            yt5 e = yt5.e(this.N2);
            this.O2 = e;
            ye5Var.A(e, yt5.e(this.M2));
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
            if (p3cVar != null) {
                tLMethod.file = p3cVar;
                tLMethod.flags |= 1;
            }
            if (p3cVar2 != null) {
                tLMethod.video = p3cVar2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod.video_emoji_markup = videoSize;
                tLMethod.flags |= 16;
            }
            this.D6 = getConnectionsManager().sendRequest(tLMethod, new eh7(this, str, (byte) 16));
        }
        this.actionBar.y().requestLayout();
    }

    public final void Y3() {
        am8[] am8VarArr;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        this.a6 = new d19(this.glassEngine, baseSimpleGlass);
        nn0 m = ksg.m(this.D0);
        boolean z = this.P5;
        if (z) {
            my8 my8Var = this.R;
            kn0 kn0Var = this.a6.g;
            cn3 cn3Var = my8Var.G0;
            zoa zoaVar = my8Var.z0;
            if (zoaVar != null) {
                in0 c = kn0Var.c(zoaVar, m, false);
                c.s(nm.M(18.0f));
                c.r(nm.M(6.666f));
                zoaVar.setBlurredBackground(c);
                zoaVar.invalidate();
                if (cn3Var != null) {
                    in0 c2 = kn0Var.c(cn3Var, m, false);
                    c2.s(nm.M(24.0f));
                    c2.r(nm.M(7.0f));
                    cn3Var.setBlurredBackground(c2);
                    cn3Var.invalidate();
                }
                my8Var.P1 = kn0Var;
                my8Var.Q1 = m;
                loa loaVar = my8Var.O;
                if (loaVar != null) {
                    loaVar.k(kn0Var, m);
                }
            }
        }
        if (z && (am8VarArr = this.Z5) != null) {
            for (am8 am8Var : am8VarArr) {
                in0 c3 = this.a6.g.c(am8Var, m, false);
                c3.r(nm.M(8.0f));
                c3.s(nm.M(22.0f));
                am8Var.setBackground(c3);
            }
        }
        v09 v09Var = this.g1;
        if (v09Var != null) {
            d19 d19Var = this.a6;
            int i = v09Var.L;
            boolean z2 = v09Var.c;
            if (d19Var.j != i || d19Var.k != z2) {
                d19Var.j = i;
                d19Var.k = z2;
                d19Var.b();
            }
        }
        this.a6.c(this.b6);
        mx8 mx8Var = this.d0;
        if (mx8Var != null) {
            mx8Var.setGlassFactory(this.a6.c);
        }
        m39 m39Var = this.f0;
        if (m39Var != null) {
            m39Var.setGlassFactory(this.a6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.a6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.B5, this.simpleActionBar, this.D0);
        mta mtaVar = this.simpleActionBar;
        d19 d19Var2 = this.a6;
        kn0 kn0Var2 = d19Var2.e;
        a75 a75Var = d19Var2.f;
        mtaVar.E0 = kn0Var2;
        mtaVar.F0 = a75Var;
        mtaVar.setBackground(null);
        this.X5 = ksg.m(this.D0);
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
        sz8 sz8Var = this.B5;
        sz8Var.addView(this.S5, sz8Var.indexOfChild(this.c0), nqh.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new vc6(this, (byte) 24));
        M1();
        q4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new c90(context, this.W0.getPopupLayout().getSwipeBack(), new ny8(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = aje.u0(aje.h6, this.D0);
            c90 c90Var = this.d1;
            kd6 kd6Var = (kd6) c90Var.e;
            if (kd6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ki6.M0(2131753802, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) nm.P2(ki6.M0(2131753801, null), u0, new qz(c90Var, (byte) 9)));
                kd6Var.setText(spannableStringBuilder);
            }
        }
        rzc rzcVar = this.z2;
        if (rzcVar == null) {
            vub vubVar = this.y2;
            if (vubVar != null) {
                i = vubVar.ttl_period;
            } else {
                i = 0;
            }
        } else {
            i = rzcVar.ttl_period;
        }
        xne a = xne.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, ki6.M0(2131753800, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        f4();
    }

    public final void Z2(TLObject tLObject, rzc rzcVar, gqb gqbVar, TLRPC.TL_error tL_error) {
        String str;
        if (emb.d(hqb.boolTrue, tLObject)) {
            n41 Q = u41.b0(this).Q(2131623990, 36, ki6.M0(2131746422, null));
            Q.j = 5000;
            Q.j();
            return;
        }
        int i = rzcVar.flags2;
        if (gqbVar == null) {
            rzcVar.flags2 = i & (-33);
        } else {
            rzcVar.flags2 = i | 32;
        }
        rzcVar.birthday = gqbVar;
        getMessagesStorage().q2(rzcVar, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ki6.M0(2131746418, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131746419, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        du2.v(null, 2131743328, u41.b0(this), 2131624012, 36);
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
            oi5 oi5Var = this.k0;
            if (z) {
                oi5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(oi5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new lz8(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        oi5 oi5Var2 = this.k0;
        if (z) {
            oi5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        oi5Var2.setAlpha(0.0f);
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
            a19 a19Var = this.V6;
            if (a19Var != null) {
                a19Var.b(this.C2);
                this.V6.invalidate();
                return;
            }
            a19 a19Var2 = new a19(this, this.C2);
            this.V6 = a19Var2;
            ((FrameLayout) this.fragmentView).addView(a19Var2, nqh.e(-1, -1, 55));
        }
    }

    public final boolean a3(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        gj7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (pe2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = g36.s1;
        g36.A0(parentActivity, this, u41.b0(this), z2);
        if (!z || this.X4 != -1) {
            C4();
            i09 i09Var = this.d;
            if (i09Var != null) {
                i09Var.f();
            }
        }
        if (eVar instanceof yv1) {
            ((yv1) eVar).lc(false, true);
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
        final rzc rzcVar = this.z2;
        if (rzcVar != null && rzcVar.stars_rating != null) {
            dz0 j2 = vs8.j(getParentActivity(), false, 1, null);
            qy0 qy0Var2 = j2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231169, 0, 0, this.D0);
            if (a() != b6f.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(rzcVar.stars_rating);
            limitPreviewView.setTranslationY(-nm.M(14.0f));
            linearLayout.addView(limitPreviewView, nqh.t(-1, -2, 17, 0, 20, 0, 10));
            byte b = 8;
            if (rzcVar.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, nqh.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                TextView[] textViewArr = new kd6[2];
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
                    cke.X(textViewArr[i4], aje.s6, null);
                    cke.G(textViewArr[i4], aje.Rc, null);
                    frameLayout.addView(textViewArr[i4], nqh.e(-1, -1, 119));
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
                final gb7 gb7Var = new gb7(textViewArr, (byte) 21);
                if (a() == b6f.h(this.currentAccount).e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long j3 = rzcVar.stars_rating.stars;
                oqc oqcVar = rzcVar.stars_my_pending_rating;
                qy0Var = qy0Var2;
                if (oqcVar != null) {
                    j = oqcVar.stars - j3;
                } else {
                    j = 0;
                }
                long j4 = (-j3) - j;
                int max = Math.max(1, (rzcVar.stars_my_pending_rating_date - ConnectionsManager.getInstance(this.currentAccount).getCurrentTime()) / 86400);
                long j5 = rzcVar.stars_my_pending_rating.stars;
                long j6 = rzcVar.stars_rating.stars;
                long j7 = j5 - j6;
                if ((j6 >= 0 || z2) && (!z2 || j4 <= 0)) {
                    charSequence = " ";
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = ki6.H(',', "StarRatingFuture", max);
                    String H2 = ki6.H(',', "StarRatingFuturePendingPoints", (int) j7);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[0] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i2] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append(charSequence);
                    dz0Var = j2;
                    spannableStringBuilder.append((CharSequence) nm.I2(nm.S2(ki6.M0(2131744639, null), -1, i2, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r4;
                            gb7 gb7Var2 = gb7Var;
                            rzc rzcVar2 = rzcVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(rzcVar2.stars_rating, rzcVar2.stars_my_pending_rating);
                                    gb7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(rzcVar2.stars_my_pending_rating, rzcVar2.stars_rating);
                                    gb7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    c = 0;
                    textViewArr[0].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r4;
                            gb7 gb7Var2 = gb7Var;
                            rzc rzcVar2 = rzcVar;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b2) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    limitPreviewView2.d(rzcVar2.stars_rating, rzcVar2.stars_my_pending_rating);
                                    gb7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    limitPreviewView2.d(rzcVar2.stars_my_pending_rating, rzcVar2.stars_rating);
                                    gb7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    textViewArr[0].setText(spannableStringBuilder);
                } else {
                    boolean z3 = z2;
                    cke.X(textViewArr[0], aje.k7, null);
                    if (!z3) {
                        charSequence = " ";
                        textViewArr[0].setText(nm.X2(ki6.a0(null, null, 2131744625, fj3.k(b6f.w0, a()))));
                        dz0Var = j2;
                    } else {
                        textViewArr[0].setText(nm.X2(ki6.H(',', "StarRatingLevelNegativeYou", (int) j4)));
                        dz0Var = j2;
                        charSequence = " ";
                    }
                    c = 0;
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = ki6.H(',', "StarRatingFuturePreview1", max);
                String H4 = ki6.H(',', "StarRatingFuturePreview2", (int) j7);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[c] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append(charSequence);
                spannableStringBuilder2.append((CharSequence) nm.I2(nm.S2(ki6.M0(2131744638, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        gb7 gb7Var2 = gb7Var;
                        rzc rzcVar2 = rzcVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(rzcVar2.stars_rating, rzcVar2.stars_my_pending_rating);
                                gb7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(rzcVar2.stars_my_pending_rating, rzcVar2.stars_rating);
                                gb7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                textViewArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r4;
                        gb7 gb7Var2 = gb7Var;
                        rzc rzcVar2 = rzcVar;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b2) {
                            case 0:
                                RectF rectF = ProfileActivity.o7;
                                limitPreviewView2.d(rzcVar2.stars_rating, rzcVar2.stars_my_pending_rating);
                                gb7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.o7;
                                limitPreviewView2.d(rzcVar2.stars_my_pending_rating, rzcVar2.stars_rating);
                                gb7Var2.a(Boolean.FALSE);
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
            textView4.setText(ki6.M0(2131744620, null));
            textView4.setTextSize(1, 20.0f);
            int i5 = aje.A6;
            cke.X(textView4, i5, this.D0);
            linearLayout.addView(textView4, nqh.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView5 = new TextView(parentActivity);
            textView5.setGravity(17);
            if (rzcVar.id == b6f.h(this.currentAccount).e()) {
                textView5.setText(nm.X2(ki6.M0(2131744621, null)));
                i = 1;
            } else {
                i = 1;
                g59.q(null, null, 2131744651, new Object[]{fj3.k(b6f.w0, a())}, textView5);
            }
            textView5.setTextSize(i, 14.0f);
            cke.X(textView5, i5, this.D0);
            linearLayout.addView(textView5, nqh.t(-1, -2, 17, 20, 0, 20, 12));
            mt8 mt8Var = new mt8(parentActivity, this.D0);
            mt8Var.a.l(ki6.M0(2131744619, null), false);
            String M0 = ki6.M0(2131744654, null);
            int i6 = aje.xi;
            mt8Var.b.setText(ki6.V(null, null, 2131744650, c2(M0, i6, this.D0)));
            mt8Var.d.setVisibility(8);
            ImageView imageView = mt8Var.c;
            imageView.setImageResource(2131231840);
            wie wieVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            cke.s(imageView, i5, wieVar, mode);
            linearLayout.addView(mt8Var, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mt8 mt8Var2 = new mt8(parentActivity, this.D0);
            mt8Var2.a.l(ki6.M0(2131744618, null), false);
            mt8Var2.b.setText(ki6.V(null, null, 2131744649, c2(ki6.M0(2131744654, null), i6, this.D0)));
            mt8Var2.d.setVisibility(8);
            ImageView imageView2 = mt8Var2.c;
            imageView2.setImageResource(2131231904);
            cke.s(imageView2, i5, this.D0, mode);
            linearLayout.addView(mt8Var2, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mt8 mt8Var3 = new mt8(parentActivity, this.D0);
            mt8Var3.a.l(ki6.M0(2131744617, null), false);
            String M02 = ki6.M0(2131744652, null);
            if (aje.I.o()) {
                u0 = ro2.f(0.25f, aje.u0(aje.g6, this.D0), -16777216);
            } else {
                u0 = aje.u0(aje.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            fk4 fk4Var = new fk4(9);
            fk4Var.w = M02;
            if (fk4Var.c != null) {
                fk4Var.c = null;
                fk4Var.a();
            }
            fk4Var.f = u0;
            fk4Var.n = false;
            spannableStringBuilder3.setSpan(fk4Var, 0, spannableStringBuilder3.length(), 0);
            mt8Var3.b.setText(ki6.V(null, null, 2131744648, spannableStringBuilder3));
            mt8Var3.d.setVisibility(8);
            ImageView imageView3 = mt8Var3.c;
            imageView3.setImageResource(2131231888);
            cke.s(imageView3, i5, this.D0, mode);
            linearLayout.addView(mt8Var3, nqh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            v61 v61Var = new v61(this.D0, parentActivity, true);
            v61Var.setOnClickListener(new w00(qy0Var, (byte) 1));
            v61Var.i(c3b.k2(ki6.M0(2131743337, null)), false, true);
            linearLayout.addView(v61Var, nqh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            dz0 dz0Var2 = dz0Var;
            dz0Var2.Q = linearLayout;
            dz0Var2.show();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.di));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.b8));
        hashSet.add(Integer.valueOf(aje.ki));
        hashSet.add(Integer.valueOf(aje.ei));
        hashSet.add(Integer.valueOf(aje.ad));
        hashSet.add(Integer.valueOf(aje.Z7));
    }

    public final void b2(Context context) {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            nm.F2(mtaVar);
        }
        kz8 kz8Var = new kz8(this, context, this.D0);
        this.simpleActionBar = kz8Var;
        kz8Var.setTitlesAlpha(0.0f);
        if (!this.A5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new wh0(this, (byte) 5));
        boolean z = this.M0;
        mta mtaVar2 = this.simpleActionBar;
        if (z) {
            mtaVar2.setBackButtonImage(2131232516);
            this.simpleActionBar.setBackButtonContentDescription(ki6.M0(2131746064, null));
        } else {
            mtaVar2.setBackButtonImage(2131231249);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 5));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3(qzc qzcVar, String str, boolean z, boolean z2) {
        tee.c(getParentActivity(), this.currentAccount, a(), qzcVar, str, z, z2, this.D0);
    }

    public final void b4() {
        int i;
        int i2;
        Long l;
        if (this.f6 != null) {
            return;
        }
        m9a[] m9aVarArr = new m9a[1];
        Rect rect = nm.Q;
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            Drawable rightDrawable = pt1Var.getRightDrawable();
            pt1 pt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(pt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(pt1Var2.getRightDrawable().getBounds());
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
        int b = trh.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        ez8 ez8Var = new ez8(this, this, parentActivity, valueOf, i2, this.D0, i3, m9aVarArr);
        qzc b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            ez8Var.setExpireDateHint(fj3.g(b2.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            ez8Var.setSelected(l2);
        } else {
            an anVar = this.J;
            if (anVar != null) {
                Drawable drawable = anVar.f[0];
                if (drawable instanceof cn) {
                    l = Long.valueOf(((cn) drawable).h());
                    ez8Var.setSelected(l);
                }
            }
            l = null;
            ez8Var.setSelected(l);
        }
        ez8Var.setSaveState(3);
        ez8Var.x(this.J, this.f);
        fz8 fz8Var = new fz8(this, ez8Var);
        this.f6 = fz8Var;
        m9aVarArr[0] = fz8Var;
        int[] iArr = new int[2];
        pt1 pt1Var3 = this.f;
        if (pt1Var3 != null) {
            pt1Var3.getLocationOnScreen(iArr);
        }
        m9aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        m9aVarArr[0].a();
    }

    public final void c3() {
        gj7.w1(this.currentAccount).k0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void c4() {
        int i = 0;
        this.R.z0.setReordering(false);
        my8 my8Var = this.R;
        zoa zoaVar = my8Var.z0;
        if (my8Var.k1 != null && zoaVar != null) {
            boolean q0 = my8Var.q0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = zoaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                xkc a0 = uqa.a0(num.intValue(), q0);
                if (a0 != null) {
                    arrayList.add(a0);
                }
            }
        }
        this.R.T1(true);
        this.N5.animate().translationY(nm.M(69.0f)).setDuration(180L).setInterpolator(h63.h).withEndAction(new vc6(this, (byte) 18)).start();
        u41.b0(this).Q(2131623990, 36, "Tab order changed.").j();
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
        jr5 jr5Var;
        jr5 jr5Var2;
        LaunchActivity launchActivity;
        wv1 wv1Var;
        x24 x24Var;
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (x24Var = wv1Var.f) != null && (x24Var == null || x24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        y30 y30Var = new y30(this, context, this.D0, (byte) 6);
        boolean z = true;
        y30Var.setForceSkipTouches(true);
        y30Var.setBackgroundColor(0);
        if (this.B6 != null) {
            u0 = 553648127;
        } else {
            u0 = aje.u0(aje.Z7, this.D0);
        }
        y30Var.L(u0, false);
        int i = aje.p8;
        y30Var.M(aje.u0(i, this.D0), false);
        y30Var.M(aje.u0(i, this.D0), true);
        y30Var.setCastShadows(false);
        y30Var.setAddToContainer(false);
        y30Var.setClipContent(true);
        if (!this.M0 && (((jr5Var = this.parentLayout) == null || !((ActionBarLayout) jr5Var).b) && ((nm.S1() || this.inBubbleMode) && (!nm.S1() || this.inBubbleMode || (jr5Var2 = this.parentLayout) == null || (launchActivity = LaunchActivity.N1) == null || jr5Var2 != launchActivity.u0)))) {
            z = false;
        }
        y30Var.setOccupyStatusBar(z);
        if (this.M0) {
            y30Var.setBackButtonDrawable(new ff0(false));
            y30Var.getBackButton().setTranslationX(nm.M(2.0f));
            y30Var.e.setContentDescription(ki6.M0(2131746064, null));
            y30Var.e.setImageResource(2131232516);
            y30Var.e.setColorFilter(aje.u0(i, this.D0), PorterDuff.Mode.SRC_IN);
            y30Var.e.setOnClickListener(new rx8(this, (byte) 5));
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
        rzc rzcVar;
        vub vubVar;
        int i2;
        ?? r12;
        TLRPC.Document document;
        int i3;
        Object obj;
        wie wieVar;
        int i4;
        ?? r5;
        int i5;
        int i6;
        rzc rzcVar2;
        float f;
        lwb lwbVar;
        wv1 wv1Var;
        x24 x24Var;
        aje.V(context);
        ?? r0 = 0;
        aje.H(context, false);
        org.telegram.ui.ActionBar.e lastFragment = this.parentLayout.getLastFragment();
        if ((lastFragment instanceof yv1) && (wv1Var = ((yv1) lastFragment).Na) != null && (x24Var = wv1Var.f) != null && (x24Var == null || x24Var.h() == null)) {
            this.D0 = lastFragment.getResourceProvider();
        }
        this.X1 = 0;
        this.Y1 = 1.0f;
        this.a2 = false;
        this.hasOwnBackground = true;
        this.T1 = r2();
        this.actionBar.setActionBarMenuOnItemClick(new qz8(this, context));
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.S0();
        }
        long j = this.l1;
        if (j == 0) {
            j = this.h1;
            if (j == 0) {
                j = -this.i1;
            }
        }
        this.fragmentView = new sz8(this, context);
        kn0 kn0Var = this.g7;
        kn0Var.e(new wff(this.fragmentView), (ViewGroup) this.fragmentView);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        if (this.v1) {
            this.H5 = new FrameLayout(context);
            this.I5 = new FrameLayout[2];
            this.L5 = new v61[2];
            this.Z5 = new am8[2];
            int i7 = 0;
            for (int i8 = 2; i7 < i8; i8 = 2) {
                am8[] am8VarArr = this.Z5;
                am8 am8Var = new am8(context);
                am8VarArr[i7] = am8Var;
                in0 b = getBaseSimpleGlass().c.b(am8Var, new bn0(aje.X5, this.D0));
                b.r(nm.M(8.0f));
                b.s(nm.M(22.0f));
                am8Var.setBackground(b);
                this.I5[i7] = new FrameLayout(context);
                this.L5[i7] = new v61(context, this.D0);
                this.L5[i7].setRoundRadius(nm.M(19.0f));
                this.L5[i7].setUseWrapContent(true);
                this.L5[i7].setPadding(nm.M(16.0f), r0, nm.M(16.0f), r0);
                if (i7 == 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                    this.J5 = spannableStringBuilder;
                    spannableStringBuilder.setSpan(new so2(2131231152), r0, 1, 33);
                    this.J5.append((CharSequence) "  ").append((CharSequence) ki6.L0(2131744262));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c");
                    this.K5 = spannableStringBuilder2;
                    spannableStringBuilder2.setSpan(new so2(2131231084), r0, 1, 33);
                    this.K5.append((CharSequence) "  ").append((CharSequence) ki6.L0(2131744257));
                    this.L5[i7].h(this.J5, r0);
                } else {
                    this.L5[i7].h(ki6.L0(2131743936), r0);
                }
                am8Var.setOnClickListener(new v0(this, i7, (byte) 21));
                cxh.b(am8Var, 0.02f, 1.2f);
                this.L5[i7].setStateListAnimator(null);
                am8Var.addView(this.L5[i7], nqh.e(-2, -1, 17));
                this.I5[i7].addView(am8Var, nqh.e(-2, 60, 1));
                this.H5.addView(this.I5[i7], nqh.e(-1, -1, 87));
                if (i7 == 1 || !getMessagesController().r5()) {
                    M3(this.I5[i7], 1.0f);
                }
                i7++;
                r0 = 0;
            }
        }
        vub vubVar2 = this.y2;
        if (vubVar2 != null && (lwbVar = vubVar2.participants) != null && lwbVar.participants.size() > 5) {
            arrayList = this.G2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        if (this.A1) {
            i = 6;
        } else if (this.w1 && (((rzcVar = this.z2) != null && rzcVar.stargifts_count > 0) || ((vubVar = this.y2) != null && vubVar.stargifts_count > 0))) {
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
        nqa nqaVar = this.U;
        rzc rzcVar3 = this.z2;
        if (rzcVar3 != null) {
            i2 = rzcVar3.common_chats_count;
        } else {
            i2 = 0;
        }
        my8 my8Var2 = new my8(this, context, j2, nqaVar, i2, this.G2, this.y2, rzcVar3, i, this.B1, this, this, this.D0, getBaseSimpleGlass().c);
        this.R = my8Var2;
        my8Var2.setLayoutParams(new wf9(-1, -1));
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            r12 = 0;
        } else {
            this.f0 = new m39(context);
            w09 w09Var = new w09(context);
            this.g0 = w09Var;
            this.f0.setTrailingView(w09Var);
            d19 d19Var = this.a6;
            if (d19Var != null) {
                this.f0.setGlassFactory(d19Var.c);
            }
            this.g0.setOnClickListener(new rx8(this, (byte) 3));
            this.f0.setColor(this.B6);
            rzc rzcVar4 = this.z2;
            if (rzcVar4 != null && (document = rzcVar4.saved_music) != null) {
                this.f0.setMusicDocument(document);
            }
            this.f0.setOnClickListener(new rx8(this, (byte) 4));
            this.d0 = new mx8(context, nm.M(74.0f));
            K3();
            r12 = 0;
            y4(false);
            this.d0.setOnActionClickListener(new nx8(this, (byte) 4));
        }
        sta E = this.simpleActionBar.E();
        if (this.h1 == getUserConfig().n && !this.v1 && hx2.r(this.currentAccount).v(7) == null) {
            hx2.r(this.currentAccount).C();
        }
        if (this.u0 != null && !this.v1) {
            tta a = E.a(32, 2131232517);
            a.M();
            a.K(new s30(this, (byte) 20));
            this.X0 = a;
            a.setContentDescription(ki6.L0(2131745321));
            this.X0.setSearchFieldHint(ki6.L0(2131745321));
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
        tta a2 = E.a(16, 2131232655);
        this.U0 = a2;
        a2.setContentDescription(ki6.L0(2131743060));
        if (this.i1 != 0) {
            this.T0 = E.a(15, 2131232448);
            boolean W = pe2.W(this.I2);
            tta ttaVar = this.T0;
            if (W) {
                ttaVar.setContentDescription(ki6.L0(2131742892));
            } else {
                ttaVar.setContentDescription(ki6.L0(2131742751));
            }
        } else {
            tta a3 = E.a(15, 2131230915);
            this.T0 = a3;
            a3.setContentDescription(ki6.L0(2131752577));
        }
        if (this.v1) {
            tta a4 = E.a(41, 2131231242);
            this.V0 = a4;
            a4.setContentDescription(ki6.L0(2131751258));
        } else {
            tta a5 = E.a(12, 2131231242);
            this.V0 = a5;
            a5.setContentDescription(ki6.L0(2131751258));
        }
        tta a6 = E.a(10, 2131231253);
        this.W0 = a6;
        a6.setSubMenuDelegate(new ny8(this));
        ImageView imageView = new ImageView(context);
        this.b1 = imageView;
        cke.s(imageView, aje.p8, this.D0, PorterDuff.Mode.MULTIPLY);
        nm.V3(0.8f, this.b1, r12, r12);
        this.b1.setImageResource(2131232247);
        this.W0.addView(this.b1, nqh.d(12, 12.0f, 19, 8.0f, 2.0f, 0.0f, 0.0f));
        this.W0.setContentDescription(ki6.L0(2131754834));
        this.W0.L(kn0Var, ksg.h(this.resourceProvider));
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
        this.d = new i09(this, context);
        this.e = new s09(this, context);
        sd0 sd0Var = new sd0();
        this.t0 = sd0Var;
        sd0Var.p = 2.3809524f;
        sd0Var.l = true;
        this.fragmentView.setWillNotDraw(r12);
        sz8 sz8Var = (sz8) this.fragmentView;
        this.B5 = sz8Var;
        sz8Var.setClipChildren(r12);
        oy8 oy8Var = new oy8(this, context, this.D0);
        this.a = oy8Var;
        oy8Var.setLegacySections(r12);
        this.a.z1();
        oy8 oy8Var2 = this.a;
        oy8Var2.getClass();
        oy8Var2.setSectionsOverscanTop(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m);
        this.a.setVerticalScrollBarEnabled(r12);
        ief iefVar = new ief(this.a, (ViewGroup) this.fragmentView, new aj5(this, (byte) 1));
        iefVar.h = true;
        ry8 ry8Var = new ry8(this);
        this.a.setItemAnimator(ry8Var);
        ry8Var.e = (short) 320;
        ry8Var.d = (short) 320;
        ry8Var.c = (short) 320;
        ry8Var.m = r12;
        ry8Var.C = r12;
        h63 h63Var = h63.h;
        ry8Var.o(h63Var);
        this.a.setClipToPadding(r12);
        this.a.setClipChildren(r12);
        this.a.setHideIfEmpty(r12);
        sy8 sy8Var = new sy8(this);
        this.c = sy8Var;
        sy8Var.i1(1);
        sy8 sy8Var2 = this.c;
        sy8Var2.r = r12;
        this.a.setLayoutManager(sy8Var2);
        this.a.setGlowColor(r12);
        this.a.setAdapter(this.d);
        frameLayout.addView(this.a, nqh.e(-1, -1, 51));
        this.a.setOnItemClickListener(new hu0(this, context, j2, (byte) 6));
        this.a.setOnItemLongClickListener(new vy8(this, context));
        if (this.u1 || this.w1 || this.A1) {
            C4();
            O();
            this.H6 = true;
            this.F6 = this.V4;
            this.G6 = r12;
        }
        if (this.X0 != null) {
            kf9 kf9Var = new kf9(context);
            this.b = kf9Var;
            kf9Var.setVerticalScrollBarEnabled(r12);
            this.b.setLayoutManager(new tb6(1, r12));
            cke.H(this.b, aje.Y7, this.D0);
            this.b.setAdapter(this.e);
            wieVar = null;
            this.b.setItemAnimator(null);
            this.b.setVisibility(8);
            this.b.setLayoutAnimation(null);
            cke.h(aje.X5, this.D0, this.b);
            frameLayout.addView(this.b, nqh.e(-1, -1, 51));
            this.b.setOnItemClickListener(new dl4(this, (byte) 28));
            this.b.setOnItemLongClickListener(new nx8(this, (byte) 5));
            this.b.setOnScrollListener(new wy8(this, r12));
            this.b.x1(1, true);
            zab zabVar = new zab(context);
            this.S = zabVar;
            zabVar.setAnimateLayoutChange(true);
            this.S.e.setVisibility(8);
            this.S.setVisibility(8);
            frameLayout.addView(this.S);
            this.e.H();
        } else {
            wieVar = null;
        }
        if (this.H1 != 0) {
            i4 = i3;
            tub O0 = getMessagesController().O0(Long.valueOf(this.H1));
            if (this.K2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.channel = gj7.k1(O0);
                tLMethod.participant = getMessagesController().n1(this.h1);
                getConnectionsManager().sendRequest(tLMethod, new yx8(this, (byte) 4));
            }
            am8 am8Var2 = new am8(context, (byte) 3);
            am8Var2.setWillNotDraw(r12);
            am8Var2.setPadding(r12, r12, r12, nm.n);
            frameLayout.addView(am8Var2, nqh.a(-1.0f, (nm.n / nm.p) + 51.0f, 83));
            am8Var2.setOnClickListener(new zx8(this, O0, (byte) 1));
            TextView textView = new TextView(context);
            cke.X(textView, aje.j7, this.D0);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(17);
            textView.setTypeface(nm.o());
            textView.setText(ki6.L0(2131753682));
            am8Var2.addView(textView, nqh.d(-2, -2.0f, 17, 0.0f, 1.0f, 0.0f, 0.0f));
            this.a.setPadding(r12, r2(), r12, nm.M(48.0f));
            this.a.setBottomGlowOffset(nm.M(48.0f));
        } else {
            i4 = i3;
            this.a.setPadding(r12, r2(), r12, r12);
        }
        v09 v09Var = new v09(this, context);
        this.g1 = v09Var;
        v09Var.a(this.B6, r12);
        this.g1.setBackgroundColor(getThemedColor(aje.U6));
        frameLayout.addView(this.g1);
        lo loVar = new lo(context);
        this.h0 = loVar;
        loVar.setPivotX(nm.M(30.0f));
        this.h0.setPivotY(nm.M(30.0f));
        this.b0 = new sx5((byte) 19, context, this);
        this.c0 = new u6a((byte) 26, context, this);
        ImageReceiver imageReceiver = new ImageReceiver(this.c0);
        this.G5 = imageReceiver;
        imageReceiver.o0(nm.M(11.0f));
        nm.V3(1.0f, this.c0, true, r12);
        this.c0.setClipChildren(r12);
        frameLayout.addView(this.c0, nqh.d(-1, -1.0f, 8388611, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        a39 a39Var = new a39(context);
        this.x0 = a39Var;
        a39Var.setClipChildren(r12);
        this.b0.setClipChildren(r12);
        this.x0.addView(this.b0, nqh.e(100, 100, 51));
        this.c0.addView(this.x0, nqh.c(-1.0f, -1));
        ?? tz8Var = new tz8(context);
        this.i0 = tz8Var;
        tz8Var.v(k2());
        this.i0.getImageReceiver().A0 = true;
        this.i0.setRoundRadiusForExpand(C2());
        this.i0.setPivotX(0.0f);
        this.i0.setPivotY(0.0f);
        this.b0.addView(this.i0, nqh.c(-1.0f, -1));
        this.i0.setOnClickListener(new rx8(this, (byte) 10));
        this.i0.setHasStories(j3());
        this.i0.setOnLongClickListener(new ku(this, (byte) 12));
        oi5 oi5Var = new oi5(this, context);
        this.k0 = oi5Var;
        oi5Var.setSize(nm.M(26.0f));
        this.k0.setProgressColor(-1);
        this.k0.setNoProgress(r12);
        this.b0.addView(this.k0, nqh.c(-1.0f, -1));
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
        xne xneVar = new xne(context, wieVar);
        this.p0 = xneVar;
        imageView4.setImageDrawable(xneVar);
        this.l0.setTranslationY(-1.0f);
        frameLayout.addView(this.l0, nqh.e(34, 34, 51));
        ImageView imageView5 = new ImageView(context);
        this.m0 = imageView5;
        imageView5.setScaleType(scaleType);
        this.m0.setAlpha(0.0f);
        this.m0.setImageDrawable(new um0());
        frameLayout.addView(this.m0, nqh.e(16, 16, 51));
        ImageView imageView6 = new ImageView(context);
        this.n0 = imageView6;
        imageView6.setImageResource(2131232792);
        cke.s(this.n0, aje.m8, this.D0, PorterDuff.Mode.SRC_IN);
        this.n0.setAlpha(0.0f);
        this.n0.setScaleY(0.0f);
        this.n0.setScaleX(0.0f);
        frameLayout.addView(this.n0, nqh.e(20, 20, 51));
        ImageView imageView7 = new ImageView(context);
        this.o0 = imageView7;
        imageView7.setImageResource(2131232791);
        this.o0.setAlpha(0.0f);
        this.o0.setScaleY(0.0f);
        this.o0.setScaleX(0.0f);
        frameLayout.addView(this.o0, nqh.e(20, 20, 51));
        E4();
        Z3(r12, r12);
        ye5 ye5Var = this.r0;
        if (ye5Var != null) {
            ye5Var.K();
        }
        j19 j19Var = this.q0;
        if (j19Var != null) {
            j19Var.c();
        }
        this.Q = new j09(this, context);
        j19 j19Var2 = new j19(context);
        this.q0 = j19Var2;
        j19Var2.setSize(k2());
        long j3 = this.h1;
        if (j3 == 0) {
            j3 = -this.i1;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        long j4 = j3;
        oy8 oy8Var3 = this.a;
        yy8 yy8Var = this.i0;
        getClassGuid();
        this.r0 = new ye5(this, context, j4, aVar, oy8Var3, yy8Var, this.Q, this.q0);
        if (this.h1 != getUserConfig().n && (rzcVar2 = this.z2) != null) {
            if (rzcVar2.profile_photo == null) {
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
        this.c0.addView(this.q0, nqh.c(138.0f, -1));
        this.c0.addView(this.Q);
        mx8 mx8Var = this.d0;
        if (mx8Var != null) {
            this.c0.addView(mx8Var, nqh.c(-1.0f, -1));
        }
        m39 m39Var = this.f0;
        if (m39Var != null) {
            this.c0.addView(m39Var, nqh.c(-1.0f, -1));
            this.c0.addView(this.g0, nqh.c(-1.0f, -1));
        }
        this.i0.setAvatarsViewPager(this.r0);
        k09 k09Var = new k09(this, context);
        this.s0 = k09Var;
        this.c0.addView(k09Var, nqh.c(-1.0f, -1));
        frameLayout.addView(this.actionBar);
        pt1 pt1Var = new pt1((byte) 3, context, this);
        this.f = pt1Var;
        pt1Var.setTextColor(getThemedColor(aje.ei));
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
        this.c0.addView(this.f, nqh.d(-2, -2.0f, 51, 109.0f, -6.0f, 0.0f, 0.0f));
        zy8 zy8Var = new zy8(this, context);
        this.r = zy8Var;
        zy8Var.setEllipsizeByGradient(true);
        this.r.setTextColor(N1(getThemedColor(aje.v8), null));
        this.r.setTextSizePx(nm.M(13.5f));
        this.r.setGravity(3);
        this.r.setPivotX(nm.M(8.0f));
        this.r.setPivotY(nm.M(8.0f));
        this.r.setPadding(nm.M(4.0f), nm.M(2.0f), nm.M(4.0f), nm.M(2.0f));
        this.r.setFocusable(true);
        this.c0.addView(this.r, nqh.d(-2, -2.0f, 51, 105.0f, -2.0f, 4.0f, 0.0f));
        V1();
        this.c0.addView(this.h0);
        o3b o3bVar = new o3b(context);
        this.W = o3bVar;
        o3bVar.setLayoutParams(nqh.d(32, 32.0f, 3, 103.0f, -2.0f, 0.0f, 0.0f));
        this.W.setResourcesProvider(this.D0);
        W1();
        this.W.setDelegate(new nx8(this, (byte) 8));
        this.W.setOnClickListener(new rx8(this, (byte) 11));
        rzc rzcVar5 = this.z2;
        if (rzcVar5 != null) {
            this.W.set(rzcVar5.stars_rating);
        }
        this.c0.addView(this.W);
        this.y0 = new az8(this, context, this.currentAccount, a(), this.t1, this.b0, this.i0, this.D0, context);
        F4(r12);
        rzc rzcVar6 = this.z2;
        if (rzcVar6 != null) {
            this.y0.setStories(rzcVar6.stories);
        } else {
            vub vubVar3 = this.y2;
            if (vubVar3 != null) {
                this.y0.setStories(vubVar3.stories);
            }
        }
        yy8 yy8Var2 = this.i0;
        if (yy8Var2 != null) {
            yy8Var2.setHasStories(j3());
        }
        this.c0.addView(this.y0, nqh.c(-1.0f, -1));
        w29 w29Var = new w29(context, this.currentAccount, a(), this.b0, this.i0);
        this.z0 = w29Var;
        w29Var.setBubbles(this.P5);
        this.z0.setClubColor(new iy8(this, r12));
        this.z0.setLensBackground(new nx8(this, (byte) 12));
        this.c0.addView(this.z0, (int) r12, nqh.c(-1.0f, -1));
        View frontLayer = this.z0.getFrontLayer();
        if (frontLayer != null) {
            u6a u6aVar = this.c0;
            r5 = 1;
            u6aVar.addView(frontLayer, u6aVar.indexOfChild(this.x0) + 1, nqh.c(-1.0f, -1));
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
                this.Y = new pa9(2131623965, nm.M(56.0f), nm.M(56.0f), false, null);
                this.Z = new pa9(2131623965, nm.M(42.0f), nm.M(42.0f), false, null);
                mx8 mx8Var2 = this.d0;
                if (mx8Var2 != null) {
                    mx8Var2.e();
                    this.d0.a();
                    this.d0.b();
                    this.d0.c();
                    mx8 mx8Var3 = this.d0;
                    if (mx8Var3.J) {
                        mx8Var3.J = r12;
                        mx8Var3.d();
                    }
                } else {
                    this.s.setAnimation(this.Y);
                    this.s.setContentDescription(ki6.L0(2131754901));
                    this.s.setPadding(nm.M(2.0f), r12, r12, nm.M(2.0f));
                }
            } else {
                mx8 mx8Var4 = this.d0;
                if (mx8Var4 != 0) {
                    mx8Var4.o(r12, r5);
                }
                this.s.setImageResource(2131232652);
                this.s.setContentDescription(ki6.L0(2131754814));
            }
        } else {
            this.s.setImageResource(2131232613);
            this.s.setContentDescription(ki6.L0(2131743001));
        }
        this.s.setScaleType(scaleType);
        frameLayout.addView(this.s, nqh.d(60, 60.0f, 53, 0.0f, 0.0f, 16.0f, 0.0f));
        this.s.setOnClickListener(new rx8(this, r12));
        k3(r12);
        if (i4 != -1 && obj != null) {
            this.s.setTag(Integer.valueOf((int) r12));
            this.s.setScaleX(0.2f);
            this.s.setScaleY(0.2f);
            this.s.setAlpha(0.0f);
        }
        this.a.setOnScrollListener(new wy8(this, r5));
        UndoView undoView = new UndoView(context, null, r12, this.D0);
        this.P = undoView;
        frameLayout.addView(undoView, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new sx8(this, r12));
        this.n2.setInterpolator(h63Var);
        this.n2.addListener(new bz8(this, r12));
        C4();
        d0();
        ym5 ym5Var = new ym5(getContext(), 3);
        ym5Var.r(r5);
        ym5Var.h = nm.M(310.0f);
        ym5Var.d = 2300L;
        ym5Var.a0 = r5;
        ym5Var.e = r5;
        ym5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ym5Var.y0 = nm.M(4.0f);
        this.a0 = ym5Var;
        ym5Var.setPadding(nm.M(8.0f), r12, nm.M(8.0f), r12);
        this.a0.l(getBaseSimpleGlass().c, null);
        frameLayout.addView(this.a0, nqh.e(-1, 150, 55));
        this.R.setForwardRestrictedHint(this.a0);
        if5 if5Var = new if5(this, (ViewGroup) getParentActivity().getWindow().getDecorView(), frameLayout, r5);
        this.h5 = if5Var;
        if5Var.E = new dz8(this);
        this.r0.setPinchToZoomHelper(this.h5);
        this.B0.setAlpha(r12);
        this.C0.setColor(getThemedColor(aje.c6));
        H4();
        cu8 cu8Var = new cu8(r5, context, this);
        this.X = cu8Var;
        int i9 = aje.X5;
        cu8Var.setForeground(new ColorDrawable(ro2.p(getThemedColor(i9), 100)));
        this.X.setFocusable((boolean) r12);
        this.X.setImportantForAccessibility(2);
        this.X.setOnClickListener(new rx8(this, r5));
        this.X.setVisibility(8);
        this.X.setFitsSystemWindows(r5);
        this.B5.addView(this.X, nqh.c(-1.0f, -1));
        a2();
        if (this.v1) {
            i5 = 87;
            this.B5.addView(this.H5, nqh.e(-1, 60, 87));
        } else {
            i5 = 87;
        }
        mx8 mx8Var5 = this.d0;
        if (mx8Var5 != null && mx8Var5.k()) {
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
        cke.h(i9, this.D0, frameLayout2);
        View view = new View(context);
        cke.h(aje.X6, this.D0, view);
        this.N5.addView(view, nqh.d(-1, 1.0f / nm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.O5 = new v61(context, this.D0);
        this.O5.h(ki6.L0(2131745508), r12);
        this.N5.addView(this.O5, nqh.d(-1, 48.0f, 119, 10.0f, (1.0f / nm.p) + 10.0f, 10.0f, 10.0f));
        this.O5.setOnClickListener(new rx8(this, (byte) 2));
        this.N5.setVisibility(8);
        this.N5.setTranslationY(nm.M(69.0f));
        this.B5.addView(this.N5, nqh.e(-1, -2, i5));
        this.h7 = new ci0(this, iefVar, (byte) 8);
        Y3();
        View view2 = this.fragmentView;
        nx8 nx8Var = new nx8(this, (byte) 3);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view2, nx8Var);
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
        my8 my8Var = this.R;
        if (my8Var != null && this.r != null) {
            int closestTab = my8Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        U3(ki6.M0(2131744965, null));
                    } else {
                        U3(ki6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        U3(ki6.G(i2, "Photos", new Object[0]) + ", " + ki6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    U3(ki6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    U3(ki6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    U3(ki6.M0(2131750749, null));
                } else {
                    U3(ki6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    U3(ki6.M0(2131742969, null));
                } else {
                    U3(ki6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    U3(ki6.M0(2131744967, null));
                } else {
                    U3(ki6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    U3(ki6.M0(2131747953, null));
                } else {
                    U3(ki6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    U3(ki6.M0(2131754875, null));
                } else {
                    U3(ki6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                U3(ki6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                U3(this.r.getText());
            } else if (closestTab != 8 && !uqa.A0(closestTab)) {
                if (closestTab == 13) {
                    U3(this.R.P(true));
                } else if (closestTab == 9) {
                    U3(ki6.G(this.R.Y(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    ii7 N0 = gj7.w1(this.currentAccount).N0(a());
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
                    U3(ki6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    s1a J1 = getMessagesController().J1();
                    long a = a();
                    ArrayList arrayList = J1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            r1a r1aVar = (r1a) arrayList.get(i10);
                            if (r1aVar.a == a) {
                                i = r1aVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    U3(ki6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    loa loaVar = this.R.O;
                    if (loaVar != null) {
                        i3 = loaVar.getGiftsCount();
                    }
                    U3(ki6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        U3(ki6.M0(2131744959, null));
                    } else {
                        U3(ki6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                my8 my8Var2 = this.R;
                if (z) {
                    U3(my8Var2.P(false));
                } else if (my8Var2.Y(closestTab) > 0) {
                    U3(ki6.G(this.R.Y(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    U3(ki6.M0(2131746189, null));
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
        ofFloat.addUpdateListener(new sx8(this, (byte) 3));
        this.E6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.E6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.E6.addListener(new bz8(this, (byte) 6));
        }
        this.E6.start();
    }

    public final void d3(qzc qzcVar) {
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
                    i09 i09Var = this.d;
                    if (i3 >= i09Var.e.R2) {
                        break;
                    }
                    kg9 a = i09Var.a(null, i09Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((r2() + i4) + i2));
                oy8 oy8Var = this.a;
                oy8Var.setPadding(0, oy8Var.getPaddingTop(), 0, max);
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
        this.P.m(this.l1, qzcVar, 8);
    }

    public final void d4() {
        int u0;
        int u02;
        if (!this.t2) {
            zy8 zy8Var = this.r;
            if (zy8Var != null) {
                Object tag = zy8Var.getTag();
                boolean z = tag instanceof Integer;
                zy8 zy8Var2 = this.r;
                if (z) {
                    zy8Var2.setTextColor(N1(aje.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    zy8Var2.setTextColor(N1(aje.u0(aje.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = aje.u0(aje.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            e2a e2aVar = this.O;
            if (e2aVar != null) {
                e2aVar.b(aje.u0(aje.b8, this.D0));
            }
            pt1 pt1Var = this.f;
            if (pt1Var != null) {
                pt1Var.setTextColor(aje.u0(aje.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.B6 == null) {
                    i = aje.u0(aje.p8, this.D0);
                }
                aVar.M(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.B6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = aje.u0(aje.Z7, this.D0);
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
        i09 i09Var;
        boolean z;
        jr5 jr5Var;
        Object[] objArr2;
        vub vubVar;
        qzc b2;
        vub vubVar2;
        vub vubVar3;
        boolean z2;
        tub tubVar;
        Object[] objArr3;
        oy8 oy8Var;
        oy8 oy8Var2;
        ue9 ue9Var;
        if (i != yv7.K5 && i != yv7.v3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = gj7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        B4(true);
                    }
                    if ((intValue & 1024) != 0 && (oy8Var2 = this.a) != null && (ue9Var = (ue9) oy8Var2.O(this.K3, false)) != null) {
                        this.d.t(ue9Var, this.K3);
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
                    if (objArr3 != null && (oy8Var = this.a) != null) {
                        int childCount = oy8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof y5f) {
                                ((y5f) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == yv7.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (tubVar = this.I2) != null && tubVar.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    z4(true);
                    B4(false);
                }
            } else if (i != yv7.N && i != yv7.d1) {
                if (i == yv7.c0) {
                    if (this.m1) {
                        nm.h3(new fw8(this, objArr, (byte) 10));
                    }
                } else if (i == yv7.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        w4(false, false);
                        h64 h64Var = this.b2;
                        if (h64Var != null) {
                            h64Var.k();
                        }
                    }
                } else if (i == yv7.i0) {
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
                } else if (i == yv7.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        tub tubVar2 = this.I2;
                        if (longValue == tubVar2.id && pe2.w(14, tubVar2)) {
                            vub P0 = gj7.w1(this.currentAccount).P0(l2.longValue());
                            if (P0 != null) {
                                vub vubVar4 = this.y2;
                                if (vubVar4 != null) {
                                    P0.participants = vubVar4.participants;
                                }
                                this.y2 = P0;
                            }
                            my8 my8Var = this.R;
                            if (my8Var != null) {
                                my8Var.setChatInfo(this.y2);
                            }
                            vub vubVar5 = this.y2;
                            if (vubVar5 != null) {
                                h4c h4cVar = vubVar5.call;
                                boolean z6 = this.s1;
                                if (h4cVar != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            az8 az8Var = this.y0;
                            if (az8Var != null && (vubVar3 = this.y2) != null) {
                                az8Var.setStories(vubVar3.stories);
                            }
                            w29 w29Var = this.z0;
                            if (w29Var != null) {
                                w29Var.c();
                            }
                            yy8 yy8Var = this.i0;
                            if (yy8Var != null) {
                                yy8Var.setHasStories(j3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = y21.a;
                                z3 = (getMessagesController().U3() || (vubVar2 = this.y2) == null || !vubVar2.stargifts_available) ? false : false;
                                this.W0.Q(38, z3);
                                mx8 mx8Var = this.d0;
                                if (mx8Var != null) {
                                    mx8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == yv7.V) {
                    vub vubVar6 = (vub) objArr[0];
                    if (this.h1 != 0 && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && vubVar6.id == b2.linked_community_id) {
                        w4(true, false);
                    }
                    tub tubVar3 = this.I2;
                    if (tubVar3 != null && vubVar6.id == tubVar3.linked_community_id) {
                        w4(true, false);
                    }
                    if (vubVar6.id == this.i1) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        vub vubVar7 = this.y2;
                        if ((vubVar7 instanceof wub) && vubVar6.participants == null) {
                            vubVar6.participants = vubVar7.participants;
                        }
                        if (vubVar7 == null && (vubVar6 instanceof wub)) {
                            objArr2 = 1;
                        } else {
                            objArr2 = null;
                        }
                        this.y2 = vubVar6;
                        if (this.p1 == 0) {
                            long j = vubVar6.migrated_from_chat_id;
                            if (j != 0) {
                                this.p1 = -j;
                                getMediaDataController().g0(0, this.classGuid, this.p1, this.j1, true);
                            }
                        }
                        h2();
                        ye5 ye5Var = this.r0;
                        if (ye5Var != null && !this.t1) {
                            ye5Var.setChatInfo(this.y2);
                        }
                        w4(true, false);
                        tub O0 = getMessagesController().O0(Long.valueOf(this.i1));
                        if (O0 != null) {
                            this.I2 = O0;
                            Y1(true);
                        }
                        h64 h64Var2 = this.b2;
                        if (h64Var2 != null) {
                            h64Var2.k();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            n2(true);
                        }
                        f4();
                        H4();
                        az8 az8Var2 = this.y0;
                        if (az8Var2 != null && (vubVar = this.y2) != null) {
                            az8Var2.setStories(vubVar.stories);
                        }
                        w29 w29Var2 = this.z0;
                        if (w29Var2 != null) {
                            w29Var2.c();
                        }
                        yy8 yy8Var2 = this.i0;
                        if (yy8Var2 != null) {
                            yy8Var2.setHasStories(j3());
                        }
                        my8 my8Var2 = this.R;
                        if (my8Var2 != null) {
                            my8Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == yv7.s) {
                    removeSelfFromStack(true);
                } else if (i == yv7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (jr5Var = this.parentLayout) != null && jr5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == yv7.F0) {
                    oqb oqbVar = (oqb) objArr[0];
                    if (oqbVar.user_id == this.h1) {
                        this.J2 = oqbVar;
                        w4(false, false);
                    }
                } else if (i == yv7.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        rzc rzcVar = (rzc) objArr[1];
                        this.z2 = rzcVar;
                        o3b o3bVar = this.W;
                        if (o3bVar != null) {
                            o3bVar.set(rzcVar.stars_rating);
                        }
                        az8 az8Var3 = this.y0;
                        if (az8Var3 != null) {
                            az8Var3.setStories(this.z2.stories);
                        }
                        w29 w29Var3 = this.z0;
                        if (w29Var3 != null) {
                            w29Var3.c();
                        }
                        yy8 yy8Var3 = this.i0;
                        if (yy8Var3 != null) {
                            yy8Var3.setHasStories(j3());
                        }
                        my8 my8Var3 = this.R;
                        if (my8Var3 != null) {
                            my8Var3.setUserInfo(this.z2);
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
                            my8 my8Var4 = this.R;
                            if (my8Var4 != null) {
                                my8Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                d0();
                                nqa nqaVar = this.U;
                                if (nqaVar == null || nqaVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    k3(true);
                                }
                            }
                        }
                        f4();
                        H4();
                        if (this.A2 == null && !N2()) {
                            g19 g19Var = new g19(this.currentAccount);
                            this.A2 = g19Var;
                            vc6 vc6Var = new vc6(this, (byte) 19);
                            if (g19Var.c) {
                                vc6Var.run();
                            } else {
                                g19Var.h.add(vc6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!N2()) {
                            x09 x09Var = this.C2;
                            x09 c = x09.c(this.currentAccount, this.z2, x09Var);
                            this.C2 = c;
                            if (c != x09Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                vc6 vc6Var2 = new vc6(this, (byte) 20);
                                if (c.b) {
                                    vc6Var2.run();
                                } else {
                                    c.h.add(vc6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean H2 = H2();
                            tta ttaVar = this.W0;
                            if (H2) {
                                ttaVar.S(44);
                            } else {
                                ttaVar.u(44);
                            }
                            rzc rzcVar2 = this.z2;
                            if (!rzcVar2.noforwards_my_enabled && !rzcVar2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.Q(46, z4);
                            this.W0.Q(47, !z4);
                        }
                    }
                } else if (i != yv7.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                xa7 xa7Var = (xa7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    ibc ibcVar = xa7Var.k.action;
                                    if ((ibcVar instanceof TLRPC.TL_messageEncryptedAction) && (ibcVar.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (i09Var = this.d) != null) {
                                        i09Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == yv7.r4) {
                        oy8 oy8Var3 = this.a;
                        if (oy8Var3 != null) {
                            oy8Var3.n1();
                        }
                    } else if (i == yv7.G4) {
                        w4(false, false);
                    } else if (i == yv7.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        C4();
                        i09 i09Var2 = this.d;
                        if (i09Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                i09Var2.f();
                            }
                        }
                    } else if (i == yv7.z5) {
                        if (this.t1) {
                            B4(false);
                        }
                    } else if (i == yv7.F1) {
                        s09 s09Var = this.e;
                        if (s09Var != null) {
                            s09Var.c = s09.I(this);
                            this.e.w.clear();
                            this.e.K();
                            s09 s09Var2 = this.e;
                            s09Var2.J(s09Var2.H);
                        }
                    } else if (i == yv7.e0) {
                        B4(false);
                    } else if (i != yv7.E5 && i != yv7.O5) {
                        if (i == yv7.o3) {
                            tta ttaVar2 = this.W0;
                            if (ttaVar2 != null) {
                                slc T2 = getMessagesController().T2(this.h1);
                                if (T2 != null && !(T2 instanceof tlc)) {
                                    z3 = false;
                                }
                                ttaVar2.Q(20, z3);
                            }
                            i4();
                        } else if (i == yv7.o5) {
                            i4();
                        } else if (i == yv7.E3) {
                            w4(false, false);
                        } else if (i == yv7.I3) {
                            w4(false, false);
                        } else if (i == yv7.g4) {
                            if (J2()) {
                                w4(false, false);
                            }
                        } else if (i == yv7.J3) {
                            w4(false, false);
                        } else if (i == yv7.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                jr5 jr5Var2 = this.parentLayout;
                                if (jr5Var2 != null && jr5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == yv7.l3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.V4 < 0 && longValue3 == a()) {
                                C4();
                                d0();
                                i09 i09Var3 = this.d;
                                if (i09Var3 != null) {
                                    i09Var3.f();
                                }
                            }
                        } else if (i == yv7.M3) {
                            if (((Long) objArr[0]).longValue() == a() && !N2()) {
                                if (this.V4 < 0) {
                                    C4();
                                    d0();
                                    i09 i09Var4 = this.d;
                                    if (i09Var4 != null) {
                                        i09Var4.f();
                                    }
                                    nm.h3(new vc6(this, (byte) 21));
                                    return;
                                }
                                my8 my8Var5 = this.R;
                                if (my8Var5 != null) {
                                    my8Var5.T1(true);
                                }
                            }
                        } else if (i == yv7.c4) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                rzc c2 = getMessagesController().c2(this.h1);
                                if (c2 != null) {
                                    this.z2 = c2;
                                }
                                C4();
                                d0();
                                oy8 oy8Var4 = this.a;
                                if (oy8Var4 != null && oy8Var4.g0()) {
                                    this.a.post(new vc6(this, (byte) 22));
                                    return;
                                }
                                i09 i09Var5 = this.d;
                                if (i09Var5 != null) {
                                    i09Var5.f();
                                }
                            }
                        } else if (i == yv7.d4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            tub tubVar4 = this.I2;
                            if (tubVar4 != null && tubVar4.id == longValue4) {
                                String str = (String) objArr[2];
                                xo6 xo6Var = this.F1;
                                if (xo6Var != null && (chatParticipant = (TLRPC.ChatParticipant) xo6Var.f(longValue5)) != null) {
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
                        yy8 yy8Var4 = this.i0;
                        if (yy8Var4 != null) {
                            yy8Var4.setHasStories(j3());
                            this.i0.setRoundRadiusForExpand((int) nm.V1(C2(), 0.0f, this.o2));
                        }
                        az8 az8Var4 = this.y0;
                        if (az8Var4 != null) {
                            rzc rzcVar3 = this.z2;
                            if (rzcVar3 != null) {
                                az8Var4.setStories(rzcVar3.stories);
                                return;
                            }
                            vub vubVar8 = this.y2;
                            if (vubVar8 != null) {
                                az8Var4.setStories(vubVar8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (pe2.R(gj7.w1(this.currentAccount).O0(Long.valueOf(this.i1)))) {
            getMessagesController().S1().j(a(), new ao0((byte) 21), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        ou5 ou5Var = this.u0;
        if (ou5Var != null && ou5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ou5 ou5Var = this.u0;
        if ((ou5Var == null || dialog != ou5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final tub e() {
        return this.I2;
    }

    public final void e2(int i, View view) {
        boolean z;
        g16 K = g16.K(this, view);
        K.Z(this.a.c1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232118, ki6.M0(2131751690, null), new vc6(this, (byte) 5), z);
        K.b(2131232131, ki6.M0(2131751258, null), new vc6(this, (byte) 6), false);
        K.b(2131232123, ki6.M0(2131745885, null), new sk7(this, i, (byte) 11), true);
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
        az8 az8Var = this.y0;
        if (az8Var != null) {
            az8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        zy8 zy8Var = this.r;
        if (!this.j6) {
            f4 = f2;
        }
        zy8Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            tta ttaVar = this.X0;
            if (ttaVar.J.getWidth() != 0 && !ttaVar.e.isFocused()) {
                ttaVar.e.requestFocus();
                nm.J3(ttaVar.e);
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
        tta ttaVar2 = this.W0;
        if (ttaVar2 != null) {
            ttaVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.H(z2);
        tta ttaVar3 = this.W0;
        if (ttaVar3 != null) {
            ttaVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void e4() {
        int i;
        float f;
        sx5 sx5Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = nm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            mx8 mx8Var = this.d0;
            boolean z = this.J1;
            mx8Var.e = z;
            if (z && this.M1 == 2 && (sx5Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * sx5Var.getHeight());
                this.d0.setAlpha(this.W1);
                mx8 mx8Var2 = this.d0;
                mx8Var2.x = nm.M(74.0f);
                mx8Var2.setTranslationY(this.a.getMeasuredWidth());
                mx8Var2.invalidate();
            } else {
                mx8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.T4 && !this.U4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - nm.M(f);
                float min = Math.min(nm.M(74.0f), M - f2);
                mx8 mx8Var3 = this.d0;
                mx8Var3.x = min;
                mx8Var3.setTranslationY(M - min);
                mx8Var3.invalidate();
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
    public final kf9 f() {
        return this.a;
    }

    @Override
    public final boolean f0() {
        return this.D1;
    }

    public final boolean f2(final int i, View view) {
        qzc f;
        String str;
        zrb zrbVar;
        if (this.v1 && (f = getUserConfig().f()) != null) {
            final rzc rzcVar = this.z2;
            if (rzcVar == null) {
                rzcVar = getMessagesController().c2(f.id);
            }
            if (rzcVar != null) {
                String M0 = ki6.M0(2131751690, null);
                String M02 = ki6.M0(2131743643, null);
                if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.S3) {
                        str = q28.s0(this.currentAccount, f, rzcVar.business_work_hours);
                        M0 = ki6.M0(2131746229, null);
                        M02 = ki6.M0(2131752704, null);
                    } else if (i == this.T3) {
                        str = rzcVar.business_location.address;
                        M0 = ki6.M0(2131746224, null);
                        M02 = ki6.M0(2131752636, null);
                    } else if (i == this.P3) {
                        str = n6f.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = ki6.M0(2131746242, null);
                        M02 = ki6.M0(2131743114, null);
                    } else if (i == this.K3) {
                        str = f.phone;
                        M02 = ki6.M0(2131746860, null);
                    } else if (i == this.Y2) {
                        str = UserInfoActivity.l0(this.z2.birthday);
                        M02 = ki6.M0(2131753670, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = rzcVar.about;
                    if (i == this.a3) {
                        M02 = ki6.M0(2131753675, null);
                    }
                }
                g16 K = g16.K(this, view);
                K.Z(this.a.c1(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.T3 && (zrbVar = rzcVar.business_location) != null) {
                    if (zrbVar.geo_point != null) {
                        K.b(2131232435, ki6.M0(2131746220, null), new vc6(this, (byte) 8), false);
                    }
                    K.b(2131232228, ki6.M0(2131746222, null), new vc6(this, (byte) 10), false);
                }
                if (str != null) {
                    K.b(2131232118, M0, new o28(this, str, M02, (byte) 23), false);
                }
                if (i == this.S3) {
                    K.b(2131232131, ki6.M0(2131746228, null), new vc6(this, (byte) 11), false);
                    K.b(2131232123, ki6.M0(2131746227, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final rzc rzcVar2 = rzcVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ki6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = ki6.M0(2131752706, null);
                                    alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                        @Override
                                        public final void u(ze zeVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            rzc rzcVar3 = rzcVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    rzcVar3.business_work_hours = null;
                                                    rzcVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    rzcVar3.business_location = null;
                                                    rzcVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ki6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = ki6.M0(2131752638, null);
                                    alertDialog$Builder2.j(ki6.M0(2131745885, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            rzc rzcVar3 = rzcVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    rzcVar3.business_work_hours = null;
                                                    rzcVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    rzcVar3.business_location = null;
                                                    rzcVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.T3) {
                    K.b(2131232131, ki6.M0(2131746223, null), new vc6(this, (byte) 12), false);
                    K.b(2131232123, ki6.M0(2131746221, null), new Runnable(this) {
                        public final ProfileActivity b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r4;
                            final int i2 = i;
                            final rzc rzcVar2 = rzcVar;
                            final ProfileActivity profileActivity = this.b;
                            switch (b) {
                                case 0:
                                    RectF rectF = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ki6.M0(2131752705, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M03;
                                    zeVar.X = ki6.M0(2131752706, null);
                                    alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            rzc rzcVar3 = rzcVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    rzcVar3.business_work_hours = null;
                                                    rzcVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    rzcVar3.business_location = null;
                                                    rzcVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.o7;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ki6.M0(2131752637, null);
                                    ze zeVar2 = alertDialog$Builder2.a;
                                    zeVar2.V = M04;
                                    zeVar2.X = ki6.M0(2131752638, null);
                                    alertDialog$Builder2.j(ki6.M0(2131745885, null), new re() {
                                        @Override
                                        public final void u(ze zeVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            rzc rzcVar3 = rzcVar2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod = new TLMethod<>();
                                                    rzcVar3.business_work_hours = null;
                                                    rzcVar3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 2));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.o7;
                                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                                    rzcVar3.business_location = null;
                                                    rzcVar3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 0));
                                                    profileActivity2.C4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                    profileActivity.showDialog(zeVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.P3) {
                    K.b(2131232131, ki6.M0(2131746184, null), new vc6(this, (byte) 13), false);
                } else if (i != this.O3 && i != this.N3 && i != this.a3) {
                    if (i == this.K3) {
                        K.b(2131231907, ki6.M0(2131746210, null), new vc6(this, (byte) 15), false);
                    } else if (i == this.Y2) {
                        K.b(2131232131, ki6.M0(2131746289, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final rzc rzcVar2 = rzcVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), rzcVar2.birthday, new aa5(profileActivity, rzcVar2, (byte) 25), new vc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ki6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = ki6.M0(2131753672, null);
                                        alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar2, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746246, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = ki6.M0(2131746247, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232123, ki6.M0(2131745885, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final rzc rzcVar2 = rzcVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), rzcVar2.birthday, new aa5(profileActivity, rzcVar2, (byte) 25), new vc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ki6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = ki6.M0(2131753672, null);
                                        alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746246, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = ki6.M0(2131746247, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.U2) {
                        tub O0 = getMessagesController().O0(Long.valueOf(rzcVar.personal_channel_id));
                        if (O0 != null && pe2.K(O0, false) != null) {
                            K.b(2131232118, ki6.M0(2131746245, null), new fw8(this, O0, (byte) 6), false);
                        }
                        K.b(2131232131, ki6.M0(2131746248, null), new vc6(this, (byte) 9), false);
                        K.b(2131232123, ki6.M0(2131745885, null), new Runnable(this) {
                            public final ProfileActivity b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                final rzc rzcVar2 = rzcVar;
                                final ProfileActivity profileActivity = this.b;
                                switch (b) {
                                    case 0:
                                        RectF rectF = ProfileActivity.o7;
                                        profileActivity.showDialog((dz0) qk.l(profileActivity.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), rzcVar2.birthday, new aa5(profileActivity, rzcVar2, (byte) 25), new vc6(profileActivity, (byte) 16), false, false, profileActivity.D0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ki6.M0(2131753671, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M03;
                                        zeVar.X = ki6.M0(2131753672, null);
                                        alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.o7;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ki6.M0(2131746246, null);
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M04;
                                        zeVar2.X = ki6.M0(2131746247, null);
                                        alertDialog$Builder2.j(ki6.M0(2131745885, null), new re() {
                                            @Override
                                            public final void u(ze zeVar22, int i2) {
                                                byte b2 = r3;
                                                rzc rzcVar3 = rzcVar2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.o7;
                                                        ?? tLMethod = new TLMethod();
                                                        tLMethod.channel = new TLObject();
                                                        rzcVar3.personal_channel_id = 0L;
                                                        rzcVar3.personal_channel_message = 0;
                                                        rzcVar3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod, new yx8(profileActivity2, (byte) 3));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.o7;
                                                        TLMethod<?> tLMethod2 = new TLMethod<>();
                                                        rzcVar3.birthday = null;
                                                        rzcVar3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().n2();
                                                        profileActivity2.getConnectionsManager().sendRequest(tLMethod2, new yx8(profileActivity2, (byte) 1));
                                                        profileActivity2.w4(false, false);
                                                        profileActivity2.getMessagesStorage().q2(rzcVar3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                        profileActivity.showDialog(zeVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232131, ki6.M0(2131746241, null), new vc6(this, (byte) 14), false);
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
        yb7.b(getParentActivity(), this.currentAccount, a(), true, null, new vc6(this, (byte) 23), this.D0);
    }

    public final void f4() {
        int i;
        if (this.c1 != null && this.d1 != null) {
            rzc rzcVar = this.z2;
            if (rzcVar == null && this.y2 == null) {
                i = 0;
            } else if (rzcVar != null) {
                i = rzcVar.ttl_period;
            } else {
                i = this.y2.ttl_period;
            }
            this.w0.b(i);
            this.d1.F(i);
        }
    }

    public final boolean g2() {
        kg9 kg9Var;
        View view;
        if ((this.M0 || (!nm.S1() && !this.r2)) && this.i0.getImageReceiver().D() && !nm.E1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                kg9Var = null;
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
                oy8 oy8Var = this.a;
                View I = oy8Var.I(view);
                if (I != null) {
                    kg9Var = oy8Var.W(I);
                }
                if (kg9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(kg9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), h63.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void g3(TLRPC.EmojiStatus emojiStatus, qzc qzcVar, pt1 pt1Var) {
        yt5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            e21.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        xt8 xt8Var = new xt8(this, this.currentAccount, qzcVar, null, null, this.D0);
        pt1Var.getLocationOnScreen(new int[2]);
        xt8Var.p2 = pt1Var.m0;
        xt8Var.q2 = pt1Var.n0;
        xt8Var.t2 = pt1Var.getScaleX();
        xt8Var.r2 = pt1Var.getLeft();
        xt8Var.s2 = pt1Var.getTop();
        xt8Var.u2 = pt1Var;
        Drawable rightDrawable = pt1Var.getRightDrawable();
        an anVar = this.J;
        if (rightDrawable == anVar && anVar != null) {
            Drawable drawable = anVar.f[0];
            if (drawable instanceof cn) {
                xt8Var.t2 *= 0.98f;
                TLRPC.Document document = ((cn) drawable).e;
                if (document != null) {
                    cg0 cg0Var = new cg0(getParentActivity());
                    lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                    TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = yt5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && xa7.V2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = yt5.b(document);
                        str = "160_160";
                    }
                    yt5 yt5Var = b;
                    String str2 = str;
                    cg0Var.setLayerNum(7);
                    cg0Var.setRoundRadius(nm.M(4.0f));
                    cg0Var.k(yt5Var, str2, yt5.c(y, document), "140_140", d, document);
                    if (((cn) this.J.f[0]).c()) {
                        cg0Var.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        xt8Var.w2 = xa7.n1(document);
                    } else {
                        xt8Var.w2 = xa7.n1(document);
                    }
                    xt8Var.v2 = cg0Var;
                    xt8Var.y2 = true;
                }
            }
        }
        showDialog(xt8Var);
    }

    public final void g4() {
        float M;
        boolean z;
        if (this.H5 != null) {
            my8 my8Var = this.R;
            if (my8Var != null && my8Var.isAttachedToWindow()) {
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
            n41 n41Var = n41.x;
            if (n41Var != null) {
                n41Var.l();
            }
        }
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final ol8 getCloseIntoObject() {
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
    public final wie getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        v20 v20Var = new v20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        my8 my8Var = this.R;
        if (my8Var != null) {
            arrayList.addAll(my8Var.getThemeDescriptions());
        }
        arrayList.add(new eke(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        arrayList.add(new eke(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (dke) null, aje.X7));
        arrayList.add(new eke(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.fi));
        arrayList.add(new eke(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.gi));
        arrayList.add(new eke(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.hi));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.r6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.i6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.o6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.p6));
        arrayList.add(new eke(this.a, 0, new Class[]{mka.class}, new String[]{"detailTextView"}, (Drawable[]) null, (dke) null, aje.t6));
        int i = aje.Bi;
        arrayList.add(new eke(this.a, 0, new Class[]{mka.class}, new String[]{"yesButton"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.xi;
        arrayList.add(new eke(this.a, 131072, new Class[]{mka.class}, new String[]{"yesButton"}, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.zi;
        arrayList.add(new eke(this.a, 196608, new Class[]{mka.class}, new String[]{"yesButton"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.a, 0, new Class[]{mka.class}, new String[]{"noButton"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.a, 131072, new Class[]{mka.class}, new String[]{"noButton"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.a, 196608, new Class[]{mka.class}, new String[]{"noButton"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.a, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.a, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, aje.h6));
        boolean z = this.j6;
        pt1 pt1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new eke(pt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (dke) null, aje.xj));
            arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (dke) null, aje.X5));
            return arrayList;
        }
        arrayList.add(new eke(pt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (dke) null, aje.ji));
        arrayList.add(new eke(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (dke) null, aje.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return aje.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        wie wieVar = this.D0;
        if (wieVar != null) {
            drawable = wieVar.getDrawable(str);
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
        tub tubVar;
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
                qzc b2 = getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                if (b2 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (pe2.T(this.I2)) {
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
                        z10 = pe2.w(4, this.I2);
                        if (pe2.w(25, this.I2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && pe2.h(this.I2)) {
                            z11 = true;
                        }
                        if (pe2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        tubVar = this.I2;
                        z5 = true;
                        if (tubVar.gigagroup) {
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
                        tub tubVar2 = this.I2;
                        if (!tubVar2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!pe2.w(2, tubVar2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        tub tubVar3 = this.I2;
                        z10 = tubVar3.creator;
                        if ((pe2.w(25, tubVar3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && pe2.h(this.I2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        tubVar = this.I2;
                        z12 = tubVar.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!pe2.h(tubVar) && (!z7 || !pe2.w(25, this.I2))) {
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
                        ly8 ly8Var = new ly8(this, channelParticipant2, b2, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof kf9) {
                            drawable = ((kf9) view.getParent()).c1(view, false);
                        } else {
                            drawable = null;
                        }
                        g16 K = g16.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232128, ki6.M0(2131745157, null), new ox8(this, b2, (byte) 0), !z4);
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
                        K.l(i4, ki6.M0(i2, null), new r47(this, b2, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751227;
                        } else {
                            i3 = 2131745103;
                        }
                        K.l(2131232064, ki6.M0(i3, null), new hh8(ly8Var, (byte) 28), z10);
                        K.l(2131232291, ki6.M0(2131752483, null), new ml7(this, channelParticipant2, chatParticipant, b2, ly8Var, (byte) 12), z12);
                        K.m(2131232343, new fw8(this, chatParticipant, (byte) 3), ki6.M0(2131748697, null), z13, true);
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
        tub tubVar = this.I2;
        if (tubVar != null && tubVar.megagroup) {
            vub vubVar = this.y2;
            if ((vubVar instanceof wub) && vubVar.participants != null) {
                for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = this.y2.participants.participants.get(i);
                    this.F1.k(chatParticipant.user_id, chatParticipant);
                }
            }
        }
    }

    public final void h3(boolean z) {
        boolean z2;
        boolean c0 = pe2.c0(this.I2);
        tub tubVar = this.I2;
        if (!c0 && !z && (tubVar == null || !tubVar.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        qk.r(this, false, tubVar, null, false, z2, z, !c0, new nx8(this, (byte) 11));
    }

    public final void h4() {
        boolean z;
        ym5 ym5Var = this.W6;
        if (ym5Var != null) {
            float f = 0.0f;
            ym5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-ym5Var.getPaddingLeft()));
            float W1 = nm.W1(this.p2, this.q2);
            ym5 ym5Var2 = this.W6;
            ym5Var2.setTranslationY(((this.f.getY() + (-ym5Var2.getPaddingBottom())) - nm.M(24.0f)) + nm.Y1(W1, nm.M(6.0f), -nm.M(12.0f)));
            this.W6.i(ro2.f(W1, this.X6, 1342177280));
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
            vs8.u(animate.alpha(f), h63.g, 200L);
        }
    }

    public final boolean i2() {
        jr5 jr5Var;
        if (this.M1 != 0 && (jr5Var = this.parentLayout) != null && jr5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof yv1)) {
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
            drawable.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.l7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232184);
            drawable2.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new rd8(drawable, drawable2, nm.M(1.0f), -nm.M(1.0f)));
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
                u0 = aje.u0(aje.q8, this.D0);
            } else if (!this.j6 && this.R5 <= 0.5f) {
                xi7 xi7Var = this.B6;
                if (xi7Var != null) {
                    u0 = xi7Var.d(aje.I.o());
                } else {
                    u0 = aje.u0(aje.m8, this.D0);
                }
            } else {
                u0 = aje.u0(aje.X5, this.D0);
            }
            if (ro2.h(u0) > 0.699999988079071d) {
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
        float f = mq1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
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
    public final d75 k() {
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
        pt1 pt1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        vub vubVar;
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
        oy8 oy8Var = this.a;
        if (oy8Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) oy8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        I4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            oy8 oy8Var2 = this.a;
            if (this.T1 > r2() && this.T1 < (k2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            oy8Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.w6 && this.J1) {
            P1();
            return;
        }
        int r2 = r2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (pe2.T(this.I2) && !this.I2.megagroup && (vubVar = this.y2) != null && vubVar.linked_chat_id != 0) {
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
            float translationY = this.actionBar.getTranslationY() + (emb.g(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - nm.M(21.0f));
            if (!this.J1) {
                a39 a39Var = this.x0;
                if (a39Var != null) {
                    f12 = -nm.M(29.0f);
                    iv7 iv7Var = a39Var.n;
                    if (iv7Var != null && iv7Var.c) {
                        f12 = iv7Var.e.centerY();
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
                float z3 = ss6.z(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - s2(), 1.0f, 0.0f);
                this.l2 = z3;
                f3 = 18.0f;
                this.f2 = (nm.V1(2.2857144f, 3.2857144f, Math.min(1.0f, z3 * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                az8 az8Var = this.y0;
                if (az8Var != null) {
                    az8Var.invalidate();
                }
                w29 w29Var = this.z0;
                if (w29Var != null) {
                    w29Var.invalidate();
                }
                float min = Math.min(nm.O(2000.0f), Math.max(nm.O(1100.0f), Math.abs(this.m2))) / nm.O(1100.0f);
                k2();
                boolean z4 = this.s2;
                int i8 = yv7.A4;
                float[] fArr = this.q2;
                if (z4 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean K2 = K2();
                            tta ttaVar = this.W0;
                            if (!K2) {
                                ttaVar.S(21);
                            } else {
                                ttaVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        tta ttaVar2 = this.X0;
                        if (ttaVar2 != null) {
                            ttaVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        yv7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = nm.W1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        az8 az8Var2 = this.y0;
                        if (az8Var2 != null && !az8Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new pc4((byte) 1));
                            this.n2.setDuration((((1.0f - W12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(h63.j);
                            this.n2.setDuration(((1.0f - W12) * 250.0f) / min);
                        }
                        this.n2.addListener(new bz8(this, (byte) 4));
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
                        yv7.e().k(i8, Boolean.TRUE);
                        u4(true);
                        tta ttaVar3 = this.W0;
                        if (ttaVar3 != null) {
                            ttaVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        tta ttaVar4 = this.X0;
                        if (ttaVar4 != null) {
                            ttaVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().u0(false);
                        fArr[0] = nm.W1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(h63.j);
                        boolean z5 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z5) {
                            valueAnimator.setDuration((W1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(aje.u0(aje.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z6 = currentItemView.getImageReceiver().s() instanceof w8f;
                            yy8 yy8Var = this.i0;
                            if (z6) {
                                yy8Var.e0 = false;
                            } else {
                                yy8Var.e0 = true;
                                yy8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new bz8(this, (byte) 5));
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
                this.f.setPivotY(pt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = nm.Y1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                az8 az8Var3 = this.y0;
                if (az8Var3 != null) {
                    az8Var3.setExpandProgress(1.0f);
                }
                w29 w29Var2 = this.z0;
                if (w29Var2 != null) {
                    w29Var2.setExpandProgress(1.0f);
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
                yy8 yy8Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                yy8Var2.L = f16;
                yy8Var2.M = f17;
                yy8Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = aje.u0(aje.p8, this.D0);
                }
                aVar.M(ro2.f(this.W1, u0, -1), false);
                e2a e2aVar = this.O;
                if (e2aVar != null) {
                    e2aVar.b(ro2.f(this.W1, aje.u0(aje.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.B6 == null) {
                        i11 = ro2.f(this.W1, aje.u0(aje.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                b63 b63Var = this.M;
                if (b63Var != null) {
                    b63Var.a(this.W1);
                    this.f.invalidate();
                }
                b63 b63Var2 = this.N;
                if (b63Var2 != null) {
                    b63Var2.a(this.W1);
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
                    a39 a39Var2 = this.x0;
                    if (a39Var2 != null) {
                        f5 = a39Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = nm.V1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                mx8 mx8Var = this.d0;
                if (mx8Var != null) {
                    if (this.J1) {
                        mx8Var.setAlpha(this.W1);
                    } else {
                        mx8Var.setAlpha(f6);
                    }
                }
                az8 az8Var4 = this.y0;
                if (az8Var4 != null) {
                    az8Var4.invalidate();
                }
                w29 w29Var3 = this.z0;
                if (w29Var3 != null) {
                    w29Var3.w = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (w29Var3.s != l) {
                        w29Var3.s = l;
                        w29Var3.invalidate();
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
                    bz8 bz8Var = this.q6;
                    valueAnimator4.removeListener(bz8Var);
                    this.n2.addListener(bz8Var);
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
                this.i2 = rh4.z(1.0f, this.W1, 0.0f, (nm.M(7.0f) * Q1) + nm.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(nm.p * 11.0f)) * Q1) + f18 + nm.M(24.0f);
                if (this.J1) {
                    f9 = (this.y6 - nm.M(109.0f)) + nm.M(48.0f);
                } else {
                    f9 = -nm.O(46.0f);
                }
                t09 t09Var = this.U6;
                if (t09Var != null) {
                    t09Var.setAlpha((int) (255.0f * Q1));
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
                        zy8 zy8Var = this.r;
                        zy8Var.setTranslationY(((1.0f - Q1) * x2()) + zy8Var.getTranslationY());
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
        xi7 xi7Var = this.B6;
        if (xi7Var != null) {
            U0 = ro2.f(0.25f, xi7Var.m(aje.I.o()), -1);
        } else {
            U0 = nm.U0(this.i6, 1.0f, aje.u0(aje.ii, this.D0), aje.u0(aje.xj, this.D0));
        }
        int f2 = ro2.f(f, U0, -1);
        int i = aje.xj;
        int f3 = ro2.f(Math.max(this.i6, this.R5), f2, aje.u0(i, this.D0));
        an anVar = this.J;
        if (anVar != null) {
            anVar.k(Integer.valueOf(f3));
        }
        an anVar2 = this.K;
        if (anVar2 != null) {
            anVar2.k(Integer.valueOf(ro2.f(this.i6, ro2.f(f, U0, -1711276033), aje.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.A6 = f;
    }

    public final int l2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof w8f) {
            return ((w8f) imageReceiver.s()).a.a();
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
        if (!this.t1 && pe2.c0(this.I2)) {
            xx7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new ng2(notificationsController, -this.i1, new fy8(this, (byte) 0), (byte) 6));
        }
    }

    public final void n2(boolean z) {
        xo6 xo6Var;
        final int i;
        if (!this.E1 && (xo6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (xo6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final ?? tLMethod = new TLMethod();
            tLMethod.channel = getMessagesController().j1(this.i1);
            tLMethod.filter = new oub((byte) 3);
            if (!z) {
                i2 = this.F1.m();
            }
            tLMethod.offset = i2;
            tLMethod.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.o7;
                    nm.i3(new qx8(ProfileActivity.this, tL_error, tLObject, tLMethod, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void n3(boolean z) {
        boolean z2;
        qzc b2 = getMessagesController().b2(Long.valueOf(this.h1));
        if (b2 != null) {
            if (this.v2 && !gj7.O2(b2)) {
                if (this.n1 && !z) {
                    getMessagesController().A5(new vc6(this, (byte) 27), this.h1);
                    finishFragment();
                    return;
                }
                tub tubVar = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qk.r(this, false, tubVar, b2, z2, true, false, true, new hy8(this, b2));
            } else if (this.n1) {
                getMessagesController().A5(null, this.h1);
                if (u41.a(this)) {
                    u41.d(this, false).j();
                }
            } else if (this.o1) {
                qk.g0(this, this.h1, b2, null, this.H2, false, null, new qg1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = ki6.M0(2131753646, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(ki6.a0("AreYouSureBlockContact2", null, 2131754072, hx2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(ki6.M0(2131753647, null), new nx8(this, (byte) 10));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, this.D0);
                }
            }
        }
    }

    public final void n4(float f) {
        j09 j09Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((j09Var = this.Q) != null && (valueAnimator = j09Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        v09 v09Var = this.g1;
        if (v09Var != null) {
            v09Var.I.setTranslate(0.0f, this.e2 - v09Var.y);
            v09 v09Var2 = this.g1;
            RadialGradient radialGradient = v09Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(v09Var2.I);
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
            qzc b2 = getMessagesController().b2(Long.valueOf(this.h1));
            if (b2 != null) {
                rzc rzcVar = this.z2;
                if (rzcVar != null && rzcVar.video_calls_available) {
                    z2 = true;
                }
                yhf.m(b2, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            ne2 i1 = getMessagesController().i1(this.i1, false, null);
            tub tubVar = this.I2;
            if (i1 == null) {
                j5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    y26.z0(getParentActivity(), -tubVar.id, accountInstance, new bd8(tubVar, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            yhf.l(tubVar, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void o4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        a39 a39Var = this.x0;
        float f = 1.0f;
        if (z) {
            a39Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            a39 a39Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            a39Var2.setVisibility(i);
        } else {
            a39Var.setHideProgress(this.g2);
        }
        az8 az8Var = this.y0;
        if (az8Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = nm.V1(1.0f, 0.0f, nm.B1(f2, 0.0f, 0.5f));
            }
            az8Var.setAlpha(f);
        }
        q4();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        my8 my8Var;
        zoa zoaVar;
        if (super.onBackPressed(z)) {
            my8 my8Var2 = this.R;
            if (my8Var2 != null && (zoaVar = my8Var2.z0) != null && zoaVar.s0) {
                if (z) {
                    c4();
                    return false;
                }
            } else if (my8Var2 != null && my8Var2.v0()) {
                if (z) {
                    if (this.R.j0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = ki6.M0(2131745840, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131745841, null);
                            alertDialog$Builder.j(ki6.M0(2131751329, null), new nx8(this, (byte) 6));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.J();
                        return false;
                    }
                }
            } else if (this.V4 != -1 && (my8Var = this.R) != null && my8Var.r1) {
                if (z) {
                    my8Var.E(true);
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
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.onConfigurationChanged(configuration);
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
        oy8 oy8Var = this.a;
        if (oy8Var != null) {
            oy8Var.n1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.S0();
        }
        nqa nqaVar = this.U;
        if (nqaVar != null) {
            nqaVar.b(this);
        }
        nqa nqaVar2 = this.U;
        if (nqaVar2 != null) {
            nqaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.s);
        getNotificationCenter().n(this, yv7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yv7.z5);
        getNotificationCenter().n(this, yv7.F1);
        getNotificationCenter().n(this, yv7.e0);
        getNotificationCenter().n(this, yv7.E5);
        getNotificationCenter().n(this, yv7.O5);
        getNotificationCenter().n(this, yv7.o3);
        getNotificationCenter().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.E3);
        getNotificationCenter().n(this, yv7.I3);
        getNotificationCenter().n(this, yv7.g4);
        getNotificationCenter().n(this, yv7.J3);
        getNotificationCenter().n(this, yv7.A1);
        getNotificationCenter().n(this, yv7.l3);
        getNotificationCenter().n(this, yv7.M3);
        getNotificationCenter().n(this, yv7.c4);
        getNotificationCenter().n(this, yv7.d4);
        yv7.e().n(this, yv7.r4);
        ye5 ye5Var = this.r0;
        if (ye5Var != null) {
            ye5Var.K();
        }
        j19 j19Var = this.q0;
        if (j19Var != null) {
            j19Var.c();
        }
        this.r6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, yv7.u1);
            getNotificationCenter().n(this, yv7.N);
            getNotificationCenter().n(this, yv7.c0);
            getNotificationCenter().n(this, yv7.a0);
            getNotificationCenter().n(this, yv7.i0);
            getNotificationCenter().n(this, yv7.F0);
            getNotificationCenter().n(this, yv7.G0);
            getNotificationCenter().n(this, yv7.m0);
            yv7.e().n(this, yv7.G4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            yv7.e().n(this, yv7.K5);
            getNotificationCenter().n(this, yv7.v3);
            getNotificationCenter().n(this, yv7.V);
            getNotificationCenter().n(this, yv7.i1);
            getNotificationCenter().n(this, yv7.x2);
            getNotificationCenter().n(this, yv7.d1);
        }
        yy8 yy8Var = this.i0;
        if (yy8Var != null) {
            yy8Var.setImageDrawable(null);
        }
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.c();
        }
        if5 if5Var = this.h5;
        if (if5Var != null) {
            if5Var.c();
        }
        x09 x09Var = this.C2;
        if (x09Var != null && this.B2) {
            x09Var.b(true);
            this.C2 = null;
        }
        b81 b81Var = this.M5;
        if (b81Var != null) {
            this.M5 = null;
            nm.h3(b81Var);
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
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.i();
        }
        h64 h64Var = this.b2;
        if (h64Var != null) {
            h64Var.g();
        }
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.w();
            gpa gpaVar = my8Var.M;
            if (gpaVar != null) {
                gpaVar.e = false;
                if (gpaVar.c != null) {
                    gpaVar.a.onPause();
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
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.j(i, strArr, iArr);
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
                    ne2 i1 = getMessagesController().i1(this.i1, false, null);
                    tub tubVar = this.I2;
                    if (i1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    yhf.l(tubVar, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                yhf.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(this.h1));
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
            rzc rzcVar = this.z2;
            if (rzcVar != null && rzcVar.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            yhf.m(b2, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        yhf.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        qzc b2;
        cu8 cu8Var;
        super.onResume();
        my8 my8Var = this.R;
        if (my8Var != null) {
            my8Var.U0 = true;
            pqa pqaVar = my8Var.n;
            if (pqaVar != null) {
                pqaVar.f();
            }
            iqa iqaVar = my8Var.s;
            if (iqaVar != null) {
                iqaVar.f();
            }
            jqa jqaVar = my8Var.r;
            if (jqaVar != null) {
                jqaVar.X(false);
            }
            for (int i = 0; i < my8Var.b0.length; i++) {
                my8Var.O(i);
            }
            gpa gpaVar = my8Var.M;
            if (gpaVar != null) {
                gpaVar.e = true;
                if (gpaVar.c != null) {
                    gpaVar.a.onResume();
                }
            }
        }
        I2();
        i09 i09Var = this.d;
        if (i09Var != null) {
            this.f5 = true;
            i09Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (cu8Var = this.X) != null && cu8Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.k();
            setParentActivityTitle(ki6.M0(2131745051, null));
        }
        B4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 9));
        }
        pt1 pt1Var = this.f;
        if (pt1Var != null) {
            setParentActivityTitle(pt1Var.getText());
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
        h64 h64Var = this.b2;
        if (h64Var != null) {
            h64Var.a();
        }
        v4();
        k3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(aje.u0(aje.c6, this.D0));
            d4();
            G4();
            O1();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        mta mtaVar;
        if (z && (mtaVar = this.simpleActionBar) != null) {
            mtaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        o3b o3bVar = this.W;
                        if (o3bVar != null) {
                            o3bVar.setParentExpanded(0.0f);
                        }
                        mx8 mx8Var = this.d0;
                        if (mx8Var != null) {
                            mx8Var.setParentExpanded(0.0f);
                        }
                        N3(0.0f);
                        m39 m39Var = this.f0;
                        if (m39Var != null) {
                            m39Var.setParentExpanded(0.0f);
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
            cu8 cu8Var = this.X;
            if (cu8Var != null && cu8Var.getVisibility() == 0) {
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
        cu8 cu8Var = this.X;
        if (cu8Var != null && cu8Var.getVisibility() == 0) {
            cu8 cu8Var2 = this.X;
            if (z) {
                cu8Var2.setAlpha(1.0f - f);
            } else {
                cu8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        t09 t09Var;
        ImageView imageView;
        mx8 mx8Var;
        super.onTransitionAnimationStart(z, z2);
        this.w6 = z;
        if (z && (mx8Var = this.d0) != null) {
            ArrayList arrayList = mx8Var.a;
            if (mx8Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    jx8 jx8Var = (jx8) arrayList.get(i);
                    pa9 pa9Var = jx8Var.k;
                    if (pa9Var != null) {
                        if (jx8Var.a == 15) {
                            pa9Var.I(14);
                        } else {
                            pa9Var.I(0);
                        }
                        jx8Var.k.start();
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
                    mx8 mx8Var2 = this.d0;
                    if (mx8Var2 != null) {
                        this.r6[3] = mx8Var2.getAlpha();
                    }
                    w29 w29Var = this.z0;
                    if (w29Var != null) {
                        float[] fArr2 = this.r6;
                        fArr2[4] = w29Var.r;
                        fArr2[5] = w29Var.s;
                    }
                    if (this.U6 != null) {
                        this.r6[6] = t09Var.getAlpha();
                    }
                    this.r6[7] = this.f.getScaleX();
                    this.r6[8] = this.f.getTranslationY();
                    this.r6[9] = this.r.getTranslationY();
                    this.r6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.r6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.r6[13] = this.r.getTranslationX();
                    ym5 ym5Var = this.W6;
                    if (ym5Var != null) {
                        ym5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.b5 = getNotificationCenter().p(new int[]{yv7.r, yv7.s, yv7.Y, yv7.Z, yv7.G0, yv7.A4}, this.b5, true);
            } else {
                this.b5 = getNotificationCenter().p(new int[]{yv7.r, yv7.s, yv7.Y, yv7.Z, yv7.A4}, this.b5, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.m5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, p3cVar, p3cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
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
        rzc rzcVar = this.z2;
        if (rzcVar != null && n6f.c(rzcVar)) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                h50.w(ki6.a0(null, null, 2131743191, fj3.s(a())), u41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            an5.h.a();
        }
        showDialog(new w45(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void p4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            u6a u6aVar = this.c0;
            if (u6aVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                u6aVar.invalidate();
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
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new dy6(this, z, zArr, (byte) 16), new rh(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        yv7.e().k(yv7.R4, new Object[0]);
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
                a = trh.a(1.0f - (this.T1 / k2), 0.0f, 1.0f);
            } else {
                a = trh.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            pt1 pt1Var = this.f;
            if (pt1Var != null) {
                pt1Var.setTextColor(this.U5);
            }
            zy8 zy8Var = this.r;
            if (zy8Var != null) {
                zy8Var.setTextColor(this.V5);
            }
            j4();
            if (z3) {
                yv7.e().k(yv7.A4, Boolean.TRUE);
            }
            v09 v09Var = this.g1;
            if (v09Var != null) {
                v09Var.invalidate();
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
        my8 my8Var = this.R;
        if (my8Var != null && this.n6 != 0) {
            int i2 = 0;
            if (my8Var.isAttachedToWindow()) {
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
        ou5 ou5Var = this.u0;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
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
        rzc rzcVar;
        try {
            if (this.h1 != 0) {
                qzc b2 = getMessagesController().b2(Long.valueOf(this.h1));
                if (b2 != null) {
                    if (this.J2 != null && (rzcVar = this.z2) != null && !TextUtils.isEmpty(rzcVar.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, n6f.p(b2));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", n6f.p(b2));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                tub O0 = getMessagesController().O0(Long.valueOf(this.i1));
                if (O0 != null) {
                    vub vubVar = this.y2;
                    if (vubVar != null && !TextUtils.isEmpty(vubVar.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, pe2.K(O0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", pe2.K(O0, false));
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
            startActivityForResult(Intent.createChooser(intent, ki6.M0(2131752925, null)), 500);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void s4() {
        boolean z;
        float f;
        if (this.S5 != null && this.l6 != null) {
            my8 my8Var = this.R;
            int i = 0;
            if (my8Var != null && my8Var.getParent() == this.a && this.R.isAttachedToWindow()) {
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
        ou5 ou5Var = this.u0;
        if (ou5Var != null && (str = ou5Var.f) != null) {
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
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(nm.V1(z2(nm.M(2.0f), 2, this.actionBar.getBackButton()), nm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            mx8 mx8Var = this.d0;
            if (mx8Var != null) {
                mx8Var.setParentExpanded(f);
            }
            N3(f);
            m39 m39Var = this.f0;
            if (m39Var != null) {
                m39Var.setParentExpanded(f);
            }
            o3b o3bVar = this.W;
            if (o3bVar != null) {
                o3bVar.setParentExpanded(f);
            }
            e4();
            x4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(nm.M(48.0f) - (nm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (pe2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            wie wieVar = this.D0;
            int[][] iArr = sd0.L;
            u0 = aje.u0(aje.U6, wieVar);
        }
        int i2 = this.l5;
        if (i2 == 0) {
            i2 = aje.u0(aje.m8, this.D0);
        }
        this.g1.setBackgroundColor(ro2.f(f, ro2.p(i2, 0), u0));
        xne xneVar = this.p0;
        int f2 = ro2.f(f, i2, u0);
        xneVar.k = true;
        xneVar.b.setColor(f2);
        int i3 = -1;
        if (this.B6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (pe2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            wie wieVar2 = this.D0;
            int[][] iArr2 = sd0.L;
            u02 = aje.u0(aje.a8, wieVar2);
        }
        this.actionBar.M(ro2.f(this.W1, aje.u0(aje.p8, this.D0), u02), false);
        if (this.B6 == null) {
            i3 = aje.u0(aje.ei, this.D0);
        }
        int u04 = aje.u0(aje.u8, this.D0);
        pt1 pt1Var = this.f;
        if (pt1Var != null && this.M1 != 2) {
            pt1Var.setTextColor(ro2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = aje.u0(aje.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (pe2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            wie wieVar3 = this.D0;
            int[][] iArr3 = sd0.L;
            u03 = aje.u0(aje.b8, wieVar3);
        }
        if (zArr[0]) {
            i = aje.ja;
        } else {
            i = aje.v8;
        }
        int u05 = aje.u0(i, this.D0);
        zy8 zy8Var = this.r;
        if (zy8Var != null && this.M1 != 2) {
            zy8Var.setTextColor(ro2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        wie wieVar4 = this.D0;
        int[][] iArr4 = sd0.L;
        int u06 = aje.u0(aje.j8[sd0.d(j)], wieVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = sd0.c(j2);
        if (u06 != c) {
            this.t0.g(ro2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.m5;
        if (i4 != 0) {
            setNavigationBarColor(ro2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        k3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        c09 c09Var = this.x6;
        if (c09Var != null) {
            c09Var.invalidate();
        }
        if (a() > 0) {
            yy8 yy8Var = this.i0;
            if (yy8Var != null) {
                yy8Var.setProgressToStoriesInsets(this.W1);
            }
            az8 az8Var = this.y0;
            if (az8Var != null) {
                az8Var.setProgressToStoriesInsets(this.W1);
            }
            w29 w29Var = this.z0;
            if (w29Var != null) {
                w29Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(jr5 jr5Var) {
        super.setParentLayout(jr5Var);
        h64 h64Var = this.b2;
        if (h64Var != null) {
            h64Var.g();
            this.b2 = null;
        }
        if (jr5Var != null && jr5Var.getParentActivity() != null) {
            this.b2 = new h64(jr5Var.getParentActivity().getWindow(), new nx8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        long j = ((wl7) arrayList.get(0)).a;
        Bundle m = du2.m("scrollToTopOnResume", true);
        if (fj3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (fj3.D(j)) {
            m.putLong("user_id", j);
        } else if (fj3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, zm3Var, null, null)) {
            return false;
        }
        yv7 notificationCenter = getNotificationCenter();
        int i3 = yv7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new yv1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(tfa.b(getMessagesController().b2(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            vfa.Z(j5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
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
            presentFragment(new i89(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (n6f.c(this.z2)) {
                h50.w(ki6.a0(null, null, 2131743191, fj3.s(this.h1)), u41.b0(this), 2131624012, 36);
            } else {
                showDialog(new w45(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void t4() {
        if (this.simpleActionBar != null && this.X5 != null) {
            d19 d19Var = this.a6;
            if (d19Var != null) {
                float t2 = t2();
                if (d19Var.m != t2) {
                    d19Var.m = t2;
                    d19Var.b();
                }
            }
            int f = ro2.f(t2(), this.T5, aje.u0(aje.A6, this.D0));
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
        o3b o3bVar = this.W;
        if (o3bVar != null) {
            f4 = o3bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (B2() + this.D5) * l) + rh4.z(1.0f, l, f2 * f4, f);
    }

    public final void u3() {
        boolean z;
        pa9 pa9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
                if (b2 == null) {
                    b2 = b6f.h(this.currentAccount).f();
                }
                if (b2 != null) {
                    ou5 ou5Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ou5Var.n(z, new vc6(this, (byte) 26), new ri8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    mx8 mx8Var = this.d0;
                    if (mx8Var != null) {
                        jx8 i = mx8.i(14, mx8Var.a);
                        if (i != null && (pa9Var = i.k) != null) {
                            pa9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    tfe tfeVar = this.Q2;
                    if (tfeVar != null) {
                        tfeVar.getImageView().d();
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
        my8 my8Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.j6 && ((my8Var = this.R) == null || !my8Var.v0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            tta ttaVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            S3(ttaVar, z3, z);
            tta ttaVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            S3(ttaVar2, z4, z);
            tta ttaVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            S3(ttaVar3, z5, z);
            my8 my8Var2 = this.R;
            if (my8Var2 != null && my8Var2.h != null && my8Var2.i0(my8Var2.getClosestTab()) && !this.R.v0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            tta ttaVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            S3(ttaVar4, z2, z7);
            my8 my8Var3 = this.R;
            if (my8Var3 != null) {
                boolean z10 = this.j6;
                if (z && !z6) {
                    z8 = true;
                }
                if (my8Var3.f2 != z10) {
                    my8Var3.f2 = z10;
                    my8Var3.B(z, z8);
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
        return rh4.z(1.0f, l, f3, f);
    }

    public final void v3() {
        Bundle m = du2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        jj5 jj5Var = new jj5(m);
        vub vubVar = this.y2;
        jj5Var.M = vubVar;
        if (vubVar != null && vubVar.participants != null) {
            xo6 xo6Var = new xo6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                xo6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            jj5Var.N = xo6Var;
        }
        jj5Var.y = new nx8(this, (byte) 9);
        presentFragment(jj5Var);
    }

    public final void v4() {
        qzc b2;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (n6f.p(b2) != null) {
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
                i2 = 2131746184;
            } else {
                i2 = 2131746183;
            }
            a8Var2.setText(ki6.M0(i2, null));
            a8 a8Var3 = this.Z0;
            if (n6f.p(b2) == null) {
                i3 = 8;
            }
            a8Var3.setVisibility(i3);
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public final b63 w2() {
        b63 b63Var = this.N;
        if (b63Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232322).mutate();
            this.H = mutate;
            mutate.setColorFilter(aje.u0(aje.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            b63 b63Var2 = new b63(this.H, getParentActivity().getDrawable(2131232325).mutate());
            this.N = b63Var2;
            return b63Var2;
        }
        return b63Var;
    }

    public final void w3() {
        if (getParentActivity() == null) {
            return;
        }
        new kc(getParentActivity(), this.currentAccount, new px8(this, (byte) 0), this.D0).show();
    }

    public final void w4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                z4(false);
            }
            C4();
        } else if (!z2 && this.a.isInLayout()) {
            oy8 oy8Var = this.a;
            if (!oy8Var.K) {
                return;
            }
            oy8Var.post(new dc8(this, z, (byte) 2));
        } else {
            uz8 uz8Var = new uz8(this);
            uz8Var.a = this.R2;
            uz8Var.e(uz8Var.b);
            ArrayList arrayList = uz8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = uz8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.c5);
            arrayList2.addAll(this.d5);
            uz8Var.f = this.F4;
            uz8Var.g = this.G4;
            if (z) {
                z4(false);
            }
            G3();
            C4();
            uz8Var.e(uz8Var.c);
            try {
                s2f.b(uz8Var, true).c(this.d);
            } catch (Exception e) {
                tg4.g(e, true);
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
        u92 s;
        hua titleTextView;
        o02 o02Var = this.v5;
        if (o02Var != null && o02Var.s() != null && this.f != null && this.r != null && (titleTextView = (s = this.v5.s()).getTitleTextView()) != null && (s.getSubtitleTextView() instanceof hua)) {
            hua huaVar = (hua) s.getSubtitleTextView();
            View A2 = A2();
            RectF rectF = this.z6;
            if (wff.c(titleTextView, A2, rectF)) {
                float textOffsetY = rectF.top + titleTextView.getTextOffsetY();
                if (wff.c(huaVar, A2, rectF)) {
                    return ((rectF.top + huaVar.getTextOffsetY()) - textOffsetY) - ((D2(this.r) + this.r.getY()) - (D2(this.f) + this.f.getY()));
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
        hua huaVar;
        o02 o02Var = this.v5;
        if (o02Var != null && !(o02Var instanceof yv1) && o02Var.s() != null) {
            u92 s = this.v5.s();
            if (i == 0) {
                subtitleTextView = s.getTitleTextView();
                huaVar = this.f;
            } else {
                subtitleTextView = s.getSubtitleTextView();
                huaVar = this.r;
            }
            float textSize = huaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof hua) && textSize > 0.0f) {
                return ((hua) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void y3() {
        qzc b2;
        if (this.h1 != 0 && !i2() && (b2 = getMessagesController().b2(Long.valueOf(this.h1))) != null && !(b2 instanceof z0d)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!nm.S1() && z) {
                    yv7 notificationCenter = getNotificationCenter();
                    int i = yv7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                yv1 yv1Var = new yv1(bundle);
                sy6 mediaDataController = getMediaDataController();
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
        o02 o02Var = this.v5;
        if (o02Var != null && ((!(o02Var instanceof yv1) || i != 2) && this.fragmentView != null && (view.getParent() instanceof View))) {
            u92 s = this.v5.s();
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
                if (wff.c(view2, A2, rectF)) {
                    float f2 = rectF.left;
                    if (wff.c((View) view.getParent(), this.fragmentView, rectF)) {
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
        vub vubVar = this.y2;
        if (vubVar != null && vubVar.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.y2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new yv1(bundle));
            }
        }
    }

    public final void z4(boolean z) {
        int i;
        n0d n0dVar;
        boolean z2;
        int i2 = 0;
        this.F2 = 0;
        int currentTime = getConnectionsManager().getCurrentTime();
        this.G2.clear();
        vub vubVar = this.y2;
        if (!(vubVar instanceof qvb) && (!((z2 = vubVar instanceof wub)) || vubVar.participants_count > 200 || vubVar.participants == null)) {
            if (z2 && vubVar.participants_count > 200) {
                this.F2 = vubVar.online_count;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i2 < this.y2.participants.participants.size()) {
            qzc b2 = getMessagesController().b2(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (b2 != null && (n0dVar = b2.status) != null && ((n0dVar.expires > currentTime || b2.id == getUserConfig().e()) && b2.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
            if (b2 != null) {
                if (b2.bot) {
                    i = -110;
                } else if (b2.self) {
                    i = 50000 + currentTime;
                } else {
                    n0d n0dVar2 = b2.status;
                    if (n0dVar2 != null) {
                        i = n0dVar2.expires;
                    }
                }
                i2 = ss6.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = ss6.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new zo1(arrayList, (byte) 1))));
        } catch (Exception e) {
            tg4.g(e, true);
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
