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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements jr7, sk3, xna, yq5, tma, lm6 {
    public static final RectF Z6 = new RectF();
    public static final int a7 = gl.M(16.0f);
    public ysb A0;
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
    public float B6;
    public jq5 C0;
    public gl6 C1;
    public int C2;
    public int C3;
    public int C4;
    public o51[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public v61 D5;
    public float D6;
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
    public o51 F5;
    public yw8 F6;
    public tl G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public fx8 G6;
    public tl H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public lj5 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public int I6;
    public k53 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public Boolean J6;
    public k53 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public TLRPC.TL_emojiStatusCollectible K6;
    public ry9 L;
    public boolean L0;
    public boolean L1;
    public jq5 L2;
    public int L3;
    public boolean L4;
    public int L5;
    public int L6;
    public UndoView M;
    public boolean M0;
    public boolean M1;
    public final Rect M2;
    public int M3;
    public boolean M4;
    public zl0 M5;
    public boolean M6;
    public pw8 N;
    public boolean N0;
    public boolean N1;
    public vpb N2;
    public int N3;
    public int N4;
    public final mi4 N5;
    public int N6;
    public yv8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public ix8 O5;
    public int O6;
    public z7b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public rqa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public final d25 Q6;
    public wna R;
    public rqa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final wl0 R6;
    public boolean S;
    public rqa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final qm0 S5;
    public og0 S6;
    public i0b T;
    public rqa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public jv8 T5;
    public final Paint T6;
    public hv8 U;
    public rqa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public Drawable U6;
    public r69 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public r69 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public lj5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public zn2 X6;
    public g56 Y;
    public ImageView Y0;
    public l44 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final gv8 Y5;
    public final int[] Y6;
    public rt Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public fv8 Z4;
    public View Z5;
    public ru8 a;
    public st8 a0;
    public k70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public tb9 b;
    public ag7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public tu8 c;
    public lz8 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public ow8 d;
    public bx8 d0;
    public ax8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public xw8 e;
    public ym e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final ev8 e6;
    public bt1 f;
    public av8 f0;
    public long f1;
    public float f2;
    public int f3;
    public int f4;
    public long f5;
    public float[] f6;
    public AnimatorSet g0;
    public long g1;
    public float g2;
    public int g3;
    public int g4;
    public boolean g5;
    public float g6;
    public String h;
    public we5 h0;
    public boolean h1;
    public float h2;
    public int h3;
    public int h4;
    public boolean h5;
    public float h6;
    public ImageView i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public String i5;
    public boolean i6;
    public ImageView j0;
    public boolean j1;
    public float j2;
    public int j3;
    public int j4;
    public String j5;
    public iw8 j6;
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
    public yk3 l5;
    public final RectF l6;
    public uxb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public yz1 m5;
    public float m6;
    public String n;
    public ox8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public vf7 n6;
    public bv8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public gw8 o5;
    public final SparseIntArray o6;
    public qw8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final gv8 p5;
    public int p6;
    public bc0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final nv8 q5;
    public AnimatorSet q6;
    public cv8 r;
    public zq5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public u69 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public wv8 s5;
    public int s6;
    public uxb t0;
    public boolean t1;
    public er0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public cz8 u0;
    public int u1;
    public fp0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public dv8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public u69 v6;
    public AnimatorSet w;
    public yy8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public final int[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public lx8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final zu8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public CharSequence y6;
    public final Paint z0;
    public boolean z1;
    public cx8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, wna wnaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new zu8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new gl6();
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
        this.p5 = new gv8(this, (byte) 0);
        this.q5 = new nv8(this);
        this.N5 = new mi4(this, (byte) 26);
        this.R5 = 1.0f;
        this.S5 = new qm0(0, new tt8(this, (byte) 6), q53.h, 380L, true);
        this.Y5 = new gv8(this, (byte) 1);
        this.e6 = new ev8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.w6 = new int[3];
        this.x6 = -1.0f;
        d25 d25Var = new d25();
        this.Q6 = d25Var;
        wl0 wl0Var = new wl0(d25Var, d25Var, d25Var);
        this.R6 = wl0Var;
        this.T6 = new Paint();
        this.Y6 = new int[7];
        this.R = wnaVar;
        wl0Var.g = new kd9(0, false);
    }

    public static void E1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = Z6;
            if (aoc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                fl0.b(new xr0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static void L2(String str, StringBuilder sb) {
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

    public static SpannableStringBuilder O1(String str, int i, ysb ysbVar) {
        int v0 = ctb.v0(i, ysbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        kh4 kh4Var = new kh4(9);
        kh4Var.w = str;
        if (kh4Var.c != null) {
            kh4Var.c = null;
            kh4Var.a();
        }
        kh4Var.f = v0;
        kh4Var.n = false;
        spannableStringBuilder.setSpan(kh4Var, 0, spannableStringBuilder.length(), 0);
        kh4[] kh4VarArr = (kh4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kh4.class);
        if (kh4VarArr != null) {
            for (kh4 kh4Var2 : kh4VarArr) {
                kh4Var2.getClass();
                kh4Var2.f = ctb.v0(i, ysbVar);
                kh4Var2.r = i;
                kh4Var2.s = ysbVar;
                kh4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static ProfileActivity P2(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new ProfileActivity(bundle, null);
    }

    public static void l3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        hd hdVar = new hd(3, null, activity);
        hdVar.j0 = false;
        hdVar.show();
        Utilities.e.c(new zu6(hdVar, z, activity, (byte) 16));
    }

    public static void o3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(a7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public static void t3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void u3(rqa rqaVar, boolean z, boolean z2) {
        int i;
        if (yo8.A(rqaVar)) {
            rqaVar.Y(z, z2);
        } else if (rqaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            rqaVar.setVisibility(i);
        }
    }

    @Override
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    public final void A1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.W5);
            gv8 gv8Var = this.Y5;
            gv8Var.getClass();
            gv8Var.a(aVar, valueOf);
            if (this.W5 <= 0.0f && this.l2 > 0.0f) {
                bt1 bt1Var = this.f;
                int i = -1;
                if (this.n6 != null) {
                    f = -1;
                } else {
                    f = yn2.f(this.l2, ctb.v0(ctb.mi, this.A0), -1);
                }
                bt1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 == null) {
                    i = yn2.f(this.l2, ctb.v0(ctb.v8, this.A0), -1);
                }
                aVar2.L(i, false);
            }
        }
    }

    public final void A2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        boolean z;
        TLRPC.VideoSize y;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                }
                getMessagesController().i4(X1, false, false);
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = vd4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = vd4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = vd4.y(1000, tL_photos_photo.photo.video_sizes);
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
                vd4.H(this.currentAccount);
                File L = vd4.L(x, null, true, true);
                vd4.H(this.currentAccount);
                vd4.L(this.J2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String k = mm9.k(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                iq5.z().O(k, mm9.k(sb2, x.location.local_id, "@50_50"), jq5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                vd4.H(this.currentAccount);
                new File(str).renameTo(vd4.L(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                vd4.H(this.currentAccount);
                File L2 = vd4.L(x2, null, true, true);
                vd4.H(this.currentAccount);
                vd4.L(this.K2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Y1, false);
            }
        }
        if (!gl.P1() && !this.o2 && this.f0.getImageReceiver().E() && !gl.B1()) {
            z = true;
        } else {
            z = false;
        }
        this.p2 = z;
        this.J2 = null;
        this.K2 = null;
        bv8 bv8Var = this.o0;
        bv8Var.I0 = true;
        bv8Var.L0 = this.L2;
        bv8Var.r1 = null;
        bv8Var.s1 = null;
        bv8Var.setCreateThumbFromParent(false);
        d4(true);
        B3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(fg7.s5));
        getNotificationCenter().k(nr7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void A3() {
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        ix8 ix8Var = new ix8(this.glassEngine, baseSimpleGlass);
        this.O5 = ix8Var;
        ax8 ax8Var = this.d1;
        if (ax8Var != null) {
            int i = ax8Var.I;
            boolean z = ax8Var.c;
            if (ix8Var.i != i || ix8Var.j != z) {
                ix8Var.i = i;
                ix8Var.j = z;
                ix8Var.a();
            }
        }
        this.O5.b(this.P5);
        st8 st8Var = this.a0;
        if (st8Var != null) {
            st8Var.setGlassFactory(this.O5.c);
        }
        lz8 lz8Var = this.c0;
        if (lz8Var != null) {
            lz8Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.s5, this.simpleActionBar, this.A0);
        kqa kqaVar = this.simpleActionBar;
        ix8 ix8Var2 = this.O5;
        wl0 wl0Var = ix8Var2.e;
        f25 f25Var = ix8Var2.f;
        kqaVar.B0 = wl0Var;
        kqaVar.C0 = f25Var;
        kqaVar.setBackground(null);
        this.M5 = hzd.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        V3();
        baseSimpleGlass.o = this.S6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new rs1(this, (byte) 5));
        this.O.e(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.b(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.b(view3));
        wv8 wv8Var = this.s5;
        wv8Var.addView(this.H5, wv8Var.indexOfChild(this.Z), uxe.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new c96(this, (byte) 21));
        y1();
        S3();
    }

    public final void B1() {
        int i;
        int i2;
        if (this.f6 != null) {
            ValueAnimator valueAnimator = this.k2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k2.cancel();
            }
            float l = Utilities.l(this.Q1 / this.F1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                int i3 = 0;
                if (this.actionBar.getOccupyStatusBar()) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - gl.M(21.0f));
                this.c2 = gl.S1(0.42f, this.f6[0], l);
                this.a2 = gl.S1(this.k6, this.f6[1], l);
                this.b2 = gl.S1(translationY, this.f6[2], l);
                this.d2 = gl.S1(this.f6[11], 0.0f, l);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.Y.setTranslationX(this.a2);
                this.Y.setTranslationY(this.b2);
                i0b i0bVar = this.T;
                if (i0bVar != null) {
                    i0bVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                dv8 dv8Var = this.v0;
                if (dv8Var != null) {
                    dv8Var.invalidate();
                }
                yy8 yy8Var = this.w0;
                if (yy8Var != null) {
                    yy8Var.e = gl.S1(0.0f, this.f6[4], f);
                    this.w0.f = gl.S1(0.0f, this.f6[5], l);
                    yy8 yy8Var2 = this.w0;
                    yy8Var2.h = true;
                    yy8Var2.invalidate();
                }
                yw8 yw8Var = this.F6;
                if (yw8Var != null) {
                    yw8Var.setAlpha((int) gl.S1(0.0f, this.f6[6], l));
                }
                float M = (((this.c2 * 100.0f) / 42.0f) * gl.M(42.0f)) - gl.M(42.0f);
                this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + M);
                this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + M);
                this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + M);
                this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                float S1 = gl.S1(i2(0), this.f6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = gl.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (gl.p * 21.0f)))) + gl.M(1.3f);
                float O = gl.O(22.7f) + floor;
                this.f2 = gl.S1(floor, this.f6[8], l);
                this.h2 = gl.S1(O, this.f6[9], l);
                float M2 = (this.k6 - gl.M(109.0f)) + gl.M(48.0f);
                float S12 = gl.S1(j2(M2, 0, this.f), this.f6[12], l);
                float S13 = gl.S1(j2(M2 + this.u5, 1, this.r) - this.u5, this.f6[13], l);
                this.f.setTranslationX(S12);
                this.f.setTranslationY(this.f2);
                this.r.setTranslationX(this.u5 + S13);
                this.r.setTranslationY(this.h2);
                this.e2 = S12;
                this.g2 = S13;
                this.f.setScaleX(S1);
                this.f.setScaleY(S1);
                float S14 = gl.S1(i2(1), 1.0f, l);
                this.r.setScaleX(S14);
                this.r.setScaleY(S14);
                J3();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = gl.m;
                }
                P3(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                O2((int) this.f6[10], l, true);
                st8 st8Var = this.a0;
                if (st8Var != null) {
                    st8Var.setAlpha(gl.S1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final void B2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(jq5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                e4();
                ow8 ow8Var = this.d;
                if (ow8Var != null) {
                    ow8Var.f();
                }
                N2(true);
            }
            bv8 bv8Var = this.o0;
            jq5 e = jq5.e(this.K2);
            this.L2 = e;
            bv8Var.A(e, jq5.e(this.J2));
            B3(true, false);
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new bp7(this, str, (byte) 14));
        }
        this.actionBar.x().requestLayout();
    }

    public final void B3(boolean z, boolean z2) {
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
            we5 we5Var = this.h0;
            if (z) {
                we5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(we5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new pv8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        we5 we5Var2 = this.h0;
        if (z) {
            we5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        we5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final float C1() {
        return Utilities.l((this.Q1 - W1()) / d2());
    }

    public final void C2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            h31 Q = p31.b0(this).Q(2131623990, 36, ve6.M0(2131746577, null));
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
        getMessagesStorage().l2(userFull, false);
        if (tL_error != null && (str = tL_error.text) != null && str.startsWith("FLOOD_WAIT_")) {
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = ve6.M0(2131746573, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131746574, null);
                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        et2.u(null, 2131743526, p31.b0(this), 2131624012, 36);
    }

    public final void C3() {
        boolean z;
        yx0 yx0Var;
        lx0 lx0Var;
        int i;
        int v0;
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
            yx0 i2 = yo8.i(getParentActivity(), false, 1, null);
            lx0 lx0Var2 = i2.w0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != bgc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-gl.M(14.0f));
            linearLayout.addView(limitPreviewView, uxe.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, uxe.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                t96[] t96VarArr = new t96[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    n21 n21Var = new n21(parentActivity, null, (byte) 6);
                    t96VarArr[i4] = n21Var;
                    n21Var.setGravity(17);
                    t96VarArr[i4].setTextSize(1, 12.0f);
                    aub.X(t96VarArr[i4], ctb.y6, null);
                    aub.G(t96VarArr[i4], ctb.Xc, null);
                    frameLayout.addView(t96VarArr[i4], uxe.e(-1, -1, 119));
                    t96 t96Var = t96VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    t96Var.setAlpha(f);
                    t96 t96Var2 = t96VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    t96Var2.setScaleX(f2);
                    t96 t96Var3 = t96VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    t96Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final vl7 vl7Var = new vl7(t96VarArr, (byte) 20);
                if (a() == bgc.h(this.currentAccount).e()) {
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
                    objArr = t96VarArr;
                    yx0Var = i2;
                    aub.X(t96VarArr[b5], ctb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(gl.T2(ve6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        CompoundButton compoundButton = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = bh3.k(bgc.t0, a());
                        compoundButton.setText(gl.T2(ve6.a0(null, null, 2131744821, objArr2)));
                    }
                    lx0Var = lx0Var2;
                    b2 = b5;
                } else {
                    yx0Var = i2;
                    objArr = t96VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = ve6.H(',', "StarRatingFuture", max);
                    String H2 = ve6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    lx0Var = lx0Var2;
                    spannableStringBuilder.append((CharSequence) gl.E2(gl.O2(ve6.M0(2131744835, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            vl7 vl7Var2 = vl7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    vl7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    vl7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            vl7 vl7Var2 = vl7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    vl7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    vl7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = ve6.H(',', "StarRatingFuturePreview1", max);
                String H4 = ve6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) gl.E2(gl.O2(ve6.M0(2131744834, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        vl7 vl7Var2 = vl7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                vl7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                vl7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        vl7 vl7Var2 = vl7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                vl7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                vl7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                yx0Var = i2;
                lx0Var = lx0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setText(ve6.M0(2131744816, null));
            textView.setTextSize(1, 20.0f);
            int i7 = ctb.G6;
            aub.X(textView, i7, this.A0);
            linearLayout.addView(textView, uxe.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == bgc.h(this.currentAccount).e()) {
                textView2.setText(gl.T2(ve6.M0(2131744817, null)));
                i = 1;
            } else {
                i = 1;
                mm9.q(null, null, 2131744847, new Object[]{bh3.k(bgc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            aub.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, uxe.t(-1, -2, 17, 20, 0, 20, 12));
            op8 op8Var = new op8(parentActivity, this.A0);
            op8Var.a.l(ve6.M0(2131744815, null), false);
            String M0 = ve6.M0(2131744850, null);
            int i8 = ctb.Fi;
            op8Var.b.setText(ve6.V(null, null, 2131744846, O1(M0, i8, this.A0)));
            op8Var.d.setVisibility(8);
            ImageView imageView = op8Var.c;
            imageView.setImageResource(2131231834);
            ysb ysbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            aub.s(imageView, i7, ysbVar, mode);
            linearLayout.addView(op8Var, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            op8 op8Var2 = new op8(parentActivity, this.A0);
            op8Var2.a.l(ve6.M0(2131744814, null), false);
            op8Var2.b.setText(ve6.V(null, null, 2131744845, O1(ve6.M0(2131744850, null), i8, this.A0)));
            op8Var2.d.setVisibility(8);
            ImageView imageView2 = op8Var2.c;
            imageView2.setImageResource(2131231898);
            aub.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(op8Var2, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            op8 op8Var3 = new op8(parentActivity, this.A0);
            op8Var3.a.l(ve6.M0(2131744813, null), false);
            String M02 = ve6.M0(2131744848, null);
            if (ctb.I.o()) {
                v0 = yn2.f(0.25f, ctb.v0(ctb.m6, this.A0), -16777216);
            } else {
                v0 = ctb.v0(ctb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            kh4 kh4Var = new kh4(9);
            kh4Var.w = M02;
            if (kh4Var.c != null) {
                kh4Var.c = null;
                kh4Var.a();
            }
            kh4Var.f = v0;
            kh4Var.n = false;
            spannableStringBuilder3.setSpan(kh4Var, 0, spannableStringBuilder3.length(), 0);
            op8Var3.b.setText(ve6.V(null, null, 2131744844, spannableStringBuilder3));
            op8Var3.d.setVisibility(8);
            ImageView imageView3 = op8Var3.c;
            imageView3.setImageResource(2131231882);
            aub.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(op8Var3, uxe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            o51 o51Var = new o51(this.A0, parentActivity, true);
            o51Var.setOnClickListener(new iz(lx0Var, (byte) 1));
            o51Var.i(wza.f2(ve6.M0(2131743535, null)), false, true);
            linearLayout.addView(o51Var, uxe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            yx0 yx0Var2 = yx0Var;
            yx0Var2.N = linearLayout;
            yx0Var2.show();
        }
    }

    public final void D1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        this.b2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - gl.M(21.0f));
        this.c2 = 1.38f;
        float f = 0.0f;
        this.d2 = 0.0f;
        V1();
        g3();
        O2(0, 1.0f, true);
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
        this.C6 = f;
        if (this.J1 != 2) {
            this.v0.setAlpha(1.0f);
        }
        this.Y.setAlpha(1.0f);
        this.f0.setAlpha(1.0f);
    }

    public final boolean D2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        fg7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (ae2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = mz5.p1;
        mz5.z0(parentActivity, this, p31.b0(this), z2);
        if (!z || this.P4 != -1) {
            e4();
            ow8 ow8Var = this.d;
            if (ow8Var != null) {
                ow8Var.f();
            }
        }
        if (eVar instanceof ov1) {
            ((ov1) eVar).Vb(false, true);
        }
        return false;
    }

    public final void D3() {
        int i;
        int i2;
        Long l;
        if (this.T5 != null) {
            return;
        }
        x5a[] x5aVarArr = new x5a[1];
        Rect rect = gl.Q;
        bt1 bt1Var = this.f;
        if (bt1Var != null) {
            Drawable rightDrawable = bt1Var.getRightDrawable();
            bt1 bt1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(bt1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(bt1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.Z.getHeight() - rect.centerY())) - gl.M(i3);
        Point point = gl.q;
        int min = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = aze.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        iv8 iv8Var = new iv8(this, this, parentActivity, valueOf, i2, this.A0, i3, x5aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            iv8Var.setExpireDateHint(bh3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            iv8Var.setSelected(l2);
        } else {
            tl tlVar = this.G;
            if (tlVar != null) {
                Drawable drawable = tlVar.f[0];
                if (drawable instanceof vl) {
                    l = Long.valueOf(((vl) drawable).h());
                    iv8Var.setSelected(l);
                }
            }
            l = null;
            iv8Var.setSelected(l);
        }
        iv8Var.setSaveState(3);
        iv8Var.y(this.G, this.f);
        jv8 jv8Var = new jv8(this, iv8Var);
        this.T5 = jv8Var;
        x5aVarArr[0] = jv8Var;
        int[] iArr = new int[2];
        bt1 bt1Var3 = this.f;
        if (bt1Var3 != null) {
            bt1Var3.getLocationOnScreen(iArr);
        }
        x5aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        x5aVarArr[0].a();
    }

    public final void E2(TLRPC.User user, String str, boolean z, boolean z2) {
        vob.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void E3() {
        int i = 0;
        this.O.L0.setReordering(false);
        yv8 yv8Var = this.O;
        bma bmaVar = yv8Var.L0;
        if (yv8Var.y1 != null && bmaVar != null) {
            boolean m0 = yv8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = bmaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = eoa.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.E5.animate().translationY(gl.M(69.0f)).setDuration(180L).setInterpolator(q53.h).withEndAction(new c96(this, (byte) 16)).start();
        p31.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F1() {
        yc9 yc9Var;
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
                    yc9Var = null;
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
                    ru8 ru8Var = this.a;
                    View G = ru8Var.G(view);
                    if (G != null) {
                        yc9Var = ru8Var.U(G);
                    }
                    yc9Var = (db9) yc9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (yc9Var != null) {
                    i = yc9Var.b();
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
                    a = aze.a((-top) / gl.M(12.0f), 0.0f, 1.0f);
                }
                if (this.R5 != a) {
                    this.R5 = a;
                    U3();
                }
                if (this.r0 == null && this.actionBar.o0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.N4;
                if (i4 != -1 && !z) {
                    db9 db9Var = (db9) this.a.L(i4);
                    if (db9Var != null && db9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.X5 != z) {
                    this.X5 = z;
                    G1();
                    AnimatorSet animatorSet = this.U5;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.V5;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    W3(true);
                    c4();
                    h4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.Y5, f));
                    this.O.L0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.p5, 0.0f));
                    }
                    if (this.v0 != null || this.w0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new gu8(this, (byte) 1));
                        arrayList.add(ofFloat);
                    }
                    I1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.U5 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.U5.setInterpolator(q53.f);
                    this.U5.addListener(new ev8(this, (byte) 1));
                    this.U5.setDuration(150L);
                    this.U5.start();
                    nr7.e().k(nr7.u4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.Q1 != f2 && !this.H1) {
                    this.Q1 = f2;
                    this.d1.invalidate();
                    if (this.J1 != 0) {
                        if (this.Q1 > W1()) {
                            z2 = true;
                        }
                        this.M1 = z2;
                    }
                    N2(true);
                }
            }
        }
    }

    public final void F2() {
        fg7.s1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void F3() {
        int v0;
        int v02;
        if (!this.q2) {
            cv8 cv8Var = this.r;
            if (cv8Var != null) {
                Object tag = cv8Var.getTag();
                boolean z = tag instanceof Integer;
                cv8 cv8Var2 = this.r;
                if (z) {
                    cv8Var2.setTextColor(z1(ctb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    cv8Var2.setTextColor(z1(ctb.v0(ctb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = ctb.v0(ctb.gd, this.A0);
                }
                drawable.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            }
            ry9 ry9Var = this.L;
            if (ry9Var != null) {
                ry9Var.b(ctb.v0(ctb.h8, this.A0));
            }
            bt1 bt1Var = this.f;
            if (bt1Var != null) {
                bt1Var.setTextColor(ctb.v0(ctb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.n6 == null) {
                    i = ctb.v0(ctb.v8, this.A0);
                }
                aVar.L(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 != null) {
                    v0 = 553648127;
                } else {
                    v0 = ctb.v0(ctb.f8, this.A0);
                }
                aVar2.K(v0, false);
            }
        }
        L3();
        l4();
    }

    public final void G1() {
        int i;
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            if (!this.X5 && this.W5 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            yv8Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void G2(TLRPC.User user) {
        int i;
        if (this.a4 >= 0) {
            if (this.N4 == -1) {
                e4();
                this.d.f();
            } else {
                Y3(false, false);
            }
        }
        if (this.N4 == -1) {
            if (!this.o2 && !gl.P1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    ow8 ow8Var = this.d;
                    if (i3 >= ow8Var.e.O2) {
                        break;
                    }
                    yc9 a = ow8Var.a(null, ow8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((c2() + i4) + i2));
                ru8 ru8Var = this.a;
                ru8Var.setPadding(0, ru8Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, c2(), 0, 0);
                this.k2.cancel();
                float[] fArr = this.n2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                n3(1.0f);
                this.Q1 = c2();
            }
        }
        this.M.m(this.i1, user, 8);
    }

    public final void G3() {
        int i;
        float f;
        g56 g56Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            st8 st8Var = this.a0;
            boolean z = this.G1;
            st8Var.e = z;
            if (z && this.J1 == 2 && (g56Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * g56Var.getHeight());
                this.a0.setAlpha(this.T1);
                st8 st8Var2 = this.a0;
                st8Var2.x = gl.M(74.0f);
                st8Var2.setTranslationY(this.a.getMeasuredWidth());
                st8Var2.invalidate();
            } else {
                st8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - gl.M(f);
                float min = Math.min(gl.M(74.0f), M - f2);
                st8 st8Var3 = this.a0;
                st8Var3.x = min;
                st8Var3.setTranslationY(M - min);
                st8Var3.invalidate();
            }
            ImageView imageView = this.P0;
            if (imageView != null && imageView.getTag() != null) {
                this.a0.getClass();
                if (this.P0.getVisibility() == 0) {
                    this.P0.setVisibility(8);
                }
                if (this.P0.getTag() instanceof r7) {
                    ((r7) this.P0.getTag()).setAlpha(1.0f);
                }
            }
        }
    }

    @Override
    public final void H(float f) {
        we5 we5Var = this.h0;
        if (we5Var == null) {
            return;
        }
        we5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void H1() {
        float alpha;
        boolean z;
        byte b = this.J1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.r5 || this.G1)) {
            this.x6 = 0.0f;
        } else if (b == 2 && (!this.r5 || this.G1)) {
            cv8 cv8Var = this.r;
            if (cv8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = cv8Var.getAlpha();
            }
            this.x6 = alpha;
        } else {
            int i = (this.e1 > bgc.h(this.currentAccount).n ? 1 : (this.e1 == bgc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.x6 = (1.0f - f3) * f2;
            } else {
                this.x6 = f2 * f3;
            }
        }
        if (this.e1 == bgc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = gl.M(28.0f) * this.x6;
            cv8 cv8Var2 = this.r;
            if (cv8Var2 != null) {
                cv8Var2.setTranslationX(f2(this.B6, this.D6));
                this.Z.invalidate();
            }
        }
        if (z) {
            if (this.v5) {
                f = this.l2;
            }
        } else if (this.w5) {
            f = this.x6;
        }
        yw8 yw8Var = this.F6;
        if (yw8Var != null) {
            yw8Var.e = 1.0f - f;
            yw8Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.A6 = z2;
        c4();
    }

    public final void H2(ValueAnimator valueAnimator, float f, boolean z) {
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
        N2(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.V1);
        this.b.setScaleX((this.V1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.V1 * 0.05f) + 1.0f);
        this.P.setAlpha(1.0f - f2);
        this.Y.setAlpha(f2);
        this.f0.setAlpha(f2);
        dv8 dv8Var = this.v0;
        if (dv8Var != null) {
            dv8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        cv8 cv8Var = this.r;
        if (!this.X5) {
            f4 = f2;
        }
        cv8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            rqa rqaVar = this.U0;
            if (rqaVar.G.getWidth() != 0 && !rqaVar.e.isFocused()) {
                rqaVar.e.requestFocus();
                gl.F3(rqaVar.e);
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
        rqa rqaVar2 = this.T0;
        if (rqaVar2 != null) {
            rqaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.G(z2);
        rqa rqaVar3 = this.T0;
        if (rqaVar3 != null) {
            rqaVar3.setAlpha(f2);
        }
        this.U0.setAlpha(f2);
        this.d1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void H3() {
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

    @Override
    public final void I() {
        j3(false);
    }

    public final void I1() {
        boolean z;
        i0b i0bVar = this.T;
        if (i0bVar != null) {
            if (!this.X5 && this.d6) {
                z = true;
            } else {
                z = false;
            }
            i0bVar.setVisibility(z);
        }
    }

    public final void I2() {
        e97.b(getParentActivity(), this.currentAccount, a(), true, null, new c96(this, (byte) 23), this.A0);
    }

    public final void I3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            yv8 yv8Var = this.O;
            if (yv8Var != null && yv8Var.isAttachedToWindow()) {
                M = gl.M(232.0f) - (this.a.getMeasuredHeight() - this.O.getY());
            } else {
                M = gl.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            qm0 qm0Var = this.S5;
            qm0Var.a(z, true);
            float f = qm0Var.e;
            this.y5.setTranslationY(gl.V1(f, gl.M(60.0f), 0));
            this.y5.setAlpha(f);
            FrameLayout frameLayout = this.y5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            h31 h31Var = h31.x;
            if (h31Var != null) {
                h31Var.l();
            }
        }
    }

    public final void J1(int i) {
        boolean t0 = eoa.t0(this.O.getClosestTab());
        if (i == this.L6 && t0 == this.M6) {
            return;
        }
        this.L6 = i;
        this.M6 = t0;
        if (t0) {
            o51[] o51VarArr = this.C5;
            if (i > 0) {
                o51VarArr[0].i(ve6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                o51VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && fg7.s1(this.currentAccount).k5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(ve6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void J2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, bt1 bt1Var) {
        jq5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            y01.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        aq8 aq8Var = new aq8(this, this.currentAccount, user, null, null, this.A0);
        bt1Var.getLocationOnScreen(new int[2]);
        aq8Var.m2 = bt1Var.i0;
        aq8Var.n2 = bt1Var.j0;
        aq8Var.q2 = bt1Var.getScaleX();
        aq8Var.o2 = bt1Var.getLeft();
        aq8Var.p2 = bt1Var.getTop();
        aq8Var.r2 = bt1Var;
        Drawable rightDrawable = bt1Var.getRightDrawable();
        tl tlVar = this.G;
        if (rightDrawable == tlVar && tlVar != null) {
            Drawable drawable = tlVar.f[0];
            if (drawable instanceof vl) {
                aq8Var.q2 *= 0.98f;
                TLRPC.Document document = ((vl) drawable).e;
                if (document != null) {
                    ne0 ne0Var = new ne0(getParentActivity());
                    ilb d = sq3.d(document.thumbs, ctb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = jq5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && a87.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = jq5.b(document);
                        str = "160_160";
                    }
                    jq5 jq5Var = b;
                    String str2 = str;
                    ne0Var.setLayerNum(7);
                    ne0Var.setRoundRadius(gl.M(4.0f));
                    ne0Var.k(jq5Var, str2, jq5.c(x, document), "140_140", d, document);
                    if (((vl) this.G.f[0]).c()) {
                        ne0Var.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        aq8Var.t2 = a87.i1(document);
                    } else {
                        aq8Var.t2 = a87.i1(document);
                    }
                    aq8Var.s2 = ne0Var;
                    aq8Var.v2 = true;
                }
            }
        }
        showDialog(aq8Var);
    }

    public final void J3() {
        boolean z;
        lj5 lj5Var = this.H6;
        if (lj5Var != null) {
            float f = 0.0f;
            lj5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-lj5Var.getPaddingLeft()));
            float T1 = gl.T1(this.m2, this.n2);
            lj5 lj5Var2 = this.H6;
            lj5Var2.setTranslationY(((this.f.getY() + (-lj5Var2.getPaddingBottom())) - gl.M(24.0f)) + gl.V1(T1, gl.M(6.0f), -gl.M(12.0f)));
            this.H6.i(yn2.f(T1, this.I6, 1342177280));
            if (this.Q1 >= gl.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.J6;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.H6.animate();
            this.J6 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            yo8.t(animate.alpha(f), q53.g, 200L);
        }
    }

    public final void K1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.K1(boolean):void");
    }

    public final void K2(boolean z) {
        boolean z2;
        boolean c0 = ae2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ij.r(this, false, chat, null, false, z2, z, !c0, new tt8(this, (byte) 10));
    }

    public final void K3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231869);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231870);
            drawable.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.W6 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232177);
            drawable2.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new l98(drawable, drawable2, gl.M(1.0f), -gl.M(1.0f)));
        }
    }

    public final void L1(Context context) {
        int i;
        this.a1 = new k70(context, this.T0.getPopupLayout().getSwipeBack(), new fo3(this, (byte) 27), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = ctb.v0(ctb.n6, this.A0);
            k70 k70Var = this.a1;
            t96 t96Var = (t96) k70Var.e;
            if (t96Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ve6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) gl.L2(ve6.M0(2131753832, null), v0, new rz(k70Var, (byte) 6)));
                t96Var.setText(spannableStringBuilder);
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
        uxb a = uxb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, ve6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        H3();
    }

    public final void L3() {
        M3(this.m6);
    }

    public final void M1() {
        if (this.fragmentView != null && this.u6 && this.z2 != null && getParentActivity() != null) {
            fx8 fx8Var = this.G6;
            if (fx8Var != null) {
                fx8Var.b(this.z2);
                this.G6.invalidate();
                return;
            }
            fx8 fx8Var2 = new fx8(this, this.z2);
            this.G6 = fx8Var2;
            ((FrameLayout) this.fragmentView).addView(fx8Var2, uxe.e(-1, -1, 55));
        }
    }

    public final boolean M2() {
        if (getMessagesController().O1().J(a()) && !this.q1) {
            return true;
        }
        return false;
    }

    public final void M3(float f) {
        int S0;
        vf7 vf7Var = this.n6;
        if (vf7Var != null) {
            S0 = yn2.f(0.25f, vf7Var.m(ctb.I.o()), -1);
        } else {
            S0 = gl.S0(this.W5, 1.0f, ctb.v0(ctb.qi, this.A0), ctb.v0(ctb.Fj, this.A0));
        }
        int f2 = yn2.f(f, S0, -1);
        int i = ctb.Fj;
        int f3 = yn2.f(Math.max(this.W5, this.G5), f2, ctb.v0(i, this.A0));
        tl tlVar = this.G;
        if (tlVar != null) {
            tlVar.k(Integer.valueOf(f3));
        }
        tl tlVar2 = this.H;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(yn2.f(this.W5, yn2.f(f, S0, -1711276033), ctb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    public final void N1(Context context) {
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            gl.C2(kqaVar);
        }
        ov8 ov8Var = new ov8(this, context, this.A0);
        this.simpleActionBar = ov8Var;
        ov8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new ig0(this, (byte) 5));
        boolean z = this.J0;
        kqa kqaVar2 = this.simpleActionBar;
        if (z) {
            kqaVar2.setBackButtonImage(2131232504);
            this.simpleActionBar.setBackButtonContentDescription(ve6.M0(2131746219, null));
        } else {
            kqaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 3));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 7));
        }
    }

    public final void N2(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float T1;
        ne0 currentItemView;
        float f4;
        float T12;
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
        bt1 bt1Var;
        int v0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float C1 = C1();
        R3();
        ru8 ru8Var = this.a;
        if (ru8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ru8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        k4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            ru8 ru8Var2 = this.a;
            if (this.Q1 > c2() && this.Q1 < (W1() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            ru8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            B1();
            return;
        }
        int c2 = c2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (ae2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.a0.o(2, z2);
            }
            k4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = gl.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (mm9.u(C1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - gl.M(21.0f));
            if (!this.G1) {
                cz8 cz8Var = this.u0;
                if (cz8Var != null) {
                    f12 = -gl.M(29.0f);
                    yq7 yq7Var = cz8Var.n;
                    if (yq7Var != null && yq7Var.c) {
                        f12 = yq7Var.e.centerY();
                    }
                } else {
                    f12 = -gl.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = gl.m;
                } else {
                    i6 = 0;
                }
                this.b2 = gl.S1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - gl.M(21.0f)), C1);
            } else {
                this.b2 = translationY;
            }
            if (this.G1) {
                f = this.S1;
            } else {
                f = this.Q1;
            }
            float f13 = c2;
            if (f <= f13 && !this.q2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float x = sw6.x(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - d2(), 1.0f, 0.0f);
                this.i2 = x;
                f3 = 18.0f;
                this.c2 = (gl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                dv8 dv8Var = this.v0;
                if (dv8Var != null) {
                    dv8Var.invalidate();
                }
                yy8 yy8Var = this.w0;
                if (yy8Var != null) {
                    yy8Var.invalidate();
                }
                float min = Math.min(gl.O(2000.0f), Math.max(gl.O(1100.0f), Math.abs(this.j2))) / gl.O(1100.0f);
                W1();
                boolean z3 = this.p2;
                int i8 = nr7.u4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean p2 = p2();
                            rqa rqaVar = this.T0;
                            if (!p2) {
                                rqaVar.S(21);
                            } else {
                                rqaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        rqa rqaVar2 = this.U0;
                        if (rqaVar2 != null) {
                            rqaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        nr7.e().k(i8, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = gl.T1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        dv8 dv8Var2 = this.v0;
                        if (dv8Var2 != null && !dv8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new ea4((byte) 1));
                            this.k2.setDuration((((1.0f - T12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(q53.j);
                            this.k2.setDuration(((1.0f - T12) * 250.0f) / min);
                        }
                        this.k2.addListener(new ev8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = gl.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.B0(((m.getTop() - this.a.getMeasuredWidth()) - W1()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
                            this.a.P0 = false;
                        }
                        this.g6 = this.f.getTranslationY();
                        this.h6 = this.r.getTranslationY();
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
                            f4 = (-(1.0f - this.T1)) * gl.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(gl.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - W1()) - gl.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(f2(gl.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(g2((((f14 - W1()) - gl.O(10.0f)) - this.r.getBottom()) + f4));
                        J3();
                    }
                } else {
                    if (this.q2) {
                        this.q2 = false;
                        nr7.e().k(i8, Boolean.TRUE);
                        rqa rqaVar3 = this.T0;
                        if (rqaVar3 != null) {
                            rqaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        rqa rqaVar4 = this.U0;
                        if (rqaVar4 != null) {
                            rqaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = gl.T1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(q53.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((T1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(ctb.v0(ctb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof mic;
                            av8 av8Var = this.f0;
                            if (z5) {
                                av8Var.b0 = false;
                            } else {
                                av8Var.b0 = true;
                                av8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new ev8(this, (byte) 5));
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
                    V1();
                    ValueAnimator valueAnimator2 = this.k2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        g3();
                        this.f.setTranslationY(this.f2);
                        this.r.setTranslationX(f2(this.g2, this.C6));
                        this.r.setTranslationY(g2(this.h2));
                        J3();
                    }
                }
            }
            boolean z6 = this.G1;
            if (z6 && this.J1 == 2) {
                float f15 = this.k6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = gl.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (gl.p * 21.0f));
                this.f.setPivotY(bt1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = gl.V1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                dv8 dv8Var3 = this.v0;
                if (dv8Var3 != null) {
                    dv8Var3.setExpandProgress(1.0f);
                }
                yy8 yy8Var2 = this.w0;
                if (yy8Var2 != null) {
                    yy8Var2.setExpandProgress(1.0f);
                }
                this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, this.T1));
                this.Y.setTranslationX(gl.S1(f15, 0.0f, this.T1));
                this.Y.setTranslationY(gl.S1((float) Math.ceil(translationY2), 0.0f, this.T1));
                float measuredWidth = ((this.c2 * 100.0f) / 42.0f) * (this.Y.getMeasuredWidth() - gl.M(42.0f));
                this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + measuredWidth);
                this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + measuredWidth);
                this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + measuredWidth);
                this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + measuredWidth);
                this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + measuredWidth);
                this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + measuredWidth);
                this.Y.setScaleX(this.c2);
                this.Y.setScaleY(this.c2);
                this.o0.setAlpha(0.0f);
                this.o0.setVisibility(0);
                av8 av8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                av8Var2.I = f16;
                av8Var2.J = f17;
                av8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = ctb.v0(ctb.v8, this.A0);
                }
                aVar.L(yn2.f(this.T1, v0, -1), false);
                ry9 ry9Var = this.L;
                if (ry9Var != null) {
                    ry9Var.b(yn2.f(this.T1, ctb.v0(ctb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.n6 == null) {
                        i11 = yn2.f(this.T1, ctb.v0(ctb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                k53 k53Var = this.J;
                if (k53Var != null) {
                    k53Var.a(this.T1);
                    this.f.invalidate();
                }
                k53 k53Var2 = this.K;
                if (k53Var2 != null) {
                    k53Var2.a(this.T1);
                    this.f.invalidate();
                }
                M3(this.T1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                layoutParams4.width = (int) gl.S1(gl.O(100.0f), this.a.getMeasuredWidth() / this.c2, this.T1);
                layoutParams4.height = (int) gl.S1(gl.O(100.0f), (this.Q1 + currentActionBarHeight) / this.c2, this.T1);
                this.Y.requestLayout();
                J3();
            } else if (f <= f13) {
                if (z6) {
                    this.c2 = gl.V1(C1, 42, 96) / 100.0f;
                    this.d2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    cz8 cz8Var2 = this.u0;
                    if (cz8Var2 != null) {
                        f5 = cz8Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = gl.S1(f5, 96.0f, C1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - C1;
                }
                st8 st8Var = this.a0;
                if (st8Var != null) {
                    if (this.G1) {
                        st8Var.setAlpha(this.T1);
                    } else {
                        st8Var.setAlpha(f6);
                    }
                }
                dv8 dv8Var4 = this.v0;
                if (dv8Var4 != null) {
                    dv8Var4.invalidate();
                }
                yy8 yy8Var3 = this.w0;
                if (yy8Var3 != null) {
                    yy8Var3.h = this.G1;
                    float l = Utilities.l((C1 - 0.3f) / 0.7f);
                    if (yy8Var3.f != l) {
                        yy8Var3.f = l;
                        yy8Var3.invalidate();
                    }
                }
                if (this.G1) {
                    f7 = gl.S1(i2(0), 1.12f, C1);
                } else {
                    f7 = (0.12f * C1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.k2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.k2;
                    ev8 ev8Var = this.e6;
                    valueAnimator4.removeListener(ev8Var);
                    this.k2.addListener(ev8Var);
                } else {
                    this.Y.setScaleX(this.c2);
                    this.Y.setScaleY(this.c2);
                    V1();
                    this.Y.setTranslationY((float) Math.ceil(this.b2));
                    float M = (((this.c2 * 100.0f) / 42.0f) * gl.M(42.0f)) - gl.M(42.0f);
                    this.i0.setTranslationX(this.Y.getX() + gl.M(16.0f) + M);
                    this.i0.setTranslationY(this.Y.getY() + gl.M(-10.0f) + M);
                    this.j0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                    this.j0.setTranslationY(this.Y.getY() + gl.M(26.5f) + M);
                    this.k0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                    this.k0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                    this.l0.setTranslationX(this.Y.getX() + gl.M(28.0f) + M);
                    this.l0.setTranslationY(this.Y.getY() + gl.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = gl.O(8.0f) + (this.Y.getScaleY() * this.Y.getHeight());
                if (this.G1) {
                    f8 = this.T1;
                } else {
                    f8 = C1;
                }
                float f18 = (O * f8) + floor;
                this.f2 = of4.A(1.0f, this.T1, 0.0f, (gl.M(7.0f) * C1) + gl.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(gl.p * 11.0f)) * C1) + f18 + gl.M(24.0f);
                if (this.G1) {
                    f9 = (this.k6 - gl.M(109.0f)) + gl.M(48.0f);
                } else {
                    f9 = -gl.O(46.0f);
                }
                yw8 yw8Var = this.F6;
                if (yw8Var != null) {
                    yw8Var.setAlpha((int) (255.0f * C1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.G1) {
                    f10 = gl.S1(i2(1), 1.0f, C1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                O2(0, C1, false);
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
                this.C6 = f11;
                if (this.G1) {
                    min2 = gl.S1(j2(f9, 0, this.f), min2, C1);
                    min3 = gl.S1(j2(f9, 1, this.r), min3, C1);
                }
                ValueAnimator valueAnimator5 = this.k2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.f2);
                    this.r.setTranslationX(f2(min3, this.C6 * C1));
                    this.r.setTranslationY(g2(this.h2));
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (gl.P1()) {
                    i4 = gl.M(490.0f);
                } else {
                    i4 = gl.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - gl.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                J3();
            }
            ValueAnimator valueAnimator6 = this.k2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                O2(0, C1, true);
            }
        }
        P3(currentActionBarHeight);
        if (C1 >= 1.0f) {
            this.f0.setAlpha(1.0f);
        }
    }

    public final void N3() {
        this.e0.setScaleX(this.f.getScaleX());
        this.e0.setScaleY(this.f.getScaleY());
        this.e0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    @Override
    public final void O(boolean z, boolean z2) {
        we5 we5Var = this.h0;
        if (we5Var == null) {
            return;
        }
        we5Var.setProgress(0.0f);
    }

    public final void O2(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.O2(int, float, boolean):void");
    }

    public final void O3() {
        if (!this.q1 && ae2.c0(this.F2)) {
            ot7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.c(new xf2(notificationsController, -this.f1, new lu8(this, (byte) 0), (byte) 6));
        }
    }

    public final void P1(float f) {
        boolean z;
        ValueAnimator ofFloat;
        long j;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.fragmentView.invalidate();
        AnimatorSet animatorSet = this.q6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.q6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.y0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new gu8(this, (byte) 2));
        this.q6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.q6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.q6.addListener(new ev8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void P3(float f) {
        pw8 pw8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((pw8Var = this.N) != null && (valueAnimator = pw8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        ax8 ax8Var = this.d1;
        if (ax8Var != null) {
            ax8Var.F.setTranslate(0.0f, this.b2 - ax8Var.y);
            ax8 ax8Var2 = this.d1;
            RadialGradient radialGradient = ax8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(ax8Var2.F);
            }
            this.d1.invalidate();
        }
        N3();
        G3();
        Z3();
    }

    @Override
    public final void Q() {
        wna wnaVar;
        yv8 yv8Var = this.O;
        if (yv8Var != null && (wnaVar = this.R) != null) {
            yv8Var.setNewMediaCounts(wnaVar.c);
        }
        if (this.d != null) {
            Y3(false, false);
        }
        V();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void Q1(int i, View view) {
        boolean z;
        ix5 K = ix5.K(this, view);
        K.Z(this.a.Z0(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232111, ve6.M0(2131751724, null), new c96(this, (byte) 4), z);
        K.b(2131232124, ve6.M0(2131751292, null), new c96(this, (byte) 5), false);
        K.b(2131232116, ve6.M0(2131746040, null), new zh7(this, i, (byte) 8), true);
        K.c0();
    }

    public final void Q2(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !fg7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().t5(new c96(this, (byte) 25), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ij.r(this, false, chat, X1, z2, true, false, true, new nu8(this, X1));
            } else if (this.k1) {
                getMessagesController().t5(null, this.e1);
                if (p31.a(this)) {
                    p31.d(this, false).j();
                }
            } else if (this.l1) {
                ij.g0(this, this.e1, X1, null, this.E2, false, null, new nf1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ve6.M0(2131753677, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ve6.a0("AreYouSureBlockContact2", null, 2131754104, pw2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(ve6.M0(2131753678, null), new tt8(this, (byte) 9));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, this.A0);
                }
            }
        }
    }

    public final void Q3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        cz8 cz8Var = this.u0;
        float f = 1.0f;
        if (z) {
            cz8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            cz8 cz8Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            cz8Var2.setVisibility(i);
        } else {
            cz8Var.setHideProgress(this.d2);
        }
        dv8 dv8Var = this.v0;
        if (dv8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = gl.S1(1.0f, 0.0f, gl.y1(f2, 0.0f, 0.5f));
            }
            dv8Var.setAlpha(f);
        }
        S3();
    }

    public final boolean R1(final int i, View view) {
        TLRPC.User f;
        String str;
        TLRPC.TL_businessLocation tL_businessLocation;
        if (this.s1 && (f = getUserConfig().f()) != null) {
            final TLRPC.UserFull userFull = this.w2;
            if (userFull == null) {
                userFull = getMessagesController().Y1(f.id);
            }
            if (userFull != null) {
                String M0 = ve6.M0(2131751724, null);
                String M02 = ve6.M0(2131743839, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = cy7.j0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = ve6.M0(2131746384, null);
                        M02 = ve6.M0(2131752734, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = ve6.M0(2131746379, null);
                        M02 = ve6.M0(2131752666, null);
                    } else if (i == this.M3) {
                        str = ogc.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = ve6.M0(2131746397, null);
                        M02 = ve6.M0(2131743312, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = ve6.M0(2131747014, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.c0(this.w2.birthday);
                        M02 = ve6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = ve6.M0(2131753706, null);
                    }
                }
                ix5 K = ix5.K(this, view);
                K.Z(this.a.Z0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232428, ve6.M0(2131746375, null), new c96(this, (byte) 6), false);
                    }
                    K.b(2131232221, ve6.M0(2131746377, null), new c96(this, (byte) 8), false);
                }
                if (str != null) {
                    K.b(2131232111, M0, new pa8(this, str, M02, (byte) 10), false);
                }
                if (i == this.P3) {
                    K.b(2131232124, ve6.M0(2131746383, null), new c96(this, (byte) 9), false);
                    K.b(2131232116, ve6.M0(2131746382, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ve6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = ve6.M0(2131752736, null);
                                    alertDialog$Builder.j(ve6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void r(hd hdVar2, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF2 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new eu8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new eu8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ve6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = ve6.M0(2131752668, null);
                                    alertDialog$Builder2.j(ve6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void r(hd hdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new eu8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new eu8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232124, ve6.M0(2131746378, null), new c96(this, (byte) 10), false);
                    K.b(2131232116, ve6.M0(2131746376, null), new Runnable(this) {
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
                                    RectF rectF = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M03 = ve6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = ve6.M0(2131752736, null);
                                    alertDialog$Builder.j(ve6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void r(hd hdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new eu8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new eu8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = ve6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = ve6.M0(2131752668, null);
                                    alertDialog$Builder2.j(ve6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void r(hd hdVar22, int i3) {
                                            byte b2 = r4;
                                            int i4 = i2;
                                            TLRPC.UserFull userFull3 = userFull2;
                                            ProfileActivity profileActivity2 = profileActivity;
                                            switch (b2) {
                                                case 0:
                                                    RectF rectF22 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
                                                    userFull3.business_work_hours = null;
                                                    userFull3.flags2 &= -2;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new eu8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new eu8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232124, ve6.M0(2131746339, null), new c96(this, (byte) 11), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231901, ve6.M0(2131746365, null), new c96(this, (byte) 13), false);
                    } else if (i == this.V2) {
                        K.b(2131232124, ve6.M0(2131746444, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.Z6;
                                        profileActivity.showDialog((yx0) ij.l(profileActivity.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), userFull2.birthday, new a65(profileActivity, userFull2, (byte) 21), new c96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ve6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M03;
                                        hdVar.U = ve6.M0(2131753703, null);
                                        alertDialog$Builder.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar2, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF3 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ve6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = ve6.M0(2131746402, null);
                                        alertDialog$Builder2.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232116, ve6.M0(2131746040, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.Z6;
                                        profileActivity.showDialog((yx0) ij.l(profileActivity.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), userFull2.birthday, new a65(profileActivity, userFull2, (byte) 21), new c96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = ve6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M03;
                                        hdVar.U = ve6.M0(2131753703, null);
                                        alertDialog$Builder.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ve6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = ve6.M0(2131746402, null);
                                        alertDialog$Builder2.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && ae2.K(M03, false) != null) {
                            K.b(2131232111, ve6.M0(2131746400, null), new is8(this, M03, (byte) 7), false);
                        }
                        K.b(2131232124, ve6.M0(2131746403, null), new c96(this, (byte) 7), false);
                        K.b(2131232116, ve6.M0(2131746040, null), new Runnable(this) {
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
                                        RectF rectF = ProfileActivity.Z6;
                                        profileActivity.showDialog((yx0) ij.l(profileActivity.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), userFull2.birthday, new a65(profileActivity, userFull2, (byte) 21), new c96(profileActivity, (byte) 14), false, false, profileActivity.A0).a);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = ve6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M032;
                                        hdVar.U = ve6.M0(2131753703, null);
                                        alertDialog$Builder.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = ve6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = ve6.M0(2131746402, null);
                                        alertDialog$Builder2.j(ve6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void r(hd hdVar22, int i2) {
                                                byte b2 = r3;
                                                TLRPC.UserFull userFull3 = userFull2;
                                                ProfileActivity profileActivity2 = profileActivity;
                                                switch (b2) {
                                                    case 0:
                                                        RectF rectF32 = ProfileActivity.Z6;
                                                        TL_account.updatePersonalChannel updatepersonalchannel = new TL_account.updatePersonalChannel();
                                                        updatepersonalchannel.channel = new TLRPC.TL_inputChannelEmpty();
                                                        userFull3.personal_channel_id = 0L;
                                                        userFull3.personal_channel_message = 0;
                                                        userFull3.flags2 &= -65;
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new eu8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new eu8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232124, ve6.M0(2131746396, null), new c96(this, (byte) 12), false);
                }
                if (K.A() > 0) {
                    K.c0();
                    return true;
                }
            }
        }
        return false;
    }

    public final void R2(boolean z) {
        boolean z2 = false;
        if (this.e1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                dqc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            yd2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    ez5.y0(getParentActivity(), -chat.id, accountInstance, new x88(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            dqc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void R3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float C1 = 1.0f - ((1.0f - C1()) * this.simpleActionBar.getActionModeFactor());
            rt rtVar = this.Z;
            if (rtVar != null && this.R1 != C1) {
                this.R1 = C1;
                rtVar.invalidate();
            }
        }
    }

    public final boolean S1() {
        yc9 yc9Var;
        View view;
        if ((this.J0 || (!gl.P1() && !this.o2)) && this.f0.getImageReceiver().E() && !gl.B1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                yc9Var = null;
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
                ru8 ru8Var = this.a;
                View G = ru8Var.G(view);
                if (G != null) {
                    yc9Var = ru8Var.U(G);
                }
                if (yc9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(yc9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.A0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), q53.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void S2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && ogc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                m00.v(ve6.a0(null, null, 2131743389, bh3.s(a())), p31.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            nj5.h.a();
        }
        showDialog(new n05(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void S3() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.q1 && !this.G1) {
            int W1 = W1();
            if (W1 > 0) {
                a = aze.a(1.0f - (this.Q1 / W1), 0.0f, 1.0f);
            } else {
                a = aze.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.G5;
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
            this.G5 = f;
            bt1 bt1Var = this.f;
            if (bt1Var != null) {
                bt1Var.setTextColor(this.J5);
            }
            cv8 cv8Var = this.r;
            if (cv8Var != null) {
                cv8Var.setTextColor(this.K5);
            }
            L3();
            if (z3) {
                nr7.e().k(nr7.u4, Boolean.TRUE);
            }
            ax8 ax8Var = this.d1;
            if (ax8Var != null) {
                ax8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        V3();
        U3();
    }

    public final void T1() {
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

    public final void T2(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new zu6(this, z, zArr, (byte) 15), new zf(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        nr7.e().k(nr7.L4, new Object[0]);
    }

    public final void T3() {
        yv8 yv8Var = this.O;
        if (yv8Var != null && this.b6 != 0) {
            int topPanelShift = yv8Var.getTopPanelShift();
            int i = 0;
            if (topPanelShift > 0 && this.O.isAttachedToWindow()) {
                if (this.O.getParent() == this.a) {
                    topPanelShift = Math.max(0, topPanelShift - Math.max(0, (int) this.O.getY()));
                }
                i = topPanelShift;
            }
            int i2 = this.b6 + i;
            t3(i2, this.H5);
            t3(i2, this.Z5);
        }
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
    }

    public final boolean U1() {
        xn5 xn5Var;
        if (this.J1 != 0 && (xn5Var = this.parentLayout) != null && xn5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof ov1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void U2(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.U2(android.view.View, float, float, boolean):void");
    }

    public final void U3() {
        boolean z;
        float f;
        if (this.H5 != null && this.Z5 != null) {
            yv8 yv8Var = this.O;
            int i = 0;
            if (yv8Var != null && yv8Var.getParent() == this.a && this.O.isAttachedToWindow()) {
                z = true;
            } else {
                z = false;
            }
            float max = Math.max(Math.min(this.G5, this.R5), this.W5);
            View view = this.H5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.H5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.Z5;
            if (!z) {
                max = 0.0f;
            }
            view2.setAlpha(max);
            if (z) {
                this.Z5.setTranslationY(-(this.O.getY() + this.a.getY()));
            }
        }
    }

    @Override
    public final void V() {
        int i;
        String str;
        int size;
        int i2;
        yv8 yv8Var = this.O;
        if (yv8Var != null && this.r != null) {
            int closestTab = yv8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        w3(ve6.M0(2131745129, null));
                    } else {
                        w3(ve6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        w3(ve6.G(i2, "Photos", new Object[0]) + ", " + ve6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    w3(ve6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    w3(ve6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    w3(ve6.M0(2131750783, null));
                } else {
                    w3(ve6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    w3(ve6.M0(2131743167, null));
                } else {
                    w3(ve6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    w3(ve6.M0(2131745131, null));
                } else {
                    w3(ve6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    w3(ve6.M0(2131748065, null));
                } else {
                    w3(ve6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    w3(ve6.M0(2131754875, null));
                } else {
                    w3(ve6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                w3(ve6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                w3(this.r.getText());
            } else if (closestTab != 8 && !eoa.t0(closestTab)) {
                if (closestTab == 13) {
                    w3(this.O.O(true));
                } else if (closestTab == 9) {
                    w3(ve6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    hf7 L0 = fg7.s1(this.currentAccount).L0(a());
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
                    w3(ve6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    gy9 F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            fy9 fy9Var = (fy9) arrayList.get(i10);
                            if (fy9Var.a == a) {
                                i = fy9Var.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    w3(ve6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    bla blaVar = this.O.b0;
                    if (blaVar != null) {
                        i3 = blaVar.getGiftsCount();
                    }
                    w3(ve6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        w3(ve6.M0(2131745123, null));
                    } else {
                        w3(ve6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                yv8 yv8Var2 = this.O;
                if (z) {
                    w3(yv8Var2.O(false));
                } else if (yv8Var2.W(closestTab) > 0) {
                    w3(ve6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    w3(ve6.M0(2131746344, null));
                }
            }
        }
    }

    public final void V1() {
        if (this.a == null) {
            return;
        }
        float v = pp1.v(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.a2 = v;
        if (this.G1) {
            v = gl.S1(this.k6, v, this.T1);
            this.a2 = v;
        }
        this.Y.setTranslationX(v);
    }

    public final void V2() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.e1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
                if (X1 != null) {
                    if (this.G2 != null && (userFull = this.w2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, ogc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().N2 + "/%s", ogc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, ae2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().N2 + "/%s", ae2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, ve6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void V3() {
        if (this.simpleActionBar != null && this.M5 != null) {
            ix8 ix8Var = this.O5;
            if (ix8Var != null) {
                float e2 = e2();
                if (ix8Var.l != e2) {
                    ix8Var.l = e2;
                    ix8Var.a();
                }
            }
            int f = yn2.f(e2(), this.I5, ctb.v0(ctb.G6, this.A0));
            if (this.L5 != f) {
                this.L5 = f;
                this.simpleActionBar.d0(f, false);
            }
            int K1 = this.N5.K1();
            if (this.Q5 != K1) {
                this.Q5 = K1;
                this.simpleActionBar.h0();
            }
        }
    }

    public final int W1() {
        int i = 0;
        if (this.e1 != 0 && this.r0 != null && !this.s1) {
            return 0;
        }
        return gl.M(74 + ((this.L4 || this.M4) ? 25 : 25));
    }

    public final void W2(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.M3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.f1);
            bundle.putLong("user_id", this.e1);
            presentFragment(new j49(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (ogc.c(this.w2)) {
                m00.v(ve6.a0(null, null, 2131743389, bh3.s(this.e1)), p31.b0(this), 2131624012, 36);
            } else {
                showDialog(new n05(getParentActivity(), this.currentAccount, this.e1, null, null));
            }
        }
    }

    public final void W3(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        yv8 yv8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.X5 && ((yv8Var = this.O) == null || !yv8Var.o0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            rqa rqaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            u3(rqaVar, z3, z);
            rqa rqaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            u3(rqaVar2, z4, z);
            rqa rqaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            u3(rqaVar3, z5, z);
            yv8 yv8Var2 = this.O;
            if (yv8Var2 != null && yv8Var2.J != null && yv8Var2.f0(yv8Var2.getClosestTab()) && !this.O.o0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            rqa rqaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            u3(rqaVar4, z2, z7);
            yv8 yv8Var3 = this.O;
            if (yv8Var3 != null) {
                boolean z10 = this.X5;
                if (z && !z6) {
                    z8 = true;
                }
                if (yv8Var3.q2 != z10) {
                    yv8Var3.q2 = z10;
                    yv8Var3.B(z, z8);
                }
            }
        }
    }

    @Override
    public final boolean X() {
        return this.A1;
    }

    public final int X1(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof mic) {
            return ((mic) imageReceiver.t()).a.a();
        }
        return gl.p(this.f0.getImageReceiver().n());
    }

    public final void X2() {
        boolean z;
        r69 r69Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(bgc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = bgc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    zq5 zq5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zq5Var.n(z, new c96(this, (byte) 24), new se8(this, (byte) 3), 0);
                    this.V.H(0);
                    this.V.K(43);
                    this.W.H(0);
                    this.W.K(43);
                    st8 st8Var = this.a0;
                    if (st8Var != null) {
                        pt8 i = st8.i(14, st8Var.a);
                        if (i != null && (r69Var = i.k) != null) {
                            r69Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    vpb vpbVar = this.N2;
                    if (vpbVar != null) {
                        vpbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            a3();
            return;
        }
        b3();
    }

    public final void X3() {
        TLRPC.User X1;
        boolean z;
        int i;
        int i2;
        if (this.s1 && this.X0 != null && this.W0 != null && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
            int i3 = 0;
            if (ogc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            a8 a8Var = this.X0;
            if (z) {
                i = 2131231916;
            } else {
                i = 2131231917;
            }
            a8Var.setIcon(i);
            a8 a8Var2 = this.X0;
            if (z) {
                i2 = 2131746339;
            } else {
                i2 = 2131746338;
            }
            a8Var2.setText(ve6.M0(i2, null));
            a8 a8Var3 = this.W0;
            if (ogc.p(X1) == null) {
                i3 = 8;
            }
            a8Var3.setVisibility(i3);
        }
    }

    public final tl Y1(long j) {
        if (this.H == null) {
            tl tlVar = new tl(gl.M(17.0f), 2, this.f, false);
            this.H = tlVar;
            int M = gl.M(1.0f);
            tlVar.J = 0;
            tlVar.K = M;
            if (this.H0) {
                this.H.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar2 = this.H;
        if (i != 0) {
            tlVar2.j(j, false);
        } else {
            tlVar2.g(null, false);
        }
        L3();
        return this.H;
    }

    public final void Y2() {
        Bundle l = et2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        sf5 sf5Var = new sf5(l);
        TLRPC.ChatFull chatFull = this.v2;
        sf5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            gl6 gl6Var = new gl6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                gl6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            sf5Var.K = gl6Var;
        }
        sf5Var.y = new tt8(this, (byte) 8);
        presentFragment(sf5Var);
    }

    public final void Y3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                b4(false);
            }
            e4();
        } else if (!z2 && this.a.isInLayout()) {
            ru8 ru8Var = this.a;
            if (!ru8Var.H) {
                return;
            }
            ru8Var.post(new a88((byte) 2, this, z));
        } else {
            bw8 bw8Var = new bw8(this);
            bw8Var.a = this.O2;
            bw8Var.e(bw8Var.b);
            ArrayList arrayList = bw8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = bw8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            bw8Var.f = this.x4;
            bw8Var.g = this.y4;
            if (z) {
                b4(false);
            }
            i3();
            e4();
            bw8Var.e(bw8Var.c);
            try {
                k28.a(bw8Var, true).c(this.d);
            } catch (Exception e) {
                ae4.g(e, true);
                this.d.f();
            }
            int i = this.r6;
            if (i >= 0) {
                this.c.g1(i, this.s6 - this.a.getPaddingTop());
            }
            gl.W3(this.a);
        }
    }

    public final void Z1(boolean z) {
        gl6 gl6Var;
        final int i;
        if (!this.B1 && (gl6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (gl6Var.m() != 0 && z) {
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
                    RectF rectF = ProfileActivity.Z6;
                    gl.e3(new wt8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void Z2(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Z2(boolean):void");
    }

    public final void Z3() {
        int i;
        if (this.c0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.G1;
            if (z && this.J1 == 2 && this.Y != null) {
                this.c0.setAlpha(this.T1);
                this.c0.f(gl.M(74.0f) + this.a.getMeasuredWidth(), W1() - gl.M(74.0f));
                return;
            }
            if (z) {
                this.c0.setAlpha(this.T1);
            }
            float f = i2;
            float M = this.Q1 + f + gl.M(74.0f);
            float min = Math.min(W1(), M - f);
            this.c0.f(M - min, min - gl.M(74.0f));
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

    public final tl a2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.G == null) {
            tl tlVar = new tl(gl.M(24.0f), 2, this.f, false);
            this.G = tlVar;
            if (this.H0) {
                tlVar.a();
            }
        }
        if (this.G.d()) {
            z = false;
        }
        this.F = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(h2(), z);
                this.G.m(false, z);
            } else {
                this.G.j(tL_emojiStatus.document_id, z);
                this.G.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.G.g(h2(), z);
                this.G.m(false, z);
            } else {
                this.F = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.G.j(tL_emojiStatusCollectible.document_id, z);
                this.G.m(true, z);
            }
        } else {
            this.G.g(h2(), z);
            this.G.m(false, z);
        }
        L3();
        return this.G;
    }

    public final void a3() {
        TLRPC.User X1;
        if (this.e1 != 0 && !U1() && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && !(X1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.e1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!gl.P1() && z) {
                    nr7 notificationCenter = getNotificationCenter();
                    int i = nr7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                ov1 ov1Var = new ov1(bundle);
                ov6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                ov1Var.aa = document;
                ov1Var.ba = false;
                presentFragment(ov1Var, z);
                if (gl.P1() && !this.J0) {
                    finishFragment();
                }
            }
        }
    }

    public final void a4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.a4(boolean):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.K6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.yj));
        hashSet.add(Integer.valueOf(ctb.xj));
        hashSet.add(Integer.valueOf(ctb.wj));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.li));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.h8));
        hashSet.add(Integer.valueOf(ctb.si));
        hashSet.add(Integer.valueOf(ctb.mi));
        hashSet.add(Integer.valueOf(ctb.gd));
        hashSet.add(Integer.valueOf(ctb.f8));
    }

    public final int b2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void b3() {
        TLRPC.ChatFull chatFull = this.v2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.v2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new ov1(bundle));
            }
        }
    }

    public final void b4(boolean z) {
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
                i2 = of4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = of4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new yn1(arrayList, (byte) 1))));
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (z && this.d != null && this.x4 > 0) {
            gl.W3(this.a);
        }
        if (this.O != null && this.N4 != -1) {
            if ((this.D2.size() > 5 || this.W4 == 2) && this.W4 != 1) {
                this.O.h1(this.D2, this.v2);
            }
        }
    }

    public final int c2() {
        return W1() + d2();
    }

    public final void c3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                qv8 qv8Var = new qv8(3, (byte) 0);
                qv8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                qv8Var.V0 = false;
                qv8Var.F0(new a87(bgc.t0, tL_message, false, false));
                presentFragment(qv8Var);
                return;
            }
            boolean z2 = r11.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final void c4() {
        CharSequence charSequence;
        cv8 cv8Var = this.r;
        if (cv8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.A6 || (charSequence = this.z6) == null)) {
                charSequence = this.y6;
            }
            if (cv8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
                N2(false);
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.O.u0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final void clearViews() {
        this.n6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(android.content.Context r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createActionBar(android.content.Context):org.telegram.ui.ActionBar.a");
    }

    @Override
    public final android.view.View createView(android.content.Context r60) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final int d2() {
        if (W1() == 0) {
            return gl.M(168.0f);
        }
        return gl.M(152.0f);
    }

    public final void d3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        kv8 kv8Var = new kv8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        kv8Var.Y0 = new lv8(this, i, chatParticipant, z, zArr);
        presentFragment(kv8Var);
    }

    public final void d4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.d4(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        ow8 ow8Var;
        boolean z;
        xn5 xn5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        ru8 ru8Var;
        ru8 ru8Var2;
        db9 db9Var;
        if (i != nr7.E5 && i != nr7.q3) {
            boolean z3 = true;
            int i3 = 0;
            r3 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = fg7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        d4(true);
                    }
                    if ((intValue & 1024) != 0 && (ru8Var2 = this.a) != null && (db9Var = (db9) ru8Var2.M(this.H3, false)) != null) {
                        this.d.t(db9Var, this.H3);
                    }
                } else if (this.f1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            Y3(true, false);
                        } else {
                            b4(true);
                        }
                        d4(true);
                    }
                    if (objArr3 != null && (ru8Var = this.a) != null) {
                        int childCount = ru8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof yfc) {
                                ((yfc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == nr7.g1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    b4(true);
                    d4(false);
                }
            } else if (i != nr7.N && i != nr7.b1) {
                if (i == nr7.a0) {
                    if (this.j1) {
                        gl.d3(new is8(this, objArr, (byte) 11));
                    }
                } else if (i == nr7.Y) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        Y3(false, false);
                        l44 l44Var = this.Y1;
                        if (l44Var != null) {
                            l44Var.i();
                        }
                    }
                } else if (i == nr7.g0) {
                    boolean z5 = this.k1;
                    if (getMessagesController().x0.indexOfKey(this.e1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.k1 = z2;
                    if (z5 != z2) {
                        K1(true);
                        Y3(false, false);
                    }
                } else if (i == nr7.v2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && ae2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = fg7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            yv8 yv8Var = this.O;
                            if (yv8Var != null) {
                                yv8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    K1(false);
                                }
                            }
                            dv8 dv8Var = this.v0;
                            if (dv8Var != null && (chatFull3 = this.v2) != null) {
                                dv8Var.setStories(chatFull3.stories);
                            }
                            yy8 yy8Var = this.w0;
                            if (yy8Var != null) {
                                yy8Var.a();
                            }
                            av8 av8Var = this.f0;
                            if (av8Var != null) {
                                av8Var.setHasStories(M2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = r11.a;
                                z3 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                st8 st8Var = this.a0;
                                if (st8Var != null) {
                                    st8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == nr7.T) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && chatFull6.id == X1.linked_community_id) {
                        Y3(true, false);
                    }
                    TLRPC.Chat chat3 = this.F2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        Y3(true, false);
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
                        T1();
                        bv8 bv8Var = this.o0;
                        if (bv8Var != null && !this.q1) {
                            bv8Var.setChatInfo(this.v2);
                        }
                        Y3(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            K1(true);
                        }
                        l44 l44Var2 = this.Y1;
                        if (l44Var2 != null) {
                            l44Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            Z1(true);
                        }
                        H3();
                        j4();
                        dv8 dv8Var2 = this.v0;
                        if (dv8Var2 != null && (chatFull = this.v2) != null) {
                            dv8Var2.setStories(chatFull.stories);
                        }
                        yy8 yy8Var2 = this.w0;
                        if (yy8Var2 != null) {
                            yy8Var2.a();
                        }
                        av8 av8Var2 = this.f0;
                        if (av8Var2 != null) {
                            av8Var2.setHasStories(M2());
                        }
                        yv8 yv8Var2 = this.O;
                        if (yv8Var2 != null) {
                            yv8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == nr7.s) {
                    removeSelfFromStack(true);
                } else if (i == nr7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (xn5Var = this.parentLayout) != null && xn5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == nr7.D0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        Y3(false, false);
                    }
                } else if (i == nr7.E0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        i0b i0bVar = this.T;
                        if (i0bVar != null) {
                            i0bVar.set(userFull.stars_rating);
                        }
                        dv8 dv8Var3 = this.v0;
                        if (dv8Var3 != null) {
                            dv8Var3.setStories(this.w2.stories);
                        }
                        yy8 yy8Var3 = this.w0;
                        if (yy8Var3 != null) {
                            yy8Var3.a();
                        }
                        av8 av8Var3 = this.f0;
                        if (av8Var3 != null) {
                            av8Var3.setHasStories(M2());
                        }
                        yv8 yv8Var3 = this.O;
                        if (yv8Var3 != null) {
                            yv8Var3.setUserInfo(this.w2);
                        }
                        if (this.r0 != null) {
                            if (this.d != null && !TextUtils.equals(this.w2.about, this.A2)) {
                                this.d.g(this.X2);
                            }
                            if (this.s1) {
                                Y3(false, false);
                            }
                        } else {
                            if (!this.G1 && !this.L0) {
                                K1(true);
                            } else {
                                this.I1 = true;
                            }
                            Y3(false, false);
                            yv8 yv8Var4 = this.O;
                            if (yv8Var4 != null) {
                                yv8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                V();
                                wna wnaVar = this.R;
                                if (wnaVar == null || wnaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    N2(true);
                                }
                            }
                        }
                        H3();
                        j4();
                        if (this.x2 == null && !r2()) {
                            lx8 lx8Var = new lx8(this.currentAccount);
                            this.x2 = lx8Var;
                            c96 c96Var = new c96(this, (byte) 17);
                            if (lx8Var.c) {
                                c96Var.run();
                            } else {
                                lx8Var.h.add(c96Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!r2()) {
                            cx8 cx8Var = this.z2;
                            cx8 c = cx8.c(this.currentAccount, this.w2, cx8Var);
                            this.z2 = c;
                            if (c != cx8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                c96 c96Var2 = new c96(this, (byte) 18);
                                if (c.b) {
                                    c96Var2.run();
                                } else {
                                    c.h.add(c96Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean n2 = n2();
                            rqa rqaVar = this.T0;
                            if (n2) {
                                rqaVar.S(44);
                            } else {
                                rqaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != nr7.k0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                a87 a87Var = (a87) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = a87Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (ow8Var = this.d) != null) {
                                        ow8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == nr7.l4) {
                        ru8 ru8Var3 = this.a;
                        if (ru8Var3 != null) {
                            ru8Var3.l1();
                        }
                    } else if (i == nr7.A4) {
                        Y3(false, false);
                    } else if (i == nr7.s1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        e4();
                        ow8 ow8Var2 = this.d;
                        if (ow8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                ow8Var2.f();
                            }
                        }
                    } else if (i == nr7.t5) {
                        if (this.q1) {
                            d4(false);
                        }
                    } else if (i == nr7.D1) {
                        xw8 xw8Var = this.e;
                        if (xw8Var != null) {
                            xw8Var.c = xw8.H(this);
                            this.e.w.clear();
                            this.e.J();
                            xw8 xw8Var2 = this.e;
                            xw8Var2.I(xw8Var2.E);
                        }
                    } else if (i == nr7.c0) {
                        d4(false);
                    } else if (i != nr7.y5 && i != nr7.I5) {
                        if (i == nr7.j3) {
                            rqa rqaVar2 = this.T0;
                            if (rqaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                rqaVar2.Q(20, z3);
                            }
                            K3();
                        } else if (i == nr7.i5) {
                            K3();
                        } else if (i == nr7.z3) {
                            Y3(false, false);
                        } else if (i == nr7.D3) {
                            Y3(false, false);
                        } else if (i == nr7.E3) {
                            Y3(false, false);
                        } else if (i == nr7.y1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                xn5 xn5Var2 = this.parentLayout;
                                if (xn5Var2 != null && xn5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == nr7.g3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                e4();
                                V();
                                ow8 ow8Var3 = this.d;
                                if (ow8Var3 != null) {
                                    ow8Var3.f();
                                }
                            }
                        } else if (i == nr7.H3) {
                            if (((Long) objArr[0]).longValue() == a() && !r2()) {
                                if (this.N4 < 0) {
                                    e4();
                                    V();
                                    ow8 ow8Var4 = this.d;
                                    if (ow8Var4 != null) {
                                        ow8Var4.f();
                                    }
                                    gl.d3(new c96(this, (byte) 19));
                                    return;
                                }
                                yv8 yv8Var5 = this.O;
                                if (yv8Var5 != null) {
                                    yv8Var5.N1(true);
                                }
                            }
                        } else if (i == nr7.X3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                e4();
                                V();
                                ru8 ru8Var4 = this.a;
                                if (ru8Var4 != null && ru8Var4.e0()) {
                                    this.a.post(new c96(this, (byte) 20));
                                    return;
                                }
                                ow8 ow8Var5 = this.d;
                                if (ow8Var5 != null) {
                                    ow8Var5.f();
                                }
                            }
                        } else if (i == nr7.Y3) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                gl6 gl6Var = this.C1;
                                if (gl6Var != null && (chatParticipant = (TLRPC.ChatParticipant) gl6Var.f(longValue5)) != null) {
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
                                        gl.W3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        av8 av8Var4 = this.f0;
                        if (av8Var4 != null) {
                            av8Var4.setHasStories(M2());
                            this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, this.l2));
                        }
                        dv8 dv8Var4 = this.v0;
                        if (dv8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                dv8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                dv8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                K1(true);
            }
        } else if (ae2.R(fg7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new mm0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        zq5 zq5Var = this.r0;
        if (zq5Var != null && zq5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        zq5 zq5Var = this.r0;
        if ((zq5Var == null || dialog != zq5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final tb9 e() {
        return this.a;
    }

    public final float e2() {
        return Math.max(this.G5, this.W5);
    }

    public final void e3(String str, q1 q1Var) {
        if (str.startsWith("@")) {
            getMessagesController().H3(str.substring(1), this, 0, q1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof ov1) {
                    finishFragment();
                    ((ov1) eVar).a0.L1(null, str, false, false);
                }
            }
        } else {
            yk3 yk3Var = new yk3(null);
            yk3Var.p2 = str;
            presentFragment(yk3Var);
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.e4():void");
    }

    @Override
    public final TLRPC.Chat f() {
        return this.F2;
    }

    public final float f2(float f, float f2) {
        float f3;
        float f4;
        this.B6 = f;
        this.D6 = f2;
        byte b = this.J1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.T1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.l2;
        }
        float l = Utilities.l(f3);
        i0b i0bVar = this.T;
        if (i0bVar != null) {
            f4 = i0bVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (k2() + this.u5) * l) + of4.A(1.0f, l, f2 * f4, f);
    }

    public final boolean f3(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.f3(float, float, int, android.view.View):boolean");
    }

    public final void f4(boolean z) {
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
        tb9 tb9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        tb9Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            yy8Var.setActive(!z);
        }
        this.actionBar.G(z);
        this.Y.setVisibility(i);
        dv8 dv8Var = this.v0;
        if (dv8Var != null) {
            dv8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        rqa rqaVar = this.T0;
        if (rqaVar != null) {
            rqaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        dv8 dv8Var2 = this.v0;
        if (dv8Var2 != null) {
            dv8Var2.setAlpha(1.0f);
        }
        yy8 yy8Var2 = this.w0;
        if (yy8Var2 != null) {
            yy8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        cv8 cv8Var = this.r;
        if (this.X5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        cv8Var.setAlpha(f);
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
                    if (ae2.T(this.F2)) {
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
                        z10 = ae2.w(4, this.F2);
                        if (ae2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && ae2.h(this.F2)) {
                            z11 = true;
                        }
                        if (ae2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!ae2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((ae2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && ae2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!ae2.h(chat) && (!z7 || !ae2.w(25, this.F2))) {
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
                        ut8 ut8Var = new ut8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof tb9) {
                            drawable = ((tb9) view.getParent()).Z0(view, false);
                        } else {
                            drawable = null;
                        }
                        ix5 K = ix5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232121, ve6.M0(2131745321, null), new vt8(this, X1, (byte) 0), !z4);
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
                            i2 = 2131751259;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751232;
                        }
                        K.l(i4, ve6.M0(i2, null), new q17(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751261;
                        } else {
                            i3 = 2131745267;
                        }
                        K.l(2131232057, ve6.M0(i3, null), new dl8(ut8Var, (byte) 8), z10);
                        K.l(2131232284, ve6.M0(2131752513, null), new it7(this, channelParticipant2, chatParticipant, X1, ut8Var, (byte) 10), z12);
                        K.m(2131232336, new is8(this, chatParticipant, (byte) 5), ve6.M0(2131748801, null), z13, true);
                        K.d0 = 190;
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

    public final float g2(float f) {
        float f2;
        this.E6 = f;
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
            f3 = this.T.getVisibilityFactor() * gl.M(3.0f);
        }
        return of4.A(1.0f, l, f3, f);
    }

    public final void g3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.q2 && (valueAnimator = this.k2) != null && valueAnimator.isRunning()) {
            this.f2 = this.g6;
            this.h2 = this.h6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        h3(C1(), currentActionBarHeight + i);
    }

    public final void g4() {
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

    public float getAvatarAnimationProgress() {
        return this.T1;
    }

    @Override
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ysb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        e10 e10Var = new e10(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            arrayList.addAll(yv8Var.getThemeDescriptions());
        }
        arrayList.add(new cub(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.a7));
        arrayList.add(new cub(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (bub) null, ctb.d8));
        arrayList.add(new cub(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ni));
        arrayList.add(new cub(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.oi));
        arrayList.add(new cub(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.pi));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.x6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.o6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.u6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.v6));
        arrayList.add(new cub(this.a, 0, new Class[]{dha.class}, new String[]{"detailTextView"}, (Drawable[]) null, (bub) null, ctb.z6));
        int i = ctb.Ji;
        arrayList.add(new cub(this.a, 0, new Class[]{dha.class}, new String[]{"yesButton"}, (Drawable[]) null, (bub) null, i));
        int i2 = ctb.Fi;
        arrayList.add(new cub(this.a, 131072, new Class[]{dha.class}, new String[]{"yesButton"}, (Drawable[]) null, (bub) null, i2));
        int i3 = ctb.Hi;
        arrayList.add(new cub(this.a, 196608, new Class[]{dha.class}, new String[]{"yesButton"}, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.a, 0, new Class[]{dha.class}, new String[]{"noButton"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.a, 131072, new Class[]{dha.class}, new String[]{"noButton"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.a, 196608, new Class[]{dha.class}, new String[]{"noButton"}, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.a, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.a, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.a, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, e10Var, ctb.n6));
        boolean z = this.X5;
        bt1 bt1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new cub(bt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bub) null, ctb.Fj));
            arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bub) null, ctb.d6));
            return arrayList;
        }
        arrayList.add(new cub(bt1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (bub) null, ctb.ri));
        arrayList.add(new cub(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (bub) null, ctb.qi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return ctb.v0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        ysb ysbVar = this.A0;
        if (ysbVar != null) {
            drawable = ysbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final k53 h2() {
        k53 k53Var = this.K;
        if (k53Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232315).mutate();
            this.E = mutate;
            mutate.setColorFilter(ctb.v0(ctb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
            k53 k53Var2 = new k53(this.E, getParentActivity().getDrawable(2131232318).mutate());
            this.K = k53Var2;
            return k53Var2;
        }
        return k53Var;
    }

    public final void h3(float f, float f2) {
        float S1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - c2()) / ((this.a.getMeasuredWidth() - f2) - d2())));
        if (this.Q1 < c2() && max < 0.33f) {
            S1 = m00.z(f, 72.0f, 24.0f, 42.0f);
        } else {
            S1 = gl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = gl.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((gl.O(8.0f) + (gl.M(42.0f) * S1)) * f) + ((float) Math.floor(translationY + (mm9.u(f, 1.0f, currentActionBarHeight, i) - (gl.p * 21.0f))));
        this.f2 = (gl.M(7.0f) * f) + gl.M(1.3f) + O;
        this.h2 = (((float) Math.floor(gl.p * 11.0f)) * f) + O + gl.M(24.0f);
    }

    public final void h4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.v0 != null || this.w0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = gl.m;
            } else {
                f = 0.0f;
            }
            int M = gl.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            dv8 dv8Var = this.v0;
            boolean z3 = false;
            if (dv8Var != null) {
                float z4 = pp1.z(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - dv8Var.g0) <= 0.1f && Math.abs(menuPillLeft - dv8Var.h0) <= 0.1f && Math.abs(z4 - dv8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                dv8Var.g0 = right;
                dv8Var.h0 = menuPillLeft;
                if (z) {
                    dv8Var.n0.e(true, menuPillLeft);
                }
                dv8Var.i0 = z4;
                if (z2) {
                    dv8Var.invalidate();
                }
            }
            yy8 yy8Var = this.w0;
            if (yy8Var != null) {
                float z5 = pp1.z(this.actionBar.getHeight(), f, 2.0f, f);
                int d2 = d2();
                if (Math.abs(right - yy8Var.r) > 0.1f || Math.abs(menuPillLeft - yy8Var.s) > 0.1f || Math.abs(z5 - yy8Var.w) > 0.1f) {
                    z3 = true;
                }
                yy8Var.r = right;
                yy8Var.s = menuPillLeft;
                if (z) {
                    yy8Var.E.e(true, menuPillLeft);
                }
                yy8Var.w = z5;
                yy8Var.y = d2 + z5;
                if (z3) {
                    yy8Var.invalidate();
                }
            }
        }
    }

    public final float i2(int i) {
        View subtitleTextView;
        dra draVar;
        yz1 yz1Var = this.m5;
        if (yz1Var != null && !(yz1Var instanceof ov1) && yz1Var.p() != null) {
            g92 p = this.m5.p();
            if (i == 0) {
                subtitleTextView = p.getTitleTextView();
                draVar = this.f;
            } else {
                subtitleTextView = p.getSubtitleTextView();
                draVar = this.r;
            }
            float textSize = draVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof dra) && textSize > 0.0f) {
                return ((dra) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void i3() {
        ru8 ru8Var = this.a;
        if (ru8Var != null && this.c != null && ru8Var.getChildCount() > 0 && !this.t6) {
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
                this.r6 = i2;
                int top = view.getTop();
                this.s6 = top;
                if (this.r6 == 0 && !this.p2 && top > c2()) {
                    this.s6 = c2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void i4() {
        try {
            hv8 hv8Var = this.U;
            if (hv8Var != null && (hv8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(yn2.o(ctb.v0(ctb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Y6;
            if (drawable != null) {
                int S0 = gl.S0(f, 1.0f, ctb.v0(ctb.qi, this.A0), ctb.v0(ctb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.U6;
            if (drawable2 != null) {
                int v0 = ctb.v0(ctb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.V6;
            if (drawable3 != null) {
                int v02 = ctb.v0(ctb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.W6;
            if (drawable4 != null) {
                int v03 = ctb.v0(ctb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            zn2 zn2Var = this.X6;
            if (zn2Var != null) {
                zn2Var.y = ctb.v0(ctb.nk, this.A0);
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
            ae4.g(e, true);
        }
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return !this.q2;
    }

    @Override
    public final boolean isLightStatusBar() {
        int v0;
        if (!this.q2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                v0 = ctb.v0(ctb.w8, this.A0);
            } else if (!this.X5 && this.G5 <= 0.5f) {
                vf7 vf7Var = this.n6;
                if (vf7Var != null) {
                    v0 = vf7Var.d(ctb.I.o());
                } else {
                    v0 = ctb.v0(ctb.s8, this.A0);
                }
            } else {
                v0 = ctb.v0(ctb.d6, this.A0);
            }
            if (yn2.h(v0) > 0.699999988079071d) {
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
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final float j2(float f, int i, View view) {
        View C;
        float left;
        int paddingLeft;
        yz1 yz1Var = this.m5;
        if (yz1Var != null && !(yz1Var instanceof ov1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            g92 p = this.m5.p();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.m5).getActionBar();
            View view2 = null;
            if (i == 0) {
                if (p != null) {
                    view2 = p.getTitleTextView();
                }
            } else if (i == 1) {
                if (p != null) {
                    view2 = p.getSubtitleTextView();
                }
            } else if (actionBar != null) {
                view2 = actionBar.getBackButton();
            }
            if (view2 != null) {
                yk3 yk3Var = this.l5;
                if (yk3Var != null && yk3Var.getFragmentView() != null) {
                    C = this.l5.getFragmentView();
                } else {
                    C = this.m5.C();
                }
                RectF rectF = this.l6;
                if (aoc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (aoc.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void j3(boolean z) {
        int i = this.N4;
        if (i >= 0) {
            if (z) {
                d86 d86Var = new d86(getParentActivity(), 2, 0.6f);
                d86Var.a = this.N4;
                d86Var.p = -this.a.getPaddingTop();
                this.c.v0(d86Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void j4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.Y0 == null) {
            return;
        }
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && ae2.y(13, this.F2) && this.v2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        gl.U3(this.Y0, z, 0.8f, true, this.r5);
    }

    public final float k2() {
        if (this.T != null) {
            return this.T.getVisibilityFactor() * gl.M(22.0f);
        }
        return 0.0f;
    }

    public final ValueAnimator k3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W1.cancel();
        }
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            yy8Var.setActive(!z);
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
        N2(true);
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
        rqa rqaVar = this.T0;
        if (rqaVar != null) {
            rqaVar.setVisibility(i);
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
                RectF rectF = ProfileActivity.Z6;
                ProfileActivity.this.H2(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new pv8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            i3();
            gl.V2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(q53.f);
        this.W1 = ofFloat;
        return ofFloat;
    }

    public final void k4(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        float f;
        TLRPC.ChatFull chatFull;
        float f2 = 0.2f;
        int i3 = (C1() > 0.2f ? 1 : (C1() == 0.2f ? 0 : -1));
        int i4 = 0;
        if (i3 > 0 && !this.X1 && (this.r0 == null || this.P2 == -1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d6 = z2;
        I1();
        u69 u69Var = this.s;
        if (u69Var != null && u69Var.getVisibility() != 8) {
            u69 u69Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = gl.m;
            } else {
                i2 = 0;
            }
            u69Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - gl.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (ae2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    u69 u69Var3 = this.s;
                    if (z3) {
                        u69Var3.setTag(null);
                    } else {
                        u69Var3.setTag(0);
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
                        this.w.addListener(new ev8(this, (byte) 3));
                        this.w.start();
                    } else {
                        u69 u69Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        u69Var4.setScaleX(f);
                        u69 u69Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        u69Var5.setScaleY(f2);
                        u69 u69Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        u69Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        dv8 dv8Var = this.v0;
        if (dv8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - gl.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            dv8Var.j0 = measuredWidth;
            dv8Var.l0 = z3;
            dv8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            dv8Var.invalidate();
        }
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = gl.m;
            }
            yy8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final int l2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && ae2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
            if (M2()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return gl.M(f);
        }
        return gl.M(50.0f);
    }

    public final void l4() {
        bla blaVar;
        bma bmaVar;
        t96 t96Var;
        int v0;
        int v02;
        int v03;
        int i;
        int v04;
        int v05;
        int v06;
        this.o6.clear();
        ax8 ax8Var = this.d1;
        if (ax8Var != null) {
            ax8Var.a(this.n6, true);
        }
        cv8 cv8Var = this.r;
        if (cv8Var != null) {
            if (cv8Var.getTag() instanceof Integer) {
                v06 = ctb.v0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                v06 = ctb.v0(ctb.B8, this.A0);
            }
            this.r.setTextColor(yn2.f(this.l2, z1(v06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        yw8 yw8Var = this.F6;
        float f = -0.1f;
        if (yw8Var != null) {
            yw8Var.a(yn2.f(this.l2, ctb.p1(0.5f, ctb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.n6 != null) {
                v04 = -1;
            } else {
                v04 = ctb.v0(ctb.v8, this.A0);
            }
            aVar.L(yn2.f(this.W5, v04, ctb.v0(ctb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            vf7 vf7Var = this.n6;
            if (vf7Var != null) {
                v05 = 1090519039;
            } else if (vf7Var != null) {
                v05 = 553648127;
            } else {
                v05 = ctb.v0(ctb.f8, this.A0);
            }
            aVar2.K(yn2.f(this.W5, v05, ctb.v0(ctb.z8, this.A0)), false);
        }
        if (this.y != null) {
            vf7 vf7Var2 = this.n6;
            if (vf7Var2 != null) {
                int g = vf7Var2.g();
                boolean o = this.n6.o(ctb.I.o());
                vf7 vf7Var3 = this.n6;
                if (o) {
                    i = vf7Var3.k();
                } else {
                    i = vf7Var3.i();
                }
                int f2 = yn2.f(0.4f, g, i);
                if (!ctb.I.o()) {
                    f = -0.08f;
                }
                v03 = ctb.a(0.1f, f, f2);
            } else {
                v03 = ctb.v0(ctb.qi, this.A0);
            }
            this.y.setColorFilter(gl.S0(this.W5, 1.0f, v03, ctb.v0(ctb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.n6 != null) {
                v02 = -1;
            } else {
                v02 = ctb.v0(ctb.ri, this.A0);
            }
            this.I.setColorFilter(gl.S0(this.W5, 1.0f, v02, ctb.v0(ctb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        bt1 bt1Var = this.f;
        if (bt1Var != null) {
            if (this.n6 != null) {
                v0 = -1;
            } else {
                v0 = ctb.v0(ctb.mi, this.A0);
            }
            bt1Var.setTextColor(yn2.f(this.l2, yn2.f(this.W5, v0, ctb.v0(ctb.Fj, this.A0)), -1));
        }
        k70 k70Var = this.a1;
        if (k70Var != null && (t96Var = (t96) k70Var.e) != null) {
            t96Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.n6 == null) {
                i2 = yn2.f(this.T1, ctb.v0(ctb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        lz8 lz8Var = this.c0;
        if (lz8Var != null) {
            lz8Var.setColor(this.n6);
        }
        gl.e0(this.a, new yt8(this, (byte) 2));
        yv8 yv8Var = this.O;
        if (yv8Var != null && (bmaVar = yv8Var.L0) != null) {
            bmaVar.updateColors();
        }
        yv8 yv8Var2 = this.O;
        if (yv8Var2 != null && (blaVar = yv8Var2.b0) != null) {
            blaVar.m();
        }
        m4();
        L3();
        dv8 dv8Var = this.v0;
        if (dv8Var != null) {
            dv8Var.f(true, true);
        }
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            yy8Var.a();
        }
    }

    public final k53 m2() {
        int i;
        float f;
        k53 k53Var = this.J;
        if (k53Var == null) {
            this.y = ctb.Q1.getConstantState().newDrawable().mutate();
            this.I = ctb.R1.getConstantState().newDrawable().mutate();
            vf7 vf7Var = this.n6;
            if (vf7Var != null) {
                boolean o = vf7Var.o(ctb.I.o());
                vf7 vf7Var2 = this.n6;
                if (o) {
                    i = vf7Var2.k();
                } else {
                    i = vf7Var2.i();
                }
                if (ctb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = ctb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int S0 = gl.S0(this.W5, 1.0f, a, ctb.v0(ctb.Fj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(S0, mode);
                this.I.setColorFilter(gl.S0(this.W5, 1.0f, -1, ctb.v0(ctb.d6, this.A0)), mode);
            }
            k53 k53Var2 = new k53(new co2(this.y, this.I), getParentActivity().getDrawable(2131232820));
            this.J = k53Var2;
            return k53Var2;
        }
        return k53Var;
    }

    public final void m3() {
        st8 st8Var = this.a0;
        if (st8Var != null) {
            if (this.s1) {
                st8Var.F = (byte) 6;
            } else if (this.q1) {
                st8Var.F = (byte) 5;
            } else if (this.s2) {
                st8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                st8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (ae2.T(M0)) {
                    boolean n0 = ae2.n0(M0);
                    st8 st8Var2 = this.a0;
                    if (n0) {
                        st8Var2.F = (byte) 3;
                        return;
                    } else if (ae2.c0(M0)) {
                        st8Var2.F = (byte) 4;
                        return;
                    } else {
                        st8Var2.F = (byte) 1;
                        return;
                    }
                }
                this.a0.F = (byte) 3;
            }
        }
    }

    public final void m4() {
        if (this.s != null) {
            try {
                int v0 = ctb.v0(ctb.oi, this.A0);
                int v02 = ctb.v0(ctb.pi, this.A0);
                int v03 = ctb.v0(ctb.ni, this.A0);
                if (this.n6 != null && ctb.c1(v0)) {
                    v0 = ctb.a(0.05f, -0.04f, this.n6.c(false));
                    vf7 vf7Var = this.n6;
                    if (vf7Var != null) {
                        int d = vf7Var.d(ctb.I.o());
                        v02 = ctb.C(ctb.I.o(), ctb.v0(ctb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                u69 u69Var = this.v6;
                u69 u69Var2 = this.s;
                int[] iArr = this.w6;
                if (u69Var != u69Var2 || iArr[0] != v0 || iArr[1] != v02 || iArr[2] != v03) {
                    this.v6 = u69Var2;
                    iArr[0] = v0;
                    iArr[1] = v02;
                    iArr[2] = v03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    co2 co2Var = new co2(mutate, ctb.h0(gl.M(56.0f), v0, v02), 0, 0);
                    int M = gl.M(56.0f);
                    int M2 = gl.M(56.0f);
                    co2Var.e = M;
                    co2Var.f = M2;
                    this.s.setBackground(co2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(v03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final boolean n2() {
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

    public final void n3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.n3(float):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.J1 == 0) {
            return true;
        }
        return false;
    }

    public final void o2() {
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

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        bma bmaVar;
        if (super.onBackPressed(z)) {
            yv8 yv8Var = this.O;
            if (yv8Var != null && (bmaVar = yv8Var.L0) != null && bmaVar.o0) {
                if (z) {
                    E3();
                    return false;
                }
            } else if (this.N4 != -1 && yv8Var != null && yv8Var.F1) {
                if (z) {
                    yv8Var.E(true);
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
        this.u6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        m4();
        this.u6 = true;
        M1();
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
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            yv8Var.onConfigurationChanged(configuration);
        }
        o2();
        if (this.o2 && this.q2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - c2());
        }
        View view = this.fragmentView;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 10));
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r20, java.lang.Runnable r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ru8 ru8Var = this.a;
        if (ru8Var != null) {
            ru8Var.l1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            yv8Var.L0();
        }
        wna wnaVar = this.R;
        if (wnaVar != null) {
            wnaVar.b(this);
        }
        wna wnaVar2 = this.R;
        if (wnaVar2 != null) {
            wnaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, nr7.s);
        getNotificationCenter().n(this, nr7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, nr7.t5);
        getNotificationCenter().n(this, nr7.D1);
        getNotificationCenter().n(this, nr7.c0);
        getNotificationCenter().n(this, nr7.y5);
        getNotificationCenter().n(this, nr7.I5);
        getNotificationCenter().n(this, nr7.j3);
        getNotificationCenter().n(this, nr7.i5);
        getNotificationCenter().n(this, nr7.z3);
        getNotificationCenter().n(this, nr7.D3);
        getNotificationCenter().n(this, nr7.E3);
        getNotificationCenter().n(this, nr7.y1);
        getNotificationCenter().n(this, nr7.g3);
        getNotificationCenter().n(this, nr7.H3);
        getNotificationCenter().n(this, nr7.X3);
        getNotificationCenter().n(this, nr7.Y3);
        nr7.e().n(this, nr7.l4);
        bv8 bv8Var = this.o0;
        if (bv8Var != null) {
            bv8Var.K();
        }
        ox8 ox8Var = this.n0;
        if (ox8Var != null) {
            ox8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, nr7.s1);
            getNotificationCenter().n(this, nr7.N);
            getNotificationCenter().n(this, nr7.a0);
            getNotificationCenter().n(this, nr7.Y);
            getNotificationCenter().n(this, nr7.g0);
            getNotificationCenter().n(this, nr7.D0);
            getNotificationCenter().n(this, nr7.E0);
            getNotificationCenter().n(this, nr7.k0);
            nr7.e().n(this, nr7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            nr7.e().n(this, nr7.E5);
            getNotificationCenter().n(this, nr7.q3);
            getNotificationCenter().n(this, nr7.T);
            getNotificationCenter().n(this, nr7.g1);
            getNotificationCenter().n(this, nr7.v2);
            getNotificationCenter().n(this, nr7.b1);
        }
        av8 av8Var = this.f0;
        if (av8Var != null) {
            av8Var.setImageDrawable(null);
        }
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.c();
        }
        fv8 fv8Var = this.Z4;
        if (fv8Var != null) {
            fv8Var.c();
        }
        cx8 cx8Var = this.z2;
        if (cx8Var != null && this.y2) {
            cx8Var.b(true);
            this.z2 = null;
        }
        v61 v61Var = this.D5;
        if (v61Var != null) {
            this.D5 = null;
            gl.d3(v61Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        mma mmaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.i();
        }
        l44 l44Var = this.Y1;
        if (l44Var != null) {
            l44Var.g();
        }
        yv8 yv8Var = this.O;
        if (yv8Var != null && (mmaVar = yv8Var.W) != null) {
            mmaVar.e = false;
            if (mmaVar.c != null) {
                mmaVar.a.onPause();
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
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.j(i, strArr, iArr);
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
                    yd2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    dqc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                dqc.h(getParentActivity(), null, i);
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
            dqc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        dqc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        hv8 hv8Var;
        super.onResume();
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            yv8Var.e1 = true;
            lma lmaVar = yv8Var.K;
            if (lmaVar != null) {
                lmaVar.f();
            }
            rna rnaVar = yv8Var.N;
            if (rnaVar != null) {
                rnaVar.f();
            }
            sna snaVar = yv8Var.M;
            if (snaVar != null) {
                snaVar.X(false);
            }
            for (int i = 0; i < yv8Var.n0.length; i++) {
                yv8Var.N(i);
            }
            mma mmaVar = yv8Var.W;
            if (mmaVar != null) {
                mmaVar.e = true;
                if (mmaVar.c != null) {
                    mmaVar.a.onResume();
                }
            }
        }
        o2();
        ow8 ow8Var = this.d;
        if (ow8Var != null) {
            this.X4 = true;
            ow8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (hv8Var = this.U) != null && hv8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.k();
            setParentActivityTitle(ve6.M0(2131745215, null));
        }
        d4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 10));
        }
        bt1 bt1Var = this.f;
        if (bt1Var != null) {
            setParentActivityTitle(bt1Var.getText());
        }
        if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null && X1.photo == null && this.Q1 >= c2()) {
            this.k2.cancel();
            float[] fArr = this.n2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            n3(1.0f);
            this.o0.setVisibility(8);
            this.Q1 = c2();
            this.p2 = false;
            this.c.g1(0, c2() - this.a.getPaddingTop());
        }
        l44 l44Var = this.Y1;
        if (l44Var != null) {
            l44Var.a();
        }
        X3();
        N2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(ctb.v0(ctb.i6, this.A0));
            F3();
            i4();
            A1();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        kqa kqaVar;
        if (z && (kqaVar = this.simpleActionBar) != null) {
            kqaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        i0b i0bVar = this.T;
                        if (i0bVar != null) {
                            i0bVar.setParentExpanded(0.0f);
                        }
                        st8 st8Var = this.a0;
                        if (st8Var != null) {
                            st8Var.setParentExpanded(0.0f);
                        }
                        p3(0.0f);
                        lz8 lz8Var = this.c0;
                        if (lz8Var != null) {
                            lz8Var.setParentExpanded(0.0f);
                        }
                    }
                    this.G1 = false;
                    F1();
                    if (this.I1) {
                        K1(true);
                    }
                }
                if (!this.r5) {
                    this.r5 = true;
                    this.Y4 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.T4);
            hv8 hv8Var = this.U;
            if (hv8Var != null && hv8Var.getVisibility() == 0) {
                this.U.setVisibility(8);
                this.U.setBackground(null);
            }
        }
        this.H1 = false;
        H1();
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        hv8 hv8Var = this.U;
        if (hv8Var != null && hv8Var.getVisibility() == 0) {
            hv8 hv8Var2 = this.U;
            if (z) {
                hv8Var2.setAlpha(1.0f - f);
            } else {
                hv8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        yw8 yw8Var;
        ImageView imageView;
        st8 st8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (st8Var = this.a0) != null) {
            ArrayList arrayList = st8Var.a;
            if (st8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    pt8 pt8Var = (pt8) arrayList.get(i);
                    r69 r69Var = pt8Var.k;
                    if (r69Var != null) {
                        if (pt8Var.a == 15) {
                            r69Var.H(14);
                        } else {
                            r69Var.H(0);
                        }
                        pt8Var.k.start();
                    }
                }
            }
        }
        if (!z && (imageView = this.P0) != null && imageView.getTag() != null && (this.P0.getTag() instanceof r7)) {
            ((r7) this.P0.getTag()).setAlpha(1.0f);
        }
        if (z ? !z2 : z2) {
            if (this.J1 != 0 && this.M1 && !this.q2) {
                this.G1 = true;
                if (!z) {
                    float[] fArr = this.f6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.f6 = fArr;
                    }
                    this.F1 = this.Q1;
                    fArr[0] = this.Y.getScaleX();
                    this.f6[1] = this.Y.getTranslationX();
                    this.f6[2] = this.Y.getTranslationY();
                    st8 st8Var2 = this.a0;
                    if (st8Var2 != null) {
                        this.f6[3] = st8Var2.getAlpha();
                    }
                    yy8 yy8Var = this.w0;
                    if (yy8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = yy8Var.e;
                        fArr2[5] = yy8Var.f;
                    }
                    if (this.F6 != null) {
                        this.f6[6] = yw8Var.getAlpha();
                    }
                    this.f6[7] = this.f.getScaleX();
                    this.f6[8] = this.f.getTranslationY();
                    this.f6[9] = this.r.getTranslationY();
                    this.f6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.f6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.f6[13] = this.r.getTranslationX();
                    lj5 lj5Var = this.H6;
                    if (lj5Var != null) {
                        lj5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{nr7.r, nr7.s, nr7.W, nr7.X, nr7.E0, nr7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{nr7.r, nr7.s, nr7.W, nr7.X, nr7.u4}, this.T4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.d5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.H1 = true;
        H1();
    }

    public final boolean p2() {
        if (this.F2 != null) {
            return getMessagesController().m2(this.F2);
        }
        fg7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return fg7.Q2(userFull);
    }

    public final void p3(float f) {
        this.P5 = f;
        ix8 ix8Var = this.O5;
        if (ix8Var != null) {
            ix8Var.b(f);
        }
        V3();
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        long j = ((ui7) arrayList.get(0)).a;
        Bundle l = et2.l("scrollToTopOnResume", true);
        if (bh3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (bh3.D(j)) {
            l.putLong("user_id", j);
        } else if (bh3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, yk3Var, null, null)) {
            return false;
        }
        nr7 notificationCenter = getNotificationCenter();
        int i3 = nr7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new ov1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(lca.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            nca.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean q2(g92 g92Var) {
        String str;
        yz1 yz1Var = this.m5;
        if (((yz1Var instanceof ov1) && !((ov1) yz1Var).x4) || !(g92Var.getSubtitleTextView() instanceof dra)) {
            return false;
        }
        CharSequence text = ((dra) g92Var.getSubtitleTextView()).getText();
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

    public final void q3(TLRPC.ChatFull chatFull) {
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
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            yv8Var.setChatInfo(this.v2);
        }
        bv8 bv8Var = this.o0;
        if (bv8Var != null && !this.q1) {
            bv8Var.setChatInfo(this.v2);
        }
        dv8 dv8Var = this.v0;
        if (dv8Var != null && (chatFull3 = this.v2) != null) {
            dv8Var.setStories(chatFull3.stories);
        }
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            yy8Var.a();
        }
        av8 av8Var = this.f0;
        if (av8Var != null) {
            av8Var.setHasStories(M2());
        }
        T1();
        if (this.f1 != 0) {
            boolean z2 = r11.a;
            if (!getMessagesController().N3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            st8 st8Var = this.a0;
            if (st8Var != null) {
                st8Var.o(3, z);
            }
        }
    }

    public final boolean r2() {
        if (this.r0 != null && !this.s1) {
            return true;
        }
        return false;
    }

    public final void r3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.Z != null && (tL_emojiStatusCollectible2 = this.K6) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.K6 = tL_emojiStatusCollectible;
                lj5 lj5Var = this.H6;
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.J6 = null;
                    this.H6 = new lj5(getParentActivity(), 3);
                    this.I6 = ctb.v(tL_emojiStatusCollectible.center_color | (-16777216), ctb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.H6.setPadding(gl.M(4.0f), 0, gl.M(4.0f), gl.M(2.0f));
                    this.H6.k(ctb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.H6, uxe.c(24.0f, -1));
                    this.H6.v(9.33f);
                    lj5 lj5Var2 = this.H6;
                    Typeface o = gl.o();
                    lj5Var2.I.x(o);
                    lj5Var2.K.setTypeface(o);
                    this.H6.u(tL_emojiStatusCollectible.title);
                    lj5 lj5Var3 = this.H6;
                    lj5Var3.d = -1L;
                    lj5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    lj5 lj5Var4 = this.H6;
                    lj5Var4.getClass();
                    lj5Var4.E = gl.O(4.0f);
                    lj5Var4.F = gl.O(2.66f);
                    this.H6.s();
                    this.H6.r(16.0f);
                    this.H6.w();
                    this.H6.setOnClickListener(new hu8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < gl.M(82.0f)) {
                        this.J6 = Boolean.FALSE;
                        this.H6.setAlpha(0.0f);
                    }
                    J3();
                    lj5 lj5Var5 = this.H6;
                    Objects.requireNonNull(lj5Var5);
                    gl.e3(new tg(lj5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        zq5 zq5Var = this.r0;
        if (zq5Var != null) {
            zq5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    public final void s2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                ag7 ag7Var = new ag7(this.currentAccount, a());
                this.b0 = ag7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = ag7Var.c;
                    arrayList.clear();
                    ag7Var.b();
                    arrayList.add(0, ag7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((a87) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().V((a87) this.b0.c.get(0));
            }
            showDialog(new s20(getParentActivity(), this.A0));
        }
    }

    public final void s3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof mic) {
            this.f0.w(null, null, t);
        } else if (t instanceof km) {
            km kmVar = (km) t;
            this.f0.w(null, null, kmVar);
            if (z) {
                kmVar.f(this.f0);
            }
        } else {
            jq5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        zq5 zq5Var = this.r0;
        if (zq5Var != null && (str = zq5Var.f) != null) {
            bundle.putString("path", str);
        }
    }

    public void setAvatarAnimationProgress(float f) {
        int v0;
        int v02;
        int v03;
        int i;
        this.l2 = f;
        this.T1 = f;
        H1();
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(gl.S1(j2(gl.M(2.0f), 2, this.actionBar.getBackButton()), gl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            st8 st8Var = this.a0;
            if (st8Var != null) {
                st8Var.setParentExpanded(f);
            }
            p3(f);
            lz8 lz8Var = this.c0;
            if (lz8Var != null) {
                lz8Var.setParentExpanded(f);
            }
            i0b i0bVar = this.T;
            if (i0bVar != null) {
                i0bVar.setParentExpanded(f);
            }
            G3();
            Z3();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(gl.M(48.0f) - (gl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (ae2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            ysb ysbVar = this.A0;
            int[][] iArr = bc0.L;
            v0 = ctb.v0(ctb.a7, ysbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = ctb.v0(ctb.s8, this.A0);
        }
        this.d1.setBackgroundColor(yn2.f(f, yn2.o(i2, 0), v0));
        uxb uxbVar = this.m0;
        int f2 = yn2.f(f, i2, v0);
        uxbVar.k = true;
        uxbVar.b.setColor(f2);
        int i3 = -1;
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (ae2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            ysb ysbVar2 = this.A0;
            int[][] iArr2 = bc0.L;
            v02 = ctb.v0(ctb.g8, ysbVar2);
        }
        this.actionBar.L(yn2.f(this.T1, ctb.v0(ctb.v8, this.A0), v02), false);
        if (this.n6 == null) {
            i3 = ctb.v0(ctb.mi, this.A0);
        }
        int v04 = ctb.v0(ctb.A8, this.A0);
        bt1 bt1Var = this.f;
        if (bt1Var != null && this.J1 != 2) {
            bt1Var.setTextColor(yn2.f(f, v04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = ctb.v0(ctb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (ae2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            ysb ysbVar3 = this.A0;
            int[][] iArr3 = bc0.L;
            v03 = ctb.v0(ctb.h8, ysbVar3);
        }
        if (zArr[0]) {
            i = ctb.pa;
        } else {
            i = ctb.B8;
        }
        int v05 = ctb.v0(i, this.A0);
        cv8 cv8Var = this.r;
        if (cv8Var != null && this.J1 != 2) {
            cv8Var.setTextColor(yn2.f(f, v05, z1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        ysb ysbVar4 = this.A0;
        int[][] iArr4 = bc0.L;
        int v06 = ctb.v0(ctb.p8[bc0.d(j)], ysbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = bc0.c(j2);
        if (v06 != c) {
            this.q0.g(yn2.f(f, c, v06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(yn2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        N2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        iw8 iw8Var = this.j6;
        if (iw8Var != null) {
            iw8Var.invalidate();
        }
        if (a() > 0) {
            av8 av8Var = this.f0;
            if (av8Var != null) {
                av8Var.setProgressToStoriesInsets(this.T1);
            }
            dv8 dv8Var = this.v0;
            if (dv8Var != null) {
                dv8Var.setProgressToStoriesInsets(this.T1);
            }
            yy8 yy8Var = this.w0;
            if (yy8Var != null) {
                yy8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(xn5 xn5Var) {
        super.setParentLayout(xn5Var);
        l44 l44Var = this.Y1;
        if (l44Var != null) {
            l44Var.g();
            this.Y1 = null;
        }
        if (xn5Var != null && xn5Var.getParentActivity() != null) {
            this.Y1 = new l44(xn5Var.getParentActivity().getWindow(), new tt8(this, (byte) 0));
        }
    }

    @Override
    public final boolean t() {
        return this.i6;
    }

    public final void t2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.q1;
                if (z) {
                    if (z) {
                        U1();
                        return;
                    }
                    return;
                } else if (this.e1 != 0) {
                    a3();
                    return;
                } else if (this.f1 != 0) {
                    if (ae2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new ov1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!U1()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new ov1(bundle2), false);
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
                U2(this.a0, f, f2, true);
                return;
            case 2:
                b3();
                return;
            case 3:
                S2();
                return;
            case 4:
                V2();
                return;
            case 5:
            case 10:
            case 11:
                R2(false);
                return;
            case 6:
                R2(true);
                return;
            case 7:
                T2(true);
                return;
            case 8:
                ig9.A0(a(), this);
                return;
            case 9:
                K2(false);
                return;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                hd hdVar = new hd(3, this.A0, getParentActivity());
                hdVar.q(200L);
                fg7.s1(this.currentAccount).O1().j(a(), new a65(this, hdVar, (byte) 22), true, this.A0);
                return;
            case 13:
                Q2(true);
                return;
            case 14:
                X2();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    ix5 K = ix5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232328, ve6.M0(2131746219, null), new c96(this, (byte) 26), false);
                    K.b(2131232111, ve6.M0(2131746397, null), new ou8(f3, (byte) 0), false);
                    K.b(2131232124, ve6.M0(2131746339, null), new c96(this, (byte) 27), false);
                    K.h0 = true;
                    K.d0(f - gl.M(8.0f), this.a0.getMeasuredHeight() - gl.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new qga(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        this.a.C0(0);
    }

    public final void u2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            bh1.I0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            bh1.J0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    public final void v2(Boolean bool) {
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
            fg7.s1(i).U(this.f5, j3);
        } else {
            fg7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Y3(false, false);
        o21 o21Var = new o21(getParentActivity(), this.A0);
        o21Var.h(2131623982, new String[0]);
        o21Var.b.setText(ve6.M0(2131746123, null));
        p31.b0(this).b(o21Var, 1500).j();
    }

    public final void v3(gw8 gw8Var) {
        if (this.o5 == gw8Var) {
            return;
        }
        this.o5 = gw8Var;
        gl.e0(this.a, new yt8(this, (byte) 0));
    }

    public final void w2(vh2[] vh2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new ag2((byte) 4));
        vh2 vh2Var = vh2VarArr[0];
        if (vh2Var != null && vh2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        Y3(false, false);
        p31.b0(this).E(this.A0).j();
    }

    public final void w3(CharSequence charSequence) {
        this.c6 = charSequence;
        c4();
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        ow8 ow8Var;
        if (getParentActivity() != null) {
            this.a.G0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    wt0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new s9c(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new bc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                p31.A(this, z, null).j();
                O3();
                int i2 = this.R3;
                if (i2 >= 0 && (ow8Var = this.d) != null) {
                    ow8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                fv2 fv2Var = new fv2(bundle, this.A0);
                fv2Var.P = new nu8(this, X13);
                presentFragment(fv2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) ij.f0(getParentActivity(), ve6.M0(2131751465, null), ve6.M0(2131751549, null), ve6.M0(2131751548, null), ve6.M0(2131751555, null), new yt8(this, (byte) 1), this.A0, false).c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = ve6.M0(2131745930, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131745951, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                vh2[] vh2VarArr = new vh2[1];
                if (M02 != null && ae2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    vh2 vh2Var = new vh2(1, this.A0, getParentActivity());
                    vh2VarArr[0] = vh2Var;
                    vh2Var.setBackgroundDrawable(ctb.L0(false));
                    vh2VarArr[0].e(ve6.M0(2131753712, null), "", true, false, false);
                    vh2 vh2Var2 = vh2VarArr[0];
                    if (ve6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (ve6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    vh2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(vh2VarArr[0], uxe.o(-1, -2));
                    vh2VarArr[0].setOnClickListener(new ie(vh2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(ve6.M0(2131745949, null), new vc8(this, vh2VarArr, (byte) 12));
                alertDialog$Builder.g(ve6.M0(2131752562, null), new ze8((byte) 5));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    aub.X(textView2, ctb.q7, null);
                }
            } else if (i == this.u4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.i1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.t4) {
                showDialog(ij.S(getParentActivity(), this.E2, this.A0).a);
            } else if (i == this.O3) {
                U2(view, f, f2, false);
            } else if (i == this.O4) {
                getMessagesController().t5(null, this.e1);
                if (p31.a(this)) {
                    p31.d(this, false).j();
                }
            } else if (i == this.b4) {
                vq0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
            } else if (i == this.V3) {
                X2();
            } else if (i == this.W3) {
                ig9.A0(a(), this);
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
                Y2();
            } else if (i == this.M3) {
                f3(f, f2, i, view);
            } else if (i == this.o4) {
                if (this.F2 != null) {
                    showDialog(new aq2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new aq2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    bg6 bg6Var = new bg6(5);
                    bg6Var.m0 = -this.f1;
                    bg6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(bg6Var);
                }
            } else if (i == this.P4) {
                T2(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                eh2 eh2Var = new eh2(bundle3);
                eh2Var.A0(this.v2);
                presentFragment(eh2Var);
            } else if (i == this.B4) {
                presentFragment(new cv0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                eh2 eh2Var2 = new eh2(bundle4);
                eh2Var2.A0(this.v2);
                presentFragment(eh2Var2);
            } else if (i == this.D4) {
                this.S0.performClick();
            } else if (i == this.E4) {
                presentFragment(new mt0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new mt0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new v6b(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                eh2 eh2Var3 = new eh2(bundle6);
                eh2Var3.A0(this.v2);
                presentFragment(eh2Var3);
            } else if (i == this.g3) {
                presentFragment(new NotificationsSettingsActivity());
            } else if (i == this.i3) {
                PrivacySettingsActivity privacySettingsActivity = new PrivacySettingsActivity();
                TL_account.TL_password tL_password = this.I2;
                privacySettingsActivity.d = tL_password;
                if (tL_password != null) {
                    privacySettingsActivity.A0();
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
                presentFragment(new ub6());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(ij.R(this, this.A0));
            } else if (i == this.s3) {
                y01.u(getParentActivity(), ve6.M0(2131743885, null));
            } else if (i == this.t3) {
                y01.u(getParentActivity(), ve6.M0(2131746502, null));
            } else if (i == this.w3) {
                l3(getParentActivity(), false);
            } else if (i == this.x3) {
                l3(getParentActivity(), true);
            } else if (i == this.y3) {
                ae4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = ve6.M0(2131754105, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.U = M03;
                    hdVar2.S = ve6.M0(2131689472, null);
                    alertDialog$Builder2.j(ve6.M0(2131747550, null), new tt8(this, (byte) 2));
                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                    showDialog(hdVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new jf1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new u8(3));
            } else if (i == this.P2) {
                X2();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new l4b());
            } else if (i == this.h4) {
                presentFragment(new vmb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                qz4.a1(false, ak0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                er0 er0Var = this.t2;
                if (er0Var != null) {
                    er0Var.k(!er0Var.f(), new is8(this, view, (byte) 6));
                }
            } else if (i == this.botPermissionBiometry) {
                fp0 fp0Var = this.u2;
                if (fp0Var != null) {
                    fp0Var.f = true;
                    fp0Var.e = !fp0Var.e;
                    fp0Var.i();
                    ((vpb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                vpb vpbVar = (vpb) view;
                vpbVar.setChecked(!vpbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = vpbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new bp7(this, r0, (byte) 13));
                this.r4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.P3) {
                this.R4 = !this.R4;
                i3();
                view.requestLayout();
                this.d.g(this.P3);
                int i3 = this.r6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.s6 - this.a.getPaddingTop());
                }
            } else if (i == this.Q3) {
                c3(false);
            } else if (i == this.R2) {
                if (this.w2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.w2.personal_channel_id);
                    presentFragment(new ov1(bundle7));
                }
            } else if (i == this.V2) {
                fx8 fx8Var = this.G6;
                if ((fx8Var == null || !fx8Var.a()) && !R1(i, view)) {
                    fqb fqbVar = (fqb) view;
                    if (fqbVar.d.getDrawable() != null) {
                        W2(fqbVar.getImageView());
                    }
                }
            } else if (i == this.I3) {
                Q1(i, view);
            } else {
                f3(f, f2, i, view);
            }
        }
    }

    public final void x3(int i) {
        boolean z;
        SharedPreferences e1 = fg7.e1();
        if (!gl.P1()) {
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
            g4();
            if (e1.getBoolean("view_animations", true)) {
                this.J1 = i;
            } else if (i == 2) {
                this.n1 = true;
            }
        }
    }

    public final void y1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.O != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = eoa.t2;
            int y = sw6.y(6.666f, pg0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int g = pg0.g(i) + currentActionBarHeight + y;
            this.a6 = g;
            this.O.i1(y, g, pg0.g(this.P6), this.P6 + this.N6);
            this.b6 = gl.M(44.0f) + currentActionBarHeight;
            T3();
            G1();
        }
    }

    public final void y2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.y2(int):void");
    }

    public final void y3(TLRPC.UserFull userFull, lx8 lx8Var, cx8 cx8Var) {
        boolean z;
        this.w2 = userFull;
        i0b i0bVar = this.T;
        if (i0bVar != null) {
            i0bVar.set(userFull.stars_rating);
        }
        dv8 dv8Var = this.v0;
        if (dv8Var != null) {
            dv8Var.setStories(this.w2.stories);
        }
        yy8 yy8Var = this.w0;
        if (yy8Var != null) {
            yy8Var.a();
        }
        av8 av8Var = this.f0;
        if (av8Var != null) {
            av8Var.setHasStories(M2());
        }
        yv8 yv8Var = this.O;
        if (yv8Var != null) {
            yv8Var.setUserInfo(this.w2);
        }
        lx8 lx8Var2 = this.x2;
        if (lx8Var2 == null) {
            this.x2 = lx8Var;
        } else {
            lx8Var = lx8Var2;
        }
        if (lx8Var == null) {
            lx8Var = new lx8(this.currentAccount);
            this.x2 = lx8Var;
        }
        c96 c96Var = new c96(this, (byte) 22);
        if (lx8Var.c) {
            c96Var.run();
        } else {
            lx8Var.h.add(c96Var);
        }
        this.x2.b(this.w2);
        cx8 cx8Var2 = this.z2;
        if (cx8Var2 == null) {
            this.z2 = cx8Var;
        } else {
            cx8Var = cx8Var2;
        }
        boolean z2 = true;
        if (cx8Var == null) {
            cx8Var = cx8.c(this.currentAccount, this.w2, cx8Var);
            this.z2 = cx8Var;
            if (cx8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (cx8Var != null) {
            c96 c96Var2 = new c96(this, (byte) 18);
            if (cx8Var.b) {
                c96Var2.run();
            } else {
                cx8Var.h.add(c96Var2);
            }
        }
        rqa rqaVar = this.T0;
        if (rqaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            rqaVar.Q(20, z2);
            boolean n2 = n2();
            rqa rqaVar2 = this.T0;
            if (n2) {
                rqaVar2.S(44);
            } else {
                rqaVar2.u(44);
            }
        }
    }

    public final int z1(int i, Boolean bool) {
        int i2;
        if (this.n6 != null) {
            int v0 = ctb.v0(ctb.s8, this.A0);
            int f = yn2.f(0.5f, this.n6.m(ctb.I.o()), this.n6.n(ctb.I.o()));
            if (!ctb.c1(v0)) {
                if (bool != null && !bool.booleanValue()) {
                    return ctb.a(-0.2f, 0.2f, ctb.p1(0.7f, f));
                }
                return f;
            }
            boolean o = ctb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = ctb.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return ctb.C(o, v0, f, i, i2);
        }
        return i;
    }

    public final void z2() {
        TLRPC.Document e;
        h31 h;
        if (this.K2 == null) {
            int i = 0;
            if (this.q1 && !getMessagesController().M3()) {
                ArrayList l = getMessagesController().h4.l(this.f1);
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
                    if (j != 0 && (e = vl.e(this.currentAccount, j)) != null && (h = p31.b0(this).h(e, 1, new yt8(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (S1()) {
            } else {
                Z2(false);
            }
        }
    }

    public final void z3(View view, float f) {
        boolean z;
        int i;
        if (this.p2) {
            if (this.q2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = gl.m;
                } else {
                    i = 0;
                }
                this.a.A0(0, ((view.getTop() - this.a.getMeasuredWidth()) - W1()) + currentActionBarHeight + i, q53.h);
                return;
            }
            this.a.A0(0, view.getTop() - c2(), q53.h);
            return;
        }
        if (W1() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.Q1;
            if (f2 > 0.0f && ((f2 < c2() * 0.6f || f < -1000.0f) && this.Q1 > W1() * 0.6f)) {
                this.a.A0(0, (int) (this.Q1 - W1()), q53.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < W1() * 0.6f) {
                this.a.A0(0, (int) this.Q1, q53.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.A0(0, (int) f4, q53.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.A0(0, view.getTop() - c2(), q53.h);
        }
    }

    @Override
    public final void T() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
