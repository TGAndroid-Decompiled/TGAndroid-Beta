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
import android.widget.MultiAutoCompleteTextView;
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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements ap7, xj3, lla, xo5, hka, jk6 {
    public static final RectF Z6 = new RectF();
    public static final int a7 = gl.M(16.0f);
    public kqb A0;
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
    public io5 C0;
    public ej6 C1;
    public int C2;
    public int C3;
    public int C4;
    public d51[] C5;
    public float C6;
    public int D0;
    public boolean D1;
    public ArrayList D2;
    public int D3;
    public int D4;
    public k61 D5;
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
    public d51 F5;
    public mu8 F6;
    public tl G;
    public boolean G0;
    public boolean G1;
    public TL_bots.BotInfo G2;
    public int G3;
    public int G4;
    public float G5;
    public tu8 G6;
    public tl H;
    public boolean H0;
    public boolean H1;
    public TLRPC.ChannelParticipant H2;
    public int H3;
    public int H4;
    public View H5;
    public jh5 H6;
    public Drawable I;
    public boolean I0;
    public boolean I1;
    public TL_account.TL_password I2;
    public int I3;
    public int I4;
    public int I5;
    public int I6;
    public n43 J;
    public boolean J0;
    public byte J1;
    public TLRPC.FileLocation J2;
    public int J3;
    public int J4;
    public int J5;
    public Boolean J6;
    public n43 K;
    public final boolean[] K0;
    public boolean K1;
    public TLRPC.FileLocation K2;
    public int K3;
    public int K4;
    public int K5;
    public TLRPC.TL_emojiStatusCollectible K6;
    public hw9 L;
    public boolean L0;
    public boolean L1;
    public io5 L2;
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
    public ol0 M5;
    public boolean M6;
    public du8 N;
    public boolean N0;
    public boolean N1;
    public hnb N2;
    public int N3;
    public int N4;
    public final ui4 N5;
    public int N6;
    public mt8 O;
    public boolean O0;
    public boolean O1;
    public int O2;
    public int O3;
    public int O4;
    public wu8 O5;
    public int O6;
    public o5b P;
    public ImageView P0;
    public boolean P1;
    public int P2;
    public int P3;
    public int P4;
    public float P5;
    public int P6;
    public boolean Q;
    public doa Q0;
    public float Q1;
    public int Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public final k05 Q6;
    public kla R;
    public doa R0;
    public float R1;
    public int R2;
    public int R3;
    public boolean R4;
    public float R5;
    public final ll0 R6;
    public boolean S;
    public doa S0;
    public float S1;
    public int S2;
    public int S3;
    public boolean S4;
    public final fm0 S5;
    public dg0 S6;
    public xxa T;
    public doa T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public xs8 T5;
    public final Paint T6;
    public vs8 U;
    public doa U0;
    public int U1;
    public int U2;
    public int U3;
    public final ArrayList U4;
    public AnimatorSet U5;
    public Drawable U6;
    public j49 V;
    public a8 V0;
    public float V1;
    public int V2;
    public int V3;
    public final ArrayList V4;
    public AnimatorSet V5;
    public Drawable V6;
    public j49 W;
    public a8 W0;
    public ValueAnimator W1;
    public int W2;
    public int W3;
    public byte W4;
    public float W5;
    public Drawable W6;
    public jh5 X;
    public a8 X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean X4;
    public boolean X5;
    public fn2 X6;
    public f36 Y;
    public ImageView Y0;
    public l34 Y1;
    public int Y2;
    public int Y3;
    public boolean Y4;
    public final ts8 Y5;
    public final int[] Y6;
    public st Z;
    public a8 Z0;
    public final HashMap Z1;
    public int Z2;
    public int Z3;
    public ss8 Z4;
    public View Z5;
    public es8 a;
    public gr8 a0;
    public a70 a1;
    public float a2;
    public int a3;
    public int a4;
    public View a5;
    public int a6;
    public l99 b;
    public xd7 b0;
    public float b1;
    public float b2;
    public int b3;
    public int b4;
    public float b5;
    public int b6;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public gs8 c;
    public zw8 c0;
    public int c1;
    public float c2;
    public int c3;
    public int c4;
    public int c5;
    public CharSequence c6;
    public cu8 d;
    public pu8 d0;
    public ou8 d1;
    public float d2;
    public int d3;
    public int d4;
    public int d5;
    public boolean d6;
    public lu8 e;
    public ym e0;
    public long e1;
    public float e2;
    public int e3;
    public int e4;
    public int e5;
    public final rs8 e6;
    public ps1 f;
    public ns8 f0;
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
    public tc5 h0;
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
    public wt8 j6;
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
    public dk3 l5;
    public final RectF l6;
    public hvb m0;
    public long m1;
    public float m2;
    public int m3;
    public int m4;
    public nz1 m5;
    public float m6;
    public String n;
    public cv8 n0;
    public boolean n1;
    public final float[] n2;
    public int n3;
    public int n4;
    public final HashSet n5;
    public sd7 n6;
    public os8 o0;
    public boolean o1;
    public boolean o2;
    public int o3;
    public int o4;
    public ut8 o5;
    public final SparseIntArray o6;
    public eu8 p0;
    public boolean p1;
    public boolean p2;
    public int p3;
    public int p4;
    public final ts8 p5;
    public int p6;
    public rb0 q0;
    public boolean q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final bt8 q5;
    public AnimatorSet q6;
    public ps8 r;
    public yo5 r0;
    public boolean r1;
    public final Paint r2;
    public int r3;
    public int r4;
    public boolean r5;
    public int r6;
    public m49 s;
    public int s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public kt8 s5;
    public int s6;
    public hvb t0;
    public boolean t1;
    public tq0 t2;
    public int t3;
    public int t4;
    public float t5;
    public boolean t6;
    public qw8 u0;
    public int u1;
    public uo0 u2;
    public int u3;
    public int u4;
    public float u5;
    public boolean u6;
    public qs8 v0;
    public boolean v1;
    public TLRPC.ChatFull v2;
    public int v3;
    public int v4;
    public boolean v5;
    public m49 v6;
    public AnimatorSet w;
    public mw8 w0;
    public boolean w1;
    public TLRPC.UserFull w2;
    public int w3;
    public int w4;
    public boolean w5;
    public final int[] w6;
    public Drawable x;
    public View x0;
    public boolean x1;
    public zu8 x2;
    public int x3;
    public int x4;
    public ImageReceiver x5;
    public float x6;
    public Drawable y;
    public final ms8 y0;
    public int y1;
    public boolean y2;
    public int y3;
    public int y4;
    public FrameLayout y5;
    public CharSequence y6;
    public final Paint z0;
    public boolean z1;
    public qu8 z2;
    public int z3;
    public int z4;
    public FrameLayout[] z5;
    public CharSequence z6;

    public ProfileActivity(Bundle bundle, kla klaVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.x0 = null;
        this.y0 = new ms8(this, (byte) 0);
        this.z0 = new Paint(1);
        this.K0 = new boolean[1];
        this.b1 = 1.0f;
        this.C1 = new ej6();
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
        this.p5 = new ts8(this, (byte) 0);
        this.q5 = new bt8(this);
        this.N5 = new ui4(this, (byte) 24);
        this.R5 = 1.0f;
        this.S5 = new fm0(0, new hr8(this, (byte) 6), t43.h, 380L, true);
        this.Y5 = new ts8(this, (byte) 1);
        this.e6 = new rs8(this, (byte) 2);
        this.f6 = null;
        this.l6 = new RectF();
        this.o6 = new SparseIntArray();
        this.q6 = null;
        this.r6 = -1;
        this.w6 = new int[3];
        this.x6 = -1.0f;
        k05 k05Var = new k05();
        this.Q6 = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.R6 = ll0Var;
        this.T6 = new Paint();
        this.Y6 = new int[7];
        this.R = klaVar;
        ll0Var.g = new za9(0, false);
    }

    public static void E1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = Z6;
            if (plc.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                uk0.b(new mr0(view, (byte) 7), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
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

    public static SpannableStringBuilder O1(String str, int i, kqb kqbVar) {
        int v0 = pqb.v0(i, kqbVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ig4 ig4Var = new ig4(9);
        ig4Var.w = str;
        if (ig4Var.c != null) {
            ig4Var.c = null;
            ig4Var.a();
        }
        ig4Var.f = v0;
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, 0, spannableStringBuilder.length(), 0);
        ig4[] ig4VarArr = (ig4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ig4.class);
        if (ig4VarArr != null) {
            for (ig4 ig4Var2 : ig4VarArr) {
                ig4Var2.getClass();
                ig4Var2.f = pqb.v0(i, kqbVar);
                ig4Var2.r = i;
                ig4Var2.s = kqbVar;
                ig4Var2.n = true;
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
        Utilities.e.c(new zs6(hdVar, z, activity, (byte) 16));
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

    public static void u3(doa doaVar, boolean z, boolean z2) {
        int i;
        if (km8.A(doaVar)) {
            doaVar.Y(z, z2);
        } else if (doaVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            doaVar.setVisibility(i);
        }
    }

    @Override
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    public final void A1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.d1 != null && this.T0 != null && this.Q0 != null && this.R0 != null && this.S0 != null && this.p0 != null) {
            Float valueOf = Float.valueOf(this.W5);
            ts8 ts8Var = this.Y5;
            ts8Var.getClass();
            ts8Var.a(aVar, valueOf);
            if (this.W5 <= 0.0f && this.l2 > 0.0f) {
                ps1 ps1Var = this.f;
                int i = -1;
                if (this.n6 != null) {
                    f = -1;
                } else {
                    f = en2.f(this.l2, pqb.v0(pqb.mi, this.A0), -1);
                }
                ps1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 == null) {
                    i = en2.f(this.l2, pqb.v0(pqb.v8, this.A0), -1);
                }
                aVar2.H(i, false);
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
            TLRPC.PhotoSize x = tc4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = tc4.y(1000, tL_photos_photo.photo.video_sizes);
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
                tc4.H(this.currentAccount);
                File K = tc4.K(x, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.J2, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(this.J2.volume_id);
                sb.append("_");
                String l = ck9.l(sb, this.J2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                ho5.z().O(l, ck9.l(sb2, x.location.local_id, "@50_50"), io5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                tc4.H(this.currentAccount);
                new File(str).renameTo(tc4.K(y, "mp4", true, true));
            } else if (x2 != null && this.K2 != null) {
                tc4.H(this.currentAccount);
                File K2 = tc4.K(x2, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.K2, null, true, true).renameTo(K2);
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
        os8 os8Var = this.o0;
        os8Var.I0 = true;
        os8Var.L0 = this.L2;
        os8Var.r1 = null;
        os8Var.s1 = null;
        os8Var.setCreateThumbFromParent(false);
        d4(true);
        B3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ce7.s5));
        getNotificationCenter().k(ep7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void A3() {
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        wu8 wu8Var = new wu8(this.glassEngine, baseSimpleGlass);
        this.O5 = wu8Var;
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            int i = ou8Var.I;
            boolean z = ou8Var.c;
            if (wu8Var.i != i || wu8Var.j != z) {
                wu8Var.i = i;
                wu8Var.j = z;
                wu8Var.a();
            }
        }
        this.O5.b(this.P5);
        gr8 gr8Var = this.a0;
        if (gr8Var != null) {
            gr8Var.setGlassFactory(this.O5.c);
        }
        zw8 zw8Var = this.c0;
        if (zw8Var != null) {
            zw8Var.setGlassFactory(this.O5.c);
        }
        this.simpleActionBar.setButtonsGlass(this.O5.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.i(this.s5, this.simpleActionBar, this.A0);
        vna vnaVar = this.simpleActionBar;
        wu8 wu8Var2 = this.O5;
        ll0 ll0Var = wu8Var2.e;
        m05 m05Var = wu8Var2.f;
        vnaVar.v0 = ll0Var;
        vnaVar.w0 = m05Var;
        vnaVar.setBackground(null);
        this.M5 = awd.l(this.A0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.N5);
        V3();
        baseSimpleGlass.o = this.S6;
        View view = new View(getParentActivity());
        this.Z5 = view;
        view.setAlpha(0.0f);
        this.s5.getViewTreeObserver().addOnPreDrawListener(new gs1(this, (byte) 4));
        this.O.e(this.Z5);
        View view2 = this.Z5;
        view2.setBackground(baseSimpleGlass.a(view2));
        View view3 = new View(getParentActivity());
        this.H5 = view3;
        view3.setBackground(baseSimpleGlass.a(view3));
        kt8 kt8Var = this.s5;
        kt8Var.addView(this.H5, kt8Var.indexOfChild(this.Z), que.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.O.setPagesGlassEngine(this.glassEngine);
        this.O.setOnTopPanelShiftChanged(new b76(this, (byte) 21));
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
                xxa xxaVar = this.T;
                if (xxaVar != null) {
                    xxaVar.setAlpha(l);
                }
                this.f0.setAlpha(1.0f);
                this.Y.setAlpha(1.0f);
                qs8 qs8Var = this.v0;
                if (qs8Var != null) {
                    qs8Var.invalidate();
                }
                mw8 mw8Var = this.w0;
                if (mw8Var != null) {
                    mw8Var.e = gl.S1(0.0f, this.f6[4], f);
                    this.w0.f = gl.S1(0.0f, this.f6[5], l);
                    mw8 mw8Var2 = this.w0;
                    mw8Var2.h = true;
                    mw8Var2.invalidate();
                }
                mu8 mu8Var = this.F6;
                if (mu8Var != null) {
                    mu8Var.setAlpha((int) gl.S1(0.0f, this.f6[6], l));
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
                gr8 gr8Var = this.a0;
                if (gr8Var != null) {
                    gr8Var.setAlpha(gl.S1(0.0f, this.f6[3], f));
                }
            }
        }
    }

    public final void B2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.J2 = fileLocation;
            this.K2 = photoSize2.location;
            this.f0.n(io5.e(fileLocation), "50_50", this.q0, null);
            if (this.P2 != -1) {
                e4();
                cu8 cu8Var = this.d;
                if (cu8Var != null) {
                    cu8Var.f();
                }
                N2(true);
            }
            os8 os8Var = this.o0;
            io5 e = io5.e(this.K2);
            this.L2 = e;
            os8Var.A(e, io5.e(this.J2));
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
            this.p6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new zm7(this, str, (byte) 14));
        }
        this.actionBar.u().requestLayout();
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
            tc5 tc5Var = this.h0;
            if (z) {
                tc5Var.setVisibility(0);
                this.g0.playTogether(ObjectAnimator.ofFloat(this.h0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(tc5Var, View.ALPHA, 0.0f));
            }
            this.g0.setDuration(180L);
            this.g0.addListener(new dt8(this, z, (byte) 1));
            this.g0.start();
            return;
        }
        tc5 tc5Var2 = this.h0;
        if (z) {
            tc5Var2.setAlpha(1.0f);
            this.h0.setVisibility(0);
            return;
        }
        tc5Var2.setAlpha(0.0f);
        this.h0.setVisibility(4);
    }

    public final float C1() {
        return Utilities.l((this.Q1 - W1()) / d2());
    }

    public final void C2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w21 Q = e31.b0(this).Q(2131623990, 36, sc6.M0(2131746577, null));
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
                String M0 = sc6.M0(2131746573, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131746574, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        ks2.v(null, 2131743526, e31.b0(this), 2131624012, 36);
    }

    public final void C3() {
        boolean z;
        nx0 nx0Var;
        ax0 ax0Var;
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
            nx0 i2 = km8.i(getParentActivity(), false, 1, null);
            ax0 ax0Var2 = i2.y0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.A0);
            if (a() != pdc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-gl.M(14.0f));
            linearLayout.addView(limitPreviewView, que.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, que.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                s76[] s76VarArr = new s76[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    c21 c21Var = new c21(parentActivity, null, (byte) 6);
                    s76VarArr[i4] = c21Var;
                    c21Var.setGravity(17);
                    s76VarArr[i4].setTextSize(1, 12.0f);
                    nrb.X(s76VarArr[i4], pqb.y6, null);
                    nrb.G(s76VarArr[i4], pqb.Xc, null);
                    frameLayout.addView(s76VarArr[i4], que.e(-1, -1, 119));
                    s76 s76Var = s76VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    s76Var.setAlpha(f);
                    s76 s76Var2 = s76VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    s76Var2.setScaleX(f2);
                    s76 s76Var3 = s76VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    s76Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final sj7 sj7Var = new sj7(s76VarArr, (byte) 20);
                if (a() == pdc.h(this.currentAccount).e()) {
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
                    objArr = s76VarArr;
                    nx0Var = i2;
                    nrb.X(s76VarArr[b5], pqb.q7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(gl.T2(sc6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        MultiAutoCompleteTextView multiAutoCompleteTextView = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = fg3.k(pdc.t0, a());
                        multiAutoCompleteTextView.setText(gl.T2(sc6.a0(null, null, 2131744821, objArr2)));
                    }
                    ax0Var = ax0Var2;
                    b2 = b5;
                } else {
                    nx0Var = i2;
                    objArr = s76VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = sc6.H(',', "StarRatingFuture", max);
                    String H2 = sc6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    ax0Var = ax0Var2;
                    spannableStringBuilder.append((CharSequence) gl.E2(gl.O2(sc6.M0(2131744835, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            sj7 sj7Var2 = sj7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    sj7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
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
                                    RectF rectF = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    sj7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    sj7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = sc6.H(',', "StarRatingFuturePreview1", max);
                String H4 = sc6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) gl.E2(gl.O2(sc6.M0(2131744834, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        sj7 sj7Var2 = sj7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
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
                                RectF rectF = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                sj7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.Z6;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                sj7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                nx0Var = i2;
                ax0Var = ax0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setText(sc6.M0(2131744816, null));
            textView.setTextSize(1, 20.0f);
            int i7 = pqb.G6;
            nrb.X(textView, i7, this.A0);
            linearLayout.addView(textView, que.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == pdc.h(this.currentAccount).e()) {
                textView2.setText(gl.T2(sc6.M0(2131744817, null)));
                i = 1;
            } else {
                i = 1;
                ck9.r(null, null, 2131744847, new Object[]{fg3.k(pdc.t0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            nrb.X(textView2, i7, this.A0);
            linearLayout.addView(textView2, que.t(-1, -2, 17, 20, 0, 20, 12));
            bn8 bn8Var = new bn8(parentActivity, this.A0);
            bn8Var.a.l(sc6.M0(2131744815, null), false);
            String M0 = sc6.M0(2131744850, null);
            int i8 = pqb.Fi;
            bn8Var.b.setText(sc6.V(null, null, 2131744846, O1(M0, i8, this.A0)));
            bn8Var.d.setVisibility(8);
            ImageView imageView = bn8Var.c;
            imageView.setImageResource(2131231834);
            kqb kqbVar = this.A0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            nrb.s(imageView, i7, kqbVar, mode);
            linearLayout.addView(bn8Var, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            bn8 bn8Var2 = new bn8(parentActivity, this.A0);
            bn8Var2.a.l(sc6.M0(2131744814, null), false);
            bn8Var2.b.setText(sc6.V(null, null, 2131744845, O1(sc6.M0(2131744850, null), i8, this.A0)));
            bn8Var2.d.setVisibility(8);
            ImageView imageView2 = bn8Var2.c;
            imageView2.setImageResource(2131231898);
            nrb.s(imageView2, i7, this.A0, mode);
            linearLayout.addView(bn8Var2, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            bn8 bn8Var3 = new bn8(parentActivity, this.A0);
            bn8Var3.a.l(sc6.M0(2131744813, null), false);
            String M02 = sc6.M0(2131744848, null);
            if (pqb.I.o()) {
                v0 = en2.f(0.25f, pqb.v0(pqb.m6, this.A0), -16777216);
            } else {
                v0 = pqb.v0(pqb.y6, this.A0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            ig4 ig4Var = new ig4(9);
            ig4Var.w = M02;
            if (ig4Var.c != null) {
                ig4Var.c = null;
                ig4Var.a();
            }
            ig4Var.f = v0;
            ig4Var.n = false;
            spannableStringBuilder3.setSpan(ig4Var, 0, spannableStringBuilder3.length(), 0);
            bn8Var3.b.setText(sc6.V(null, null, 2131744844, spannableStringBuilder3));
            bn8Var3.d.setVisibility(8);
            ImageView imageView3 = bn8Var3.c;
            imageView3.setImageResource(2131231882);
            nrb.s(imageView3, i7, this.A0, mode);
            linearLayout.addView(bn8Var3, que.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            d51 d51Var = new d51(this.A0, parentActivity, true);
            d51Var.setOnClickListener(new wy(ax0Var, (byte) 1));
            d51Var.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
            linearLayout.addView(d51Var, que.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            nx0 nx0Var2 = nx0Var;
            nx0Var2.O = linearLayout;
            nx0Var2.show();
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
        ce7.s1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.i1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (fd2.T(this.F2) && !this.F2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = kx5.t1;
        kx5.F0(parentActivity, this, e31.b0(this), z2);
        if (!z || this.P4 != -1) {
            e4();
            cu8 cu8Var = this.d;
            if (cu8Var != null) {
                cu8Var.f();
            }
        }
        if (eVar instanceof cv1) {
            ((cv1) eVar).Vb(false, true);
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
        o3a[] o3aVarArr = new o3a[1];
        Rect rect = gl.Q;
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            Drawable rightDrawable = ps1Var.getRightDrawable();
            ps1 ps1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(ps1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(ps1Var2.getRightDrawable().getBounds());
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
        int b = bwe.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.F2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        ws8 ws8Var = new ws8(this, this, parentActivity, valueOf, i2, this.A0, i3, o3aVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            ws8Var.setExpireDateHint(fg3.g(X1.emoji_status));
        }
        Long l2 = this.F;
        if (l2 != null) {
            ws8Var.setSelected(l2);
        } else {
            tl tlVar = this.G;
            if (tlVar != null) {
                Drawable drawable = tlVar.f[0];
                if (drawable instanceof vl) {
                    l = Long.valueOf(((vl) drawable).h());
                    ws8Var.setSelected(l);
                }
            }
            l = null;
            ws8Var.setSelected(l);
        }
        ws8Var.setSaveState(3);
        ws8Var.y(this.G, this.f);
        xs8 xs8Var = new xs8(this, ws8Var);
        this.T5 = xs8Var;
        o3aVarArr[0] = xs8Var;
        int[] iArr = new int[2];
        ps1 ps1Var3 = this.f;
        if (ps1Var3 != null) {
            ps1Var3.getLocationOnScreen(iArr);
        }
        o3aVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        o3aVarArr[0].a();
    }

    @Override
    public final boolean E() {
        return false;
    }

    public final void E2(TLRPC.User user, String str, boolean z, boolean z2) {
        hmb.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.A0);
    }

    public final void E3() {
        int i = 0;
        this.O.L0.setReordering(false);
        mt8 mt8Var = this.O;
        pja pjaVar = mt8Var.L0;
        if (mt8Var.y1 != null && pjaVar != null) {
            boolean m0 = mt8Var.m0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = pjaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = sla.Y(num.intValue(), m0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.O.N1(true);
        this.E5.animate().translationY(gl.M(69.0f)).setDuration(180L).setInterpolator(t43.h).withEndAction(new b76(this, (byte) 16)).start();
        e31.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void F1() {
        na9 na9Var;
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
                    na9Var = null;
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
                    es8 es8Var = this.a;
                    View G = es8Var.G(view);
                    if (G != null) {
                        na9Var = es8Var.U(G);
                    }
                    na9Var = (v89) na9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (na9Var != null) {
                    i = na9Var.b();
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
                    a = bwe.a((-top) / gl.M(12.0f), 0.0f, 1.0f);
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
                    v89 v89Var = (v89) this.a.L(i4);
                    if (v89Var != null && v89Var.a.getTop() <= 0) {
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
                        ofFloat.addUpdateListener(new ur8(this, (byte) 1));
                        arrayList.add(ofFloat);
                    }
                    I1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.U5 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.U5.setInterpolator(t43.f);
                    this.U5.addListener(new rs8(this, (byte) 1));
                    this.U5.setDuration(150L);
                    this.U5.start();
                    ep7.e().k(ep7.u4, Boolean.TRUE);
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
        ce7.s1(this.currentAccount).j0(null);
        this.V.H(0);
        this.W.H(0);
    }

    public final void F3() {
        int v0;
        int v02;
        if (!this.q2) {
            ps8 ps8Var = this.r;
            if (ps8Var != null) {
                Object tag = ps8Var.getTag();
                boolean z = tag instanceof Integer;
                ps8 ps8Var2 = this.r;
                if (z) {
                    ps8Var2.setTextColor(z1(pqb.v0(((Integer) tag).intValue(), this.A0), Boolean.valueOf(this.K0[0])));
                } else {
                    ps8Var2.setTextColor(z1(pqb.v0(pqb.B8, this.A0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = pqb.v0(pqb.gd, this.A0);
                }
                drawable.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
            }
            hw9 hw9Var = this.L;
            if (hw9Var != null) {
                hw9Var.b(pqb.v0(pqb.h8, this.A0));
            }
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(pqb.v0(pqb.mi, this.A0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.n6 == null) {
                    i = pqb.v0(pqb.v8, this.A0);
                }
                aVar.H(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.n6 != null) {
                    v0 = 553648127;
                } else {
                    v0 = pqb.v0(pqb.f8, this.A0);
                }
                aVar2.G(v0, false);
            }
        }
        L3();
        l4();
    }

    @Override
    public final void G(float f) {
        tc5 tc5Var = this.h0;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(f);
        this.o0.O(this.L2, f);
    }

    public final void G1() {
        int i;
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            if (!this.X5 && this.W5 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            mt8Var.setPagesVisibleOverscanTop(i);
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
                    cu8 cu8Var = this.d;
                    if (i3 >= cu8Var.e.O2) {
                        break;
                    }
                    na9 a = cu8Var.a(null, cu8Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((c2() + i4) + i2));
                es8 es8Var = this.a;
                es8Var.setPadding(0, es8Var.getPaddingTop(), 0, max);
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
        f36 f36Var;
        if (this.a0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            gr8 gr8Var = this.a0;
            boolean z = this.G1;
            gr8Var.e = z;
            if (z && this.J1 == 2 && (f36Var = this.Y) != null) {
                this.a0.f = this.Y.getY() + (this.Y.getScaleY() * f36Var.getHeight());
                this.a0.setAlpha(this.T1);
                gr8 gr8Var2 = this.a0;
                gr8Var2.x = gl.M(74.0f);
                gr8Var2.setTranslationY(this.a.getMeasuredWidth());
                gr8Var2.invalidate();
            } else {
                gr8Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.Q1 + f2;
                if (!this.L4 && !this.M4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - gl.M(f);
                float min = Math.min(gl.M(74.0f), M - f2);
                gr8 gr8Var3 = this.a0;
                gr8Var3.x = min;
                gr8Var3.setTranslationY(M - min);
                gr8Var3.invalidate();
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
    public final void H() {
        j3(false);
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
            ps8 ps8Var = this.r;
            if (ps8Var == null) {
                alpha = 0.0f;
            } else {
                alpha = ps8Var.getAlpha();
            }
            this.x6 = alpha;
        } else {
            int i = (this.e1 > pdc.h(this.currentAccount).n ? 1 : (this.e1 == pdc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.l2;
            float f3 = this.t5;
            if (i == 0) {
                this.x6 = (1.0f - f3) * f2;
            } else {
                this.x6 = f2 * f3;
            }
        }
        if (this.e1 == pdc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.v5) {
            this.u5 = gl.M(28.0f) * this.x6;
            ps8 ps8Var2 = this.r;
            if (ps8Var2 != null) {
                ps8Var2.setTranslationX(f2(this.B6, this.D6));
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
        mu8 mu8Var = this.F6;
        if (mu8Var != null) {
            mu8Var.e = 1.0f - f;
            mu8Var.invalidateSelf();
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
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        ps8 ps8Var = this.r;
        if (!this.X5) {
            f4 = f2;
        }
        ps8Var.setAlpha(f4);
        this.U0.getSearchField().setAlpha(f3);
        if (z && this.V1 < 0.7f) {
            doa doaVar = this.U0;
            if (doaVar.G.getWidth() != 0 && !doaVar.e.isFocused()) {
                doaVar.e.requestFocus();
                gl.F3(doaVar.e);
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
        doa doaVar2 = this.T0;
        if (doaVar2 != null) {
            doaVar2.setVisibility(i2);
            this.T0.setAlpha(f2);
        }
        this.U0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.V1 >= 0.5f) {
            z2 = false;
        }
        aVar.C(z2);
        doa doaVar3 = this.T0;
        if (doaVar3 != null) {
            doaVar3.setAlpha(f2);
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

    public final void I1() {
        boolean z;
        xxa xxaVar = this.T;
        if (xxaVar != null) {
            if (!this.X5 && this.d6) {
                z = true;
            } else {
                z = false;
            }
            xxaVar.setVisibility(z);
        }
    }

    public final void I2() {
        b77.b(getParentActivity(), this.currentAccount, a(), true, null, new b76(this, (byte) 23), this.A0);
    }

    public final void I3() {
        float M;
        boolean z;
        if (this.y5 != null) {
            mt8 mt8Var = this.O;
            if (mt8Var != null && mt8Var.isAttachedToWindow()) {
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
            fm0 fm0Var = this.S5;
            fm0Var.a(z, true);
            float f = fm0Var.e;
            this.y5.setTranslationY(gl.V1(f, gl.M(60.0f), 0));
            this.y5.setAlpha(f);
            FrameLayout frameLayout = this.y5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            w21 w21Var = w21.x;
            if (w21Var != null) {
                w21Var.l();
            }
        }
    }

    public final void J1(int i) {
        boolean t0 = sla.t0(this.O.getClosestTab());
        if (i == this.L6 && t0 == this.M6) {
            return;
        }
        this.L6 = i;
        this.M6 = t0;
        if (t0) {
            d51[] d51VarArr = this.C5;
            if (i > 0) {
                d51VarArr[0].i(sc6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                d51VarArr[0].i(this.B5, true, true);
            }
        } else if (i <= 0 && ce7.s1(this.currentAccount).k5()) {
            this.C5[0].i(this.A5, true, true);
        } else {
            this.C5[0].i(sc6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void J2(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, ps1 ps1Var) {
        io5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            n01.u(getParentActivity(), "https://" + getMessagesController().N2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        on8 on8Var = new on8(this, this.currentAccount, user, null, null, this.A0);
        ps1Var.getLocationOnScreen(new int[2]);
        on8Var.q2 = ps1Var.i0;
        on8Var.r2 = ps1Var.j0;
        on8Var.u2 = ps1Var.getScaleX();
        on8Var.s2 = ps1Var.getLeft();
        on8Var.t2 = ps1Var.getTop();
        on8Var.v2 = ps1Var;
        Drawable rightDrawable = ps1Var.getRightDrawable();
        tl tlVar = this.G;
        if (rightDrawable == tlVar && tlVar != null) {
            Drawable drawable = tlVar.f[0];
            if (drawable instanceof vl) {
                on8Var.u2 *= 0.98f;
                TLRPC.Document document = ((vl) drawable).e;
                if (document != null) {
                    de0 de0Var = new de0(getParentActivity());
                    wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = io5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && y57.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = io5.b(document);
                        str = "160_160";
                    }
                    io5 io5Var = b;
                    String str2 = str;
                    de0Var.setLayerNum(7);
                    de0Var.setRoundRadius(gl.M(4.0f));
                    de0Var.k(io5Var, str2, io5.c(x, document), "140_140", d, document);
                    if (((vl) this.G.f[0]).c()) {
                        de0Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.v6, this.A0), PorterDuff.Mode.SRC_IN));
                        on8Var.x2 = y57.i1(document);
                    } else {
                        on8Var.x2 = y57.i1(document);
                    }
                    on8Var.w2 = de0Var;
                    on8Var.z2 = true;
                }
            }
        }
        showDialog(on8Var);
    }

    public final void J3() {
        boolean z;
        jh5 jh5Var = this.H6;
        if (jh5Var != null) {
            float f = 0.0f;
            jh5Var.p(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-jh5Var.getPaddingLeft()));
            float T1 = gl.T1(this.m2, this.n2);
            jh5 jh5Var2 = this.H6;
            jh5Var2.setTranslationY(((this.f.getY() + (-jh5Var2.getPaddingBottom())) - gl.M(24.0f)) + gl.V1(T1, gl.M(6.0f), -gl.M(12.0f)));
            this.H6.i(en2.f(T1, this.I6, 1342177280));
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
            km8.t(animate.alpha(f), t43.g, 200L);
        }
    }

    public final void K1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.K1(boolean):void");
    }

    public final void K2(boolean z) {
        boolean z2;
        boolean c0 = fd2.c0(this.F2);
        TLRPC.Chat chat = this.F2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ij.r(this, false, chat, null, false, z2, z, !c0, new hr8(this, (byte) 10));
    }

    public final void K3() {
        if (getParentActivity() != null && this.V0 != null) {
            if (getUserConfig().p()) {
                this.V0.setIcon(2131231869);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231870);
            drawable.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.F8, this.A0), PorterDuff.Mode.SRC_IN));
            this.W6 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232177);
            drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.V0.setIcon(new b78(drawable, drawable2, gl.M(1.0f), -gl.M(1.0f)));
        }
    }

    public final void L1(Context context) {
        int i;
        this.a1 = new a70(context, this.T0.getPopupLayout().getSwipeBack(), new jj3(this, (byte) 28), false, 0, this.A0);
        if (this.i1 > 0 || this.e1 > 0) {
            int v0 = pqb.v0(pqb.n6, this.A0);
            a70 a70Var = this.a1;
            s76 s76Var = (s76) a70Var.e;
            if (s76Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) sc6.M0(2131753833, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) gl.L2(sc6.M0(2131753832, null), v0, new oz(a70Var, (byte) 4)));
                s76Var.setText(spannableStringBuilder);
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
        hvb a = hvb.a(i);
        this.t0 = a;
        this.Z0 = this.T0.i(0, a, sc6.M0(2131753831, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.a1.b);
        this.T0.a(-1);
        H3();
    }

    public final void L3() {
        M3(this.m6);
    }

    public final void M1() {
        if (this.fragmentView != null && this.u6 && this.z2 != null && getParentActivity() != null) {
            tu8 tu8Var = this.G6;
            if (tu8Var != null) {
                tu8Var.b(this.z2);
                this.G6.invalidate();
                return;
            }
            tu8 tu8Var2 = new tu8(this, this.z2);
            this.G6 = tu8Var2;
            ((FrameLayout) this.fragmentView).addView(tu8Var2, que.e(-1, -1, 55));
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
        sd7 sd7Var = this.n6;
        if (sd7Var != null) {
            S0 = en2.f(0.25f, sd7Var.m(pqb.I.o()), -1);
        } else {
            S0 = gl.S0(this.W5, 1.0f, pqb.v0(pqb.qi, this.A0), pqb.v0(pqb.Fj, this.A0));
        }
        int f2 = en2.f(f, S0, -1);
        int i = pqb.Fj;
        int f3 = en2.f(Math.max(this.W5, this.G5), f2, pqb.v0(i, this.A0));
        tl tlVar = this.G;
        if (tlVar != null) {
            tlVar.k(Integer.valueOf(f3));
        }
        tl tlVar2 = this.H;
        if (tlVar2 != null) {
            tlVar2.k(Integer.valueOf(en2.f(this.W5, en2.f(f, S0, -1711276033), pqb.v0(i, this.A0))));
        }
        this.e0.setColor(f3);
        this.m6 = f;
    }

    @Override
    public final void N(boolean z, boolean z2) {
        tc5 tc5Var = this.h0;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(0.0f);
    }

    public final void N1(Context context) {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            gl.C2(vnaVar);
        }
        ct8 ct8Var = new ct8(this, context, this.A0);
        this.simpleActionBar = ct8Var;
        ct8Var.setTitlesAlpha(0.0f);
        if (!this.r5 && !this.J0 && this.J1 != 0 && this.M1 && !this.N1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new yf0(this, (byte) 4));
        boolean z = this.J0;
        vna vnaVar2 = this.simpleActionBar;
        if (z) {
            vnaVar2.setBackButtonImage(2131232504);
            this.simpleActionBar.setBackButtonContentDescription(sc6.M0(2131746219, null));
        } else {
            vnaVar2.setBackButtonImage(2131231246);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 4));
        if (!this.J0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new v0(this, backButton, (byte) 6));
        }
    }

    public final void N2(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float T1;
        de0 currentItemView;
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
        ps1 ps1Var;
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
        es8 es8Var = this.a;
        if (es8Var != null && !this.G1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) es8Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        k4(z);
        if (this.Y != null) {
            this.a.setTopGlowOffset((int) this.Q1);
            es8 es8Var2 = this.a;
            if (this.Q1 > c2() && this.Q1 < (W1() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            es8Var2.setOverScrollMode(i7);
        }
        if (this.Y != null && !this.i6 && this.G1) {
            B1();
            return;
        }
        int c2 = c2();
        if (this.Y != null) {
            if (this.a0 != null && this.f1 != 0) {
                if (fd2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0) {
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
            float translationY = this.actionBar.getTranslationY() + (ck9.v(C1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - gl.M(21.0f));
            if (!this.G1) {
                qw8 qw8Var = this.u0;
                if (qw8Var != null) {
                    f12 = -gl.M(29.0f);
                    po7 po7Var = qw8Var.n;
                    if (po7Var != null && po7Var.c) {
                        f12 = po7Var.e.centerY();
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
                float w = uv6.w(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - d2(), 1.0f, 0.0f);
                this.i2 = w;
                f3 = 18.0f;
                this.c2 = (gl.S1(2.2857144f, 3.2857144f, Math.min(1.0f, w * 3.0f)) / 100.0f) * 42.0f;
                this.d2 = 0.0f;
                qs8 qs8Var = this.v0;
                if (qs8Var != null) {
                    qs8Var.invalidate();
                }
                mw8 mw8Var = this.w0;
                if (mw8Var != null) {
                    mw8Var.invalidate();
                }
                float min = Math.min(gl.O(2000.0f), Math.max(gl.O(1100.0f), Math.abs(this.j2))) / gl.O(1100.0f);
                W1();
                boolean z3 = this.p2;
                int i8 = ep7.u4;
                float[] fArr = this.n2;
                if (z3 && (this.G0 || this.i2 >= 0.33f)) {
                    if (!this.q2) {
                        if (this.T0 != null) {
                            boolean p2 = p2();
                            doa doaVar = this.T0;
                            if (!p2) {
                                doaVar.S(21);
                            } else {
                                doaVar.u(21);
                            }
                            if (this.r0 != null) {
                                this.T0.S(36);
                                this.T0.S(34);
                                this.T0.S(35);
                                this.T0.u(33);
                                this.T0.u(31);
                            }
                        }
                        doa doaVar2 = this.U0;
                        if (doaVar2 != null) {
                            doaVar2.setEnabled(false);
                        }
                        this.q2 = true;
                        ep7.e().k(i8, Boolean.TRUE);
                        this.N.f(true, min);
                        this.p0.b(min);
                        this.o0.setCreateThumbFromParent(true);
                        this.o0.getAdapter().g();
                        this.k2.cancel();
                        fArr[0] = gl.T1(this.m2, fArr);
                        fArr[1] = 1.0f;
                        qs8 qs8Var2 = this.v0;
                        if (qs8Var2 != null && !qs8Var2.x.isEmpty()) {
                            this.k2.setInterpolator(new g94());
                            this.k2.setDuration((((1.0f - T12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.k2.setInterpolator(t43.j);
                            this.k2.setDuration(((1.0f - T12) * 250.0f) / min);
                        }
                        this.k2.addListener(new rs8(this, (byte) 4));
                        View m = this.c.m(0);
                        if (!this.P1 && m != null) {
                            this.O1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = gl.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.A0(((m.getTop() - this.a.getMeasuredWidth()) - W1()) + currentActionBarHeight2 + i3, (int) this.k2.getDuration(), (Interpolator) this.k2.getInterpolator());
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
                        ep7.e().k(i8, Boolean.TRUE);
                        doa doaVar3 = this.T0;
                        if (doaVar3 != null) {
                            doaVar3.u(21);
                            if (this.r0 != null) {
                                this.T0.u(33);
                                this.T0.u(34);
                                this.T0.u(35);
                                this.T0.S(36);
                                this.T0.S(31);
                            }
                        }
                        doa doaVar4 = this.U0;
                        if (doaVar4 != null) {
                            doaVar4.setEnabled(!this.z1);
                        }
                        this.N.f(false, min);
                        this.p0.b(min);
                        this.k2.cancel();
                        this.f0.getImageReceiver().u0 = true;
                        this.f0.getImageReceiver().w0(false);
                        fArr[0] = gl.T1(this.m2, fArr);
                        fArr[1] = 0.0f;
                        this.k2.setInterpolator(t43.j);
                        boolean z4 = this.o2;
                        ValueAnimator valueAnimator = this.k2;
                        if (!z4) {
                            valueAnimator.setDuration((T1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.d1.setBackgroundColor(pqb.v0(pqb.a7, this.A0));
                        if (!this.I0 && (currentItemView = this.o0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().t() instanceof zfc;
                            ns8 ns8Var = this.f0;
                            if (z5) {
                                ns8Var.b0 = false;
                            } else {
                                ns8Var.b0 = true;
                                ns8Var.setForegroundImageDrawable(currentItemView.getImageReceiver().u());
                            }
                        }
                        this.k2.addListener(new rs8(this, (byte) 5));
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
                this.f.setPivotY(ps1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.c2 = gl.V1(this.T1, 42, 138) / 100.0f;
                this.d2 = 0.0f;
                qs8 qs8Var3 = this.v0;
                if (qs8Var3 != null) {
                    qs8Var3.setExpandProgress(1.0f);
                }
                mw8 mw8Var2 = this.w0;
                if (mw8Var2 != null) {
                    mw8Var2.setExpandProgress(1.0f);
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
                ns8 ns8Var2 = this.f0;
                float f16 = this.T1;
                float f17 = this.c2;
                ns8Var2.I = f16;
                ns8Var2.J = f17;
                ns8Var2.H = true;
                this.N.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = pqb.v0(pqb.v8, this.A0);
                }
                aVar.H(en2.f(this.T1, v0, -1), false);
                hw9 hw9Var = this.L;
                if (hw9Var != null) {
                    hw9Var.b(en2.f(this.T1, pqb.v0(pqb.h8, this.A0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.n6 == null) {
                        i11 = en2.f(this.T1, pqb.v0(pqb.gd, this.A0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                n43 n43Var = this.J;
                if (n43Var != null) {
                    n43Var.a(this.T1);
                    this.f.invalidate();
                }
                n43 n43Var2 = this.K;
                if (n43Var2 != null) {
                    n43Var2.a(this.T1);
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
                    qw8 qw8Var2 = this.u0;
                    if (qw8Var2 != null) {
                        f5 = qw8Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.c2 = gl.S1(f5, 96.0f, C1) / 100.0f;
                    f6 = 1.0f;
                    this.d2 = 1.0f - C1;
                }
                gr8 gr8Var = this.a0;
                if (gr8Var != null) {
                    if (this.G1) {
                        gr8Var.setAlpha(this.T1);
                    } else {
                        gr8Var.setAlpha(f6);
                    }
                }
                qs8 qs8Var4 = this.v0;
                if (qs8Var4 != null) {
                    qs8Var4.invalidate();
                }
                mw8 mw8Var3 = this.w0;
                if (mw8Var3 != null) {
                    mw8Var3.h = this.G1;
                    float l = Utilities.l((C1 - 0.3f) / 0.7f);
                    if (mw8Var3.f != l) {
                        mw8Var3.f = l;
                        mw8Var3.invalidate();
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
                    rs8 rs8Var = this.e6;
                    valueAnimator4.removeListener(rs8Var);
                    this.k2.addListener(rs8Var);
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
                this.f2 = me4.A(1.0f, this.T1, 0.0f, (gl.M(7.0f) * C1) + gl.M(1.3f) + f18);
                this.h2 = (((float) Math.floor(gl.p * 11.0f)) * C1) + f18 + gl.M(24.0f);
                if (this.G1) {
                    f9 = (this.k6 - gl.M(109.0f)) + gl.M(48.0f);
                } else {
                    f9 = -gl.O(46.0f);
                }
                mu8 mu8Var = this.F6;
                if (mu8Var != null) {
                    mu8Var.setAlpha((int) (255.0f * C1));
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

    public final void O2(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.O2(int, float, boolean):void");
    }

    public final void O3() {
        if (!this.q1 && fd2.c0(this.F2)) {
            dr7 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.c(new df2(notificationsController, -this.f1, new zr8(this, (byte) 0), (byte) 6));
        }
    }

    @Override
    public final void P() {
        kla klaVar;
        mt8 mt8Var = this.O;
        if (mt8Var != null && (klaVar = this.R) != null) {
            mt8Var.setNewMediaCounts(klaVar.c);
        }
        if (this.d != null) {
            Y3(false, false);
        }
        U();
        if (this.w2 != null) {
            resumeDelayedFragmentAnimation();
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
        ofFloat.addUpdateListener(new ur8(this, (byte) 2));
        this.q6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.q6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.q6.addListener(new rs8(this, (byte) 6));
        }
        this.q6.start();
    }

    public final void P3(float f) {
        du8 du8Var;
        ValueAnimator valueAnimator;
        if (this.q2 || ((du8Var = this.N) != null && (valueAnimator = du8Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.N.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.Q1 + f);
            this.N.requestLayout();
        }
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            ou8Var.F.setTranslate(0.0f, this.b2 - ou8Var.y);
            ou8 ou8Var2 = this.d1;
            RadialGradient radialGradient = ou8Var2.E;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(ou8Var2.F);
            }
            this.d1.invalidate();
        }
        N3();
        G3();
        Z3();
    }

    public final void Q1(int i, View view) {
        boolean z;
        gv5 K = gv5.K(this, view);
        K.Z(this.a.Y0(view, false));
        K.w = false;
        if (this.w2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232111, sc6.M0(2131751724, null), new b76(this, (byte) 4), z);
        K.b(2131232124, sc6.M0(2131751292, null), new b76(this, (byte) 5), false);
        K.b(2131232116, sc6.M0(2131746040, null), new vf7(this, i, (byte) 9), true);
        K.c0();
    }

    public final void Q2(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e1));
        if (X1 != null) {
            if (this.s2 && !ce7.K2(X1)) {
                if (this.k1 && !z) {
                    getMessagesController().t5(new b76(this, (byte) 25), this.e1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.F2;
                if (this.E2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ij.r(this, false, chat, X1, z2, true, false, true, new bs8(this, X1));
            } else if (this.k1) {
                getMessagesController().t5(null, this.e1);
                if (e31.a(this)) {
                    e31.d(this, false).j();
                }
            } else if (this.l1) {
                ij.g0(this, this.e1, X1, null, this.E2, false, null, new bf1(this, (byte) 5), this.A0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = sc6.M0(2131753677, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.a0("AreYouSureBlockContact2", null, 2131754104, uv2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(sc6.M0(2131753678, null), new hr8(this, (byte) 9));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, this.A0);
                }
            }
        }
    }

    public final void Q3() {
        float min = Math.min(this.d2, 0.25f) / 0.25f;
        boolean z = this.q1;
        qw8 qw8Var = this.u0;
        float f = 1.0f;
        if (z) {
            qw8Var.setAlpha(1.0f - min);
            this.u0.setBlurIntensity(0.0f);
            int i = 0;
            this.u0.setGooeyEnabled(false);
            qw8 qw8Var2 = this.u0;
            if (this.d2 >= 1.0f) {
                i = 8;
            }
            qw8Var2.setVisibility(i);
        } else {
            qw8Var.setHideProgress(this.d2);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null && this.J1 != 2) {
            float f2 = this.d2;
            if (f2 > 0.0f) {
                f = gl.S1(1.0f, 0.0f, gl.y1(f2, 0.0f, 0.5f));
            }
            qs8Var.setAlpha(f);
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
                String M0 = sc6.M0(2131751724, null);
                String M02 = sc6.M0(2131743839, null);
                if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.P3) {
                        str = rv7.i0(this.currentAccount, f, userFull.business_work_hours);
                        M0 = sc6.M0(2131746384, null);
                        M02 = sc6.M0(2131752734, null);
                    } else if (i == this.Q3) {
                        str = userFull.business_location.address;
                        M0 = sc6.M0(2131746379, null);
                        M02 = sc6.M0(2131752666, null);
                    } else if (i == this.M3) {
                        str = cec.p(f);
                        if (str != null) {
                            str = "@".concat(str);
                        }
                        M0 = sc6.M0(2131746397, null);
                        M02 = sc6.M0(2131743312, null);
                    } else if (i == this.H3) {
                        str = f.phone;
                        M02 = sc6.M0(2131747014, null);
                    } else if (i == this.V2) {
                        str = UserInfoActivity.b0(this.w2.birthday);
                        M02 = sc6.M0(2131753701, null);
                    } else {
                        str = null;
                    }
                } else {
                    str = userFull.about;
                    if (i == this.X2) {
                        M02 = sc6.M0(2131753706, null);
                    }
                }
                gv5 K = gv5.K(this, view);
                K.Z(this.a.Y0(view, false));
                K.w = false;
                K.i = (byte) 3;
                if (i == this.Q3 && (tL_businessLocation = userFull.business_location) != null) {
                    if (tL_businessLocation.geo_point != null) {
                        K.b(2131232428, sc6.M0(2131746375, null), new b76(this, (byte) 6), false);
                    }
                    K.b(2131232221, sc6.M0(2131746377, null), new b76(this, (byte) 8), false);
                }
                if (str != null) {
                    K.b(2131232111, M0, new a88(this, str, M02, (byte) 11), false);
                }
                if (i == this.P3) {
                    K.b(2131232124, sc6.M0(2131746383, null), new b76(this, (byte) 9), false);
                    K.b(2131232116, sc6.M0(2131746382, null), new Runnable(this) {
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
                                    String M03 = sc6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131752736, null);
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void w(hd hdVar2, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131752668, null);
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.Q3) {
                    K.b(2131232124, sc6.M0(2131746378, null), new b76(this, (byte) 10), false);
                    K.b(2131232116, sc6.M0(2131746376, null), new Runnable(this) {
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
                                    String M03 = sc6.M0(2131752735, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M03;
                                    hdVar.U = sc6.M0(2131752736, null);
                                    alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.Z6;
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                    String M04 = sc6.M0(2131752667, null);
                                    hd hdVar2 = alertDialog$Builder2.a;
                                    hdVar2.S = M04;
                                    hdVar2.U = sc6.M0(2131752668, null);
                                    alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() {
                                        @Override
                                        public final void w(hd hdVar22, int i3) {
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
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinessworkhours, new sr8(profileActivity2, (byte) 0));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                                default:
                                                    RectF rectF3 = ProfileActivity.Z6;
                                                    TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                                                    userFull3.business_location = null;
                                                    userFull3.flags2 &= -3;
                                                    profileActivity2.getConnectionsManager().sendRequest(updatebusinesslocation, new sr8(profileActivity2, (byte) 3));
                                                    profileActivity2.e4();
                                                    profileActivity2.d.s(i4);
                                                    profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                    return;
                                            }
                                        }
                                    });
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    profileActivity.showDialog(hdVar2);
                                    return;
                            }
                        }
                    }, true);
                } else if (i == this.M3) {
                    K.b(2131232124, sc6.M0(2131746339, null), new b76(this, (byte) 11), false);
                } else if (i != this.L3 && i != this.K3 && i != this.X2) {
                    if (i == this.H3) {
                        K.b(2131231901, sc6.M0(2131746365, null), new b76(this, (byte) 13), false);
                    } else if (i == this.V2) {
                        K.b(2131232124, sc6.M0(2131746444, null), new Runnable(this) {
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
                                        profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = sc6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M03;
                                        hdVar.U = sc6.M0(2131753703, null);
                                        alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar2, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = sc6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = sc6.M0(2131746402, null);
                                        alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, false);
                        K.b(2131232116, sc6.M0(2131746040, null), new Runnable(this) {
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
                                        profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M03 = sc6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M03;
                                        hdVar.U = sc6.M0(2131753703, null);
                                        alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = sc6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = sc6.M0(2131746402, null);
                                        alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i == this.R2) {
                        TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(userFull.personal_channel_id));
                        if (M03 != null && fd2.K(M03, false) != null) {
                            K.b(2131232111, sc6.M0(2131746400, null), new wp8(this, M03, (byte) 6), false);
                        }
                        K.b(2131232124, sc6.M0(2131746403, null), new b76(this, (byte) 7), false);
                        K.b(2131232116, sc6.M0(2131746040, null), new Runnable(this) {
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
                                        profileActivity.showDialog((nx0) ij.l(profileActivity.getParentActivity(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), userFull2.birthday, new s45(profileActivity, userFull2, (byte) 20), new b76(profileActivity, (byte) 14), false, false, profileActivity.A0).b);
                                        return;
                                    case 1:
                                        RectF rectF2 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M032 = sc6.M0(2131753702, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M032;
                                        hdVar.U = sc6.M0(2131753703, null);
                                        alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar);
                                        return;
                                    default:
                                        RectF rectF3 = ProfileActivity.Z6;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                                        String M04 = sc6.M0(2131746401, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M04;
                                        hdVar2.U = sc6.M0(2131746402, null);
                                        alertDialog$Builder2.j(sc6.M0(2131746040, null), new ed() {
                                            @Override
                                            public final void w(hd hdVar22, int i2) {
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
                                                        profileActivity2.getConnectionsManager().sendRequest(updatepersonalchannel, new sr8(profileActivity2, (byte) 1));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                    default:
                                                        RectF rectF4 = ProfileActivity.Z6;
                                                        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                                                        userFull3.birthday = null;
                                                        userFull3.flags2 &= -33;
                                                        profileActivity2.getMessagesController().j2();
                                                        profileActivity2.getConnectionsManager().sendRequest(updatebirthday, new sr8(profileActivity2, (byte) 2));
                                                        profileActivity2.Y3(false, false);
                                                        profileActivity2.getMessagesStorage().l2(userFull3, false);
                                                        return;
                                                }
                                            }
                                        });
                                        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        profileActivity.showDialog(hdVar2);
                                        return;
                                }
                            }
                        }, true);
                    }
                } else {
                    K.b(2131232124, sc6.M0(2131746396, null), new b76(this, (byte) 12), false);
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
                pnc.m(X1, z, z2, getParentActivity(), this.w2, getAccountInstance());
            }
        } else if (this.f1 != 0) {
            dd2 g1 = getMessagesController().g1(this.f1, false, null);
            TLRPC.Chat chat = this.F2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    cx5.E0(getParentActivity(), -chat.id, accountInstance, new n68(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            pnc.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void R3() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float C1 = 1.0f - ((1.0f - C1()) * this.simpleActionBar.getActionModeFactor());
            st stVar = this.Z;
            if (stVar != null && this.R1 != C1) {
                this.R1 = C1;
                stVar.invalidate();
            }
        }
    }

    public final boolean S1() {
        na9 na9Var;
        View view;
        if ((this.J0 || (!gl.P1() && !this.o2)) && this.f0.getImageReceiver().E() && !gl.B1()) {
            this.G0 = true;
            this.p2 = true;
            int i = 0;
            while (true) {
                na9Var = null;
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
                es8 es8Var = this.a;
                View G = es8Var.G(view);
                if (G != null) {
                    na9Var = es8Var.U(G);
                }
                if (na9Var != null) {
                    Integer num = (Integer) this.Z1.get(Integer.valueOf(na9Var.b()));
                    if (num != null) {
                        this.P1 = true;
                        this.a.z0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), t43.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void S2() {
        TLRPC.UserFull userFull = this.w2;
        if (userFull != null && cec.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                b00.v(sc6.a0(null, null, 2131743389, fg3.s(a())), e31.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.F2 != null) {
            lh5.h.a();
        }
        showDialog(new vy4(getParentActivity(), this.currentAccount, a(), null, null));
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
                a = bwe.a(1.0f - (this.Q1 / W1), 0.0f, 1.0f);
            } else {
                a = bwe.a((this.d2 - 0.6f) / 0.4f, 0.0f, 1.0f);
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
            ps1 ps1Var = this.f;
            if (ps1Var != null) {
                ps1Var.setTextColor(this.J5);
            }
            ps8 ps8Var = this.r;
            if (ps8Var != null) {
                ps8Var.setTextColor(this.K5);
            }
            L3();
            if (z3) {
                ep7.e().k(ep7.u4, Boolean.TRUE);
            }
            ou8 ou8Var = this.d1;
            if (ou8Var != null) {
                ou8Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        V3();
        U3();
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 5));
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
        getMessagesController().k(this.F2.id, getUserConfig().f(), null, this, true, new zs6(this, z, zArr, (byte) 15), new zf(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        ep7.e().k(ep7.L4, new Object[0]);
    }

    public final void T3() {
        mt8 mt8Var = this.O;
        if (mt8Var != null && this.b6 != 0) {
            int topPanelShift = mt8Var.getTopPanelShift();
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
    public final void U() {
        int i;
        String str;
        int size;
        int i2;
        mt8 mt8Var = this.O;
        if (mt8Var != null && this.r != null) {
            int closestTab = mt8Var.getClosestTab();
            int[] iArr = this.R.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        w3(sc6.M0(2131745129, null));
                    } else {
                        w3(sc6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.O.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.O.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        w3(sc6.G(i2, "Photos", new Object[0]) + ", " + sc6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    w3(sc6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    w3(sc6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    w3(sc6.M0(2131750783, null));
                } else {
                    w3(sc6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    w3(sc6.M0(2131743167, null));
                } else {
                    w3(sc6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    w3(sc6.M0(2131745131, null));
                } else {
                    w3(sc6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    w3(sc6.M0(2131748065, null));
                } else {
                    w3(sc6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    w3(sc6.M0(2131754875, null));
                } else {
                    w3(sc6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                w3(sc6.G(this.w2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                w3(this.r.getText());
            } else if (closestTab != 8 && !sla.t0(closestTab)) {
                if (closestTab == 13) {
                    w3(this.O.O(true));
                } else if (closestTab == 9) {
                    w3(sc6.G(this.O.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    ed7 L0 = ce7.s1(this.currentAccount).L0(a());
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
                    w3(sc6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    wv9 F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            vv9 vv9Var = (vv9) arrayList.get(i10);
                            if (vv9Var.a == a) {
                                i = vv9Var.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    w3(sc6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    pia piaVar = this.O.b0;
                    if (piaVar != null) {
                        i3 = piaVar.getGiftsCount();
                    }
                    w3(sc6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        w3(sc6.M0(2131745123, null));
                    } else {
                        w3(sc6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.s2;
                mt8 mt8Var2 = this.O;
                if (z) {
                    w3(mt8Var2.O(false));
                } else if (mt8Var2.W(closestTab) > 0) {
                    w3(sc6.G(this.O.W(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    w3(sc6.M0(2131746344, null));
                }
            }
        }
    }

    public final boolean U1() {
        vl5 vl5Var;
        if (this.J1 != 0 && (vl5Var = this.parentLayout) != null && vl5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof cv1)) {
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
            mt8 mt8Var = this.O;
            int i = 0;
            if (mt8Var != null && mt8Var.getParent() == this.a && this.O.isAttachedToWindow()) {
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

    public final void V1() {
        if (this.a == null) {
            return;
        }
        float v = dp1.v(((FrameLayout.LayoutParams) this.Y.getLayoutParams()).width, this.c2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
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
                        str = String.format("%s https://" + getMessagesController().N2 + "/%s", this.w2.about, cec.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().N2 + "/%s", cec.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.v2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().N2 + "/%s", this.v2.about, fd2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().N2 + "/%s", fd2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, sc6.M0(2131752955, null)), 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void V3() {
        if (this.simpleActionBar != null && this.M5 != null) {
            wu8 wu8Var = this.O5;
            if (wu8Var != null) {
                float e2 = e2();
                if (wu8Var.l != e2) {
                    wu8Var.l = e2;
                    wu8Var.a();
                }
            }
            int f = en2.f(e2(), this.I5, pqb.v0(pqb.G6, this.A0));
            if (this.L5 != f) {
                this.L5 = f;
                vna vnaVar = this.simpleActionBar;
                vnaVar.s0 = true;
                vnaVar.m0 = f;
                vnaVar.updateColors();
            }
            int Q1 = this.N5.Q1();
            if (this.Q5 != Q1) {
                this.Q5 = Q1;
                this.simpleActionBar.M();
            }
        }
    }

    @Override
    public final boolean W() {
        return this.A1;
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
            presentFragment(new z19(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.V2) {
            if (this.e1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (cec.c(this.w2)) {
                b00.v(sc6.a0(null, null, 2131743389, fg3.s(this.e1)), e31.b0(this), 2131624012, 36);
            } else {
                showDialog(new vy4(getParentActivity(), this.currentAccount, this.e1, null, null));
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
        mt8 mt8Var;
        if (this.T0 != null) {
            boolean z8 = false;
            if (!this.X5 && ((mt8Var = this.O) == null || !mt8Var.o0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.q2;
            doa doaVar = this.Q0;
            if (z2 && !z9 && this.M0) {
                z3 = true;
            } else {
                z3 = false;
            }
            u3(doaVar, z3, z);
            doa doaVar2 = this.R0;
            if (z2 && !z9 && this.N0) {
                z4 = true;
            } else {
                z4 = false;
            }
            u3(doaVar2, z4, z);
            doa doaVar3 = this.S0;
            if (z2 && this.O0) {
                z5 = true;
            } else {
                z5 = false;
            }
            u3(doaVar3, z5, z);
            mt8 mt8Var2 = this.O;
            if (mt8Var2 != null && mt8Var2.J != null && mt8Var2.f0(mt8Var2.getClosestTab()) && !this.O.o0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            doa doaVar4 = this.T0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            u3(doaVar4, z2, z7);
            mt8 mt8Var3 = this.O;
            if (mt8Var3 != null) {
                boolean z10 = this.X5;
                if (z && !z6) {
                    z8 = true;
                }
                if (mt8Var3.q2 != z10) {
                    mt8Var3.q2 = z10;
                    mt8Var3.B(z, z8);
                }
            }
        }
    }

    public final int X1(ImageReceiver imageReceiver) {
        if (imageReceiver.t() instanceof zfc) {
            return ((zfc) imageReceiver.t()).a.a();
        }
        return gl.p(this.f0.getImageReceiver().n());
    }

    public final void X2() {
        boolean z;
        j49 j49Var;
        if (this.e1 != 0) {
            if (this.r0 != null) {
                TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = pdc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    yo5 yo5Var = this.r0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yo5Var.n(z, new b76(this, (byte) 24), new gn8(this, (byte) 2), 0);
                    this.V.H(0);
                    this.V.K(43);
                    this.W.H(0);
                    this.W.K(43);
                    gr8 gr8Var = this.a0;
                    if (gr8Var != null) {
                        dr8 i = gr8.i(14, gr8Var.a);
                        if (i != null && (j49Var = i.k) != null) {
                            j49Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    hnb hnbVar = this.N2;
                    if (hnbVar != null) {
                        hnbVar.getImageView().d();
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
            if (cec.p(X1) != null) {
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
            a8Var2.setText(sc6.M0(i2, null));
            a8 a8Var3 = this.W0;
            if (cec.p(X1) == null) {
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
        Bundle l = ks2.l("addToGroup", true);
        l.putLong("chatId", this.F2.id);
        pd5 pd5Var = new pd5(l);
        TLRPC.ChatFull chatFull = this.v2;
        pd5Var.J = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            ej6 ej6Var = new ej6();
            for (int i = 0; i < this.v2.participants.participants.size(); i++) {
                ej6Var.k(this.v2.participants.participants.get(i).user_id, null);
            }
            pd5Var.K = ej6Var;
        }
        pd5Var.y = new hr8(this, (byte) 8);
        presentFragment(pd5Var);
    }

    public final void Y3(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                b4(false);
            }
            e4();
        } else if (!z2 && this.a.isInLayout()) {
            es8 es8Var = this.a;
            if (!es8Var.H) {
                return;
            }
            es8Var.post(new q58((byte) 2, this, z));
        } else {
            pt8 pt8Var = new pt8(this);
            pt8Var.a = this.O2;
            pt8Var.e(pt8Var.b);
            ArrayList arrayList = pt8Var.d;
            arrayList.clear();
            ArrayList arrayList2 = pt8Var.e;
            arrayList2.clear();
            arrayList.addAll(this.U4);
            arrayList2.addAll(this.V4);
            pt8Var.f = this.x4;
            pt8Var.g = this.y4;
            if (z) {
                b4(false);
            }
            i3();
            e4();
            pt8Var.e(pt8Var.c);
            try {
                zz7.a(pt8Var, true).c(this.d);
            } catch (Exception e) {
                yc4.g(e, true);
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
        ej6 ej6Var;
        final int i;
        if (!this.B1 && (ej6Var = this.C1) != null && this.v2 != null) {
            this.B1 = true;
            int i2 = 0;
            if (ej6Var.m() != 0 && z) {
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
                    gl.e3(new kr8(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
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
                    ep7 notificationCenter = getNotificationCenter();
                    int i = ep7.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                cv1 cv1Var = new cv1(bundle);
                ot6 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.z0;
                mediaDataController.p1();
                cv1Var.Z9 = document;
                cv1Var.aa = false;
                presentFragment(cv1Var, z);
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
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.K6));
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.li));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.h8));
        hashSet.add(Integer.valueOf(pqb.si));
        hashSet.add(Integer.valueOf(pqb.mi));
        hashSet.add(Integer.valueOf(pqb.gd));
        hashSet.add(Integer.valueOf(pqb.f8));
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
                presentFragment(new cv1(bundle));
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
                i2 = me4.g(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = me4.g(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.D2, Comparator$EL.reversed(Comparator$CC.comparingInt(new mn1(arrayList, (byte) 1))));
        } catch (Exception e) {
            yc4.g(e, true);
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
                et8 et8Var = new et8(3, (byte) 0);
                et8Var.setResourceProvider(this.A0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.w2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                et8Var.V0 = false;
                et8Var.F0(new y57(pdc.t0, tL_message, false, false));
                presentFragment(et8Var);
                return;
            }
            boolean z2 = g11.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.w2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void c4() {
        CharSequence charSequence;
        ps8 ps8Var = this.r;
        if (ps8Var != null) {
            if ((!this.X5 || (charSequence = this.c6) == null) && (!this.A6 || (charSequence = this.z6) == null)) {
                charSequence = this.y6;
            }
            if (ps8Var.o(charSequence, !this.G1) && this.fragmentView != null) {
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
    public final l99 d() {
        return this.a;
    }

    public final int d2() {
        if (W1() == 0) {
            return gl.M(168.0f);
        }
        return gl.M(152.0f);
    }

    public final void d3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        ys8 ys8Var = new ys8(this, user.id, this.f1, tL_chatAdminRights, this.F2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        ys8Var.Y0 = new zs8(this, i, chatParticipant, z, zArr);
        presentFragment(ys8Var);
    }

    public final void d4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.d4(boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        cu8 cu8Var;
        boolean z;
        vl5 vl5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        es8 es8Var;
        es8 es8Var2;
        v89 v89Var;
        if (i != ep7.E5 && i != ep7.r3) {
            boolean z3 = true;
            int i3 = 0;
            r3 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = ce7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.e1 != 0) {
                    if (objArr3 != null) {
                        d4(true);
                    }
                    if ((intValue & 1024) != 0 && (es8Var2 = this.a) != null && (v89Var = (v89) es8Var2.M(this.H3, false)) != null) {
                        this.d.t(v89Var, this.H3);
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
                    if (objArr3 != null && (es8Var = this.a) != null) {
                        int childCount = es8Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof mdc) {
                                ((mdc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == ep7.g1) {
                Long l = (Long) objArr[0];
                if (this.v2 != null && (chat = this.F2) != null && chat.id == l.longValue()) {
                    this.v2.online_count = ((Integer) objArr[1]).intValue();
                    b4(true);
                    d4(false);
                }
            } else if (i != ep7.N && i != ep7.b1) {
                if (i == ep7.a0) {
                    if (this.j1) {
                        gl.d3(new wp8(this, objArr, (byte) 10));
                    }
                } else if (i == ep7.Y) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.E2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.E2 = encryptedChat;
                        Y3(false, false);
                        l34 l34Var = this.Y1;
                        if (l34Var != null) {
                            l34Var.i();
                        }
                    }
                } else if (i == ep7.g0) {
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
                } else if (i == ep7.w2) {
                    Long l2 = (Long) objArr[0];
                    if (this.F2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.F2;
                        if (longValue == chat2.id && fd2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = ce7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.v2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.v2 = N0;
                            }
                            mt8 mt8Var = this.O;
                            if (mt8Var != null) {
                                mt8Var.setChatInfo(this.v2);
                            }
                            TLRPC.ChatFull chatFull5 = this.v2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.p1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    K1(false);
                                }
                            }
                            qs8 qs8Var = this.v0;
                            if (qs8Var != null && (chatFull3 = this.v2) != null) {
                                qs8Var.setStories(chatFull3.stories);
                            }
                            mw8 mw8Var = this.w0;
                            if (mw8Var != null) {
                                mw8Var.a();
                            }
                            ns8 ns8Var = this.f0;
                            if (ns8Var != null) {
                                ns8Var.setHasStories(M2());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = g11.a;
                                z3 = (getMessagesController().N3() || (chatFull2 = this.v2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.T0.Q(38, z3);
                                gr8 gr8Var = this.a0;
                                if (gr8Var != null) {
                                    gr8Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == ep7.T) {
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
                        os8 os8Var = this.o0;
                        if (os8Var != null && !this.q1) {
                            os8Var.setChatInfo(this.v2);
                        }
                        Y3(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                        if (M0 != null) {
                            this.F2 = M0;
                            K1(true);
                        }
                        l34 l34Var2 = this.Y1;
                        if (l34Var2 != null) {
                            l34Var2.i();
                        }
                        if (this.F2.megagroup && (objArr2 != null || !booleanValue)) {
                            Z1(true);
                        }
                        H3();
                        j4();
                        qs8 qs8Var2 = this.v0;
                        if (qs8Var2 != null && (chatFull = this.v2) != null) {
                            qs8Var2.setStories(chatFull.stories);
                        }
                        mw8 mw8Var2 = this.w0;
                        if (mw8Var2 != null) {
                            mw8Var2.a();
                        }
                        ns8 ns8Var2 = this.f0;
                        if (ns8Var2 != null) {
                            ns8Var2.setHasStories(M2());
                        }
                        mt8 mt8Var2 = this.O;
                        if (mt8Var2 != null) {
                            mt8Var2.setChatInfo(this.v2);
                        }
                    }
                } else if (i == ep7.s) {
                    removeSelfFromStack(true);
                } else if (i == ep7.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (vl5Var = this.parentLayout) != null && vl5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == ep7.D0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.e1) {
                        this.G2 = botInfo;
                        Y3(false, false);
                    }
                } else if (i == ep7.E0) {
                    if (((Long) objArr[0]).longValue() == this.e1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.w2 = userFull;
                        xxa xxaVar = this.T;
                        if (xxaVar != null) {
                            xxaVar.set(userFull.stars_rating);
                        }
                        qs8 qs8Var3 = this.v0;
                        if (qs8Var3 != null) {
                            qs8Var3.setStories(this.w2.stories);
                        }
                        mw8 mw8Var3 = this.w0;
                        if (mw8Var3 != null) {
                            mw8Var3.a();
                        }
                        ns8 ns8Var3 = this.f0;
                        if (ns8Var3 != null) {
                            ns8Var3.setHasStories(M2());
                        }
                        mt8 mt8Var3 = this.O;
                        if (mt8Var3 != null) {
                            mt8Var3.setUserInfo(this.w2);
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
                            mt8 mt8Var4 = this.O;
                            if (mt8Var4 != null) {
                                mt8Var4.setCommonGroupsCount(this.w2.common_chats_count);
                                U();
                                kla klaVar = this.R;
                                if (klaVar == null || klaVar.E) {
                                    resumeDelayedFragmentAnimation();
                                    N2(true);
                                }
                            }
                        }
                        H3();
                        j4();
                        if (this.x2 == null && !r2()) {
                            zu8 zu8Var = new zu8(this.currentAccount);
                            this.x2 = zu8Var;
                            b76 b76Var = new b76(this, (byte) 17);
                            if (zu8Var.c) {
                                b76Var.run();
                            } else {
                                zu8Var.h.add(b76Var);
                            }
                            this.x2.b(this.w2);
                        }
                        if (!r2()) {
                            qu8 qu8Var = this.z2;
                            qu8 c = qu8.c(this.currentAccount, this.w2, qu8Var);
                            this.z2 = c;
                            if (c != qu8Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.y2 = z;
                            if (c != null) {
                                b76 b76Var2 = new b76(this, (byte) 18);
                                if (c.b) {
                                    b76Var2.run();
                                } else {
                                    c.h.add(b76Var2);
                                }
                            }
                        }
                        if (this.T0 != null) {
                            boolean n2 = n2();
                            doa doaVar = this.T0;
                            if (n2) {
                                doaVar.S(44);
                            } else {
                                doaVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.w2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.T0.Q(46, z4);
                            this.T0.Q(47, !z4);
                        }
                    }
                } else if (i != ep7.k0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                y57 y57Var = (y57) arrayList.get(i7);
                                if (this.E2 != null) {
                                    TLRPC.MessageAction messageAction = y57Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (cu8Var = this.d) != null) {
                                        cu8Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == ep7.l4) {
                        es8 es8Var3 = this.a;
                        if (es8Var3 != null) {
                            es8Var3.k1();
                        }
                    } else if (i == ep7.A4) {
                        Y3(false, false);
                    } else if (i == ep7.s1) {
                        int i8 = this.d3;
                        int i9 = this.b3;
                        int i10 = this.Z2;
                        e4();
                        cu8 cu8Var2 = this.d;
                        if (cu8Var2 != null) {
                            if (i8 != this.d3 || i9 != this.b3 || i10 != this.Z2) {
                                cu8Var2.f();
                            }
                        }
                    } else if (i == ep7.t5) {
                        if (this.q1) {
                            d4(false);
                        }
                    } else if (i == ep7.D1) {
                        lu8 lu8Var = this.e;
                        if (lu8Var != null) {
                            lu8Var.c = lu8.H(this);
                            this.e.w.clear();
                            this.e.J();
                            lu8 lu8Var2 = this.e;
                            lu8Var2.I(lu8Var2.E);
                        }
                    } else if (i == ep7.c0) {
                        d4(false);
                    } else if (i != ep7.y5 && i != ep7.I5) {
                        if (i == ep7.k3) {
                            doa doaVar2 = this.T0;
                            if (doaVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                doaVar2.Q(20, z3);
                            }
                            K3();
                        } else if (i == ep7.i5) {
                            K3();
                        } else if (i == ep7.A3) {
                            Y3(false, false);
                        } else if (i == ep7.E3) {
                            Y3(false, false);
                        } else if (i == ep7.F3) {
                            Y3(false, false);
                        } else if (i == ep7.y1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                vl5 vl5Var2 = this.parentLayout;
                                if (vl5Var2 != null && vl5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == ep7.h3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.N4 < 0 && longValue3 == a()) {
                                e4();
                                U();
                                cu8 cu8Var3 = this.d;
                                if (cu8Var3 != null) {
                                    cu8Var3.f();
                                }
                            }
                        } else if (i == ep7.I3) {
                            if (((Long) objArr[0]).longValue() == a() && !r2()) {
                                if (this.N4 < 0) {
                                    e4();
                                    U();
                                    cu8 cu8Var4 = this.d;
                                    if (cu8Var4 != null) {
                                        cu8Var4.f();
                                    }
                                    gl.d3(new b76(this, (byte) 19));
                                    return;
                                }
                                mt8 mt8Var5 = this.O;
                                if (mt8Var5 != null) {
                                    mt8Var5.N1(true);
                                }
                            }
                        } else if (i == ep7.Y3) {
                            if (((Long) objArr[0]).longValue() == a() && this.e1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.e1);
                                if (Y1 != null) {
                                    this.w2 = Y1;
                                }
                                e4();
                                U();
                                es8 es8Var4 = this.a;
                                if (es8Var4 != null && es8Var4.e0()) {
                                    this.a.post(new b76(this, (byte) 20));
                                    return;
                                }
                                cu8 cu8Var5 = this.d;
                                if (cu8Var5 != null) {
                                    cu8Var5.f();
                                }
                            }
                        } else if (i == ep7.Z3) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.F2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                ej6 ej6Var = this.C1;
                                if (ej6Var != null && (chatParticipant = (TLRPC.ChatParticipant) ej6Var.f(longValue5)) != null) {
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
                        ns8 ns8Var4 = this.f0;
                        if (ns8Var4 != null) {
                            ns8Var4.setHasStories(M2());
                            this.f0.setRoundRadiusForExpand((int) gl.S1(l2(), 0.0f, this.l2));
                        }
                        qs8 qs8Var4 = this.v0;
                        if (qs8Var4 != null) {
                            TLRPC.UserFull userFull3 = this.w2;
                            if (userFull3 != null) {
                                qs8Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.v2;
                            if (chatFull8 != null) {
                                qs8Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                K1(true);
            }
        } else if (fd2.R(ce7.s1(this.currentAccount).M0(Long.valueOf(this.f1)))) {
            getMessagesController().O1().j(a(), new bm0((byte) 22), false, this.A0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        yo5 yo5Var = this.r0;
        if (yo5Var != null && yo5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        yo5 yo5Var = this.r0;
        if ((yo5Var == null || dialog != yo5Var.c) && super.dismissDialogOnPause(dialog)) {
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
        return this.F2;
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
                if (eVar instanceof cv1) {
                    finishFragment();
                    ((cv1) eVar).a0.L1(null, str, false, false);
                }
            }
        } else {
            dk3 dk3Var = new dk3(null);
            dk3Var.p2 = str;
            presentFragment(dk3Var);
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.e4():void");
    }

    @Override
    public final boolean f() {
        return true;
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
        xxa xxaVar = this.T;
        if (xxaVar != null) {
            f4 = xxaVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (k2() + this.u5) * l) + me4.A(1.0f, l, f2 * f4, f);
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
        l99 l99Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        l99Var.setVisibility(i2);
        FrameLayout searchContainer = this.U0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.setActive(!z);
        }
        this.actionBar.C(z);
        this.Y.setVisibility(i);
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        doa doaVar = this.T0;
        if (doaVar != null) {
            doaVar.setAlpha(1.0f);
            this.T0.setVisibility(i);
        }
        this.U0.setVisibility(i);
        this.f0.setAlpha(1.0f);
        this.Y.setAlpha(1.0f);
        qs8 qs8Var2 = this.v0;
        if (qs8Var2 != null) {
            qs8Var2.setAlpha(1.0f);
        }
        mw8 mw8Var2 = this.w0;
        if (mw8Var2 != null) {
            mw8Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        ps8 ps8Var = this.r;
        if (this.X5) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        ps8Var.setAlpha(f);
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
                    if (fd2.T(this.F2)) {
                        channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        str = channelParticipant.rank;
                        z8 = channelParticipant instanceof TLRPC.TL_channelParticipantCreator;
                        if (!z8 && !(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        z4 = z3;
                        z5 = true;
                        getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                        z10 = fd2.w(4, this.F2);
                        if (fd2.w(25, this.F2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && fd2.h(this.F2)) {
                            z11 = true;
                        }
                        if (fd2.w(2, this.F2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        chat = this.F2;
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!fd2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.F2;
                        z10 = chat3.creator;
                        if ((fd2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && fd2.h(this.F2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.F2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!fd2.h(chat) && (!z7 || !fd2.w(25, this.F2))) {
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
                        ir8 ir8Var = new ir8(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof l99) {
                            drawable = ((l99) view.getParent()).Y0(view, false);
                        } else {
                            drawable = null;
                        }
                        gv5 K = gv5.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232121, sc6.M0(2131745321, null), new jr8(this, X1, (byte) 0), !z4);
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
                        K.l(i4, sc6.M0(i2, null), new qz6(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751261;
                        } else {
                            i3 = 2131745267;
                        }
                        K.l(2131232057, sc6.M0(i3, null), new om8(ir8Var, (byte) 6), z10);
                        K.l(2131232284, sc6.M0(2131752513, null), new xq7(this, channelParticipant2, chatParticipant, X1, ir8Var, (byte) 10), z12);
                        K.m(2131232336, new wp8(this, chatParticipant, (byte) 4), sc6.M0(2131748801, null), z13, true);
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
        return me4.A(1.0f, l, f3, f);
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
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final kqb getResourceProvider() {
        return this.A0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.A0 != null) {
            return null;
        }
        t00 t00Var = new t00(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            arrayList.addAll(mt8Var.getThemeDescriptions());
        }
        arrayList.add(new prb(this.d1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb(this.f0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (orb) null, pqb.d8));
        arrayList.add(new prb(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ni));
        arrayList.add(new prb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.oi));
        arrayList.add(new prb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.pi));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.x6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.o6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.u6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.v6));
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"detailTextView"}, (Drawable[]) null, (orb) null, pqb.z6));
        int i = pqb.Ji;
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.Fi;
        arrayList.add(new prb(this.a, 131072, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i2));
        int i3 = pqb.Hi;
        arrayList.add(new prb(this.a, 196608, new Class[]{tea.class}, new String[]{"yesButton"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.a, 0, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.a, 131072, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.a, 196608, new Class[]{tea.class}, new String[]{"noButton"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.a, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.a, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, t00Var, pqb.n6));
        boolean z = this.X5;
        ps1 ps1Var = this.f;
        Drawable drawable = this.I;
        if (z) {
            arrayList.add(new prb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (orb) null, pqb.Fj));
            arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (orb) null, pqb.d6));
            return arrayList;
        }
        arrayList.add(new prb(ps1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (orb) null, pqb.ri));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (orb) null, pqb.qi));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return pqb.v0(i, this.A0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        kqb kqbVar = this.A0;
        if (kqbVar != null) {
            drawable = kqbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    public final n43 h2() {
        n43 n43Var = this.K;
        if (n43Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232315).mutate();
            this.E = mutate;
            mutate.setColorFilter(pqb.v0(pqb.qi, this.A0), PorterDuff.Mode.MULTIPLY);
            n43 n43Var2 = new n43(this.E, getParentActivity().getDrawable(2131232318).mutate());
            this.K = n43Var2;
            return n43Var2;
        }
        return n43Var;
    }

    public final void h3(float f, float f2) {
        float S1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.Q1 - c2()) / ((this.a.getMeasuredWidth() - f2) - d2())));
        if (this.Q1 < c2() && max < 0.33f) {
            S1 = b00.z(f, 72.0f, 24.0f, 42.0f);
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
        float O = ((gl.O(8.0f) + (gl.M(42.0f) * S1)) * f) + ((float) Math.floor(translationY + (ck9.v(f, 1.0f, currentActionBarHeight, i) - (gl.p * 21.0f))));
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
            qs8 qs8Var = this.v0;
            boolean z3 = false;
            if (qs8Var != null) {
                float z4 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - qs8Var.g0) <= 0.1f && Math.abs(menuPillLeft - qs8Var.h0) <= 0.1f && Math.abs(z4 - qs8Var.i0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                qs8Var.g0 = right;
                qs8Var.h0 = menuPillLeft;
                if (z) {
                    qs8Var.n0.e(true, menuPillLeft);
                }
                qs8Var.i0 = z4;
                if (z2) {
                    qs8Var.invalidate();
                }
            }
            mw8 mw8Var = this.w0;
            if (mw8Var != null) {
                float z5 = dp1.z(this.actionBar.getHeight(), f, 2.0f, f);
                int d2 = d2();
                if (Math.abs(right - mw8Var.r) > 0.1f || Math.abs(menuPillLeft - mw8Var.s) > 0.1f || Math.abs(z5 - mw8Var.w) > 0.1f) {
                    z3 = true;
                }
                mw8Var.r = right;
                mw8Var.s = menuPillLeft;
                if (z) {
                    mw8Var.E.e(true, menuPillLeft);
                }
                mw8Var.w = z5;
                mw8Var.y = d2 + z5;
                if (z3) {
                    mw8Var.invalidate();
                }
            }
        }
    }

    public final float i2(int i) {
        View subtitleTextView;
        qoa qoaVar;
        nz1 nz1Var = this.m5;
        if (nz1Var != null && !(nz1Var instanceof cv1) && nz1Var.p() != null) {
            l82 p = this.m5.p();
            if (i == 0) {
                subtitleTextView = p.getTitleTextView();
                qoaVar = this.f;
            } else {
                subtitleTextView = p.getSubtitleTextView();
                qoaVar = this.r;
            }
            float textSize = qoaVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof qoa) && textSize > 0.0f) {
                return ((qoa) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void i3() {
        es8 es8Var = this.a;
        if (es8Var != null && this.c != null && es8Var.getChildCount() > 0 && !this.t6) {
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
            vs8 vs8Var = this.U;
            if (vs8Var != null && (vs8Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.U.getForeground()).setColor(en2.o(pqb.v0(pqb.d6, this.A0), 100));
            }
            float f = this.W5;
            Drawable drawable = this.E;
            int[] iArr = this.Y6;
            if (drawable != null) {
                int S0 = gl.S0(f, 1.0f, pqb.v0(pqb.qi, this.A0), pqb.v0(pqb.Fj, this.A0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (S0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(S0, mode));
                }
                iArr[6] = S0;
            }
            Drawable drawable2 = this.U6;
            if (drawable2 != null) {
                int v0 = pqb.v0(pqb.V6, this.A0);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (v0 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v0, mode2));
                }
                iArr[3] = v0;
            }
            Drawable drawable3 = this.V6;
            if (drawable3 != null) {
                int v02 = pqb.v0(pqb.v8, this.A0);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (v02 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(v02, mode3));
                }
                iArr[4] = v02;
            }
            Drawable drawable4 = this.W6;
            if (drawable4 != null) {
                int v03 = pqb.v0(pqb.F8, this.A0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (v03 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(v03, mode4));
                }
                iArr[5] = v03;
            }
            fn2 fn2Var = this.X6;
            if (fn2Var != null) {
                fn2Var.y = pqb.v0(pqb.nk, this.A0);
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
            yc4.g(e, true);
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
            if (aVar != null && aVar.z()) {
                v0 = pqb.v0(pqb.w8, this.A0);
            } else if (!this.X5 && this.G5 <= 0.5f) {
                sd7 sd7Var = this.n6;
                if (sd7Var != null) {
                    v0 = sd7Var.d(pqb.I.o());
                } else {
                    v0 = pqb.v0(pqb.s8, this.A0);
                }
            } else {
                v0 = pqb.v0(pqb.d6, this.A0);
            }
            if (en2.h(v0) > 0.699999988079071d) {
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
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final float j2(float f, int i, View view) {
        View C;
        float left;
        int paddingLeft;
        nz1 nz1Var = this.m5;
        if (nz1Var != null && !(nz1Var instanceof cv1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            l82 p = this.m5.p();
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
                dk3 dk3Var = this.l5;
                if (dk3Var != null && dk3Var.getFragmentView() != null) {
                    C = this.l5.getFragmentView();
                } else {
                    C = this.m5.C();
                }
                RectF rectF = this.l6;
                if (plc.c(view2, C, rectF)) {
                    float f2 = rectF.left;
                    if (plc.c((View) view.getParent(), this.fragmentView, rectF)) {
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
                c66 c66Var = new c66(getParentActivity(), 2, 0.6f);
                c66Var.a = this.N4;
                c66Var.p = -this.a.getPaddingTop();
                this.c.v0(c66Var);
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
        if (this.E2 == null && (((userFull = this.w2) != null && userFull.ttl_period > 0) || (this.v2 != null && fd2.y(13, this.F2) && this.v2.ttl_period > 0))) {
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
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.setActive(!z);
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
        aVar.C(z2);
        int i2 = 8;
        if (this.V1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        doa doaVar = this.T0;
        if (doaVar != null) {
            doaVar.setVisibility(i);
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
        ofFloat.addListener(new dt8(this, z, (byte) 0));
        if (!z) {
            this.Y4 = true;
            i3();
            gl.V2(getParentActivity(), this.classGuid);
            this.P.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(t43.f);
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
        m49 m49Var = this.s;
        if (m49Var != null && m49Var.getVisibility() != 8) {
            m49 m49Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = gl.m;
            } else {
                i2 = 0;
            }
            m49Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.Q1) + this.U1) - gl.M(29.5f));
            if (i3 > 0 && !this.X1 && !this.s1 && (this.r0 == null || this.P2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.f1 != 0) {
                if (fd2.T(this.F2) && !this.F2.megagroup && (chatFull = this.v2) != null && chatFull.linked_chat_id != 0 && (this.E3 != -1 || this.F3 != -1)) {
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
                    m49 m49Var3 = this.s;
                    if (z3) {
                        m49Var3.setTag(null);
                    } else {
                        m49Var3.setTag(0);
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
                        this.w.addListener(new rs8(this, (byte) 3));
                        this.w.start();
                    } else {
                        m49 m49Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        m49Var4.setScaleX(f);
                        m49 m49Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        m49Var5.setScaleY(f2);
                        m49 m49Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        m49Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            float measuredWidth = this.Z.getMeasuredWidth() - gl.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = gl.m;
            } else {
                i = 0;
            }
            qs8Var.j0 = measuredWidth;
            qs8Var.l0 = z3;
            qs8Var.k0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            qs8Var.invalidate();
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = gl.m;
            }
            mw8Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.Q1 + this.U1);
        }
    }

    public final int l2() {
        float f;
        if (this.q1) {
            return 0;
        }
        if (this.f1 != 0 && fd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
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
        pia piaVar;
        pja pjaVar;
        s76 s76Var;
        int v0;
        int v02;
        int v03;
        int i;
        int v04;
        int v05;
        int v06;
        this.o6.clear();
        ou8 ou8Var = this.d1;
        if (ou8Var != null) {
            ou8Var.a(this.n6, true);
        }
        ps8 ps8Var = this.r;
        if (ps8Var != null) {
            if (ps8Var.getTag() instanceof Integer) {
                v06 = pqb.v0(((Integer) this.r.getTag()).intValue(), this.A0);
            } else {
                v06 = pqb.v0(pqb.B8, this.A0);
            }
            this.r.setTextColor(en2.f(this.l2, z1(v06, Boolean.valueOf(this.K0[0])), -1275068417));
        }
        mu8 mu8Var = this.F6;
        float f = -0.1f;
        if (mu8Var != null) {
            mu8Var.a(en2.f(this.l2, pqb.p1(0.5f, pqb.a(0.18f, -0.1f, this.c1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.n6 != null) {
                v04 = -1;
            } else {
                v04 = pqb.v0(pqb.v8, this.A0);
            }
            aVar.H(en2.f(this.W5, v04, pqb.v0(pqb.y8, this.A0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            sd7 sd7Var = this.n6;
            if (sd7Var != null) {
                v05 = 1090519039;
            } else if (sd7Var != null) {
                v05 = 553648127;
            } else {
                v05 = pqb.v0(pqb.f8, this.A0);
            }
            aVar2.G(en2.f(this.W5, v05, pqb.v0(pqb.z8, this.A0)), false);
        }
        if (this.y != null) {
            sd7 sd7Var2 = this.n6;
            if (sd7Var2 != null) {
                int g = sd7Var2.g();
                boolean o = this.n6.o(pqb.I.o());
                sd7 sd7Var3 = this.n6;
                if (o) {
                    i = sd7Var3.k();
                } else {
                    i = sd7Var3.i();
                }
                int f2 = en2.f(0.4f, g, i);
                if (!pqb.I.o()) {
                    f = -0.08f;
                }
                v03 = pqb.a(0.1f, f, f2);
            } else {
                v03 = pqb.v0(pqb.qi, this.A0);
            }
            this.y.setColorFilter(gl.S0(this.W5, 1.0f, v03, pqb.v0(pqb.Fj, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.I != null) {
            if (this.n6 != null) {
                v02 = -1;
            } else {
                v02 = pqb.v0(pqb.ri, this.A0);
            }
            this.I.setColorFilter(gl.S0(this.W5, 1.0f, v02, pqb.v0(pqb.d6, this.A0)), PorterDuff.Mode.MULTIPLY);
        }
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            if (this.n6 != null) {
                v0 = -1;
            } else {
                v0 = pqb.v0(pqb.mi, this.A0);
            }
            ps1Var.setTextColor(en2.f(this.l2, en2.f(this.W5, v0, pqb.v0(pqb.Fj, this.A0)), -1));
        }
        a70 a70Var = this.a1;
        if (a70Var != null && (s76Var = (s76) a70Var.e) != null) {
            s76Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.n6 == null) {
                i2 = en2.f(this.T1, pqb.v0(pqb.gd, this.A0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        zw8 zw8Var = this.c0;
        if (zw8Var != null) {
            zw8Var.setColor(this.n6);
        }
        gl.e0(this.a, new mr8(this, (byte) 2));
        mt8 mt8Var = this.O;
        if (mt8Var != null && (pjaVar = mt8Var.L0) != null) {
            pjaVar.updateColors();
        }
        mt8 mt8Var2 = this.O;
        if (mt8Var2 != null && (piaVar = mt8Var2.b0) != null) {
            piaVar.m();
        }
        m4();
        L3();
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.f(true, true);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
    }

    public final n43 m2() {
        int i;
        float f;
        n43 n43Var = this.J;
        if (n43Var == null) {
            this.y = pqb.Q1.getConstantState().newDrawable().mutate();
            this.I = pqb.R1.getConstantState().newDrawable().mutate();
            sd7 sd7Var = this.n6;
            if (sd7Var != null) {
                boolean o = sd7Var.o(pqb.I.o());
                sd7 sd7Var2 = this.n6;
                if (o) {
                    i = sd7Var2.k();
                } else {
                    i = sd7Var2.i();
                }
                if (pqb.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = pqb.a(0.1f, f, i);
                Drawable drawable = this.y;
                int S0 = gl.S0(this.W5, 1.0f, a, pqb.v0(pqb.Fj, this.A0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(S0, mode);
                this.I.setColorFilter(gl.S0(this.W5, 1.0f, -1, pqb.v0(pqb.d6, this.A0)), mode);
            }
            n43 n43Var2 = new n43(new in2(this.y, this.I), getParentActivity().getDrawable(2131232820));
            this.J = n43Var2;
            return n43Var2;
        }
        return n43Var;
    }

    public final void m3() {
        gr8 gr8Var = this.a0;
        if (gr8Var != null) {
            if (this.s1) {
                gr8Var.F = (byte) 6;
            } else if (this.q1) {
                gr8Var.F = (byte) 5;
            } else if (this.s2) {
                gr8Var.F = (byte) 2;
            } else if (this.e1 != 0) {
                gr8Var.F = (byte) 0;
            } else if (this.f1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.f1));
                if (fd2.T(M0)) {
                    boolean n0 = fd2.n0(M0);
                    gr8 gr8Var2 = this.a0;
                    if (n0) {
                        gr8Var2.F = (byte) 3;
                        return;
                    } else if (fd2.c0(M0)) {
                        gr8Var2.F = (byte) 4;
                        return;
                    } else {
                        gr8Var2.F = (byte) 1;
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
                int v0 = pqb.v0(pqb.oi, this.A0);
                int v02 = pqb.v0(pqb.pi, this.A0);
                int v03 = pqb.v0(pqb.ni, this.A0);
                if (this.n6 != null && pqb.c1(v0)) {
                    v0 = pqb.a(0.05f, -0.04f, this.n6.c(false));
                    sd7 sd7Var = this.n6;
                    if (sd7Var != null) {
                        int d = sd7Var.d(pqb.I.o());
                        v02 = pqb.C(pqb.I.o(), pqb.v0(pqb.v6, this.A0), d, v02, d);
                    }
                    v03 = -1;
                }
                m49 m49Var = this.v6;
                m49 m49Var2 = this.s;
                int[] iArr = this.w6;
                if (m49Var != m49Var2 || iArr[0] != v0 || iArr[1] != v02 || iArr[2] != v03) {
                    this.v6 = m49Var2;
                    iArr[0] = v0;
                    iArr[1] = v02;
                    iArr[2] = v03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231204).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    in2 in2Var = new in2(mutate, pqb.h0(gl.M(56.0f), v0, v02), 0, 0);
                    int M = gl.M(56.0f);
                    int M2 = gl.M(56.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.s.setBackground(in2Var);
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
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        pja pjaVar;
        if (super.onBackPressed(z)) {
            mt8 mt8Var = this.O;
            if (mt8Var != null && (pjaVar = mt8Var.L0) != null && pjaVar.o0) {
                if (z) {
                    E3();
                    return false;
                }
            } else if (this.N4 != -1 && mt8Var != null && mt8Var.F1) {
                if (z) {
                    mt8Var.E(true);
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
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.onConfigurationChanged(configuration);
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
        es8 es8Var = this.a;
        if (es8Var != null) {
            es8Var.k1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.L0();
        }
        kla klaVar = this.R;
        if (klaVar != null) {
            klaVar.b(this);
        }
        kla klaVar2 = this.R;
        if (klaVar2 != null) {
            klaVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.s);
        getNotificationCenter().n(this, ep7.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ep7.t5);
        getNotificationCenter().n(this, ep7.D1);
        getNotificationCenter().n(this, ep7.c0);
        getNotificationCenter().n(this, ep7.y5);
        getNotificationCenter().n(this, ep7.I5);
        getNotificationCenter().n(this, ep7.k3);
        getNotificationCenter().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.A3);
        getNotificationCenter().n(this, ep7.E3);
        getNotificationCenter().n(this, ep7.F3);
        getNotificationCenter().n(this, ep7.y1);
        getNotificationCenter().n(this, ep7.h3);
        getNotificationCenter().n(this, ep7.I3);
        getNotificationCenter().n(this, ep7.Y3);
        getNotificationCenter().n(this, ep7.Z3);
        ep7.e().n(this, ep7.l4);
        os8 os8Var = this.o0;
        if (os8Var != null) {
            os8Var.K();
        }
        cv8 cv8Var = this.n0;
        if (cv8Var != null) {
            cv8Var.c();
        }
        this.f6 = null;
        if (this.e1 != 0) {
            getNotificationCenter().n(this, ep7.s1);
            getNotificationCenter().n(this, ep7.N);
            getNotificationCenter().n(this, ep7.a0);
            getNotificationCenter().n(this, ep7.Y);
            getNotificationCenter().n(this, ep7.g0);
            getNotificationCenter().n(this, ep7.D0);
            getNotificationCenter().n(this, ep7.E0);
            getNotificationCenter().n(this, ep7.k0);
            ep7.e().n(this, ep7.A4);
            getMessagesController().h1.remove(Long.valueOf(this.e1));
        } else if (this.f1 != 0) {
            ep7.e().n(this, ep7.E5);
            getNotificationCenter().n(this, ep7.r3);
            getNotificationCenter().n(this, ep7.T);
            getNotificationCenter().n(this, ep7.g1);
            getNotificationCenter().n(this, ep7.w2);
            getNotificationCenter().n(this, ep7.b1);
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setImageDrawable(null);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.c();
        }
        ss8 ss8Var = this.Z4;
        if (ss8Var != null) {
            ss8Var.c();
        }
        qu8 qu8Var = this.z2;
        if (qu8Var != null && this.y2) {
            qu8Var.b(true);
            this.z2 = null;
        }
        k61 k61Var = this.D5;
        if (k61Var != null) {
            this.D5 = null;
            gl.d3(k61Var);
        }
        setBulletinDelegate(null);
    }

    @Override
    public final void onPause() {
        aka akaVar;
        super.onPause();
        UndoView undoView = this.M;
        if (undoView != null) {
            undoView.d(0, true);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.i();
        }
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.g();
        }
        mt8 mt8Var = this.O;
        if (mt8Var != null && (akaVar = mt8Var.W) != null) {
            akaVar.e = false;
            if (akaVar.c != null) {
                akaVar.a.onPause();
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
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.j(i, strArr, iArr);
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
                    dd2 g1 = getMessagesController().g1(this.f1, false, null);
                    TLRPC.Chat chat = this.F2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    pnc.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                pnc.h(getParentActivity(), null, i);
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
            pnc.m(X1, z2, z3, getParentActivity(), this.w2, getAccountInstance());
            return;
        }
        pnc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        vs8 vs8Var;
        super.onResume();
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.e1 = true;
            zja zjaVar = mt8Var.K;
            if (zjaVar != null) {
                zjaVar.f();
            }
            fla flaVar = mt8Var.N;
            if (flaVar != null) {
                flaVar.f();
            }
            gla glaVar = mt8Var.M;
            if (glaVar != null) {
                glaVar.X(false);
            }
            for (int i = 0; i < mt8Var.n0.length; i++) {
                mt8Var.N(i);
            }
            aka akaVar = mt8Var.W;
            if (akaVar != null) {
                akaVar.e = true;
                if (akaVar.c != null) {
                    akaVar.a.onResume();
                }
            }
        }
        o2();
        cu8 cu8Var = this.d;
        if (cu8Var != null) {
            this.X4 = true;
            cu8Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).w() && (vs8Var = this.U) != null && vs8Var.getVisibility() == 0) {
            this.U.setVisibility(8);
            this.U.setBackground(null);
        }
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.k();
            setParentActivityTitle(sc6.M0(2131745215, null));
        }
        d4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 10));
        }
        ps1 ps1Var = this.f;
        if (ps1Var != null) {
            setParentActivityTitle(ps1Var.getText());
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
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.a();
        }
        X3();
        N2(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.z0.setColor(pqb.v0(pqb.i6, this.A0));
            F3();
            i4();
            A1();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vna vnaVar;
        if (z && (vnaVar = this.simpleActionBar) != null) {
            vnaVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.J1;
                if (b != 0 && this.M1) {
                    if (b == 1) {
                        this.l2 = 0.0f;
                        xxa xxaVar = this.T;
                        if (xxaVar != null) {
                            xxaVar.setParentExpanded(0.0f);
                        }
                        gr8 gr8Var = this.a0;
                        if (gr8Var != null) {
                            gr8Var.setParentExpanded(0.0f);
                        }
                        p3(0.0f);
                        zw8 zw8Var = this.c0;
                        if (zw8Var != null) {
                            zw8Var.setParentExpanded(0.0f);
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
            vs8 vs8Var = this.U;
            if (vs8Var != null && vs8Var.getVisibility() == 0) {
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
        vs8 vs8Var = this.U;
        if (vs8Var != null && vs8Var.getVisibility() == 0) {
            vs8 vs8Var2 = this.U;
            if (z) {
                vs8Var2.setAlpha(1.0f - f);
            } else {
                vs8Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        mu8 mu8Var;
        ImageView imageView;
        gr8 gr8Var;
        super.onTransitionAnimationStart(z, z2);
        this.i6 = z;
        if (z && (gr8Var = this.a0) != null) {
            ArrayList arrayList = gr8Var.a;
            if (gr8Var.F == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dr8 dr8Var = (dr8) arrayList.get(i);
                    j49 j49Var = dr8Var.k;
                    if (j49Var != null) {
                        if (dr8Var.a == 15) {
                            j49Var.H(14);
                        } else {
                            j49Var.H(0);
                        }
                        dr8Var.k.start();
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
                    gr8 gr8Var2 = this.a0;
                    if (gr8Var2 != null) {
                        this.f6[3] = gr8Var2.getAlpha();
                    }
                    mw8 mw8Var = this.w0;
                    if (mw8Var != null) {
                        float[] fArr2 = this.f6;
                        fArr2[4] = mw8Var.e;
                        fArr2[5] = mw8Var.f;
                    }
                    if (this.F6 != null) {
                        this.f6[6] = mu8Var.getAlpha();
                    }
                    this.f6[7] = this.f.getScaleX();
                    this.f6[8] = this.f.getTranslationY();
                    this.f6[9] = this.r.getTranslationY();
                    this.f6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.f6;
                    fArr3[11] = this.d2;
                    fArr3[12] = this.f.getTranslationX();
                    this.f6[13] = this.r.getTranslationX();
                    jh5 jh5Var = this.H6;
                    if (jh5Var != null) {
                        jh5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.r0 != null) {
                this.T4 = getNotificationCenter().p(new int[]{ep7.r, ep7.s, ep7.W, ep7.X, ep7.E0, ep7.u4}, this.T4, true);
            } else {
                this.T4 = getNotificationCenter().p(new int[]{ep7.r, ep7.s, ep7.W, ep7.X, ep7.u4}, this.T4, true);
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
        ce7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w2;
        messagesController.getClass();
        return ce7.Q2(userFull);
    }

    public final void p3(float f) {
        this.P5 = f;
        wu8 wu8Var = this.O5;
        if (wu8Var != null) {
            wu8Var.b(f);
        }
        V3();
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        long j = ((qg7) arrayList.get(0)).a;
        Bundle l = ks2.l("scrollToTopOnResume", true);
        if (fg3.B(j)) {
            l.putInt("enc_id", (int) (4294967295L & j));
        } else if (fg3.D(j)) {
            l.putLong("user_id", j);
        } else if (fg3.y(j)) {
            l.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(l, dk3Var, null, null)) {
            return false;
        }
        ep7 notificationCenter = getNotificationCenter();
        int i3 = ep7.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new cv1(l), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(caa.g(getMessagesController().X1(Long.valueOf(this.e1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            eaa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final boolean q2(l82 l82Var) {
        String str;
        nz1 nz1Var = this.m5;
        if (((nz1Var instanceof cv1) && !((cv1) nz1Var).x4) || !(l82Var.getSubtitleTextView() instanceof qoa)) {
            return false;
        }
        CharSequence text = ((qoa) l82Var.getSubtitleTextView()).getText();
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
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.setChatInfo(this.v2);
        }
        os8 os8Var = this.o0;
        if (os8Var != null && !this.q1) {
            os8Var.setChatInfo(this.v2);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null && (chatFull3 = this.v2) != null) {
            qs8Var.setStories(chatFull3.stories);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setHasStories(M2());
        }
        T1();
        if (this.f1 != 0) {
            boolean z2 = g11.a;
            if (!getMessagesController().N3() && (chatFull2 = this.v2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.T0.Q(38, z);
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                gr8Var.o(3, z);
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
                jh5 jh5Var = this.H6;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.J6 = null;
                    this.H6 = new jh5(getParentActivity(), 3);
                    this.I6 = pqb.v(tL_emojiStatusCollectible.center_color | (-16777216), pqb.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.H6.setPadding(gl.M(4.0f), 0, gl.M(4.0f), gl.M(2.0f));
                    this.H6.k(pqb.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.Z.addView(this.H6, que.c(24.0f, -1));
                    this.H6.v(9.33f);
                    jh5 jh5Var2 = this.H6;
                    Typeface o = gl.o();
                    jh5Var2.I.x(o);
                    jh5Var2.K.setTypeface(o);
                    this.H6.u(tL_emojiStatusCollectible.title);
                    jh5 jh5Var3 = this.H6;
                    jh5Var3.d = -1L;
                    jh5Var3.n(5.66f, 2.66f, 5.66f, 2.66f);
                    jh5 jh5Var4 = this.H6;
                    jh5Var4.getClass();
                    jh5Var4.E = gl.O(4.0f);
                    jh5Var4.F = gl.O(2.66f);
                    this.H6.s();
                    this.H6.r(16.0f);
                    this.H6.w();
                    this.H6.setOnClickListener(new vr8(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.Q1 < gl.M(82.0f)) {
                        this.J6 = Boolean.FALSE;
                        this.H6.setAlpha(0.0f);
                    }
                    J3();
                    jh5 jh5Var5 = this.H6;
                    Objects.requireNonNull(jh5Var5);
                    gl.e3(new tg(jh5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.r0;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }

    public final void s2() {
        boolean z;
        TLRPC.Document document;
        if (this.b0 == null) {
            if (MediaController.z().R0 != null && MediaController.z().R0.a == this.currentAccount && MediaController.z().R0.b == a()) {
                this.b0 = MediaController.z().R0;
            } else {
                xd7 xd7Var = new xd7(this.currentAccount, a());
                this.b0 = xd7Var;
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = xd7Var.c;
                    arrayList.clear();
                    xd7Var.b();
                    arrayList.add(0, xd7Var.d(document));
                }
            }
        }
        if (!this.b0.c.isEmpty()) {
            if (MediaController.z().R0 == this.b0 && MediaController.z().H((y57) this.b0.c.get(0))) {
                z = true;
            } else {
                MediaController.z().k();
                z = false;
            }
            MediaController.z().R0 = this.b0;
            MediaController.z().S0.clear();
            MediaController.z().S0.addAll(this.b0.c);
            if (!z) {
                MediaController.z().W((y57) this.b0.c.get(0));
            }
            showDialog(new i20(getParentActivity(), this.A0));
        }
    }

    public final void s3(boolean z) {
        Drawable t = this.f0.getImageReceiver().t();
        String str = null;
        if (t instanceof zfc) {
            this.f0.w(null, null, t);
        } else if (t instanceof km) {
            km kmVar = (km) t;
            this.f0.w(null, null, kmVar);
            if (z) {
                kmVar.f(this.f0);
            }
        } else {
            io5 D = this.o0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.f0.w(D, str, t);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.r0;
        if (yo5Var != null && (str = yo5Var.f) != null) {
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
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(gl.S1(j2(gl.M(2.0f), 2, this.actionBar.getBackButton()), gl.M(2.0f), f));
        }
        if (this.J1 == 2) {
            this.f0.setProgressToExpand(f);
            gr8 gr8Var = this.a0;
            if (gr8Var != null) {
                gr8Var.setParentExpanded(f);
            }
            p3(f);
            zw8 zw8Var = this.c0;
            if (zw8Var != null) {
                zw8Var.setParentExpanded(f);
            }
            xxa xxaVar = this.T;
            if (xxaVar != null) {
                xxaVar.setParentExpanded(f);
            }
            G3();
            Z3();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(gl.M(48.0f) - (gl.M(48.0f) * f));
        if (this.J1 != 2 || (v0 = this.s0) == 0) {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z = this.F2.megagroup;
                }
            }
            kqb kqbVar = this.A0;
            int[][] iArr = rb0.L;
            v0 = pqb.v0(pqb.a7, kqbVar);
        }
        int i2 = this.c5;
        if (i2 == 0) {
            i2 = pqb.v0(pqb.s8, this.A0);
        }
        this.d1.setBackgroundColor(en2.f(f, en2.o(i2, 0), v0));
        hvb hvbVar = this.m0;
        int f2 = en2.f(f, i2, v0);
        hvbVar.k = true;
        hvbVar.b.setColor(f2);
        int i3 = -1;
        if (this.n6 != null) {
            v02 = -1;
        } else {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z2 = this.F2.megagroup;
                }
            }
            kqb kqbVar2 = this.A0;
            int[][] iArr2 = rb0.L;
            v02 = pqb.v0(pqb.g8, kqbVar2);
        }
        this.actionBar.H(en2.f(this.T1, pqb.v0(pqb.v8, this.A0), v02), false);
        if (this.n6 == null) {
            i3 = pqb.v0(pqb.mi, this.A0);
        }
        int v04 = pqb.v0(pqb.A8, this.A0);
        ps1 ps1Var = this.f;
        if (ps1Var != null && this.J1 != 2) {
            ps1Var.setTextColor(en2.f(f, v04, i3));
        }
        boolean[] zArr = this.K0;
        if (zArr[0]) {
            v03 = pqb.v0(pqb.si, this.A0);
        } else {
            if (this.e1 == 0) {
                if (fd2.S(this.currentAccount, this.f1)) {
                    boolean z3 = this.F2.megagroup;
                }
            }
            kqb kqbVar3 = this.A0;
            int[][] iArr3 = rb0.L;
            v03 = pqb.v0(pqb.h8, kqbVar3);
        }
        if (zArr[0]) {
            i = pqb.pa;
        } else {
            i = pqb.B8;
        }
        int v05 = pqb.v0(i, this.A0);
        ps8 ps8Var = this.r;
        if (ps8Var != null && this.J1 != 2) {
            ps8Var.setTextColor(en2.f(f, v05, z1(v03, Boolean.valueOf(zArr[0]))));
        }
        this.Q1 = this.S1 * f;
        long j = this.e1;
        if (j == 0) {
            j = this.f1;
        }
        kqb kqbVar4 = this.A0;
        int[][] iArr4 = rb0.L;
        int v06 = pqb.v0(pqb.p8[rb0.d(j)], kqbVar4);
        long j2 = this.e1;
        if (j2 == 0) {
            j2 = this.f1;
        }
        int c = rb0.c(j2);
        if (v06 != c) {
            this.q0.g(en2.f(f, c, v06));
            this.f0.invalidate();
        }
        int i4 = this.d5;
        if (i4 != 0) {
            setNavigationBarColor(en2.f(f, i4, getNavigationBarColor()));
        }
        this.d1.invalidate();
        N2(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        wt8 wt8Var = this.j6;
        if (wt8Var != null) {
            wt8Var.invalidate();
        }
        if (a() > 0) {
            ns8 ns8Var = this.f0;
            if (ns8Var != null) {
                ns8Var.setProgressToStoriesInsets(this.T1);
            }
            qs8 qs8Var = this.v0;
            if (qs8Var != null) {
                qs8Var.setProgressToStoriesInsets(this.T1);
            }
            mw8 mw8Var = this.w0;
            if (mw8Var != null) {
                mw8Var.setProgressToStoriesInsets(this.T1);
            }
        }
    }

    @Override
    public final void setParentLayout(vl5 vl5Var) {
        super.setParentLayout(vl5Var);
        l34 l34Var = this.Y1;
        if (l34Var != null) {
            l34Var.g();
            this.Y1 = null;
        }
        if (vl5Var != null && vl5Var.getParentActivity() != null) {
            this.Y1 = new l34(vl5Var.getParentActivity().getWindow(), new hr8(this, (byte) 0));
        }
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
                    if (fd2.c0(getMessagesController().M0(Long.valueOf(this.f1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new cv1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!U1()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.f1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new cv1(bundle2), false);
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
                xd9.G0(a(), this);
                return;
            case 9:
                K2(false);
                return;
            case 12:
                getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                hd hdVar = new hd(3, this.A0, getParentActivity());
                hdVar.q(200L);
                ce7.s1(this.currentAccount).O1().j(a(), new s45(this, hdVar, (byte) 21), true, this.A0);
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
                    gv5 K = gv5.K(this, this.a0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232328, sc6.M0(2131746219, null), new b76(this, (byte) 26), false);
                    K.b(2131232111, sc6.M0(2131746397, null), new cs8(f3, (byte) 0), false);
                    K.b(2131232124, sc6.M0(2131746339, null), new b76(this, (byte) 27), false);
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
                presentFragment(new gea(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean u() {
        return this.i6;
    }

    public final void u2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            pg1.I0(context, i, this.w2.starref_program, getUserConfig().e(), this.A0, false);
        } else {
            pg1.J0(context, i, connectedbotstarref, j, this.A0);
        }
    }

    @Override
    public final void v() {
        this.a.B0(0);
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
            ce7.s1(i).U(this.f5, j3);
        } else {
            ce7.s1(i).f0(this.f5, this.e5, j3);
        }
        this.e5 = 0;
        Y3(false, false);
        d21 d21Var = new d21(getParentActivity(), this.A0);
        d21Var.h(2131623982, new String[0]);
        d21Var.b.setText(sc6.M0(2131746123, null));
        e31.b0(this).b(d21Var, 1500).j();
    }

    public final void v3(ut8 ut8Var) {
        if (this.o5 == ut8Var) {
            return;
        }
        this.o5 = ut8Var;
        gl.e0(this.a, new mr8(this, (byte) 0));
    }

    public final void w2(bh2[] bh2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.e1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.f5);
        tL_messages_reportReaction.id = this.e5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new gf2((byte) 4));
        bh2 bh2Var = bh2VarArr[0];
        if (bh2Var != null && bh2Var.b()) {
            getMessagesController().d0(-this.f5, getMessagesController().X1(Long.valueOf(this.e1)));
        }
        this.e5 = 0;
        Y3(false, false);
        e31.b0(this).E(this.A0).j();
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
        cu8 cu8Var;
        if (getParentActivity() != null) {
            this.a.F0();
            if (i == this.T3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.e1));
                TLRPC.UserFull userFull = this.w2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    kt0.g(this.currentAccount).f(getParentActivity(), e, this.e1, new g7c(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new bc(this.e1));
                }
            } else if (i == this.R3) {
                boolean z = !getMessagesController().p2(j, this.g1, null);
                getNotificationsController().G(j, this.g1, z);
                e31.A(this, z, null).j();
                O3();
                int i2 = this.R3;
                if (i2 >= 0 && (cu8Var = this.d) != null) {
                    cu8Var.g(i2);
                }
            } else if (i == this.a4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.i5);
                bundle.putString("first_name_card", this.j5);
                bundle.putString("last_name_card", this.k5);
                lu2 lu2Var = new lu2(bundle, this.A0);
                lu2Var.P = new bs8(this, X13);
                presentFragment(lu2Var);
            } else if (i == this.X3) {
                TextView textView = (TextView) ij.f0(getParentActivity(), sc6.M0(2131751465, null), sc6.M0(2131751549, null), sc6.M0(2131751548, null), sc6.M0(2131751555, null), new mr8(this, (byte) 1), this.A0, false).c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            } else if (i == this.Y3) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.A0, getParentActivity());
                String M0 = sc6.M0(2131745930, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745951, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.f5));
                bh2[] bh2VarArr = new bh2[1];
                if (M02 != null && fd2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    bh2 bh2Var = new bh2(1, this.A0, getParentActivity());
                    bh2VarArr[0] = bh2Var;
                    bh2Var.setBackgroundDrawable(pqb.L0(false));
                    bh2VarArr[0].e(sc6.M0(2131753712, null), "", true, false, false);
                    bh2 bh2Var2 = bh2VarArr[0];
                    if (sc6.a0) {
                        M = gl.M(16.0f);
                    } else {
                        M = gl.M(8.0f);
                    }
                    if (sc6.a0) {
                        M2 = gl.M(8.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    bh2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(bh2VarArr[0], que.o(-1, -2));
                    bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(sc6.M0(2131745949, null), new ka8(this, bh2VarArr, (byte) 12));
                alertDialog$Builder.g(sc6.M0(2131752562, null), new gw7((byte) 24));
                TextView textView2 = (TextView) alertDialog$Builder.o().c(-1);
                if (textView2 != null) {
                    nrb.X(textView2, pqb.q7, null);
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
                if (e31.a(this)) {
                    e31.d(this, false).j();
                }
            } else if (i == this.b4) {
                kq0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.e1)));
            } else if (i == this.d4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            } else if (i == this.V3) {
                X2();
            } else if (i == this.W3) {
                xd9.G0(a(), this);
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
                    showDialog(new gp2(this, this.F2.linked_community_id, null, null));
                } else if (this.e1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.e1))) != null) {
                    showDialog(new gp2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.J3) {
                if (this.v2.location instanceof TLRPC.TL_channelLocation) {
                    yd6 yd6Var = new yd6(5);
                    yd6Var.m0 = -this.f1;
                    yd6Var.H0 = (TLRPC.TL_channelLocation) this.v2.location;
                    presentFragment(yd6Var);
                }
            } else if (i == this.P4) {
                T2(false);
            } else if (i == this.A4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.f1);
                bundle3.putInt("type", 2);
                kg2 kg2Var = new kg2(bundle3);
                kg2Var.A0(this.v2);
                presentFragment(kg2Var);
            } else if (i == this.B4) {
                presentFragment(new qu0(this.f1));
            } else if (i == this.C4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.f1);
                bundle4.putInt("type", 1);
                kg2 kg2Var2 = new kg2(bundle4);
                kg2Var2.A0(this.v2);
                presentFragment(kg2Var2);
            } else if (i == this.D4) {
                this.S0.performClick();
            } else if (i == this.E4) {
                presentFragment(new at0(0, this.e1));
            } else if (i == this.F4) {
                presentFragment(new at0(1, this.e1));
            } else if (i == this.G4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.f1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new k4b(bundle5));
            } else if (i == this.J4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.f1);
                bundle6.putInt("type", 0);
                kg2 kg2Var3 = new kg2(bundle6);
                kg2Var3.A0(this.v2);
                presentFragment(kg2Var3);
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
                presentFragment(new t96());
            } else if (i == this.o3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.r3) {
                showDialog(ij.R(this, this.A0));
            } else if (i == this.s3) {
                n01.u(getParentActivity(), sc6.M0(2131743885, null));
            } else if (i == this.t3) {
                n01.u(getParentActivity(), sc6.M0(2131746502, null));
            } else if (i == this.w3) {
                l3(getParentActivity(), false);
            } else if (i == this.x3) {
                l3(getParentActivity(), true);
            } else if (i == this.y3) {
                yc4.a();
            } else if (i == this.z3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.A0, getParentActivity());
                    String M03 = sc6.M0(2131754105, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.U = M03;
                    hdVar2.S = sc6.M0(2131689472, null);
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), new hr8(this, (byte) 2));
                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar2);
                }
            } else if (i == this.h3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.W2) {
                presentFragment(new xe1(null));
            } else if (i == this.X2) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.U2) {
                presentFragment(new u8(3));
            } else if (i == this.P2) {
                X2();
            } else if (i == this.f4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.g4) {
                presentFragment(new b2b());
            } else if (i == this.h4) {
                presentFragment(new ikb());
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.j4) {
                yx4.g1(false, pj0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                tq0 tq0Var = this.t2;
                if (tq0Var != null) {
                    tq0Var.k(!tq0Var.f(), new wp8(this, view, (byte) 5));
                }
            } else if (i == this.botPermissionBiometry) {
                uo0 uo0Var = this.u2;
                if (uo0Var != null) {
                    uo0Var.f = true;
                    uo0Var.e = !uo0Var.e;
                    uo0Var.i();
                    ((hnb) view).setChecked(this.u2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                hnb hnbVar = (hnb) view;
                hnbVar.setChecked(!hnbVar.d());
                if (this.r4 > 0) {
                    getConnectionsManager().cancelRequest(this.r4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.e1);
                boolean d = hnbVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.w2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new zm7(this, r0, (byte) 13));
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
                    presentFragment(new cv1(bundle7));
                }
            } else if (i == this.V2) {
                tu8 tu8Var = this.G6;
                if ((tu8Var == null || !tu8Var.a()) && !R1(i, view)) {
                    rnb rnbVar = (rnb) view;
                    if (rnbVar.d.getDrawable() != null) {
                        W2(rnbVar.getImageView());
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
        SharedPreferences e1 = ce7.e1();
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
            int[] iArr = sla.t2;
            int x = uv6.x(6.666f, eg0.f(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            int e = eg0.e(i) + currentActionBarHeight + x;
            this.a6 = e;
            this.O.i1(x, e, eg0.e(this.P6), this.P6 + this.N6);
            this.b6 = gl.M(44.0f) + currentActionBarHeight;
            T3();
            G1();
        }
    }

    public final void y2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.y2(int):void");
    }

    public final void y3(TLRPC.UserFull userFull, zu8 zu8Var, qu8 qu8Var) {
        boolean z;
        this.w2 = userFull;
        xxa xxaVar = this.T;
        if (xxaVar != null) {
            xxaVar.set(userFull.stars_rating);
        }
        qs8 qs8Var = this.v0;
        if (qs8Var != null) {
            qs8Var.setStories(this.w2.stories);
        }
        mw8 mw8Var = this.w0;
        if (mw8Var != null) {
            mw8Var.a();
        }
        ns8 ns8Var = this.f0;
        if (ns8Var != null) {
            ns8Var.setHasStories(M2());
        }
        mt8 mt8Var = this.O;
        if (mt8Var != null) {
            mt8Var.setUserInfo(this.w2);
        }
        zu8 zu8Var2 = this.x2;
        if (zu8Var2 == null) {
            this.x2 = zu8Var;
        } else {
            zu8Var = zu8Var2;
        }
        if (zu8Var == null) {
            zu8Var = new zu8(this.currentAccount);
            this.x2 = zu8Var;
        }
        b76 b76Var = new b76(this, (byte) 22);
        if (zu8Var.c) {
            b76Var.run();
        } else {
            zu8Var.h.add(b76Var);
        }
        this.x2.b(this.w2);
        qu8 qu8Var2 = this.z2;
        if (qu8Var2 == null) {
            this.z2 = qu8Var;
        } else {
            qu8Var = qu8Var2;
        }
        boolean z2 = true;
        if (qu8Var == null) {
            qu8Var = qu8.c(this.currentAccount, this.w2, qu8Var);
            this.z2 = qu8Var;
            if (qu8Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.y2 = z;
        }
        if (qu8Var != null) {
            b76 b76Var2 = new b76(this, (byte) 18);
            if (qu8Var.b) {
                b76Var2.run();
            } else {
                qu8Var.h.add(b76Var2);
            }
        }
        doa doaVar = this.T0;
        if (doaVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.e1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            doaVar.Q(20, z2);
            boolean n2 = n2();
            doa doaVar2 = this.T0;
            if (n2) {
                doaVar2.S(44);
            } else {
                doaVar2.u(44);
            }
        }
    }

    public final int z1(int i, Boolean bool) {
        int i2;
        if (this.n6 != null) {
            int v0 = pqb.v0(pqb.s8, this.A0);
            int f = en2.f(0.5f, this.n6.m(pqb.I.o()), this.n6.n(pqb.I.o()));
            if (!pqb.c1(v0)) {
                if (bool != null && !bool.booleanValue()) {
                    return pqb.a(-0.2f, 0.2f, pqb.p1(0.7f, f));
                }
                return f;
            }
            boolean o = pqb.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = pqb.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return pqb.C(o, v0, f, i, i2);
        }
        return i;
    }

    public final void z2() {
        TLRPC.Document e;
        w21 h;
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
                    if (j != 0 && (e = vl.e(this.currentAccount, j)) != null && (h = e31.b0(this).h(e, 1, new mr8(this, (byte) 3))) != null) {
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
                this.a.z0(0, ((view.getTop() - this.a.getMeasuredWidth()) - W1()) + currentActionBarHeight + i, t43.h);
                return;
            }
            this.a.z0(0, view.getTop() - c2(), t43.h);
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
                this.a.z0(0, (int) (this.Q1 - W1()), t43.h);
                return;
            }
        }
        if (z) {
            float f3 = this.Q1;
            if (f3 > 0.0f && f3 < W1() * 0.6f) {
                this.a.z0(0, (int) this.Q1, t43.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.Q1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.z0(0, (int) f4, t43.h);
                return;
            }
        }
        if (this.Q1 > 0.0f) {
            this.a.z0(0, view.getTop() - c2(), t43.h);
        }
    }

    @Override
    public final void S() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
