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
public class ProfileActivity extends org.telegram.ui.ActionBar.e implements r18, vo3, f0b, ez5, aza, hv6 {
    public static final RectF v7 = new RectF();
    public static final int w7 = cm.M(16.0f);
    public View A0;
    public boolean A1;
    public t89 A2;
    public int A3;
    public int A4;
    public ImageReceiver A5;
    public float A6;
    public final b69 B0;
    public int B1;
    public boolean B2;
    public int B3;
    public int B4;
    public FrameLayout B5;
    public float B6;
    public final Paint C0;
    public boolean C1;
    public k89 C2;
    public int C3;
    public int C4;
    public FrameLayout[] C5;
    public final float[] C6;
    public f6c D0;
    public boolean D1;
    public String D2;
    public int D3;
    public int D4;
    public SpannableStringBuilder D5;
    public boolean D6;
    public byte E0;
    public boolean E1;
    public long E2;
    public int E3;
    public int E4;
    public SpannableStringBuilder E5;
    public m79 E6;
    public qy5 F0;
    public cu6 F1;
    public int F2;
    public int F3;
    public int F4;
    public f71[] F5;
    public float F6;
    public int G0;
    public boolean G1;
    public ArrayList G2;
    public int G3;
    public int G4;
    public m81 G5;
    public final RectF G6;
    public Drawable H;
    public int H0;
    public long H1;
    public TLRPC.EncryptedChat H2;
    public int H3;
    public int H4;
    public FrameLayout H5;
    public float H6;
    public Long I;
    public int I0;
    public float I1;
    public TLRPC.Chat I2;
    public int I3;
    public int I4;
    public f71 I5;
    public uo7 I6;
    public pm J;
    public boolean J0;
    public boolean J1;
    public TL_bots.BotInfo J2;
    public int J3;
    public int J4;
    public final i89 J5;
    public final SparseIntArray J6;
    public pm K;
    public boolean K0;
    public boolean K1;
    public TLRPC.ChannelParticipant K2;
    public int K3;
    public int K4;
    public final boolean K5;
    public int K6;
    public Drawable L;
    public boolean L0;
    public boolean L1;
    public TL_account.TL_password L2;
    public int L3;
    public int L4;
    public float L5;
    public AnimatorSet L6;
    public c83 M;
    public boolean M0;
    public byte M1;
    public TLRPC.FileLocation M2;
    public int M3;
    public int M4;
    public float M5;
    public int M6;
    public c83 N;
    public final boolean[] N0;
    public boolean N1;
    public TLRPC.FileLocation N2;
    public int N3;
    public int N4;
    public float N5;
    public int N6;
    public oaa O;
    public boolean O0;
    public boolean O1;
    public qy5 O2;
    public int O3;
    public boolean O4;
    public boolean O5;
    public boolean O6;
    public UndoView P;
    public boolean P0;
    public boolean P1;
    public final Rect P2;
    public int P3;
    public boolean P4;
    public ValueAnimator P5;
    public boolean P6;
    public u79 Q;
    public boolean Q0;
    public boolean Q1;
    public b3c Q2;
    public int Q3;
    public int Q4;
    public final Paint Q5;
    public boolean Q6;
    public s59 R;
    public boolean R0;
    public boolean R1;
    public int R2;
    public int R3;
    public int R4;
    public final e79 R5;
    public ei9 R6;
    public rkb S;
    public ImageView S0;
    public boolean S1;
    public int S2;
    public int S3;
    public int S4;
    public boolean S5;
    public final int[] S6;
    public boolean T;
    public g3b T0;
    public float T1;
    public int T2;
    public int T3;
    public int T4;
    public final k69 T5;
    public float T6;
    public e0b U;
    public g3b U0;
    public float U1;
    public int U2;
    public int U3;
    public boolean U4;
    public final y95 U5;
    public CharSequence U6;
    public boolean V;
    public g3b V0;
    public float V1;
    public int V2;
    public int V3;
    public boolean V4;
    public h95 V5;
    public CharSequence V6;
    public bdb W;
    public g3b W0;
    public float W1;
    public int W2;
    public int W3;
    public int W4;
    public h95 W5;
    public boolean W6;
    public l69 X;
    public g3b X0;
    public int X1;
    public int X2;
    public int X3;
    public final ArrayList X4;
    public float X5;
    public float X6;
    public bi9 Y;
    public c8 Y0;
    public float Y1;
    public int Y2;
    public int Y3;
    public final ArrayList Y4;
    public View Y5;
    public float Y6;
    public bi9 Z;
    public c8 Z0;
    public ValueAnimator Z1;
    public int Z2;
    public int Z3;
    public byte Z4;
    public int Z5;
    public float Z6;
    public u59 a;
    public pr5 a0;
    public c8 a1;
    public boolean a2;
    public int a3;
    public int a4;
    public boolean a5;
    public int a6;
    public float a7;
    public bn9 b;
    public la6 b0;
    public ImageView b1;
    public w84 b2;
    public int b3;
    public int b4;
    public boolean b5;
    public int b6;
    public f89 b7;
    private int botPermissionBiometry;
    private int botPermissionEmojiStatus;
    private int botPermissionLocation;
    public w59 c;
    public gfa c0;
    public c8 c1;
    public final HashMap c2;
    public int c3;
    public int c4;
    public j69 c5;
    public int c6;
    public n89 c7;
    public s79 d;
    public r49 d0;
    public u80 d1;
    public float d2;
    public int d3;
    public int d4;
    public View d5;
    public nn0 d6;
    public pr5 d7;
    public e89 e;
    public zo7 e0;
    public float e1;
    public float e2;
    public int e3;
    public int e4;
    public float e5;
    public final kf8 e6;
    public int e7;
    public mu1 f;
    public ta9 f0;
    public int f1;
    public float f2;
    public int f3;
    public int f4;
    public int f5;
    public final m69 f6;
    public Boolean f7;
    public j89 g0;
    public h89 g1;
    public float g2;
    public int g3;
    public int g4;
    public int g5;
    public nn0 g6;
    public TLRPC.TL_emojiStatusCollectible g7;
    public String h;
    public zn h0;
    public long h1;
    public float h2;
    public int h3;
    public int h4;
    public int h5;
    public d79[] h6;
    public int h7;
    public d69 i0;
    public long i1;
    public float i2;
    public int i3;
    public int i4;
    public long i5;
    public q89 i6;
    public boolean i7;
    public AnimatorSet j0;
    public long j1;
    public float j2;
    public int j3;
    public int j4;
    public boolean j5;
    public float j6;
    public int j7;
    public bn5 k0;
    public boolean k1;
    public float k2;
    public int k3;
    public int k4;
    public boolean k5;
    public int k6;
    public int k7;
    public ImageView l0;
    public long l1;
    public float l2;
    public int l3;
    public int l4;
    public String l5;
    public float l6;
    public int l7;
    public ImageView m0;
    public boolean m1;
    public float m2;
    public int m3;
    public int m4;
    public String m5;
    public final fo0 m6;
    public final x95 m7;
    public String n;
    public ImageView n0;
    public boolean n1;
    public ValueAnimator n2;
    public int n3;
    public int n4;
    public String n5;
    public o69 n6;
    public final jn0 n7;
    public ImageView o0;
    public boolean o1;
    public float o2;
    public int o3;
    public int o4;
    public bp3 o5;
    public AnimatorSet o6;
    public yh0 o7;
    public mbc p0;
    public long p1;
    public float p2;
    public int p3;
    public int p4;
    public t12 p5;
    public AnimatorSet p6;
    public final Paint p7;
    public w89 q0;
    public boolean q1;
    public final float[] q2;
    public int q3;
    public int q4;
    public final HashSet q5;
    public float q6;
    public Drawable q7;
    public f69 r;
    public e69 r0;
    public boolean r1;
    public boolean r2;
    public int r3;
    public int r4;
    public k79 r5;
    public boolean r6;
    public Drawable r7;
    public ei9 s;
    public w79 s0;
    public boolean s1;
    public boolean s2;
    public int s3;
    public int s4;
    public final h69 s5;
    public final h69 s6;
    public Drawable s7;
    public ld0 t0;
    public boolean t1;
    public boolean t2;
    public int t3;
    public int t4;
    public final q69 t5;
    public View t6;
    public mq2 t7;
    public fz5 u0;
    public boolean u1;
    public final Paint u2;
    public int u3;
    public int u4;
    public boolean u5;
    public int u6;
    public final int[] u7;
    public int v0;
    public boolean v1;
    public boolean v2;
    public int v3;
    public int v4;
    public b79 v5;
    public int v6;
    public AnimatorSet w;
    public mbc w0;
    public boolean w1;
    public ss0 w2;
    public int w3;
    public int w4;
    public float w5;
    public CharSequence w6;
    public Drawable x;
    public ka9 x0;
    public int x1;
    public tq0 x2;
    public int x3;
    public int x4;
    public float x5;
    public boolean x6;
    public Drawable y;
    public g69 y0;
    public boolean y1;
    public TLRPC.ChatFull y2;
    public int y3;
    public int y4;
    public boolean y5;
    public final i69 y6;
    public ga9 z0;
    public boolean z1;
    public TLRPC.UserFull z2;
    public int z3;
    public int z4;
    public boolean z5;
    public float[] z6;

    public ProfileActivity(Bundle bundle, e0b e0bVar) {
        super(bundle);
        this.h = null;
        this.n = null;
        this.A0 = null;
        this.B0 = new b69(this, (byte) 0);
        this.C0 = new Paint(1);
        this.N0 = new boolean[1];
        this.e1 = 1.0f;
        this.F1 = new cu6();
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
        this.X4 = new ArrayList();
        this.Y4 = new ArrayList();
        this.Z4 = (byte) 0;
        this.a5 = true;
        this.b5 = true;
        this.f5 = 0;
        this.g5 = 0;
        this.h5 = 0;
        this.i5 = 0L;
        this.q5 = new HashSet();
        this.s5 = new h69(this, (byte) 0);
        this.t5 = new q69(this);
        this.J5 = new i89();
        this.K5 = hwa.n;
        this.Q5 = new Paint();
        this.R5 = new e79(this);
        this.T5 = new k69(this);
        this.U5 = new y95();
        this.e6 = new kf8(this, (byte) 8);
        this.f6 = new m69(this);
        this.l6 = 1.0f;
        this.m6 = new fo0(0, new s49(this, (byte) 8), i83.h, 380L, true);
        this.s6 = new h69(this, (byte) 1);
        this.y6 = new i69(this, (byte) 2);
        this.z6 = null;
        this.C6 = new float[2];
        this.G6 = new RectF();
        this.J6 = new SparseIntArray();
        this.L6 = null;
        this.M6 = -1;
        this.S6 = new int[3];
        this.T6 = -1.0f;
        x95 x95Var = new x95();
        this.m7 = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.n7 = jn0Var;
        this.p7 = new Paint();
        this.u7 = new int[7];
        this.U = e0bVar;
        jn0Var.g = new oo9(0, false);
    }

    public static void E3(Activity activity, boolean z) {
        if (activity == null) {
            return;
        }
        ee eeVar = new ee(3, null, activity);
        eeVar.m0 = false;
        eeVar.show();
        Utilities.e.b(new w37(eeVar, z, activity, (byte) 17));
    }

    public static void H2(View view) {
        if (view instanceof RecyclerView) {
            view.invalidate();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                H2(viewGroup.getChildAt(i));
            }
        }
    }

    public static void H3(FrameLayout frameLayout, float f) {
        int i;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(w7 * f);
        frameLayout.setAlpha(1.0f - f);
        if (f < 1.0f) {
            i = 0;
        } else {
            i = 4;
        }
        frameLayout.setVisibility(i);
    }

    public static void M3(int i, View view) {
        if (view != null && view.getLayoutParams() != null && view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            if (view.isLaidOut()) {
                view.setBottom(view.getTop() + i);
            } else {
                view.requestLayout();
            }
        }
    }

    public static void N3(g3b g3bVar, boolean z, boolean z2) {
        int i;
        if (wz8.B(g3bVar)) {
            g3bVar.Y(z, z2);
        } else if (g3bVar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            g3bVar.setVisibility(i);
        }
    }

    public static void S1(View view, Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        if (view != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            RectF rectF2 = v7;
            if (s3d.c(view, viewGroup, rectF2) && RectF.intersects(rectF2, rectF)) {
                um0.b(new uc0(view, (byte) 8), canvas, rectF, view, viewGroup, (int) (view.getAlpha() * 255.0f));
            }
        }
    }

    public static SpannableStringBuilder c2(String str, int i, f6c f6cVar) {
        int u0 = j6c.u0(i, f6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        zm4 zm4Var = new zm4(9);
        zm4Var.w = str;
        if (zm4Var.c != null) {
            zm4Var.c = null;
            zm4Var.a();
        }
        zm4Var.f = u0;
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, 0, spannableStringBuilder.length(), 0);
        zm4[] zm4VarArr = (zm4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zm4.class);
        if (zm4VarArr != null) {
            for (zm4 zm4Var2 : zm4VarArr) {
                zm4Var2.getClass();
                zm4Var2.f = j6c.u0(i, f6cVar);
                zm4Var2.r = i;
                zm4Var2.s = f6cVar;
                zm4Var2.n = true;
            }
        }
        return spannableStringBuilder;
    }

    public static void e3(String str, StringBuilder sb) {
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

    public static ProfileActivity i3(long j) {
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

    public final float A2(int i) {
        View subtitleTextView;
        t3b t3bVar;
        t12 t12Var = this.p5;
        if (t12Var != null && !(t12Var instanceof zw1) && t12Var.r() != null) {
            db2 r = this.p5.r();
            if (i == 0) {
                subtitleTextView = r.getTitleTextView();
                t3bVar = this.f;
            } else {
                subtitleTextView = r.getSubtitleTextView();
                t3bVar = this.r;
            }
            float textSize = t3bVar.getPaint().getTextSize();
            if ((subtitleTextView instanceof t3b) && textSize > 0.0f) {
                return ((t3b) subtitleTextView).getPaint().getTextSize() / textSize;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final void A3(float f, float f2) {
        float U1;
        int i;
        float max = Math.max(0.0f, Math.min(1.0f, (this.T1 - v2()) / ((this.a.getMeasuredWidth() - f2) - w2())));
        if (this.T1 < v2() && max < 0.33f) {
            U1 = y40.A(f, 72.0f, 24.0f, 42.0f);
        } else {
            U1 = cm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, max * 3.0f));
        }
        if (this.actionBar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
        float translationY = this.actionBar.getTranslationY();
        float O = ((cm.O(8.0f) + (cm.M(42.0f) * U1)) * f) + ((float) Math.floor(translationY + (cyb.e(f, 1.0f, currentActionBarHeight, i) - (cm.p * 21.0f))));
        this.i2 = (cm.M(7.0f) * f) + cm.M(1.3f) + O;
        this.k2 = (((float) Math.floor(cm.p * 11.0f)) * f) + O + cm.M(24.0f);
    }

    public final void A4(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        float f;
        boolean z2;
        if ((this.y0 != null || this.z0 != null) && (aVar = this.actionBar) != null && this.simpleActionBar != null) {
            if (aVar.getOccupyStatusBar()) {
                f = cm.m;
            } else {
                f = 0.0f;
            }
            int M = cm.M(7.0f);
            float right = this.simpleActionBar.getBackButton().getRight() + M;
            float menuPillLeft = this.simpleActionBar.getMenuPillLeft() - M;
            g69 g69Var = this.y0;
            boolean z3 = false;
            if (g69Var != null) {
                float x = fr1.x(this.actionBar.getHeight(), f, 2.0f, f);
                if (Math.abs(right - g69Var.j0) <= 0.1f && Math.abs(menuPillLeft - g69Var.k0) <= 0.1f && Math.abs(x - g69Var.l0) <= 0.1f) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                g69Var.j0 = right;
                g69Var.k0 = menuPillLeft;
                if (z) {
                    g69Var.q0.e(true, menuPillLeft);
                }
                g69Var.l0 = x;
                if (z2) {
                    g69Var.invalidate();
                }
            }
            ga9 ga9Var = this.z0;
            if (ga9Var != null) {
                float x2 = fr1.x(this.actionBar.getHeight(), f, 2.0f, f);
                int w2 = w2();
                if (Math.abs(right - ga9Var.w) > 0.1f || Math.abs(menuPillLeft - ga9Var.x) > 0.1f || Math.abs(x2 - ga9Var.y) > 0.1f) {
                    z3 = true;
                }
                ga9Var.w = right;
                ga9Var.x = menuPillLeft;
                if (z) {
                    ga9Var.J.e(true, menuPillLeft);
                }
                ga9Var.y = x2;
                ga9Var.I = w2 + x2;
                if (z3) {
                    ga9Var.invalidate();
                }
            }
        }
    }

    public final float B2(float f, int i, View view) {
        View G;
        float left;
        int paddingLeft;
        t12 t12Var = this.p5;
        if (t12Var != null && !(t12Var instanceof zw1) && this.fragmentView != null && (view.getParent() instanceof View)) {
            db2 r = this.p5.r();
            org.telegram.ui.ActionBar.a actionBar = ((org.telegram.ui.ActionBar.e) this.p5).getActionBar();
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
                bp3 bp3Var = this.o5;
                if (bp3Var != null && bp3Var.getFragmentView() != null) {
                    G = this.o5.getFragmentView();
                } else {
                    G = this.p5.G();
                }
                RectF rectF = this.G6;
                if (s3d.c(view2, G, rectF)) {
                    float f2 = rectF.left;
                    if (s3d.c((View) view.getParent(), this.fragmentView, rectF)) {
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

    public final void B3() {
        u59 u59Var = this.a;
        if (u59Var != null && this.c != null && u59Var.getChildCount() > 0 && !this.O6) {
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
                this.M6 = i2;
                int top = view.getTop();
                this.N6 = top;
                if (this.M6 == 0 && !this.s2 && top > v2()) {
                    this.N6 = v2();
                }
                this.c.g1(i2, view.getTop() - this.a.getPaddingTop());
            }
        }
    }

    public final void B4() {
        try {
            l69 l69Var = this.X;
            if (l69Var != null && (l69Var.getForeground() instanceof ColorDrawable)) {
                ((ColorDrawable) this.X.getForeground()).setColor(lq2.o(j6c.u0(j6c.X5, this.D0), 100));
            }
            float f = this.q6;
            Drawable drawable = this.H;
            int[] iArr = this.u7;
            if (drawable != null) {
                int T0 = cm.T0(f, 1.0f, j6c.u0(j6c.ii, this.D0), j6c.u0(j6c.xj, this.D0));
                int i = iArr[6];
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                if (T0 != i) {
                    drawable.setColorFilter(new PorterDuffColorFilter(T0, mode));
                }
                iArr[6] = T0;
            }
            Drawable drawable2 = this.q7;
            if (drawable2 != null) {
                int q2 = q2(j6c.P6);
                int i2 = iArr[3];
                PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                if (q2 != i2) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(q2, mode2));
                }
                iArr[3] = q2;
            }
            Drawable drawable3 = this.r7;
            if (drawable3 != null) {
                int q22 = q2(j6c.p8);
                int i3 = iArr[4];
                PorterDuff.Mode mode3 = PorterDuff.Mode.MULTIPLY;
                if (q22 != i3) {
                    drawable3.setColorFilter(new PorterDuffColorFilter(q22, mode3));
                }
                iArr[4] = q22;
            }
            Drawable drawable4 = this.s7;
            if (drawable4 != null) {
                int u0 = j6c.u0(j6c.z8, this.D0);
                int i4 = iArr[5];
                PorterDuff.Mode mode4 = PorterDuff.Mode.SRC_IN;
                if (u0 != i4) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(u0, mode4));
                }
                iArr[5] = u0;
            }
            mq2 mq2Var = this.t7;
            if (mq2Var != null) {
                mq2Var.y = j6c.u0(j6c.fk, this.D0);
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
            pj4.g(e, true);
        }
    }

    public final float C2() {
        if (this.W != null) {
            return this.W.getVisibilityFactor() * cm.M(22.0f);
        }
        return 0.0f;
    }

    public final void C3(boolean z) {
        int i = this.Q4;
        if (i >= 0) {
            if (z) {
                wg6 wg6Var = new wg6(getParentActivity(), 2, 0.6f);
                wg6Var.a = this.Q4;
                wg6Var.p = -this.a.getPaddingTop();
                this.c.v0(wg6Var);
                return;
            }
            this.c.g1(i, -this.a.getPaddingTop());
        }
    }

    public final void C4() {
        boolean z;
        TLRPC.UserFull userFull;
        if (this.b1 == null) {
            return;
        }
        if (this.H2 == null && (((userFull = this.z2) != null && userFull.ttl_period > 0) || (this.y2 != null && dg2.y(13, this.I2) && this.y2.ttl_period > 0))) {
            z = true;
        } else {
            z = false;
        }
        cm.W3(this.b1, z, 0.8f, true, this.u5);
    }

    public final int D2() {
        float f;
        if (this.t1) {
            return 0;
        }
        if (this.i1 != 0 && dg2.c0(getMessagesController().M0(Long.valueOf(this.i1)))) {
            if (f3()) {
                f = 24.0f;
            } else {
                f = 38.0f;
            }
            return cm.M(f);
        }
        return cm.M(50.0f);
    }

    public final ValueAnimator D3(final boolean z) {
        float f;
        boolean z2;
        int i;
        if (z) {
            cm.Y2(getParentActivity(), this.classGuid);
            cm.j3(getParentActivity(), this.classGuid);
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Z1.cancel();
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.setActive(!z);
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
        g3(true);
        this.b0.setVisibility(0);
        this.f.setVisibility(0);
        this.r.setVisibility(0);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        aVar.E(z2);
        int i2 = 8;
        if (this.Y1 > 0.5f) {
            i = 0;
        } else {
            i = 8;
        }
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            g3bVar.setVisibility(i);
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
                RectF rectF = ProfileActivity.v7;
                ProfileActivity.this.a3(ofFloat, f3, z);
            }
        });
        ofFloat.addListener(new u69(this, z, (byte) 0));
        if (!z) {
            this.b5 = true;
            B3();
            cm.X2(getParentActivity(), this.classGuid);
            this.S.setPreventMoving(true);
        }
        ofFloat.setDuration(220L);
        ofFloat.setInterpolator(i83.f);
        this.Z1 = ofFloat;
        return ofFloat;
    }

    public final void D4(boolean z) {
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
        this.x6 = z2;
        W1();
        ei9 ei9Var = this.s;
        if (ei9Var != null && ei9Var.getVisibility() != 8) {
            ei9 ei9Var2 = this.s;
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = cm.m;
            } else {
                i2 = 0;
            }
            ei9Var2.setTranslationY((((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i2) + this.T1) + this.X1) - cm.M(29.5f));
            if (i3 > 0 && !this.a2 && !this.v1 && (this.u0 == null || this.S2 == -1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.i1 != 0) {
                if (dg2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0 && (this.H3 != -1 || this.I3 != -1)) {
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
                    ei9 ei9Var3 = this.s;
                    if (z3) {
                        ei9Var3.setTag(null);
                    } else {
                        ei9Var3.setTag(0);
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
                        this.w.addListener(new i69(this, (byte) 3));
                        this.w.start();
                    } else {
                        ei9 ei9Var4 = this.s;
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.2f;
                        }
                        ei9Var4.setScaleX(f);
                        ei9 ei9Var5 = this.s;
                        if (z3) {
                            f2 = 1.0f;
                        }
                        ei9Var5.setScaleY(f2);
                        ei9 ei9Var6 = this.s;
                        if (z3) {
                            f3 = 1.0f;
                        }
                        ei9Var6.setAlpha(f3);
                    }
                }
            }
        } else {
            z3 = false;
        }
        g69 g69Var = this.y0;
        if (g69Var != null) {
            float measuredWidth = this.c0.getMeasuredWidth() - cm.M(40.0f);
            if (this.actionBar.getOccupyStatusBar()) {
                i = cm.m;
            } else {
                i = 0;
            }
            g69Var.m0 = measuredWidth;
            g69Var.o0 = z3;
            g69Var.n0 = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i;
            g69Var.invalidate();
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            if (this.actionBar.getOccupyStatusBar()) {
                i4 = cm.m;
            }
            ga9Var.setExpandCoords(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i4 + this.T1 + this.X1);
        }
    }

    @Override
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    public final c83 E2() {
        int i;
        float f;
        c83 c83Var = this.M;
        if (c83Var == null) {
            this.y = j6c.O1.getConstantState().newDrawable().mutate();
            this.L = j6c.P1.getConstantState().newDrawable().mutate();
            uo7 uo7Var = this.I6;
            if (uo7Var != null) {
                boolean o = uo7Var.o(j6c.I.o());
                uo7 uo7Var2 = this.I6;
                if (o) {
                    i = uo7Var2.k();
                } else {
                    i = uo7Var2.i();
                }
                if (j6c.I.o()) {
                    f = -0.1f;
                } else {
                    f = -0.08f;
                }
                int a = j6c.a(0.1f, f, i);
                Drawable drawable = this.y;
                int T0 = cm.T0(this.q6, 1.0f, a, j6c.u0(j6c.xj, this.D0));
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable.setColorFilter(T0, mode);
                this.L.setColorFilter(cm.T0(this.q6, 1.0f, -1, j6c.u0(j6c.X5, this.D0)), mode);
            }
            c83 c83Var2 = new c83(new pq2(this.y, this.L), getParentActivity().getDrawable(2131232832));
            this.M = c83Var2;
            return c83Var2;
        }
        return c83Var;
    }

    public final void E4() {
        mxa mxaVar;
        hya hyaVar;
        mi6 mi6Var;
        int u0;
        int u02;
        int u03;
        int i;
        int u04;
        int u05;
        int u06;
        this.J6.clear();
        h89 h89Var = this.g1;
        if (h89Var != null) {
            h89Var.a(this.I6, true);
        }
        f69 f69Var = this.r;
        if (f69Var != null) {
            if (f69Var.getTag() instanceof Integer) {
                u06 = j6c.u0(((Integer) this.r.getTag()).intValue(), this.D0);
            } else {
                u06 = j6c.u0(j6c.v8, this.D0);
            }
            this.r.setTextColor(lq2.f(this.o2, N1(u06, Boolean.valueOf(this.N0[0])), -1275068417));
        }
        f89 f89Var = this.b7;
        float f = -0.1f;
        if (f89Var != null) {
            f89Var.a(lq2.f(this.o2, j6c.p1(0.5f, j6c.a(0.18f, -0.1f, this.f1)), 603979775));
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i2 = -1;
        if (aVar != null) {
            if (this.I6 != null) {
                u04 = -1;
            } else {
                u04 = j6c.u0(j6c.p8, this.D0);
            }
            aVar.J(lq2.f(this.q6, u04, j6c.u0(j6c.s8, this.D0)), false);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            uo7 uo7Var = this.I6;
            if (uo7Var != null) {
                u05 = 1090519039;
            } else if (uo7Var != null) {
                u05 = 553648127;
            } else {
                u05 = j6c.u0(j6c.Z7, this.D0);
            }
            aVar2.I(lq2.f(this.q6, u05, j6c.u0(j6c.t8, this.D0)), false);
        }
        if (this.y != null) {
            uo7 uo7Var2 = this.I6;
            if (uo7Var2 != null) {
                int g = uo7Var2.g();
                boolean o = this.I6.o(j6c.I.o());
                uo7 uo7Var3 = this.I6;
                if (o) {
                    i = uo7Var3.k();
                } else {
                    i = uo7Var3.i();
                }
                int f2 = lq2.f(0.4f, g, i);
                if (!j6c.I.o()) {
                    f = -0.08f;
                }
                u03 = j6c.a(0.1f, f, f2);
            } else {
                u03 = j6c.u0(j6c.ii, this.D0);
            }
            this.y.setColorFilter(cm.T0(this.q6, 1.0f, u03, j6c.u0(j6c.xj, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        if (this.L != null) {
            if (this.I6 != null) {
                u02 = -1;
            } else {
                u02 = j6c.u0(j6c.ji, this.D0);
            }
            this.L.setColorFilter(cm.T0(this.q6, 1.0f, u02, j6c.u0(j6c.X5, this.D0)), PorterDuff.Mode.MULTIPLY);
        }
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            if (this.I6 != null) {
                u0 = -1;
            } else {
                u0 = j6c.u0(j6c.ei, this.D0);
            }
            mu1Var.setTextColor(lq2.f(this.o2, lq2.f(this.q6, u0, j6c.u0(j6c.xj, this.D0)), -1));
        }
        u80 u80Var = this.d1;
        if (u80Var != null && (mi6Var = (mi6) u80Var.e) != null) {
            mi6Var.invalidate();
        }
        Drawable drawable = this.x;
        if (drawable != null) {
            if (this.I6 == null) {
                i2 = lq2.f(this.W1, j6c.u0(j6c.ad, this.D0), -1);
            }
            drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        }
        ta9 ta9Var = this.f0;
        if (ta9Var != null) {
            ta9Var.setColor(this.I6);
        }
        cm.e0(this.a, new x49(this, (byte) 2));
        s59 s59Var = this.R;
        if (s59Var != null && (hyaVar = s59Var.z0) != null) {
            hyaVar.updateColors();
        }
        s59 s59Var2 = this.R;
        if (s59Var2 != null && (mxaVar = s59Var2.O) != null) {
            mxaVar.p();
        }
        F4();
        e4();
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.f(true, true);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
    }

    public final boolean F2() {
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

    public final void F3() {
        r49 r49Var = this.d0;
        if (r49Var != null) {
            if (this.v1) {
                r49Var.I = (byte) 6;
            } else if (this.t1) {
                r49Var.I = (byte) 5;
            } else if (this.v2) {
                r49Var.I = (byte) 2;
            } else if (this.h1 != 0) {
                r49Var.I = (byte) 0;
            } else if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                if (dg2.T(M0)) {
                    boolean n0 = dg2.n0(M0);
                    r49 r49Var2 = this.d0;
                    if (n0) {
                        r49Var2.I = (byte) 3;
                        return;
                    } else if (dg2.c0(M0)) {
                        r49Var2.I = (byte) 4;
                        return;
                    } else {
                        r49Var2.I = (byte) 1;
                        return;
                    }
                }
                this.d0.I = (byte) 3;
            }
        }
    }

    public final void F4() {
        if (this.s != null) {
            try {
                int u0 = j6c.u0(j6c.gi, this.D0);
                int u02 = j6c.u0(j6c.hi, this.D0);
                int u03 = j6c.u0(j6c.fi, this.D0);
                if (this.I6 != null && j6c.c1(u0)) {
                    u0 = j6c.a(0.05f, -0.04f, this.I6.c(false));
                    uo7 uo7Var = this.I6;
                    if (uo7Var != null) {
                        int d = uo7Var.d(j6c.I.o());
                        u02 = j6c.z(j6c.I.o(), j6c.u0(j6c.p6, this.D0), d, u02, d);
                    }
                    u03 = -1;
                }
                ei9 ei9Var = this.R6;
                ei9 ei9Var2 = this.s;
                int[] iArr = this.S6;
                if (ei9Var != ei9Var2 || iArr[0] != u0 || iArr[1] != u02 || iArr[2] != u03) {
                    this.R6 = ei9Var2;
                    iArr[0] = u0;
                    iArr[1] = u02;
                    iArr[2] = u03;
                    Drawable mutate = this.fragmentView.getContext().getResources().getDrawable(2131231206).mutate();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
                    pq2 pq2Var = new pq2(mutate, j6c.f0(cm.M(56.0f), u0, u02), 0, 0);
                    int M = cm.M(56.0f);
                    int M2 = cm.M(56.0f);
                    pq2Var.e = M;
                    pq2Var.f = M2;
                    this.s.setBackground(pq2Var);
                    this.s.setColorFilter(new PorterDuffColorFilter(u03, mode));
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void G2() {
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

    public final void G3(float r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.G3(float):void");
    }

    @Override
    public final boolean I() {
        return false;
    }

    public final boolean I2() {
        if (this.I2 != null) {
            return getMessagesController().m2(this.I2);
        }
        ep7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.z2;
        messagesController.getClass();
        return ep7.Q2(userFull);
    }

    public final void I3(float f) {
        this.j6 = f;
        q89 q89Var = this.i6;
        if (q89Var != null) {
            q89Var.c(f);
        }
        o4();
    }

    public final boolean J2(db2 db2Var) {
        String str;
        t12 t12Var = this.p5;
        if (((t12Var instanceof zw1) && !((zw1) t12Var).A4) || !(db2Var.getSubtitleTextView() instanceof t3b)) {
            return false;
        }
        CharSequence text = ((t3b) db2Var.getSubtitleTextView()).getText();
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

    public final void J3(TLRPC.ChatFull chatFull) {
        boolean z;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        this.y2 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.p1 == 0) {
                this.p1 = -j;
                getMediaDataController().g0(this.p1, this.classGuid, this.j1);
            }
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.setChatInfo(this.y2);
        }
        e69 e69Var = this.r0;
        if (e69Var != null && !this.t1) {
            e69Var.setChatInfo(this.y2);
        }
        g69 g69Var = this.y0;
        if (g69Var != null && (chatFull3 = this.y2) != null) {
            g69Var.setStories(chatFull3.stories);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setHasStories(f3());
        }
        i2();
        if (this.i1 != 0) {
            boolean z2 = g31.a;
            if (!getMessagesController().O3() && (chatFull2 = this.y2) != null && chatFull2.stargifts_available) {
                z = true;
            } else {
                z = false;
            }
            this.W0.Q(38, z);
            r49 r49Var = this.d0;
            if (r49Var != null) {
                r49Var.o(3, z);
            }
        }
    }

    public final boolean K2() {
        if (this.u0 != null && !this.v1) {
            return true;
        }
        return false;
    }

    public final void K3(TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2;
        if (this.c0 != null && (tL_emojiStatusCollectible2 = this.g7) != tL_emojiStatusCollectible) {
            if (tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible == null || tL_emojiStatusCollectible2.collectible_id != tL_emojiStatusCollectible.collectible_id) {
                this.g7 = tL_emojiStatusCollectible;
                pr5 pr5Var = this.d7;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                if (tL_emojiStatusCollectible != null && !TextUtils.isEmpty(tL_emojiStatusCollectible.slug)) {
                    this.f7 = null;
                    this.d7 = new pr5(getParentActivity(), 3);
                    this.e7 = j6c.s(tL_emojiStatusCollectible.center_color | (-16777216), j6c.p1(0.5f, tL_emojiStatusCollectible.pattern_color | (-16777216)));
                    this.d7.setPadding(cm.M(4.0f), 0, cm.M(4.0f), cm.M(2.0f));
                    this.d7.k(j6c.p1(0.5f, tL_emojiStatusCollectible.text_color | (-16777216)));
                    this.c0.addView(this.d7, zdf.c(24.0f, -1));
                    this.d7.w(9.33f);
                    pr5 pr5Var2 = this.d7;
                    Typeface o = cm.o();
                    pr5Var2.L.x(o);
                    pr5Var2.N.setTypeface(o);
                    this.d7.v(tL_emojiStatusCollectible.title);
                    pr5 pr5Var3 = this.d7;
                    pr5Var3.d = -1L;
                    pr5Var3.o(5.66f, 2.66f, 5.66f, 2.66f);
                    pr5 pr5Var4 = this.d7;
                    pr5Var4.getClass();
                    pr5Var4.H = cm.O(4.0f);
                    pr5Var4.I = cm.O(2.66f);
                    this.d7.t();
                    this.d7.s(16.0f);
                    this.d7.x();
                    this.d7.setOnClickListener(new i59(this, tL_emojiStatusCollectible.slug, (byte) 1));
                    if (this.T1 < cm.M(82.0f)) {
                        this.f7 = Boolean.FALSE;
                        this.d7.setAlpha(0.0f);
                    }
                    c4();
                    pr5 pr5Var5 = this.d7;
                    Objects.requireNonNull(pr5Var5);
                    cm.g3(new ph(pr5Var5, (byte) 7), 6000L);
                }
            }
        }
    }

    public final void L1() {
        u59 u59Var = this.a;
        if (u59Var != null) {
            m7c.c0(u59Var, true);
            s59 s59Var = this.R;
            if (s59Var != null && s59Var.getParent() != this.a) {
                m7c.c0(this.R, true);
                cm.d0(this.R, new ao0((byte) 12));
            }
            cm.e0(this.a, new ao0((byte) 12));
            this.a.invalidate();
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(this.a6);
            }
            f69 f69Var = this.r;
            if (f69Var != null) {
                f69Var.setTextColor(this.b6);
            }
            e4();
            o4();
            B4();
            s59 s59Var2 = this.R;
            if (s59Var2 != null) {
                hya hyaVar = s59Var2.z0;
                if (hyaVar != null) {
                    hyaVar.updateColors();
                }
                eya eyaVar = s59Var2.I0;
                if (eyaVar != null) {
                    eyaVar.updateColors();
                }
                ep3 ep3Var = s59Var2.G0;
                if (ep3Var != null) {
                    ep3Var.invalidate();
                }
            }
            if (this.S5 != isLightStatusBar()) {
                this.S5 = !this.S5;
                v18.e().k(v18.w4, Boolean.TRUE);
            }
        }
    }

    public final void L2() {
        boolean z;
        TLRPC.Document document;
        if (this.e0 == null) {
            if (MediaController.x().U0 != null && MediaController.x().U0.a == this.currentAccount && MediaController.x().U0.b == a()) {
                this.e0 = MediaController.x().U0;
            } else {
                zo7 zo7Var = new zo7(this.currentAccount, a());
                this.e0 = zo7Var;
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && (document = userFull.saved_music) != null) {
                    ArrayList arrayList = zo7Var.c;
                    arrayList.clear();
                    zo7Var.b();
                    arrayList.add(0, zo7Var.d(document));
                }
            }
        }
        if (!this.e0.c.isEmpty()) {
            if (MediaController.x().U0 == this.e0 && MediaController.x().H((ug7) this.e0.c.get(0))) {
                z = true;
            } else {
                MediaController.x().j();
                z = false;
            }
            MediaController.x().U0 = this.e0;
            MediaController.x().V0.clear();
            MediaController.x().V0.addAll(this.e0.c);
            if (!z) {
                MediaController.x().Q((ug7) this.e0.c.get(0));
            }
            showDialog(new z30(getParentActivity(), this.D0));
        }
    }

    public final void L3(boolean z) {
        Drawable s = this.i0.getImageReceiver().s();
        String str = null;
        if (s instanceof rwc) {
            this.i0.w(null, null, s);
        } else if (s instanceof gn) {
            gn gnVar = (gn) s;
            this.i0.w(null, null, gnVar);
            if (z) {
                gnVar.f(this.i0);
            }
        } else {
            qy5 D = this.r0.D(0);
            if (D != null && D.p == 2) {
                str = "avatar";
            }
            this.i0.w(D, str, s);
        }
    }

    @Override
    public final void M(float f) {
        bn5 bn5Var = this.k0;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(f);
        this.r0.O(this.O2, f);
    }

    public final void M1() {
        org.telegram.ui.ActionBar.a aVar;
        int i;
        if (this.R != null && (aVar = this.actionBar) != null) {
            if (aVar.getOccupyStatusBar()) {
                i = cm.m;
            } else {
                i = 0;
            }
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
            int[] iArr = m0b.h2;
            int y = ny6.y(6.666f, zh0.h(currentActionBarHeight - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()), currentActionBarHeight);
            this.u6 = zh0.g(i) + currentActionBarHeight + y;
            boolean z = this.K5;
            if (z) {
                this.R.setPagesBackground(new br4(this, (byte) 29));
            }
            this.R.n1(y, this.u6, zh0.g(this.l7), this.l7 + this.j7);
            if (!z) {
                currentActionBarHeight += cm.M(44.0f);
            }
            this.v6 = currentActionBarHeight;
            m4();
            U1();
        }
    }

    public final void M2(float f, float f2, int i) {
        switch (i) {
            case 0:
                boolean z = this.t1;
                if (z) {
                    if (z) {
                        j2();
                        return;
                    }
                    return;
                } else if (this.h1 != 0) {
                    t3();
                    return;
                } else if (this.i1 != 0) {
                    if (dg2.c0(getMessagesController().M0(Long.valueOf(this.i1)))) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new zw1(bundle), false);
                            return;
                        }
                        return;
                    } else if (!j2()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.i1);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new zw1(bundle2), false);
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
                n3(this.d0, f, f2, true);
                return;
            case 2:
                u3();
                return;
            case 3:
                l3();
                return;
            case 4:
                o3();
                return;
            case 5:
            case 10:
            case 11:
                k3(false);
                return;
            case 6:
                k3(true);
                return;
            case 7:
                m3(true);
                return;
            case 8:
                or9.A0(a(), this);
                return;
            case 9:
                d3(false);
                return;
            case 12:
                getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                ee eeVar = new ee(3, this.D0, getParentActivity());
                eeVar.r(200L);
                ep7.s1(this.currentAccount).O1().j(a(), new cd5(this, eeVar, (byte) 24), true, this.D0);
                return;
            case 13:
                j3(true);
                return;
            case 14:
                q3();
                return;
            case 15:
                TLRPC.User f3 = getUserConfig().f();
                if (f3 != null) {
                    y56 K = y56.K(this, this.d0);
                    K.w = false;
                    K.i = (byte) 3;
                    K.b(2131232334, on6.M0(2131746106, null), new wh6(this, (byte) 26), false);
                    K.b(2131232117, on6.M0(2131746284, null), new o59(f3, (byte) 0), false);
                    K.b(2131232130, on6.M0(2131746226, null), new wh6(this, (byte) 27), false);
                    K.o0 = true;
                    K.d0(f - cm.M(8.0f), this.d0.getMeasuredHeight() - cm.M(16.0f));
                    K.c0();
                    return;
                }
                return;
            case 16:
                presentFragment(new UserInfoActivity());
                return;
            case 17:
                presentFragment(new ata(null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void N() {
        C3(false);
    }

    public final int N1(int i, Boolean bool) {
        int i2;
        if (this.I6 != null) {
            int u0 = j6c.u0(j6c.m8, this.D0);
            int f = lq2.f(0.5f, this.I6.m(j6c.I.o()), this.I6.n(j6c.I.o()));
            if (!j6c.c1(u0)) {
                if (bool != null && !bool.booleanValue()) {
                    return j6c.a(-0.2f, 0.2f, j6c.p1(0.7f, f));
                }
                return f;
            }
            boolean o = j6c.I.o();
            if (bool != null && !bool.booleanValue()) {
                i2 = j6c.p1(0.7f, f);
            } else {
                i2 = f;
            }
            return j6c.z(o, u0, f, i, i2);
        }
        return i;
    }

    public final void N2(Context context, long j, TL_payments.connectedBotStarRef connectedbotstarref) {
        int i = this.currentAccount;
        if (connectedbotstarref == null) {
            ti1.R0(context, i, this.z2.starref_program, getUserConfig().e(), this.D0, false);
        } else {
            ti1.S0(context, i, connectedbotstarref, j, this.D0);
        }
    }

    public final void O1() {
        int f;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && this.f != null && this.g1 != null && this.W0 != null && this.T0 != null && this.U0 != null && this.V0 != null && this.s0 != null) {
            float f2 = this.q6;
            h69 h69Var = this.s6;
            h69Var.getClass();
            h69Var.b(aVar, f2);
            if (this.q6 <= 0.0f && this.o2 > 0.0f) {
                mu1 mu1Var = this.f;
                int i = -1;
                if (this.I6 != null) {
                    f = -1;
                } else {
                    f = lq2.f(this.o2, j6c.u0(j6c.ei, this.D0), -1);
                }
                mu1Var.setTextColor(f);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.I6 == null) {
                    i = lq2.f(this.o2, j6c.u0(j6c.p8, this.D0), -1);
                }
                aVar2.J(i, false);
            }
        }
    }

    public final void O2(Boolean bool) {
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
            ep7.s1(i).U(this.i5, j3);
        } else {
            ep7.s1(i).f0(this.i5, this.h5, j3);
        }
        this.h5 = 0;
        r4(false, false);
        d41 d41Var = new d41(getParentActivity(), this.D0);
        d41Var.h(2131623982, new String[0]);
        d41Var.b.setText(on6.M0(2131746010, null));
        d51.b0(this).b(d41Var, 1500).j();
    }

    public final void O3(k79 k79Var) {
        if (this.r5 == k79Var) {
            return;
        }
        this.r5 = k79Var;
        cm.e0(this.a, new x49(this, (byte) 0));
    }

    public final void P1() {
        int i;
        int i2;
        if (this.z6 != null) {
            ValueAnimator valueAnimator = this.n2;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.n2.cancel();
            }
            float l = Utilities.l(this.T1 / this.I1);
            if (l > 0.0f) {
                float f = (l - 0.5f) / 0.5f;
                int i3 = 0;
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cm.m;
                } else {
                    i = 0;
                }
                float translationY = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + i) - cm.M(21.0f));
                this.f2 = cm.U1(0.42f, this.z6[0], l);
                this.d2 = cm.U1(this.F6, this.z6[1], l);
                this.e2 = cm.U1(translationY, this.z6[2], l);
                this.g2 = cm.U1(this.z6[11], 0.0f, l);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.b0.setTranslationX(this.d2);
                this.b0.setTranslationY(this.e2);
                bdb bdbVar = this.W;
                if (bdbVar != null) {
                    bdbVar.setAlpha(l);
                }
                this.i0.setAlpha(1.0f);
                this.b0.setAlpha(1.0f);
                g69 g69Var = this.y0;
                if (g69Var != null) {
                    g69Var.invalidate();
                }
                ga9 ga9Var = this.z0;
                if (ga9Var != null) {
                    ga9Var.h = cm.U1(0.0f, this.z6[4], f);
                    this.z0.n = cm.U1(0.0f, this.z6[5], l);
                    ga9 ga9Var2 = this.z0;
                    ga9Var2.r = true;
                    ga9Var2.invalidate();
                }
                f89 f89Var = this.b7;
                if (f89Var != null) {
                    f89Var.setAlpha((int) cm.U1(0.0f, this.z6[6], l));
                }
                float M = (((this.f2 * 100.0f) / 42.0f) * cm.M(42.0f)) - cm.M(42.0f);
                this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + M);
                this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + M);
                this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + M);
                this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                float U1 = cm.U1(A2(0), this.z6[7], l);
                if (this.actionBar.getOccupyStatusBar()) {
                    i2 = cm.m;
                } else {
                    i2 = 0;
                }
                float currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f;
                float floor = ((float) Math.floor(this.actionBar.getTranslationY() + ((currentActionBarHeight + i2) - (cm.p * 21.0f)))) + cm.M(1.3f);
                float O = cm.O(22.7f) + floor;
                this.i2 = cm.U1(floor, this.z6[8], l);
                this.k2 = cm.U1(O, this.z6[9], l);
                float M2 = (this.F6 - cm.M(109.0f)) + cm.M(48.0f);
                float U12 = cm.U1(B2(M2, 0, this.f), this.z6[12], l);
                float U13 = cm.U1(B2(M2 + this.x5, 1, this.r) - this.x5, this.z6[13], l);
                this.f.setTranslationX(U12);
                this.f.setTranslationY(this.i2);
                this.r.setTranslationX(this.x5 + U13);
                this.r.setTranslationY(this.k2);
                this.h2 = U12;
                this.j2 = U13;
                this.f.setScaleX(U1);
                this.f.setScaleY(U1);
                float U14 = cm.U1(A2(1), 1.0f, l);
                this.r.setScaleX(U14);
                this.r.setScaleY(U14);
                c4();
                if (this.actionBar.getOccupyStatusBar()) {
                    i3 = cm.m;
                }
                i4(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3);
                h3((int) this.z6[10], l, true);
                r49 r49Var = this.d0;
                if (r49Var != null) {
                    r49Var.setAlpha(cm.U1(0.0f, this.z6[3], f));
                }
            }
        }
    }

    public final void P2(gk2[] gk2VarArr) {
        TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
        tL_messages_reportReaction.user_id = getMessagesController().o1(this.h1);
        tL_messages_reportReaction.peer = getMessagesController().j1(this.i5);
        tL_messages_reportReaction.id = this.h5;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_reportReaction, new hi2((byte) 4));
        gk2 gk2Var = gk2VarArr[0];
        if (gk2Var != null && gk2Var.b()) {
            getMessagesController().d0(-this.i5, getMessagesController().X1(Long.valueOf(this.h1)));
        }
        this.h5 = 0;
        r4(false, false);
        d51.b0(this).E(this.D0).j();
    }

    public final void P3(CharSequence charSequence) {
        this.w6 = charSequence;
        v4();
    }

    public final float Q1() {
        return Utilities.l((this.T1 - l2()) / w2());
    }

    public final void Q2(Context context, long j, View view, int i, float f, float f2) {
        TLRPC.User X1;
        TLRPC.ChatParticipant chatParticipant;
        int M;
        int M2;
        s79 s79Var;
        if (getParentActivity() != null) {
            this.a.I0();
            if (i == this.W3) {
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(this.h1));
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.starref_program != null) {
                    long e = getUserConfig().e();
                    hv0.g(this.currentAccount).f(getParentActivity(), e, this.h1, new pnc(this, context, e, (byte) 7));
                } else if (X12 != null && X12.bot_can_edit) {
                    presentFragment(new fc(this.h1));
                }
            } else if (i == this.U3) {
                boolean z = !getMessagesController().p2(j, this.j1, null);
                getNotificationsController().G(j, this.j1, z);
                d51.A(this, z, null).j();
                h4();
                int i2 = this.U3;
                if (i2 >= 0 && (s79Var = this.d) != null) {
                    s79Var.g(i2);
                }
            } else if (i == this.d4) {
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X13.id);
                bundle.putBoolean("addContact", true);
                bundle.putString("phone", this.l5);
                bundle.putString("first_name_card", this.m5);
                bundle.putString("last_name_card", this.n5);
                yx2 yx2Var = new yx2(bundle, this.D0);
                yx2Var.S = new p59(this, X13);
                presentFragment(yx2Var);
            } else if (i == this.a4) {
                TextView textView = (TextView) ek.f0(getParentActivity(), on6.M0(2131751467, null), on6.M0(2131751551, null), on6.M0(2131751550, null), on6.M0(2131751557, null), new x49(this, (byte) 1), this.D0, false).d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            } else if (i == this.b4) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = on6.M0(2131745815, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131745836, null);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-this.i5));
                gk2[] gk2VarArr = new gk2[1];
                if (M02 != null && dg2.w(2, M02)) {
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    gk2 gk2Var = new gk2(1, this.D0, getParentActivity());
                    gk2VarArr[0] = gk2Var;
                    gk2Var.setBackgroundDrawable(j6c.K0(false));
                    gk2VarArr[0].e(on6.M0(2131753713, null), "", true, false, false);
                    gk2 gk2Var2 = gk2VarArr[0];
                    if (on6.a0) {
                        M = cm.M(16.0f);
                    } else {
                        M = cm.M(8.0f);
                    }
                    if (on6.a0) {
                        M2 = cm.M(8.0f);
                    } else {
                        M2 = cm.M(16.0f);
                    }
                    gk2Var2.setPadding(M, 0, M2, 0);
                    linearLayout.addView(gk2VarArr[0], zdf.o(-1, -2));
                    gk2VarArr[0].setOnClickListener(new ef(gk2VarArr, (byte) 4));
                    alertDialog$Builder.n(linearLayout);
                }
                alertDialog$Builder.j(on6.M0(2131745834, null), new kk8(this, gk2VarArr, (byte) 15));
                alertDialog$Builder.g(on6.M0(2131752564, null), new ce8((byte) 15));
                TextView textView2 = (TextView) alertDialog$Builder.o().d(-1);
                if (textView2 != null) {
                    m7c.X(textView2, j6c.k7, null);
                }
            } else if (i == this.x4) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("chat_id", (int) (this.l1 & 4294967295L));
                presentFragment(new org.telegram.ui.ActionBar.e(bundle2));
            } else if (i == this.w4) {
                showDialog(ek.S(getParentActivity(), this.H2, this.D0).a);
            } else if (i == this.R3) {
                n3(view, f, f2, false);
            } else if (i == this.R4) {
                getMessagesController().u5(null, this.h1);
                if (d51.a(this)) {
                    d51.d(this, false).j();
                }
            } else if (i == this.e4) {
                js0.a(this, this.currentAccount, getMessagesController().X1(Long.valueOf(this.h1)));
            } else if (i == this.g4) {
                try {
                    this.actionBar.getActionBarMenuOnItemClick().b(9);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            } else if (i == this.Y3) {
                q3();
            } else if (i == this.Z3) {
                or9.A0(a(), this);
            } else if (i >= this.A4 && i < this.B4) {
                boolean isEmpty = this.G2.isEmpty();
                TLRPC.ChatFull chatFull = this.y2;
                if (!isEmpty) {
                    chatParticipant = chatFull.participants.participants.get(((Integer) this.G2.get(i - this.A4)).intValue());
                } else {
                    chatParticipant = chatFull.participants.participants.get(i - this.A4);
                }
                h(chatParticipant, false, false, view);
            } else if (i == this.C4) {
                r3();
            } else if (i == this.P3) {
                y3(f, f2, i, view);
            } else if (i == this.r4) {
                if (this.I2 != null) {
                    showDialog(new ns2(this, this.I2.linked_community_id, null, null));
                } else if (this.h1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null) {
                    showDialog(new ns2(this, X1.linked_community_id, null, null));
                }
            } else if (i == this.M3) {
                if (this.y2.location instanceof TLRPC.TL_channelLocation) {
                    vo6 vo6Var = new vo6(5);
                    vo6Var.p0 = -this.i1;
                    vo6Var.K0 = (TLRPC.TL_channelLocation) this.y2.location;
                    presentFragment(vo6Var);
                }
            } else if (i == this.S4) {
                m3(false);
            } else if (i == this.D4) {
                Bundle bundle3 = new Bundle();
                bundle3.putLong("chat_id", this.i1);
                bundle3.putInt("type", 2);
                mj2 mj2Var = new mj2(bundle3);
                mj2Var.J0(this.y2);
                presentFragment(mj2Var);
            } else if (i == this.E4) {
                presentFragment(new nw0(this.i1));
            } else if (i == this.F4) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", this.i1);
                bundle4.putInt("type", 1);
                mj2 mj2Var2 = new mj2(bundle4);
                mj2Var2.J0(this.y2);
                presentFragment(mj2Var2);
            } else if (i == this.G4) {
                this.V0.performClick();
            } else if (i == this.H4) {
                presentFragment(new xu0(0, this.h1));
            } else if (i == this.I4) {
                presentFragment(new xu0(1, this.h1));
            } else if (i == this.J4) {
                Bundle bundle5 = new Bundle();
                bundle5.putLong("chat_id", this.i1);
                bundle5.putBoolean("start_from_monetization", true);
                presentFragment(new njb(bundle5));
            } else if (i == this.M4) {
                Bundle bundle6 = new Bundle();
                bundle6.putLong("chat_id", this.i1);
                bundle6.putInt("type", 0);
                mj2 mj2Var3 = new mj2(bundle6);
                mj2Var3.J0(this.y2);
                presentFragment(mj2Var3);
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
                presentFragment(new nk6());
            } else if (i == this.r3) {
                presentFragment(new SessionsActivity(0));
            } else if (i == this.u3) {
                showDialog(ek.R(this, this.D0));
            } else if (i == this.v3) {
                l21.u(getParentActivity(), on6.M0(2131743760, null));
            } else if (i == this.w3) {
                l21.u(getParentActivity(), on6.M0(2131746389, null));
            } else if (i == this.z3) {
                E3(getParentActivity(), false);
            } else if (i == this.A3) {
                E3(getParentActivity(), true);
            } else if (i == this.B3) {
                pj4.a();
            } else if (i == this.C3) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.D0, getParentActivity());
                    String M03 = on6.M0(2131754105, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.X = M03;
                    eeVar2.V = on6.M0(2131689472, null);
                    alertDialog$Builder2.j(on6.M0(2131747437, null), new s49(this, (byte) 2));
                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar2);
                }
            } else if (i == this.k3) {
                presentFragment(new LanguageSelectActivity());
            } else if (i == this.Z2) {
                presentFragment(new ch1(null));
            } else if (i == this.a3) {
                presentFragment(new UserInfoActivity());
            } else if (i == this.X2) {
                presentFragment(new x8(3));
            } else if (i == this.S2) {
                q3();
            } else if (i == this.i4) {
                presentFragment(new PremiumPreviewFragment(0, "settings"));
            } else if (i == this.j4) {
                presentFragment(new fhb());
            } else if (i == this.k4) {
                presentFragment(new c0c());
            } else if (i == this.l4) {
                presentFragment(new PremiumPreviewFragment(1, "settings"));
            } else if (i == this.m4) {
                y65.b1(false, kl0.a(this.currentAccount).b());
            } else if (i == this.botPermissionLocation) {
                ss0 ss0Var = this.w2;
                if (ss0Var != null) {
                    ss0Var.k(!ss0Var.f(), new k39(this, view, (byte) 5));
                }
            } else if (i == this.botPermissionBiometry) {
                tq0 tq0Var = this.x2;
                if (tq0Var != null) {
                    tq0Var.f = true;
                    tq0Var.e = !tq0Var.e;
                    tq0Var.i();
                    ((b3c) view).setChecked(this.x2.e);
                }
            } else if (i == this.botPermissionEmojiStatus) {
                b3c b3cVar = (b3c) view;
                b3cVar.setChecked(!b3cVar.d());
                if (this.u4 > 0) {
                    getConnectionsManager().cancelRequest(this.u4, true);
                }
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                toggleuseremojistatuspermission.bot = getMessagesController().o1(this.h1);
                boolean d = b3cVar.d();
                toggleuseremojistatuspermission.enabled = d;
                TLRPC.UserFull userFull2 = this.z2;
                if (userFull2 != null) {
                    userFull2.bot_can_manage_emoji_status = d;
                }
                int sendRequest = getConnectionsManager().sendRequest(toggleuseremojistatuspermission, new ym7(this, r0, (byte) 14));
                this.u4 = sendRequest;
                int[] iArr = {sendRequest};
            } else if (i == this.S3) {
                this.U4 = !this.U4;
                B3();
                view.requestLayout();
                this.d.g(this.S3);
                int i3 = this.M6;
                if (i3 >= 0) {
                    this.c.g1(i3, this.N6 - this.a.getPaddingTop());
                }
            } else if (i == this.T3) {
                v3(false);
            } else if (i == this.U2) {
                if (this.z2 != null) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putLong("chat_id", this.z2.personal_channel_id);
                    presentFragment(new zw1(bundle7));
                }
            } else if (i == this.Y2) {
                n89 n89Var = this.c7;
                if ((n89Var == null || !n89Var.a()) && !g2(i, view)) {
                    l3c l3cVar = (l3c) view;
                    if (l3cVar.d.getDrawable() != null) {
                        p3(l3cVar.getImageView());
                    }
                }
            } else if (i == this.L3) {
                f2(i, view);
            } else {
                y3(f, f2, i, view);
            }
        }
    }

    public final void Q3(int i) {
        boolean z;
        SharedPreferences e1 = ep7.e1();
        if (!cm.R1()) {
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
            z4();
            if (e1.getBoolean("view_animations", true)) {
                this.M1 = i;
            } else if (i == 2) {
                this.q1 = true;
            }
        }
    }

    public final void R1() {
        int i;
        int i2 = 0;
        if (this.actionBar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        this.e2 = this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i) - cm.M(21.0f));
        this.f2 = 1.38f;
        float f = 0.0f;
        this.g2 = 0.0f;
        k2();
        z3();
        h3(0, 1.0f, true);
        this.h2 = (this.a.getMeasuredWidth() / 2.0f) - (((this.f.getExactWidth() * 1.12f) * 0.5f) + ((FrameLayout.LayoutParams) this.f.getLayoutParams()).leftMargin);
        float measuredWidth = this.a.getMeasuredWidth() / 2.0f;
        int i3 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).leftMargin;
        if (!this.y5) {
            i2 = this.r.getPaddingLeft();
        }
        this.j2 = measuredWidth - ((this.r.getExactWidth() * 0.5f) + (i3 + i2));
        if (!this.y5) {
            f = this.r.getPaddingLeft();
        }
        this.Y6 = f;
        if (this.M1 != 2) {
            this.y0.setAlpha(1.0f);
        }
        this.b0.setAlpha(1.0f);
        this.i0.setAlpha(1.0f);
    }

    public final void R2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.R2(int):void");
    }

    public final void R3(TLRPC.UserFull userFull, t89 t89Var, k89 k89Var) {
        boolean z;
        this.z2 = userFull;
        bdb bdbVar = this.W;
        if (bdbVar != null) {
            bdbVar.set(userFull.stars_rating);
        }
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setStories(this.z2.stories);
        }
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.c();
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setHasStories(f3());
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.setUserInfo(this.z2);
        }
        t89 t89Var2 = this.A2;
        if (t89Var2 == null) {
            this.A2 = t89Var;
        } else {
            t89Var = t89Var2;
        }
        if (t89Var == null) {
            t89Var = new t89(this.currentAccount);
            this.A2 = t89Var;
        }
        wh6 wh6Var = new wh6(this, (byte) 24);
        if (t89Var.c) {
            wh6Var.run();
        } else {
            t89Var.h.add(wh6Var);
        }
        this.A2.b(this.z2);
        k89 k89Var2 = this.C2;
        if (k89Var2 == null) {
            this.C2 = k89Var;
        } else {
            k89Var = k89Var2;
        }
        boolean z2 = true;
        if (k89Var == null) {
            k89Var = k89.c(this.currentAccount, this.z2, k89Var);
            this.C2 = k89Var;
            if (k89Var != null) {
                z = true;
            } else {
                z = false;
            }
            this.B2 = z;
        }
        if (k89Var != null) {
            wh6 wh6Var2 = new wh6(this, (byte) 20);
            if (k89Var.b) {
                wh6Var2.run();
            } else {
                k89Var.h.add(wh6Var2);
            }
        }
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            TL_account.RequirementToContact P2 = getMessagesController().P2(this.h1);
            if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                z2 = false;
            }
            g3bVar.Q(20, z2);
            boolean F2 = F2();
            g3b g3bVar2 = this.W0;
            if (F2) {
                g3bVar2.S(44);
            } else {
                g3bVar2.u(44);
            }
        }
    }

    public final void S2() {
        TLRPC.Document e;
        w41 h;
        if (this.N2 == null) {
            int i = 0;
            if (this.t1 && !getMessagesController().N3()) {
                ArrayList l = getMessagesController().m4.l(this.i1);
                if (l != null) {
                    TLRPC.TL_forumTopic tL_forumTopic = null;
                    while (tL_forumTopic == null) {
                        if (i < l.size()) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i);
                            if (tL_forumTopic2 != null && tL_forumTopic2.id == this.j1) {
                                tL_forumTopic = tL_forumTopic2;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                    long j = tL_forumTopic.icon_emoji_id;
                    if (j != 0 && (e = rm.e(this.currentAccount, j)) != null && (h = d51.b0(this).h(e, 1, new x49(this, (byte) 3))) != null) {
                        h.j();
                    }
                }
            } else if (h2()) {
            } else {
                s3(false);
            }
        }
    }

    public final void S3(View view, float f) {
        boolean z;
        int i;
        if (this.s2) {
            if (this.t2) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cm.m;
                } else {
                    i = 0;
                }
                this.a.C0(0, ((view.getTop() - this.a.getMeasuredWidth()) - l2()) + currentActionBarHeight + i, i83.h);
                return;
            }
            this.a.C0(0, view.getTop() - v2(), i83.h);
            return;
        }
        if (l2() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f2 = this.T1;
            if (f2 > 0.0f && ((f2 < v2() * 0.6f || f < -1000.0f) && this.T1 > l2() * 0.6f)) {
                this.a.C0(0, (int) (this.T1 - l2()), i83.h);
                return;
            }
        }
        if (z) {
            float f3 = this.T1;
            if (f3 > 0.0f && f3 < l2() * 0.6f) {
                this.a.C0(0, (int) this.T1, i83.h);
                return;
            }
        }
        if (!z) {
            float f4 = this.T1;
            if (f4 > 0.0f && f < -1000.0f) {
                this.a.C0(0, (int) f4, i83.h);
                return;
            }
        }
        if (this.T1 > 0.0f) {
            this.a.C0(0, view.getTop() - v2(), i83.h);
        }
    }

    public final void T1() {
        co9 co9Var;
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
                    co9Var = null;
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
                    u59 u59Var = this.a;
                    View I = u59Var.I(view);
                    if (I != null) {
                        co9Var = u59Var.W(I);
                    }
                    co9Var = (lm9) co9Var;
                }
                if (view == null) {
                    top = 0;
                } else {
                    top = view.getTop();
                }
                if (co9Var != null) {
                    i = co9Var.b();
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
                    a = dff.a((-top) / cm.M(12.0f), 0.0f, 1.0f);
                }
                if (this.l6 != a) {
                    this.l6 = a;
                    n4();
                }
                if (this.u0 == null && this.actionBar.r0) {
                    z = true;
                } else {
                    z = false;
                }
                int i4 = this.Q4;
                if (i4 != -1 && !z) {
                    lm9 lm9Var = (lm9) this.a.N(i4);
                    if (lm9Var != null && lm9Var.a.getTop() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (this.r6 != z) {
                    this.r6 = z;
                    U1();
                    AnimatorSet animatorSet = this.o6;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = this.p6;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    p4(true);
                    v4();
                    A4(false);
                    ArrayList arrayList = new ArrayList();
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!z) {
                        f = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(aVar, this.s6, f));
                    this.R.z0.setOpen(z);
                    if (z) {
                        arrayList.add(ObjectAnimator.ofFloat(this, this.s5, 0.0f));
                    }
                    if (this.y0 != null || this.z0 != null) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new v49(this, (byte) 2));
                        arrayList.add(ofFloat);
                    }
                    W1();
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.o6 = animatorSet3;
                    animatorSet3.playTogether(arrayList);
                    this.o6.setInterpolator(i83.f);
                    this.o6.addListener(new i69(this, (byte) 1));
                    this.o6.setDuration(150L);
                    this.o6.start();
                    v18.e().k(v18.w4, Boolean.TRUE);
                }
                float f2 = i2;
                if (this.T1 != f2 && !this.K1) {
                    this.T1 = f2;
                    this.g1.invalidate();
                    if (this.M1 != 0) {
                        if (this.T1 > l2()) {
                            z2 = true;
                        }
                        this.P1 = z2;
                    }
                    g3(true);
                }
            }
        }
    }

    public final void T2(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = kj4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = kj4.y(1000, tL_photos_photo.photo.video_sizes);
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
            if (x != null && this.M2 != null) {
                kj4.H(this.currentAccount);
                File L = kj4.L(x, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.M2, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M2.volume_id);
                sb.append("_");
                String h = cyb.h(sb, this.M2.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                py5.z().P(h, cyb.h(sb2, x.location.local_id, "@50_50"), qy5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                kj4.H(this.currentAccount);
                new File(str).renameTo(kj4.L(y, "mp4", true, true));
            } else if (x2 != null && this.N2 != null) {
                kj4.H(this.currentAccount);
                File L2 = kj4.L(x2, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.N2, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.h1);
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(Y1, false);
            }
        }
        if (!cm.R1() && !this.r2 && this.i0.getImageReceiver().D() && !cm.D1()) {
            z = true;
        } else {
            z = false;
        }
        this.s2 = z;
        this.M2 = null;
        this.N2 = null;
        e69 e69Var = this.r0;
        e69Var.L0 = true;
        e69Var.O0 = this.O2;
        e69Var.u1 = null;
        e69Var.v1 = null;
        e69Var.setCreateThumbFromParent(false);
        w4(true);
        U3(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ep7.z5));
        getNotificationCenter().k(v18.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void T3() {
        d79[] d79VarArr;
        kf8 kf8Var;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        q89 q89Var = new q89(this.glassEngine, baseSimpleGlass);
        this.i6 = q89Var;
        boolean z = this.K5;
        if (z && q89Var.l != (kf8Var = this.J5.r)) {
            q89Var.l = kf8Var;
            q89Var.b();
        }
        q89 q89Var2 = this.i6;
        float n2 = n2();
        if (q89Var2.o != n2) {
            q89Var2.o = n2;
            q89Var2.b();
        }
        m69 m69Var = this.f6;
        if (z) {
            s59 s59Var = this.R;
            jn0 jn0Var = this.i6.g;
            ep3 ep3Var = s59Var.G0;
            hya hyaVar = s59Var.z0;
            if (hyaVar != null) {
                hn0 c = jn0Var.c(hyaVar, m69Var, false);
                c.s(cm.M(18.0f));
                c.r(cm.M(6.666f));
                hyaVar.setBlurredBackground(c);
                hyaVar.invalidate();
                if (ep3Var != null) {
                    hn0 c2 = jn0Var.c(ep3Var, m69Var, false);
                    c2.s(cm.M(24.0f));
                    c2.r(cm.M(7.0f));
                    ep3Var.setBlurredBackground(c2);
                    ep3Var.invalidate();
                }
                s59Var.O1 = jn0Var;
                s59Var.P1 = m69Var;
                mxa mxaVar = s59Var.O;
                if (mxaVar != null) {
                    mxaVar.k(jn0Var, m69Var);
                }
            }
        }
        if (z && (d79VarArr = this.h6) != null) {
            for (d79 d79Var : d79VarArr) {
                hn0 c3 = this.i6.g.c(d79Var, m69Var, false);
                c3.r(cm.M(8.0f));
                c3.s(cm.M(22.0f));
                d79Var.setBackground(c3);
            }
        }
        h89 h89Var = this.g1;
        if (h89Var != null) {
            q89 q89Var3 = this.i6;
            int i = h89Var.L;
            boolean z2 = h89Var.c;
            if (q89Var3.j != i || q89Var3.k != z2) {
                q89Var3.j = i;
                q89Var3.k = z2;
                q89Var3.b();
            }
        }
        this.i6.c(this.j6);
        r49 r49Var = this.d0;
        if (r49Var != null) {
            r49Var.setGlassFactory(this.i6.c);
        }
        ta9 ta9Var = this.f0;
        if (ta9Var != null) {
            ta9Var.setGlassFactory(this.i6.c);
        }
        this.simpleActionBar.setButtonsGlass(this.i6.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(this.v5, this.simpleActionBar, this.D0);
        z2b z2bVar = this.simpleActionBar;
        q89 q89Var4 = this.i6;
        jn0 jn0Var2 = q89Var4.e;
        z95 z95Var = q89Var4.f;
        z2bVar.E0 = jn0Var2;
        z2bVar.F0 = z95Var;
        z2bVar.setBackground(null);
        this.d6 = pfe.l(this.D0);
        this.simpleActionBar.setButtonsGlassColorProvider(this.e6);
        o4();
        baseSimpleGlass.p = this.o7;
        View view = new View(getParentActivity());
        this.t6 = view;
        view.setAlpha(0.0f);
        this.v5.getViewTreeObserver().addOnPreDrawListener(new od(this, (byte) 7));
        this.R.f(this.t6);
        int u0 = j6c.u0(j6c.U6, this.D0);
        y95 y95Var = this.U5;
        y95Var.a(u0);
        h95 b = baseSimpleGlass.b(this.t6);
        this.W5 = b;
        if (z) {
            b.K = y95Var;
            b.w = true;
            b.updateColors();
            b.invalidateSelf();
        }
        this.t6.setBackground(this.W5);
        View view2 = new View(getParentActivity());
        this.Y5 = view2;
        h95 b2 = baseSimpleGlass.b(view2);
        this.V5 = b2;
        if (z) {
            b2.K = y95Var;
            b2.w = true;
            b2.updateColors();
            b2.invalidateSelf();
        }
        this.Y5.setBackground(this.V5);
        b79 b79Var = this.v5;
        b79Var.addView(this.Y5, b79Var.indexOfChild(this.c0), zdf.e(-1, 0, 48));
        this.glassEngine.b(this.a);
        this.R.setPagesGlassEngine(this.glassEngine);
        this.R.setOnTopPanelShiftChanged(new wh6(this, (byte) 23));
        M1();
        l4();
    }

    @Override
    public final void U(boolean z, boolean z2) {
        bn5 bn5Var = this.k0;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(0.0f);
    }

    public final void U1() {
        int i;
        s59 s59Var = this.R;
        if (s59Var != null) {
            if (!this.r6 && this.q6 <= 0.0f) {
                i = 0;
            } else {
                i = Integer.MAX_VALUE;
            }
            s59Var.setPagesVisibleOverscanTop(i);
        }
    }

    public final void U2(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.M2 = fileLocation;
            this.N2 = photoSize2.location;
            this.i0.m(qy5.e(fileLocation), "50_50", this.t0, null);
            if (this.S2 != -1) {
                x4();
                s79 s79Var = this.d;
                if (s79Var != null) {
                    s79Var.f();
                }
                g3(true);
            }
            e69 e69Var = this.r0;
            qy5 e = qy5.e(this.N2);
            this.O2 = e;
            e69Var.A(e, qy5.e(this.M2));
            U3(true, false);
        } else if (this.M2 == null) {
            return;
        } else {
            if (photoSize != null) {
                this.M2 = photoSize.location;
            }
            if (photoSize2 != null) {
                this.N2 = photoSize2.location;
            }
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
            this.K6 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ym7(this, str, (byte) 15));
        }
        this.actionBar.w().requestLayout();
    }

    public final void U3(boolean z, boolean z2) {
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
            bn5 bn5Var = this.k0;
            if (z) {
                bn5Var.setVisibility(0);
                this.j0.playTogether(ObjectAnimator.ofFloat(this.k0, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(bn5Var, View.ALPHA, 0.0f));
            }
            this.j0.setDuration(180L);
            this.j0.addListener(new u69(this, z, (byte) 1));
            this.j0.start();
            return;
        }
        bn5 bn5Var2 = this.k0;
        if (z) {
            bn5Var2.setAlpha(1.0f);
            this.k0.setVisibility(0);
            return;
        }
        bn5Var2.setAlpha(0.0f);
        this.k0.setVisibility(4);
    }

    public final void V1() {
        float alpha;
        boolean z;
        byte b = this.M1;
        float f = 0.0f;
        boolean z2 = true;
        if (b == 1 && (!this.u5 || this.J1)) {
            this.T6 = 0.0f;
        } else if (b == 2 && (!this.u5 || this.J1)) {
            f69 f69Var = this.r;
            if (f69Var == null) {
                alpha = 0.0f;
            } else {
                alpha = f69Var.getAlpha();
            }
            this.T6 = alpha;
        } else {
            int i = (this.h1 > ztc.h(this.currentAccount).n ? 1 : (this.h1 == ztc.h(this.currentAccount).n ? 0 : -1));
            float f2 = this.o2;
            float f3 = this.w5;
            if (i == 0) {
                this.T6 = (1.0f - f3) * f2;
            } else {
                this.T6 = f2 * f3;
            }
        }
        if (this.h1 == ztc.h(this.currentAccount).n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.y5) {
            this.x5 = cm.M(28.0f) * this.T6;
            f69 f69Var2 = this.r;
            if (f69Var2 != null) {
                f69Var2.setTranslationX(x2(this.X6, this.Z6));
                this.c0.invalidate();
            }
        }
        if (z) {
            if (this.y5) {
                f = this.o2;
            }
        } else if (this.z5) {
            f = this.T6;
        }
        f89 f89Var = this.b7;
        if (f89Var != null) {
            f89Var.e = 1.0f - f;
            f89Var.invalidateSelf();
        }
        if (f <= 0.5f) {
            z2 = false;
        }
        this.W6 = z2;
        v4();
    }

    public final void V2(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w41 Q = d51.b0(this).Q(2131623990, 36, on6.M0(2131746464, null));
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
                String M0 = on6.M0(2131746460, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131746461, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                showDialog(eeVar);
                return;
            }
            return;
        }
        xv2.v(null, 2131743401, d51.b0(this), 2131624012, 36);
    }

    public final void V3() {
        boolean z;
        jz0 jz0Var;
        wy0 wy0Var;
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
            jz0 i2 = wz8.i(getParentActivity(), false, 1, null);
            wy0 wy0Var2 = i2.z0;
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            final LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), 2131231168, 0, 0, this.D0);
            if (a() != ztc.h(this.currentAccount).e()) {
                z = true;
            } else {
                z = false;
            }
            limitPreviewView.setHideNegativeValues(z);
            limitPreviewView.setStarRating(userFull.stars_rating);
            limitPreviewView.setTranslationY(-cm.M(14.0f));
            linearLayout.addView(limitPreviewView, zdf.t(-1, -2, 17, 0, 20, 0, 10));
            if (userFull.stars_my_pending_rating != null) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                linearLayout.addView(frameLayout, zdf.t(-1, -2, 17, 40, -12, 40, 20));
                int i3 = 2;
                mi6[] mi6VarArr = new mi6[2];
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = i3;
                    byte b4 = b3;
                    c41 c41Var = new c41(parentActivity, null, (byte) 6);
                    mi6VarArr[i4] = c41Var;
                    c41Var.setGravity(17);
                    mi6VarArr[i4].setTextSize(1, 12.0f);
                    m7c.X(mi6VarArr[i4], j6c.s6, null);
                    m7c.G(mi6VarArr[i4], j6c.Rc, null);
                    frameLayout.addView(mi6VarArr[i4], zdf.e(-1, -1, 119));
                    mi6 mi6Var = mi6VarArr[i4];
                    if (i4 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    mi6Var.setAlpha(f);
                    mi6 mi6Var2 = mi6VarArr[i4];
                    if (i4 == 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    mi6Var2.setScaleX(f2);
                    mi6 mi6Var3 = mi6VarArr[i4];
                    if (i4 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.8f;
                    }
                    mi6Var3.setScaleY(f3);
                    i4++;
                    i3 = i5;
                    b3 = b4;
                }
                final byte b5 = b3;
                int i6 = i3;
                final hi7 hi7Var = new hi7(mi6VarArr, (byte) 20);
                if (a() == ztc.h(this.currentAccount).e()) {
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
                    objArr = mi6VarArr;
                    jz0Var = i2;
                    m7c.X(mi6VarArr[b5], j6c.k7, null);
                    if (b6 != 0) {
                        objArr[b5].setText(cm.V2(on6.H(',', "StarRatingLevelNegativeYou", (int) j3)));
                    } else {
                        Chronometer chronometer = objArr[b5];
                        Object[] objArr2 = new Object[1];
                        objArr2[b5] = gl3.k(ztc.w0, a());
                        chronometer.setText(cm.V2(on6.a0(null, null, 2131744696, objArr2)));
                    }
                    wy0Var = wy0Var2;
                    b2 = b5;
                } else {
                    jz0Var = i2;
                    objArr = mi6VarArr;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String H = on6.H(',', "StarRatingFuture", max);
                    String H2 = on6.H(',', "StarRatingFuturePendingPoints", (int) j6);
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[b5] = H;
                    charSequenceArr[1] = "\n";
                    charSequenceArr[i6] = H2;
                    spannableStringBuilder.append(TextUtils.concat(charSequenceArr));
                    spannableStringBuilder.append((CharSequence) " ");
                    wy0Var = wy0Var2;
                    spannableStringBuilder.append((CharSequence) cm.G2(cm.Q2(on6.M0(2131744710, null), -1, i6, new Runnable() {
                        @Override
                        public final void run() {
                            byte b7 = b5;
                            hi7 hi7Var2 = hi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.v7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    hi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.v7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    hi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    }, null), true));
                    b2 = b5;
                    objArr[b5].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b7 = b2;
                            hi7 hi7Var2 = hi7Var;
                            TLRPC.UserFull userFull2 = userFull;
                            LimitPreviewView limitPreviewView2 = limitPreviewView;
                            switch (b7) {
                                case 0:
                                    RectF rectF = ProfileActivity.v7;
                                    limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                    hi7Var2.a(Boolean.TRUE);
                                    return;
                                default:
                                    RectF rectF2 = ProfileActivity.v7;
                                    limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                    hi7Var2.a(Boolean.FALSE);
                                    return;
                            }
                        }
                    });
                    objArr[b2].setText(spannableStringBuilder);
                }
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                String H3 = on6.H(',', "StarRatingFuturePreview1", max);
                String H4 = on6.H(',', "StarRatingFuturePreview2", (int) j6);
                CharSequence[] charSequenceArr2 = new CharSequence[3];
                charSequenceArr2[b2] = H3;
                charSequenceArr2[1] = "\n";
                charSequenceArr2[2] = H4;
                spannableStringBuilder2.append(TextUtils.concat(charSequenceArr2));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) cm.G2(cm.Q2(on6.M0(2131744709, null), -1, 2, new Runnable() {
                    @Override
                    public final void run() {
                        byte b7 = b5;
                        hi7 hi7Var2 = hi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                hi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                hi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                }, null), true));
                objArr[1].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b7 = b2;
                        hi7 hi7Var2 = hi7Var;
                        TLRPC.UserFull userFull2 = userFull;
                        LimitPreviewView limitPreviewView2 = limitPreviewView;
                        switch (b7) {
                            case 0:
                                RectF rectF = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_rating, userFull2.stars_my_pending_rating);
                                hi7Var2.a(Boolean.TRUE);
                                return;
                            default:
                                RectF rectF2 = ProfileActivity.v7;
                                limitPreviewView2.d(userFull2.stars_my_pending_rating, userFull2.stars_rating);
                                hi7Var2.a(Boolean.FALSE);
                                return;
                        }
                    }
                });
                objArr[1].setText(spannableStringBuilder2);
            } else {
                jz0Var = i2;
                wy0Var = wy0Var2;
            }
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(cm.o());
            textView.setGravity(17);
            textView.setText(on6.M0(2131744691, null));
            textView.setTextSize(1, 20.0f);
            int i7 = j6c.A6;
            m7c.X(textView, i7, this.D0);
            linearLayout.addView(textView, zdf.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(parentActivity);
            textView2.setGravity(17);
            if (userFull.id == ztc.h(this.currentAccount).e()) {
                textView2.setText(cm.V2(on6.M0(2131744692, null)));
                i = 1;
            } else {
                i = 1;
                le9.r(null, null, 2131744722, new Object[]{gl3.k(ztc.w0, a())}, textView2);
            }
            textView2.setTextSize(i, 14.0f);
            m7c.X(textView2, i7, this.D0);
            linearLayout.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 12));
            n09 n09Var = new n09(parentActivity, this.D0);
            n09Var.a.l(on6.M0(2131744690, null), false);
            String M0 = on6.M0(2131744725, null);
            int i8 = j6c.xi;
            n09Var.b.setText(on6.V(null, null, 2131744721, c2(M0, i8, this.D0)));
            n09Var.d.setVisibility(8);
            ImageView imageView = n09Var.c;
            imageView.setImageResource(2131231839);
            f6c f6cVar = this.D0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            m7c.s(imageView, i7, f6cVar, mode);
            linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            n09 n09Var2 = new n09(parentActivity, this.D0);
            n09Var2.a.l(on6.M0(2131744689, null), false);
            n09Var2.b.setText(on6.V(null, null, 2131744720, c2(on6.M0(2131744725, null), i8, this.D0)));
            n09Var2.d.setVisibility(8);
            ImageView imageView2 = n09Var2.c;
            imageView2.setImageResource(2131231903);
            m7c.s(imageView2, i7, this.D0, mode);
            linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            n09 n09Var3 = new n09(parentActivity, this.D0);
            n09Var3.a.l(on6.M0(2131744688, null), false);
            String M02 = on6.M0(2131744723, null);
            if (j6c.I.o()) {
                u0 = lq2.f(0.25f, j6c.u0(j6c.g6, this.D0), -16777216);
            } else {
                u0 = j6c.u0(j6c.s6, this.D0);
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(M02);
            zm4 zm4Var = new zm4(9);
            zm4Var.w = M02;
            if (zm4Var.c != null) {
                zm4Var.c = null;
                zm4Var.a();
            }
            zm4Var.f = u0;
            zm4Var.n = false;
            spannableStringBuilder3.setSpan(zm4Var, 0, spannableStringBuilder3.length(), 0);
            n09Var3.b.setText(on6.V(null, null, 2131744719, spannableStringBuilder3));
            n09Var3.d.setVisibility(8);
            ImageView imageView3 = n09Var3.c;
            imageView3.setImageResource(2131231887);
            m7c.s(imageView3, i7, this.D0, mode);
            linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            f71 f71Var = new f71(this.D0, parentActivity, true);
            f71Var.setOnClickListener(new n00(wy0Var, (byte) 1));
            f71Var.i(pcb.h2(on6.M0(2131743410, null)), false, true);
            linearLayout.addView(f71Var, zdf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            jz0 jz0Var2 = jz0Var;
            jz0Var2.Q = linearLayout;
            jz0Var2.show();
        }
    }

    @Override
    public final void W() {
        e0b e0bVar;
        s59 s59Var = this.R;
        if (s59Var != null && (e0bVar = this.U) != null) {
            s59Var.setNewMediaCounts(e0bVar.c);
        }
        if (this.d != null) {
            r4(false, false);
        }
        c0();
        if (this.z2 != null) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void W1() {
        boolean z;
        bdb bdbVar = this.W;
        if (bdbVar != null) {
            if (!this.r6 && this.x6) {
                z = true;
            } else {
                z = false;
            }
            bdbVar.setVisibility(z);
        }
    }

    public final boolean W2(boolean[] zArr, boolean z, org.telegram.ui.ActionBar.e eVar, TLRPC.TL_error tL_error) {
        boolean z2;
        zArr[0] = false;
        if (tL_error == null || !"INVITE_REQUEST_SENT".equals(tL_error.text)) {
            return true;
        }
        ep7.s1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.l1, System.currentTimeMillis()).commit();
        Activity parentActivity = getParentActivity();
        if (dg2.T(this.I2) && !this.I2.megagroup) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = d86.s1;
        d86.y0(parentActivity, this, d51.b0(this), z2);
        if (!z || this.S4 != -1) {
            x4();
            s79 s79Var = this.d;
            if (s79Var != null) {
                s79Var.f();
            }
        }
        if (eVar instanceof zw1) {
            ((zw1) eVar).dc(false, true);
        }
        return false;
    }

    public final void W3() {
        int i;
        int i2;
        Long l;
        if (this.n6 != null) {
            return;
        }
        zha[] zhaVarArr = new zha[1];
        Rect rect = cm.Q;
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            Drawable rightDrawable = mu1Var.getRightDrawable();
            mu1 mu1Var2 = this.f;
            if (rightDrawable == null) {
                rect.set(mu1Var2.getWidth() - 1, (this.f.getHeight() / 2) - 1, this.f.getWidth() + 1, (this.f.getHeight() / 2) + 1);
            } else {
                rect.set(mu1Var2.getRightDrawable().getBounds());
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
        int M = (-(this.c0.getHeight() - rect.centerY())) - cm.M(i3);
        Point point = cm.q;
        int min = (int) Math.min(cm.M(324.0f), point.x * 0.95f);
        int centerX = rect.centerX();
        int b = dff.b(centerX - (min / 2), 0, point.x - min);
        Activity parentActivity = getParentActivity();
        Integer valueOf = Integer.valueOf(Math.max(0, centerX - b));
        if (this.I2 == null) {
            i2 = 0;
        } else {
            i2 = 9;
        }
        n69 n69Var = new n69(this, this, parentActivity, valueOf, i2, this.D0, i3, zhaVarArr);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 != null) {
            n69Var.setExpireDateHint(gl3.g(X1.emoji_status));
        }
        Long l2 = this.I;
        if (l2 != null) {
            n69Var.setSelected(l2);
        } else {
            pm pmVar = this.J;
            if (pmVar != null) {
                Drawable drawable = pmVar.f[0];
                if (drawable instanceof rm) {
                    l = Long.valueOf(((rm) drawable).h());
                    n69Var.setSelected(l);
                }
            }
            l = null;
            n69Var.setSelected(l);
        }
        n69Var.setSaveState(3);
        n69Var.x(this.J, this.f);
        o69 o69Var = new o69(this, n69Var);
        this.n6 = o69Var;
        zhaVarArr[0] = o69Var;
        int[] iArr = new int[2];
        mu1 mu1Var3 = this.f;
        if (mu1Var3 != null) {
            mu1Var3.getLocationOnScreen(iArr);
        }
        zhaVarArr[0].showAsDropDown(this.fragmentView, b, M, 51);
        zhaVarArr[0].a();
    }

    public final void X1(int i) {
        boolean y0 = m0b.y0(this.R.getClosestTab());
        if (i == this.h7 && y0 == this.i7) {
            return;
        }
        this.h7 = i;
        this.i7 = y0;
        if (y0) {
            f71[] f71VarArr = this.F5;
            if (i > 0) {
                f71VarArr[0].i(on6.G(i, "HideStoriesFromAlbum", new Object[0]), true, true);
            } else {
                f71VarArr[0].i(this.E5, true, true);
            }
        } else if (i <= 0 && ep7.s1(this.currentAccount).l5()) {
            this.F5[0].i(this.D5, true, true);
        } else {
            this.F5[0].i(on6.G(i, "ArchiveStories", new Object[0]), true, true);
        }
    }

    public final void X2(TLRPC.User user, String str, boolean z, boolean z2) {
        a2c.c(getParentActivity(), this.currentAccount, a(), user, str, z, z2, this.D0);
    }

    public final void X3() {
        int i = 0;
        this.R.z0.setReordering(false);
        s59 s59Var = this.R;
        hya hyaVar = s59Var.z0;
        if (s59Var.i1 != null && hyaVar != null) {
            boolean o0 = s59Var.o0();
            ArrayList arrayList = new ArrayList();
            ArrayList<Integer> tabIds = hyaVar.getTabIds();
            int size = tabIds.size();
            while (i < size) {
                Integer num = tabIds.get(i);
                i++;
                TLRPC.ProfileTab Y = m0b.Y(num.intValue(), o0);
                if (Y != null) {
                    arrayList.add(Y);
                }
            }
        }
        this.R.R1(true);
        this.H5.animate().translationY(cm.M(69.0f)).setDuration(180L).setInterpolator(i83.h).withEndAction(new wh6(this, (byte) 17)).start();
        d51.b0(this).Q(2131623990, 36, "Tab order changed.").j();
    }

    public final void Y1(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.Y1(boolean):void");
    }

    public final void Y2() {
        ep7.s1(this.currentAccount).j0(null);
        this.Y.I(0);
        this.Z.I(0);
    }

    public final void Y3() {
        int u0;
        int u02;
        if (!this.t2) {
            f69 f69Var = this.r;
            if (f69Var != null) {
                Object tag = f69Var.getTag();
                boolean z = tag instanceof Integer;
                f69 f69Var2 = this.r;
                if (z) {
                    f69Var2.setTextColor(N1(j6c.u0(((Integer) tag).intValue(), this.D0), Boolean.valueOf(this.N0[0])));
                } else {
                    f69Var2.setTextColor(N1(j6c.u0(j6c.v8, this.D0), Boolean.TRUE));
                }
            }
            Drawable drawable = this.x;
            int i = -1;
            if (drawable != null) {
                if (this.I6 != null) {
                    u02 = -1;
                } else {
                    u02 = j6c.u0(j6c.ad, this.D0);
                }
                drawable.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
            }
            oaa oaaVar = this.O;
            if (oaaVar != null) {
                oaaVar.b(j6c.u0(j6c.b8, this.D0));
            }
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(j6c.u0(j6c.ei, this.D0));
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                if (this.I6 == null) {
                    i = j6c.u0(j6c.p8, this.D0);
                }
                aVar.J(i, false);
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (this.I6 != null) {
                    u0 = 553648127;
                } else {
                    u0 = j6c.u0(j6c.Z7, this.D0);
                }
                aVar2.I(u0, false);
            }
        }
        e4();
        E4();
    }

    public final void Z1(Context context) {
        int i;
        this.d1 = new u80(context, this.W0.getPopupLayout().getSwipeBack(), new t59(this), false, 0, this.D0);
        if (this.l1 > 0 || this.h1 > 0) {
            int u0 = j6c.u0(j6c.h6, this.D0);
            u80 u80Var = this.d1;
            mi6 mi6Var = (mi6) u80Var.e;
            if (mi6Var != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) on6.M0(2131753834, null));
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) cm.N2(on6.M0(2131753833, null), u0, new a00(u80Var, (byte) 7)));
                mi6Var.setText(spannableStringBuilder);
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
        mbc a = mbc.a(i);
        this.w0 = a;
        this.c1 = this.W0.i(0, a, on6.M0(2131753832, null), (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.d1.b);
        this.W0.a(-1);
        a4();
    }

    public final void Z2(TLRPC.User user) {
        int i;
        if (this.d4 >= 0) {
            if (this.Q4 == -1) {
                x4();
                this.d.f();
            } else {
                r4(false, false);
            }
        }
        if (this.Q4 == -1) {
            if (!this.r2 && !cm.R1()) {
                int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                if (this.actionBar.getOccupyStatusBar()) {
                    i = cm.m;
                } else {
                    i = 0;
                }
                int i2 = currentActionBarHeight + i;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredWidth(), 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.a.getMeasuredHeight(), 0);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    s79 s79Var = this.d;
                    if (i3 >= s79Var.f.R2) {
                        break;
                    }
                    co9 a = s79Var.a(null, s79Var.d(i3));
                    View view = a.a;
                    this.d.t(a, i3);
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 += view.getMeasuredHeight();
                    i3++;
                }
                int max = Math.max(0, this.fragmentView.getMeasuredHeight() - ((v2() + i4) + i2));
                u59 u59Var = this.a;
                u59Var.setPadding(0, u59Var.getPaddingTop(), 0, max);
            } else {
                this.a.setPadding(0, v2(), 0, 0);
                this.n2.cancel();
                float[] fArr = this.q2;
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                G3(1.0f);
                this.T1 = v2();
            }
        }
        this.P.m(this.l1, user, 8);
    }

    public final void Z3() {
        int i;
        float f;
        la6 la6Var;
        if (this.d0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = cm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            r49 r49Var = this.d0;
            boolean z = this.J1;
            r49Var.e = z;
            if (z && this.M1 == 2 && (la6Var = this.b0) != null) {
                this.d0.f = this.b0.getY() + (this.b0.getScaleY() * la6Var.getHeight());
                this.d0.setAlpha(this.W1);
                r49 r49Var2 = this.d0;
                r49Var2.x = cm.M(74.0f);
                r49Var2.setTranslationY(this.a.getMeasuredWidth());
                r49Var2.invalidate();
            } else {
                r49Var.f = -1.0f;
                float f2 = i2;
                float f3 = this.T1 + f2;
                if (!this.O4 && !this.P4) {
                    f = 0.0f;
                } else {
                    f = 25.0f;
                }
                float M = f3 - cm.M(f);
                float min = Math.min(cm.M(74.0f), M - f2);
                r49 r49Var3 = this.d0;
                r49Var3.x = min;
                r49Var3.setTranslationY(M - min);
                r49Var3.invalidate();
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
        if (this.fragmentView != null && this.Q6 && this.C2 != null && getParentActivity() != null) {
            n89 n89Var = this.c7;
            if (n89Var != null) {
                n89Var.b(this.C2);
                this.c7.invalidate();
                return;
            }
            n89 n89Var2 = new n89(this, this.C2);
            this.c7 = n89Var2;
            ((FrameLayout) this.fragmentView).addView(n89Var2, zdf.e(-1, -1, 55));
        }
    }

    public final void a3(ValueAnimator valueAnimator, float f, boolean z) {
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
        g3(true);
        this.a.setAlpha(f2);
        this.b.setAlpha(1.0f - this.Y1);
        this.b.setScaleX((this.Y1 * 0.05f) + 1.0f);
        this.b.setScaleY((this.Y1 * 0.05f) + 1.0f);
        this.S.setAlpha(1.0f - f2);
        this.b0.setAlpha(f2);
        this.i0.setAlpha(f2);
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setAlpha(f2);
        }
        this.f.setAlpha(f2);
        f69 f69Var = this.r;
        if (!this.r6) {
            f4 = f2;
        }
        f69Var.setAlpha(f4);
        this.X0.getSearchField().setAlpha(f3);
        if (z && this.Y1 < 0.7f) {
            g3b g3bVar = this.X0;
            if (g3bVar.J.getWidth() != 0 && !g3bVar.e.isFocused()) {
                g3bVar.e.requestFocus();
                cm.H3(g3bVar.e);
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
        g3b g3bVar2 = this.W0;
        if (g3bVar2 != null) {
            g3bVar2.setVisibility(i2);
            this.W0.setAlpha(f2);
        }
        this.X0.setVisibility(i2);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (this.Y1 >= 0.5f) {
            z2 = false;
        }
        aVar.E(z2);
        g3b g3bVar3 = this.W0;
        if (g3bVar3 != null) {
            g3bVar3.setAlpha(f2);
        }
        this.X0.setAlpha(f2);
        this.g1.invalidate();
        this.fragmentView.invalidate();
    }

    public final void a4() {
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
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.di));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.b8));
        hashSet.add(Integer.valueOf(j6c.ki));
        hashSet.add(Integer.valueOf(j6c.ei));
        hashSet.add(Integer.valueOf(j6c.ad));
        hashSet.add(Integer.valueOf(j6c.Z7));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 5));
    }

    public final void b2(Context context) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            cm.E2(z2bVar);
        }
        t69 t69Var = new t69(this, context, this.D0);
        this.simpleActionBar = t69Var;
        t69Var.setTitlesAlpha(0.0f);
        if (!this.u5 && !this.M0 && this.M1 != 0 && this.P1 && !this.Q1) {
            this.simpleActionBar.setAlpha(0.0f);
        }
        this.simpleActionBar.setOccupyStatusBar(this.actionBar.getOccupyStatusBar());
        this.simpleActionBar.setMenuOverlayProvider(new rh0(this, (byte) 5));
        boolean z = this.M0;
        z2b z2bVar2 = this.simpleActionBar;
        if (z) {
            z2bVar2.setBackButtonImage(2131232515);
            this.simpleActionBar.setBackButtonContentDescription(on6.M0(2131746106, null));
        } else {
            z2bVar2.setBackButtonImage(2131231248);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 4));
        if (!this.M0) {
            View backButton = this.simpleActionBar.getBackButton();
            backButton.setOnLongClickListener(new u0(this, backButton, (byte) 9));
        }
    }

    public final void b3() {
        xh7.b(getParentActivity(), this.currentAccount, a(), true, null, new wh6(this, (byte) 18), this.D0);
    }

    public final void b4() {
        float M;
        boolean z;
        if (this.B5 != null) {
            s59 s59Var = this.R;
            if (s59Var != null && s59Var.isAttachedToWindow()) {
                M = cm.M(232.0f) - (this.a.getMeasuredHeight() - this.R.getY());
            } else {
                M = cm.M(72.0f);
            }
            int i = 0;
            if (M <= 0.0f) {
                z = true;
            } else {
                z = false;
            }
            fo0 fo0Var = this.m6;
            fo0Var.a(z, true);
            float f = fo0Var.e;
            this.B5.setTranslationY(cm.X1(f, cm.M(60.0f), 0));
            this.B5.setAlpha(f);
            FrameLayout frameLayout = this.B5;
            if (f <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            w41 w41Var = w41.x;
            if (w41Var != null) {
                w41Var.l();
            }
        }
    }

    @Override
    public final void c0() {
        int i;
        String str;
        int size;
        int i2;
        s59 s59Var = this.R;
        if (s59Var != null && this.r != null) {
            int closestTab = s59Var.getClosestTab();
            int[] iArr = this.U.c;
            int i3 = 0;
            if (closestTab == 0) {
                if (iArr[7] <= 0 && iArr[6] <= 0) {
                    int i4 = iArr[0];
                    if (i4 <= 0) {
                        P3(on6.M0(2131745007, null));
                    } else {
                        P3(on6.G(i4, "Media", new Object[0]));
                    }
                } else if (this.R.getPhotosVideosTypeFilter() != 1 && iArr[7] > 0) {
                    if (this.R.getPhotosVideosTypeFilter() != 2 && (i2 = iArr[6]) > 0) {
                        P3(on6.G(i2, "Photos", new Object[0]) + ", " + on6.G(iArr[7], "Videos", new Object[0]));
                        return;
                    }
                    P3(on6.G(iArr[7], "Videos", new Object[0]));
                } else {
                    P3(on6.G(iArr[6], "Photos", new Object[0]));
                }
            } else if (closestTab == 1) {
                int i5 = iArr[1];
                if (i5 <= 0) {
                    P3(on6.M0(2131750785, null));
                } else {
                    P3(on6.G(i5, "Files", new Object[0]));
                }
            } else if (closestTab == 2) {
                int i6 = iArr[2];
                if (i6 <= 0) {
                    P3(on6.M0(2131743042, null));
                } else {
                    P3(on6.G(i6, "Voice", new Object[0]));
                }
            } else if (closestTab == 3) {
                int i7 = iArr[3];
                if (i7 <= 0) {
                    P3(on6.M0(2131745009, null));
                } else {
                    P3(on6.G(i7, "Links", new Object[0]));
                }
            } else if (closestTab == 4) {
                int i8 = iArr[4];
                if (i8 <= 0) {
                    P3(on6.M0(2131747994, null));
                } else {
                    P3(on6.G(i8, "MusicFiles", new Object[0]));
                }
            } else if (closestTab == 5) {
                int i9 = iArr[5];
                if (i9 <= 0) {
                    P3(on6.M0(2131754875, null));
                } else {
                    P3(on6.G(i9, "GIFs", new Object[0]));
                }
            } else if (closestTab == 6) {
                P3(on6.G(this.z2.common_chats_count, "CommonGroups", new Object[0]));
            } else if (closestTab == 7) {
                P3(this.r.getText());
            } else if (closestTab != 8 && !m0b.y0(closestTab)) {
                if (closestTab == 13) {
                    P3(this.R.O(true));
                } else if (closestTab == 9) {
                    P3(on6.G(this.R.W(closestTab), "ProfileStoriesArchiveCount", new Object[0]));
                } else if (closestTab == 10) {
                    fo7 L0 = ep7.s1(this.currentAccount).L0(a());
                    if (this.v2) {
                        str = "Bots";
                    } else {
                        str = "Channels";
                    }
                    if (L0 == null) {
                        size = 0;
                    } else {
                        size = L0.b.size() + L0.c;
                    }
                    P3(on6.G(size, str, new Object[0]));
                } else if (closestTab == 12) {
                    caa F1 = getMessagesController().F1();
                    long a = a();
                    ArrayList arrayList = F1.j;
                    int i10 = 0;
                    while (true) {
                        if (i10 < arrayList.size()) {
                            baa baaVar = (baa) arrayList.get(i10);
                            if (baaVar.a == a) {
                                i = baaVar.e;
                                break;
                            }
                            i10++;
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    P3(on6.G(Math.max(1, i), "SavedMessagesCount", new Object[0]));
                } else if (closestTab == 14) {
                    mxa mxaVar = this.R.O;
                    if (mxaVar != null) {
                        i3 = mxaVar.getGiftsCount();
                    }
                    P3(on6.H(',', "ProfileGiftsCount", i3));
                } else if (closestTab == 15) {
                    int i11 = iArr[8];
                    if (i11 <= 0) {
                        P3(on6.M0(2131745001, null));
                    } else {
                        P3(on6.H(',', "ProfilePollsCount", i11));
                    }
                }
            } else {
                boolean z = this.v2;
                s59 s59Var2 = this.R;
                if (z) {
                    P3(s59Var2.O(false));
                } else if (s59Var2.W(closestTab) > 0) {
                    P3(on6.G(this.R.W(closestTab), "ProfileStoriesCount", new Object[0]));
                } else {
                    P3(on6.M0(2131746231, null));
                }
            }
        }
    }

    public final void c3(TLRPC.EmojiStatus emojiStatus, TLRPC.User user, mu1 mu1Var) {
        qy5 b;
        String str;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            l21.u(getParentActivity(), "https://" + getMessagesController().S2 + "/nft/" + ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug);
            return;
        }
        z09 z09Var = new z09(this, this.currentAccount, user, null, null, this.D0);
        mu1Var.getLocationOnScreen(new int[2]);
        z09Var.p2 = mu1Var.m0;
        z09Var.q2 = mu1Var.n0;
        z09Var.t2 = mu1Var.getScaleX();
        z09Var.r2 = mu1Var.getLeft();
        z09Var.s2 = mu1Var.getTop();
        z09Var.u2 = mu1Var;
        Drawable rightDrawable = mu1Var.getRightDrawable();
        pm pmVar = this.J;
        if (rightDrawable == pmVar && pmVar != null) {
            Drawable drawable = pmVar.f[0];
            if (drawable instanceof rm) {
                z09Var.t2 *= 0.98f;
                TLRPC.Document document = ((rm) drawable).e;
                if (document != null) {
                    xf0 xf0Var = new xf0(getParentActivity());
                    oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                    TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = qy5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = "160_160_g";
                    } else {
                        if (d != null && ug7.P2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = qy5.b(document);
                        str = "160_160";
                    }
                    qy5 qy5Var = b;
                    String str2 = str;
                    xf0Var.setLayerNum(7);
                    xf0Var.setRoundRadius(cm.M(4.0f));
                    xf0Var.k(qy5Var, str2, qy5.c(x, document), "140_140", d, document);
                    if (((rm) this.J.f[0]).c()) {
                        xf0Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.p6, this.D0), PorterDuff.Mode.SRC_IN));
                        z09Var.w2 = ug7.j1(document);
                    } else {
                        z09Var.w2 = ug7.j1(document);
                    }
                    z09Var.v2 = xf0Var;
                    z09Var.y2 = true;
                }
            }
        }
        showDialog(z09Var);
    }

    public final void c4() {
        boolean z;
        pr5 pr5Var = this.d7;
        if (pr5Var != null) {
            float f = 0.0f;
            pr5Var.q(0.0f, (this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX() + (-pr5Var.getPaddingLeft()));
            float V1 = cm.V1(this.p2, this.q2);
            pr5 pr5Var2 = this.d7;
            pr5Var2.setTranslationY(((this.f.getY() + (-pr5Var2.getPaddingBottom())) - cm.M(24.0f)) + cm.X1(V1, cm.M(6.0f), -cm.M(12.0f)));
            this.d7.i(lq2.f(V1, this.e7, 1342177280));
            if (this.T1 >= cm.M(82.0f)) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.f7;
            if (bool != null && bool.booleanValue() == z) {
                return;
            }
            ViewPropertyAnimator animate = this.d7.animate();
            this.f7 = Boolean.valueOf(z);
            if (z) {
                f = 1.0f;
            }
            wz8.u(animate.alpha(f), i83.g, 200L);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.R.z0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final void clearViews() {
        this.I6 = null;
        super.clearViews();
    }

    @Override
    public final org.telegram.ui.ActionBar.a createActionBar(android.content.Context r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createActionBar(android.content.Context):org.telegram.ui.ActionBar.a");
    }

    @Override
    public final android.view.View createView(android.content.Context r48) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final bn9 d() {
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
        AnimatorSet animatorSet = this.L6;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.L6 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
        } else {
            ofFloat = ValueAnimator.ofFloat(this.B0.getAlpha() / 255.0f, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new v49(this, (byte) 4));
        this.L6.playTogether(arrayList);
        AnimatorSet animatorSet2 = this.L6;
        if (z) {
            j = 150;
        } else {
            j = 220;
        }
        animatorSet2.setDuration(j);
        if (!z) {
            this.L6.addListener(new i69(this, (byte) 7));
        }
        this.L6.start();
    }

    public final void d3(boolean z) {
        boolean z2;
        boolean c0 = dg2.c0(this.I2);
        TLRPC.Chat chat = this.I2;
        if (!c0 && !z && (chat == null || !chat.creator)) {
            z2 = false;
        } else {
            z2 = true;
        }
        ek.r(this, false, chat, null, false, z2, z, !c0, new s49(this, (byte) 12));
    }

    public final void d4() {
        if (getParentActivity() != null && this.Y0 != null) {
            if (getUserConfig().p()) {
                this.Y0.setIcon(2131231874);
                return;
            }
            Drawable drawable = getParentActivity().getDrawable(2131231875);
            drawable.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.z8, this.D0), PorterDuff.Mode.SRC_IN));
            this.s7 = drawable;
            Drawable drawable2 = getParentActivity().getDrawable(2131232183);
            drawable2.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
            this.Y0.setIcon(new nk8(drawable, drawable2, cm.M(1.0f), -cm.M(1.0f)));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatParticipant chatParticipant;
        s79 s79Var;
        boolean z;
        aw5 aw5Var;
        Object[] objArr2;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        boolean z2;
        TLRPC.Chat chat;
        Object[] objArr3;
        u59 u59Var;
        u59 u59Var2;
        lm9 lm9Var;
        if (i != v18.G5 && i != v18.s3) {
            boolean z3 = true;
            int i3 = 0;
            r8 = false;
            boolean z4 = false;
            if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i4 = ep7.z5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0 && (intValue & 524288) == 0) {
                    objArr3 = null;
                } else {
                    objArr3 = 1;
                }
                if (this.h1 != 0) {
                    if (objArr3 != null) {
                        w4(true);
                    }
                    if ((intValue & 1024) != 0 && (u59Var2 = this.a) != null && (lm9Var = (lm9) u59Var2.O(this.K3, false)) != null) {
                        this.d.t(lm9Var, this.K3);
                    }
                } else if (this.i1 != 0) {
                    int i5 = intValue & 8192;
                    if (i5 != 0 || (intValue & 8) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0 || (intValue & 4) != 0 || (524288 & intValue) != 0) {
                        if (i5 != 0) {
                            r4(true, false);
                        } else {
                            u4(true);
                        }
                        w4(true);
                    }
                    if (objArr3 != null && (u59Var = this.a) != null) {
                        int childCount = u59Var.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = this.a.getChildAt(i6);
                            if (childAt instanceof wtc) {
                                ((wtc) childAt).i(intValue);
                            }
                        }
                    }
                }
            } else if (i == v18.i1) {
                Long l = (Long) objArr[0];
                if (this.y2 != null && (chat = this.I2) != null && chat.id == l.longValue()) {
                    this.y2.online_count = ((Integer) objArr[1]).intValue();
                    u4(true);
                    w4(false);
                }
            } else if (i != v18.N && i != v18.d1) {
                if (i == v18.c0) {
                    if (this.m1) {
                        cm.f3(new k39(this, objArr, (byte) 10));
                    }
                } else if (i == v18.a0) {
                    TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                    TLRPC.EncryptedChat encryptedChat2 = this.H2;
                    if (encryptedChat2 != null && encryptedChat.id == encryptedChat2.id) {
                        this.H2 = encryptedChat;
                        r4(false, false);
                        w84 w84Var = this.b2;
                        if (w84Var != null) {
                            w84Var.j();
                        }
                    }
                } else if (i == v18.i0) {
                    boolean z5 = this.n1;
                    if (getMessagesController().C0.indexOfKey(this.h1) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.n1 = z2;
                    if (z5 != z2) {
                        Y1(true);
                        r4(false, false);
                    }
                } else if (i == v18.x2) {
                    Long l2 = (Long) objArr[0];
                    if (this.I2 != null) {
                        long longValue = l2.longValue();
                        TLRPC.Chat chat2 = this.I2;
                        if (longValue == chat2.id && dg2.w(14, chat2)) {
                            TLRPC.ChatFull N0 = ep7.s1(this.currentAccount).N0(l2.longValue());
                            if (N0 != null) {
                                TLRPC.ChatFull chatFull4 = this.y2;
                                if (chatFull4 != null) {
                                    N0.participants = chatFull4.participants;
                                }
                                this.y2 = N0;
                            }
                            s59 s59Var = this.R;
                            if (s59Var != null) {
                                s59Var.setChatInfo(this.y2);
                            }
                            TLRPC.ChatFull chatFull5 = this.y2;
                            if (chatFull5 != null) {
                                TLRPC.InputGroupCall inputGroupCall = chatFull5.call;
                                boolean z6 = this.s1;
                                if (inputGroupCall != null ? z6 : !z6) {
                                    Y1(false);
                                }
                            }
                            g69 g69Var = this.y0;
                            if (g69Var != null && (chatFull3 = this.y2) != null) {
                                g69Var.setStories(chatFull3.stories);
                            }
                            ga9 ga9Var = this.z0;
                            if (ga9Var != null) {
                                ga9Var.c();
                            }
                            d69 d69Var = this.i0;
                            if (d69Var != null) {
                                d69Var.setHasStories(f3());
                            }
                            if (l2.longValue() != 0) {
                                boolean z7 = g31.a;
                                z3 = (getMessagesController().O3() || (chatFull2 = this.y2) == null || !chatFull2.stargifts_available) ? false : false;
                                this.W0.Q(38, z3);
                                r49 r49Var = this.d0;
                                if (r49Var != null) {
                                    r49Var.o(3, z3);
                                }
                            }
                        }
                    }
                } else if (i == v18.V) {
                    TLRPC.ChatFull chatFull6 = (TLRPC.ChatFull) objArr[0];
                    if (this.h1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null && chatFull6.id == X1.linked_community_id) {
                        r4(true, false);
                    }
                    TLRPC.Chat chat3 = this.I2;
                    if (chat3 != null && chatFull6.id == chat3.linked_community_id) {
                        r4(true, false);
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
                                getMediaDataController().f0(0, this.classGuid, this.p1, this.j1, true);
                            }
                        }
                        i2();
                        e69 e69Var = this.r0;
                        if (e69Var != null && !this.t1) {
                            e69Var.setChatInfo(this.y2);
                        }
                        r4(true, false);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                        if (M0 != null) {
                            this.I2 = M0;
                            Y1(true);
                        }
                        w84 w84Var2 = this.b2;
                        if (w84Var2 != null) {
                            w84Var2.j();
                        }
                        if (this.I2.megagroup && (objArr2 != null || !booleanValue)) {
                            p2(true);
                        }
                        a4();
                        C4();
                        g69 g69Var2 = this.y0;
                        if (g69Var2 != null && (chatFull = this.y2) != null) {
                            g69Var2.setStories(chatFull.stories);
                        }
                        ga9 ga9Var2 = this.z0;
                        if (ga9Var2 != null) {
                            ga9Var2.c();
                        }
                        d69 d69Var2 = this.i0;
                        if (d69Var2 != null) {
                            d69Var2.setHasStories(f3());
                        }
                        s59 s59Var2 = this.R;
                        if (s59Var2 != null) {
                            s59Var2.setChatInfo(this.y2);
                        }
                    }
                } else if (i == v18.s) {
                    removeSelfFromStack(true);
                } else if (i == v18.u) {
                    long longValue2 = ((Long) objArr[0]).longValue();
                    boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                    if (longValue2 == a() && (aw5Var = this.parentLayout) != null && aw5Var.getFragmentStack().contains(this)) {
                        if (booleanValue2 || this.parentLayout.getLastFragment() != this) {
                            if (this.parentLayout.getLastFragment() == this) {
                                finishFragment();
                            } else {
                                removeSelfFromStack(true);
                            }
                        }
                    }
                } else if (i == v18.F0) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) objArr[0];
                    if (botInfo.user_id == this.h1) {
                        this.J2 = botInfo;
                        r4(false, false);
                    }
                } else if (i == v18.G0) {
                    if (((Long) objArr[0]).longValue() == this.h1) {
                        TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
                        this.z2 = userFull;
                        bdb bdbVar = this.W;
                        if (bdbVar != null) {
                            bdbVar.set(userFull.stars_rating);
                        }
                        g69 g69Var3 = this.y0;
                        if (g69Var3 != null) {
                            g69Var3.setStories(this.z2.stories);
                        }
                        ga9 ga9Var3 = this.z0;
                        if (ga9Var3 != null) {
                            ga9Var3.c();
                        }
                        d69 d69Var3 = this.i0;
                        if (d69Var3 != null) {
                            d69Var3.setHasStories(f3());
                        }
                        s59 s59Var3 = this.R;
                        if (s59Var3 != null) {
                            s59Var3.setUserInfo(this.z2);
                        }
                        if (this.u0 != null) {
                            if (this.d != null && !TextUtils.equals(this.z2.about, this.D2)) {
                                this.d.g(this.a3);
                            }
                            if (this.v1) {
                                r4(false, false);
                            }
                        } else {
                            if (!this.J1 && !this.O0) {
                                Y1(true);
                            } else {
                                this.L1 = true;
                            }
                            r4(false, false);
                            s59 s59Var4 = this.R;
                            if (s59Var4 != null) {
                                s59Var4.setCommonGroupsCount(this.z2.common_chats_count);
                                c0();
                                e0b e0bVar = this.U;
                                if (e0bVar == null || e0bVar.H) {
                                    resumeDelayedFragmentAnimation();
                                    g3(true);
                                }
                            }
                        }
                        a4();
                        C4();
                        if (this.A2 == null && !K2()) {
                            t89 t89Var = new t89(this.currentAccount);
                            this.A2 = t89Var;
                            wh6 wh6Var = new wh6(this, (byte) 19);
                            if (t89Var.c) {
                                wh6Var.run();
                            } else {
                                t89Var.h.add(wh6Var);
                            }
                            this.A2.b(this.z2);
                        }
                        if (!K2()) {
                            k89 k89Var = this.C2;
                            k89 c = k89.c(this.currentAccount, this.z2, k89Var);
                            this.C2 = c;
                            if (c != k89Var) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.B2 = z;
                            if (c != null) {
                                wh6 wh6Var2 = new wh6(this, (byte) 20);
                                if (c.b) {
                                    wh6Var2.run();
                                } else {
                                    c.h.add(wh6Var2);
                                }
                            }
                        }
                        if (this.W0 != null) {
                            boolean F2 = F2();
                            g3b g3bVar = this.W0;
                            if (F2) {
                                g3bVar.S(44);
                            } else {
                                g3bVar.u(44);
                            }
                            TLRPC.UserFull userFull2 = this.z2;
                            if (!userFull2.noforwards_my_enabled && !userFull2.noforwards_peer_enabled) {
                                z4 = true;
                            }
                            this.W0.Q(46, z4);
                            this.W0.Q(47, !z4);
                        }
                    }
                } else if (i != v18.m0) {
                    if (i == 1) {
                        if (!((Boolean) objArr[2]).booleanValue() && a() == ((Long) objArr[0]).longValue()) {
                            ArrayList arrayList = (ArrayList) objArr[1];
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                ug7 ug7Var = (ug7) arrayList.get(i7);
                                if (this.H2 != null) {
                                    TLRPC.MessageAction messageAction = ug7Var.k.action;
                                    if ((messageAction instanceof TLRPC.TL_messageEncryptedAction) && (messageAction.encryptedAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) && (s79Var = this.d) != null) {
                                        s79Var.f();
                                    }
                                }
                            }
                        }
                    } else if (i == v18.n4) {
                        u59 u59Var3 = this.a;
                        if (u59Var3 != null) {
                            u59Var3.m1();
                        }
                    } else if (i == v18.C4) {
                        r4(false, false);
                    } else if (i == v18.u1) {
                        int i8 = this.g3;
                        int i9 = this.e3;
                        int i10 = this.c3;
                        x4();
                        s79 s79Var2 = this.d;
                        if (s79Var2 != null) {
                            if (i8 != this.g3 || i9 != this.e3 || i10 != this.c3) {
                                s79Var2.f();
                            }
                        }
                    } else if (i == v18.v5) {
                        if (this.t1) {
                            w4(false);
                        }
                    } else if (i == v18.F1) {
                        e89 e89Var = this.e;
                        if (e89Var != null) {
                            e89Var.c = e89.I(this);
                            this.e.w.clear();
                            this.e.K();
                            e89 e89Var2 = this.e;
                            e89Var2.J(e89Var2.H);
                        }
                    } else if (i == v18.e0) {
                        w4(false);
                    } else if (i != v18.A5 && i != v18.K5) {
                        if (i == v18.l3) {
                            g3b g3bVar2 = this.W0;
                            if (g3bVar2 != null) {
                                TL_account.RequirementToContact P2 = getMessagesController().P2(this.h1);
                                if (P2 != null && !(P2 instanceof TL_account.requirementToContactEmpty)) {
                                    z3 = false;
                                }
                                g3bVar2.Q(20, z3);
                            }
                            d4();
                        } else if (i == v18.k5) {
                            d4();
                        } else if (i == v18.B3) {
                            r4(false, false);
                        } else if (i == v18.F3) {
                            r4(false, false);
                        } else if (i == v18.G3) {
                            r4(false, false);
                        } else if (i == v18.A1) {
                            if (a() == ((Long) objArr[0]).longValue()) {
                                aw5 aw5Var2 = this.parentLayout;
                                if (aw5Var2 != null && aw5Var2.getLastFragment() == this) {
                                    finishFragment();
                                } else {
                                    removeSelfFromStack();
                                }
                            }
                        } else if (i == v18.i3) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            if (this.Q4 < 0 && longValue3 == a()) {
                                x4();
                                c0();
                                s79 s79Var3 = this.d;
                                if (s79Var3 != null) {
                                    s79Var3.f();
                                }
                            }
                        } else if (i == v18.J3) {
                            if (((Long) objArr[0]).longValue() == a() && !K2()) {
                                if (this.Q4 < 0) {
                                    x4();
                                    c0();
                                    s79 s79Var4 = this.d;
                                    if (s79Var4 != null) {
                                        s79Var4.f();
                                    }
                                    cm.f3(new wh6(this, (byte) 21));
                                    return;
                                }
                                s59 s59Var5 = this.R;
                                if (s59Var5 != null) {
                                    s59Var5.R1(true);
                                }
                            }
                        } else if (i == v18.Z3) {
                            if (((Long) objArr[0]).longValue() == a() && this.h1 > 0) {
                                TLRPC.UserFull Y1 = getMessagesController().Y1(this.h1);
                                if (Y1 != null) {
                                    this.z2 = Y1;
                                }
                                x4();
                                c0();
                                u59 u59Var4 = this.a;
                                if (u59Var4 != null && u59Var4.g0()) {
                                    this.a.post(new wh6(this, (byte) 22));
                                    return;
                                }
                                s79 s79Var5 = this.d;
                                if (s79Var5 != null) {
                                    s79Var5.f();
                                }
                            }
                        } else if (i == v18.a4) {
                            long longValue4 = ((Long) objArr[0]).longValue();
                            long longValue5 = ((Long) objArr[1]).longValue();
                            TLRPC.Chat chat4 = this.I2;
                            if (chat4 != null && chat4.id == longValue4) {
                                String str = (String) objArr[2];
                                cu6 cu6Var = this.F1;
                                if (cu6Var != null && (chatParticipant = (TLRPC.ChatParticipant) cu6Var.f(longValue5)) != null) {
                                    chatParticipant.setRank(longValue5, str);
                                }
                                TLRPC.ChannelParticipant channelParticipant = this.K2;
                                if (channelParticipant != null && channelParticipant.user_id == longValue5) {
                                    channelParticipant.rank = str;
                                }
                                while (true) {
                                    ArrayList arrayList2 = this.X4;
                                    if (i3 < arrayList2.size()) {
                                        ((TLRPC.ChatParticipant) arrayList2.get(i3)).setRank(longValue5, str);
                                        i3++;
                                    } else {
                                        cm.Y3(this.a);
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        d69 d69Var4 = this.i0;
                        if (d69Var4 != null) {
                            d69Var4.setHasStories(f3());
                            this.i0.setRoundRadiusForExpand((int) cm.U1(D2(), 0.0f, this.o2));
                        }
                        g69 g69Var4 = this.y0;
                        if (g69Var4 != null) {
                            TLRPC.UserFull userFull3 = this.z2;
                            if (userFull3 != null) {
                                g69Var4.setStories(userFull3.stories);
                                return;
                            }
                            TLRPC.ChatFull chatFull8 = this.y2;
                            if (chatFull8 != null) {
                                g69Var4.setStories(chatFull8.stories);
                            }
                        }
                    }
                }
            } else {
                Y1(true);
            }
        } else if (dg2.R(ep7.s1(this.currentAccount).M0(Long.valueOf(this.i1)))) {
            getMessagesController().O1().j(a(), new ao0((byte) 21), false, this.D0);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        fz5 fz5Var = this.u0;
        if (fz5Var != null && fz5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        fz5 fz5Var = this.u0;
        if ((fz5Var == null || dialog != fz5Var.c) && super.dismissDialogOnPause(dialog)) {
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

    public final void e2(Canvas canvas, bn9 bn9Var, RectF rectF, float f, float f2, float f3) {
        Canvas canvas2;
        float f4;
        float f5;
        RectF rectF2;
        float n2 = n2();
        if (n2 < 1.0f) {
            f5 = f2;
            bn9.U0(canvas, rectF, f, f5, (1.0f - n2) * f3, this.D0);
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
        if (n2 > 0.0f && this.fragmentView != null) {
            bn9 bn9Var2 = bn9Var;
            float f7 = 0.0f;
            while (bn9Var2 != 0 && bn9Var2 != this.fragmentView) {
                f6 += bn9Var2.getX() - bn9Var2.getScrollX();
                f7 += bn9Var2.getY() - bn9Var2.getScrollY();
                if (bn9Var2.getParent() instanceof View) {
                    bn9Var2 = (View) bn9Var2.getParent();
                } else {
                    bn9Var2 = 0;
                }
            }
            float f8 = f3 * n2;
            float scrollX = f6 + bn9Var.getScrollX();
            float scrollY = f7 + bn9Var.getScrollY();
            i89 i89Var = this.J5;
            Matrix matrix = i89Var.g;
            x95 x95Var = i89Var.h;
            if (i89Var.b != null) {
                matrix.set(i89Var.f);
                matrix.postTranslate(-scrollX, -scrollY);
                x95Var.d(matrix);
                x95Var.a(f4, f5, f8, canvas2, rectF2);
            }
        }
    }

    public final void e4() {
        f4(this.H6);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f2(int i, View view) {
        boolean z;
        y56 K = y56.K(this, view);
        K.Z(this.a.b1(view, false));
        K.w = false;
        if (this.z2 != null) {
            z = true;
        } else {
            z = false;
        }
        K.l(2131232117, on6.M0(2131751726, null), new wh6(this, (byte) 5), z);
        K.b(2131232130, on6.M0(2131751294, null), new wh6(this, (byte) 6), false);
        K.b(2131232122, on6.M0(2131745927, null), new do7(this, i, (byte) 12), true);
        K.c0();
    }

    public final boolean f3() {
        if (getMessagesController().O1().J(a()) && !this.t1) {
            return true;
        }
        return false;
    }

    public final void f4(float f) {
        int T0;
        uo7 uo7Var = this.I6;
        if (uo7Var != null) {
            T0 = lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1);
        } else {
            T0 = cm.T0(this.q6, 1.0f, j6c.u0(j6c.ii, this.D0), j6c.u0(j6c.xj, this.D0));
        }
        int i = j6c.xj;
        int f2 = lq2.f(this.N5, j6c.u0(i, this.D0), -1);
        int f3 = lq2.f(Math.max(this.q6, this.X5), lq2.f(f, T0, -1), f2);
        pm pmVar = this.J;
        if (pmVar != null) {
            pmVar.k(Integer.valueOf(f3));
        }
        pm pmVar2 = this.K;
        if (pmVar2 != null) {
            pmVar2.k(Integer.valueOf(lq2.f(this.q6, lq2.f(f, T0, -1711276033), j6c.u0(i, this.D0))));
        }
        this.h0.setColor(f3);
        this.H6 = f;
    }

    public final boolean g2(final int r13, android.view.View r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.g2(int, android.view.View):boolean");
    }

    public final void g3(boolean z) {
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float V1;
        xf0 currentItemView;
        float f4;
        float V12;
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
        mu1 mu1Var;
        int u0;
        float f12;
        int i6;
        boolean z2;
        TLRPC.ChatFull chatFull;
        int i7;
        this.glassEngine.g();
        if (this.actionBar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
        float Q1 = Q1();
        k4();
        u59 u59Var = this.a;
        if (u59Var != null && !this.J1) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) u59Var.getLayoutParams();
            if (layoutParams2.topMargin != currentActionBarHeight) {
                layoutParams2.topMargin = currentActionBarHeight;
                this.a.setLayoutParams(layoutParams2);
            }
        }
        D4(z);
        if (this.b0 != null) {
            this.a.setTopGlowOffset((int) this.T1);
            u59 u59Var2 = this.a;
            if (this.T1 > v2() && this.T1 < (l2() + this.a.getMeasuredWidth()) - currentActionBarHeight) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            u59Var2.setOverScrollMode(i7);
        }
        if (this.b0 != null && !this.D6 && this.J1) {
            P1();
            return;
        }
        int v2 = v2();
        if (this.b0 != null) {
            if (this.d0 != null && this.i1 != 0) {
                if (dg2.T(this.I2) && !this.I2.megagroup && (chatFull = this.y2) != null && chatFull.linked_chat_id != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.d0.o(2, z2);
            }
            D4(z);
            if (this.actionBar.getOccupyStatusBar()) {
                i2 = cm.m;
            } else {
                i2 = 0;
            }
            float translationY = this.actionBar.getTranslationY() + (cyb.e(Q1, 1.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f, i2) - cm.M(21.0f));
            if (!this.J1) {
                ka9 ka9Var = this.x0;
                if (ka9Var != null) {
                    f12 = -cm.M(29.0f);
                    e18 e18Var = ka9Var.n;
                    if (e18Var != null && e18Var.c) {
                        f12 = e18Var.e.centerY();
                    }
                } else {
                    f12 = -cm.M(29.0f);
                }
                if (this.actionBar.getOccupyStatusBar()) {
                    i6 = cm.m;
                } else {
                    i6 = 0;
                }
                this.e2 = cm.U1(f12, this.actionBar.getTranslationY() + ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i6) - cm.M(21.0f)), Q1);
            } else {
                this.e2 = translationY;
            }
            if (this.J1) {
                f = this.V1;
            } else {
                f = this.T1;
            }
            float f13 = v2;
            if (f <= f13 && !this.t2) {
                f2 = 2.0f;
                f3 = 18.0f;
            } else {
                f2 = 2.0f;
                float x = ny6.x(f - f13, (this.a.getMeasuredWidth() - currentActionBarHeight) - w2(), 1.0f, 0.0f);
                this.l2 = x;
                f3 = 18.0f;
                this.f2 = (cm.U1(2.2857144f, 3.2857144f, Math.min(1.0f, x * 3.0f)) / 100.0f) * 42.0f;
                this.g2 = 0.0f;
                g69 g69Var = this.y0;
                if (g69Var != null) {
                    g69Var.invalidate();
                }
                ga9 ga9Var = this.z0;
                if (ga9Var != null) {
                    ga9Var.invalidate();
                }
                float min = Math.min(cm.O(2000.0f), Math.max(cm.O(1100.0f), Math.abs(this.m2))) / cm.O(1100.0f);
                l2();
                boolean z3 = this.s2;
                int i8 = v18.w4;
                float[] fArr = this.q2;
                if (z3 && (this.J0 || this.l2 >= 0.33f)) {
                    if (!this.t2) {
                        if (this.W0 != null) {
                            boolean I2 = I2();
                            g3b g3bVar = this.W0;
                            if (!I2) {
                                g3bVar.S(21);
                            } else {
                                g3bVar.u(21);
                            }
                            if (this.u0 != null) {
                                this.W0.S(36);
                                this.W0.S(34);
                                this.W0.S(35);
                                this.W0.u(33);
                                this.W0.u(31);
                            }
                        }
                        g3b g3bVar2 = this.X0;
                        if (g3bVar2 != null) {
                            g3bVar2.setEnabled(false);
                        }
                        this.t2 = true;
                        v18.e().k(i8, Boolean.TRUE);
                        p4(true);
                        this.Q.f(true, min);
                        this.s0.b(min);
                        this.r0.setCreateThumbFromParent(true);
                        this.r0.getAdapter().g();
                        this.n2.cancel();
                        fArr[0] = cm.V1(this.p2, fArr);
                        fArr[1] = 1.0f;
                        g69 g69Var2 = this.y0;
                        if (g69Var2 != null && !g69Var2.x.isEmpty()) {
                            this.n2.setInterpolator(new if4((byte) 1));
                            this.n2.setDuration((((1.0f - V12) * 1.3f) * 250.0f) / min);
                        } else {
                            this.n2.setInterpolator(i83.j);
                            this.n2.setDuration(((1.0f - V12) * 250.0f) / min);
                        }
                        this.n2.addListener(new i69(this, (byte) 5));
                        View m = this.c.m(0);
                        if (!this.S1 && m != null) {
                            this.R1 = true;
                            int currentActionBarHeight2 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
                            if (this.actionBar.getOccupyStatusBar()) {
                                i3 = cm.m;
                            } else {
                                i3 = 0;
                            }
                            this.a.D0(((m.getTop() - this.a.getMeasuredWidth()) - l2()) + currentActionBarHeight2 + i3, (int) this.n2.getDuration(), (Interpolator) this.n2.getInterpolator());
                            this.a.S0 = false;
                        }
                        this.A6 = this.f.getTranslationY();
                        this.B6 = this.r.getTranslationY();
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
                            f4 = (-(1.0f - this.W1)) * cm.M(50.0f);
                        } else {
                            f4 = 0.0f;
                        }
                        this.f.setTranslationX(cm.O(18.0f) - this.f.getLeft());
                        this.f.setTranslationY((((f14 - l2()) - cm.O(30.0f)) - this.f.getBottom()) + f4);
                        this.r.setTranslationX(x2(cm.O(16.0f) - this.r.getLeft(), 0.0f));
                        this.r.setTranslationY(y2((((f14 - l2()) - cm.O(10.0f)) - this.r.getBottom()) + f4));
                        c4();
                    }
                } else {
                    if (this.t2) {
                        this.t2 = false;
                        v18.e().k(i8, Boolean.TRUE);
                        p4(true);
                        g3b g3bVar3 = this.W0;
                        if (g3bVar3 != null) {
                            g3bVar3.u(21);
                            if (this.u0 != null) {
                                this.W0.u(33);
                                this.W0.u(34);
                                this.W0.u(35);
                                this.W0.S(36);
                                this.W0.S(31);
                            }
                        }
                        g3b g3bVar4 = this.X0;
                        if (g3bVar4 != null) {
                            g3bVar4.setEnabled(!this.C1);
                        }
                        this.Q.f(false, min);
                        this.s0.b(min);
                        this.n2.cancel();
                        this.i0.getImageReceiver().x0 = true;
                        this.i0.getImageReceiver().v0(false);
                        fArr[0] = cm.V1(this.p2, fArr);
                        fArr[1] = 0.0f;
                        this.n2.setInterpolator(i83.j);
                        boolean z4 = this.r2;
                        ValueAnimator valueAnimator = this.n2;
                        if (!z4) {
                            valueAnimator.setDuration((V1 * 250.0f) / min);
                        } else {
                            valueAnimator.setDuration(0L);
                        }
                        this.g1.setBackgroundColor(j6c.u0(j6c.U6, this.D0));
                        if (!this.L0 && (currentItemView = this.r0.getCurrentItemView()) != null) {
                            boolean z5 = currentItemView.getImageReceiver().s() instanceof rwc;
                            d69 d69Var = this.i0;
                            if (z5) {
                                d69Var.e0 = false;
                            } else {
                                d69Var.e0 = true;
                                d69Var.setForegroundImageDrawable(currentItemView.getImageReceiver().t());
                            }
                        }
                        this.n2.addListener(new i69(this, (byte) 6));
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
                    k2();
                    ValueAnimator valueAnimator2 = this.n2;
                    if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                        z3();
                        this.f.setTranslationY(this.i2);
                        this.r.setTranslationX(x2(this.j2, this.Y6));
                        this.r.setTranslationY(y2(this.k2));
                        c4();
                    }
                }
            }
            boolean z6 = this.J1;
            if (z6 && this.M1 == 2) {
                float f15 = this.F6;
                if (this.actionBar.getOccupyStatusBar()) {
                    i5 = cm.m;
                } else {
                    i5 = 0;
                }
                float translationY2 = this.actionBar.getTranslationY() + (((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / f2) + i5) - (cm.p * 21.0f));
                this.f.setPivotY(mu1Var.getMeasuredHeight());
                this.f.setScaleX(1.38f);
                this.f.setScaleY(1.38f);
                this.f2 = cm.X1(this.W1, 42, 138) / 100.0f;
                this.g2 = 0.0f;
                g69 g69Var3 = this.y0;
                if (g69Var3 != null) {
                    g69Var3.setExpandProgress(1.0f);
                }
                ga9 ga9Var2 = this.z0;
                if (ga9Var2 != null) {
                    ga9Var2.setExpandProgress(1.0f);
                }
                this.i0.setRoundRadiusForExpand((int) cm.U1(D2(), 0.0f, this.W1));
                this.b0.setTranslationX(cm.U1(f15, 0.0f, this.W1));
                this.b0.setTranslationY(cm.U1((float) Math.ceil(translationY2), 0.0f, this.W1));
                float measuredWidth = ((this.f2 * 100.0f) / 42.0f) * (this.b0.getMeasuredWidth() - cm.M(42.0f));
                this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + measuredWidth);
                this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + measuredWidth);
                this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + measuredWidth);
                this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + measuredWidth);
                this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + measuredWidth);
                this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + measuredWidth);
                this.b0.setScaleX(this.f2);
                this.b0.setScaleY(this.f2);
                this.r0.setAlpha(0.0f);
                this.r0.setVisibility(0);
                d69 d69Var2 = this.i0;
                float f16 = this.W1;
                float f17 = this.f2;
                d69Var2.L = f16;
                d69Var2.M = f17;
                d69Var2.K = true;
                this.Q.e(false, f16);
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                int i11 = -1;
                if (this.I6 != null) {
                    u0 = -1;
                } else {
                    u0 = j6c.u0(j6c.p8, this.D0);
                }
                aVar.J(lq2.f(this.W1, u0, -1), false);
                oaa oaaVar = this.O;
                if (oaaVar != null) {
                    oaaVar.b(lq2.f(this.W1, j6c.u0(j6c.b8, this.D0), -1275068417));
                }
                Drawable drawable = this.x;
                if (drawable != null) {
                    if (this.I6 == null) {
                        i11 = lq2.f(this.W1, j6c.u0(j6c.ad, this.D0), -1);
                    }
                    drawable.setColorFilter(i11, PorterDuff.Mode.MULTIPLY);
                }
                c83 c83Var = this.M;
                if (c83Var != null) {
                    c83Var.a(this.W1);
                    this.f.invalidate();
                }
                c83 c83Var2 = this.N;
                if (c83Var2 != null) {
                    c83Var2.a(this.W1);
                    this.f.invalidate();
                }
                f4(this.W1);
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b0.getLayoutParams();
                layoutParams4.width = (int) cm.U1(cm.O(100.0f), this.a.getMeasuredWidth() / this.f2, this.W1);
                layoutParams4.height = (int) cm.U1(cm.O(100.0f), (this.T1 + currentActionBarHeight) / this.f2, this.W1);
                this.b0.requestLayout();
                c4();
            } else if (f <= f13) {
                if (z6) {
                    this.f2 = cm.X1(Q1, 42, 96) / 100.0f;
                    this.g2 = 0.0f;
                    f6 = 1.0f;
                } else {
                    ka9 ka9Var2 = this.x0;
                    if (ka9Var2 != null) {
                        f5 = ka9Var2.getHiddenAvatarSizeDp();
                    } else {
                        f5 = 24.0f;
                    }
                    this.f2 = cm.U1(f5, 96.0f, Q1) / 100.0f;
                    f6 = 1.0f;
                    this.g2 = 1.0f - Q1;
                }
                r49 r49Var = this.d0;
                if (r49Var != null) {
                    if (this.J1) {
                        r49Var.setAlpha(this.W1);
                    } else {
                        r49Var.setAlpha(f6);
                    }
                }
                g69 g69Var4 = this.y0;
                if (g69Var4 != null) {
                    g69Var4.invalidate();
                }
                ga9 ga9Var3 = this.z0;
                if (ga9Var3 != null) {
                    ga9Var3.r = this.J1;
                    float l = Utilities.l((Q1 - 0.3f) / 0.7f);
                    if (ga9Var3.n != l) {
                        ga9Var3.n = l;
                        ga9Var3.invalidate();
                    }
                }
                if (this.J1) {
                    f7 = cm.U1(A2(0), 1.12f, Q1);
                } else {
                    f7 = (0.12f * Q1) + 1.0f;
                }
                ValueAnimator valueAnimator3 = this.n2;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    ValueAnimator valueAnimator4 = this.n2;
                    i69 i69Var = this.y6;
                    valueAnimator4.removeListener(i69Var);
                    this.n2.addListener(i69Var);
                } else {
                    this.b0.setScaleX(this.f2);
                    this.b0.setScaleY(this.f2);
                    k2();
                    this.b0.setTranslationY((float) Math.ceil(this.e2));
                    float M = (((this.f2 * 100.0f) / 42.0f) * cm.M(42.0f)) - cm.M(42.0f);
                    this.l0.setTranslationX(this.b0.getX() + cm.M(16.0f) + M);
                    this.l0.setTranslationY(this.b0.getY() + cm.M(-10.0f) + M);
                    this.m0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                    this.m0.setTranslationY(this.b0.getY() + cm.M(26.5f) + M);
                    this.n0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                    this.n0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                    this.o0.setTranslationX(this.b0.getX() + cm.M(28.0f) + M);
                    this.o0.setTranslationY(this.b0.getY() + cm.M(24.0f) + M);
                }
                float floor = (float) Math.floor(translationY);
                float O = cm.O(8.0f) + (this.b0.getScaleY() * this.b0.getHeight());
                if (this.J1) {
                    f8 = this.W1;
                } else {
                    f8 = Q1;
                }
                float f18 = (O * f8) + floor;
                this.i2 = nk4.z(1.0f, this.W1, 0.0f, (cm.M(7.0f) * Q1) + cm.M(1.3f) + f18);
                this.k2 = (((float) Math.floor(cm.p * 11.0f)) * Q1) + f18 + cm.M(24.0f);
                if (this.J1) {
                    f9 = (this.F6 - cm.M(109.0f)) + cm.M(48.0f);
                } else {
                    f9 = -cm.O(46.0f);
                }
                f89 f89Var = this.b7;
                if (f89Var != null) {
                    f89Var.setAlpha((int) (255.0f * Q1));
                }
                int measuredWidth2 = this.a.getMeasuredWidth();
                this.f.setScaleX(f7);
                this.f.setScaleY(f7);
                if (this.J1) {
                    f10 = cm.U1(A2(1), 1.0f, Q1);
                } else {
                    f10 = 1.0f;
                }
                this.r.setScaleX(f10);
                this.r.setScaleY(f10);
                h3(0, Q1, false);
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                float f19 = measuredWidth2 / f2;
                float min2 = f19 - (((Math.min(this.f.getExactWidth(), layoutParams5.width) * f7) * 0.5f) + layoutParams5.leftMargin);
                float f20 = ((FrameLayout.LayoutParams) this.r.getLayoutParams()).width;
                if (!this.y5 && this.r.getExactWidth() <= (f20 - this.r.getPaddingLeft()) - this.r.getPaddingRight()) {
                    f11 = this.r.getPaddingLeft();
                } else {
                    f11 = 0.0f;
                }
                float min3 = f19 - ((Math.min(this.r.getExactWidth(), f20) * 0.5f) + (layoutParams.leftMargin + f11));
                this.h2 = min2;
                this.j2 = min3;
                this.Y6 = f11;
                if (this.J1) {
                    min2 = cm.U1(B2(f9, 0, this.f), min2, Q1);
                    min3 = cm.U1(B2(f9, 1, this.r), min3, Q1);
                }
                ValueAnimator valueAnimator5 = this.n2;
                if (valueAnimator5 == null || !valueAnimator5.isRunning()) {
                    this.f.setTranslationX(min2);
                    this.f.setTranslationY(this.i2);
                    this.r.setTranslationX(x2(min3, this.Y6 * Q1));
                    this.r.setTranslationY(y2(this.k2));
                }
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                int i12 = layoutParams6.width;
                if (cm.R1()) {
                    i4 = cm.M(490.0f);
                } else {
                    i4 = cm.q.x;
                }
                int min4 = Math.min(layoutParams6.width, (int) (((i4 - cm.M(f3)) / this.f.getScaleX()) - (this.f.getTranslationX() + layoutParams6.leftMargin)));
                layoutParams6.width = min4;
                if (min4 != i12) {
                    this.f.requestLayout();
                }
                c4();
            }
            ValueAnimator valueAnimator6 = this.n2;
            if (valueAnimator6 == null || !valueAnimator6.isRunning()) {
                h3(0, Q1, true);
            }
        }
        i4(currentActionBarHeight);
        if (Q1 >= 1.0f) {
            this.i0.setAlpha(1.0f);
        }
    }

    public final void g4() {
        this.h0.setScaleX(this.f.getScaleX());
        this.h0.setScaleY(this.f.getScaleY());
        this.h0.b((this.f.getScaleX() * this.f.getRightDrawableX()) + this.f.getX(), (this.f.getHeight() - (this.f.getScaleY() * (this.f.getHeight() - this.f.getRightDrawableY()))) + this.f.getY());
    }

    public float getAvatarAnimationProgress() {
        return this.W1;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final zm0 getItemOptionsGlassColors() {
        return this.T5;
    }

    @Override
    public final f6c getResourceProvider() {
        return this.D0;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.D0 != null) {
            return null;
        }
        l20 l20Var = new l20(this, (byte) 15);
        ArrayList arrayList = new ArrayList();
        s59 s59Var = this.R;
        if (s59Var != null) {
            arrayList.addAll(s59Var.getThemeDescriptions());
        }
        arrayList.add(new o7c(this.g1, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        arrayList.add(new o7c(this.i0, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (n7c) null, j6c.X7));
        arrayList.add(new o7c(this.s, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.fi));
        arrayList.add(new o7c(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.gi));
        arrayList.add(new o7c(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hi));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.r6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.i6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.o6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.p6));
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"detailTextView"}, (Drawable[]) null, (n7c) null, j6c.t6));
        int i = j6c.Bi;
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.xi;
        arrayList.add(new o7c(this.a, 131072, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.zi;
        arrayList.add(new o7c(this.a, 196608, new Class[]{nta.class}, new String[]{"yesButton"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.a, 0, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 131072, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 196608, new Class[]{nta.class}, new String[]{"noButton"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.a, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, l20Var, j6c.h6));
        boolean z = this.r6;
        mu1 mu1Var = this.f;
        Drawable drawable = this.L;
        if (z) {
            arrayList.add(new o7c(mu1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (n7c) null, j6c.xj));
            arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (n7c) null, j6c.X5));
            return arrayList;
        }
        arrayList.add(new o7c(mu1Var, 0, (Class[]) null, (Paint) null, new Drawable[]{drawable}, (n7c) null, j6c.ji));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, new Drawable[]{this.y}, (n7c) null, j6c.ii));
        return arrayList;
    }

    @Override
    public final int getThemedColor(int i) {
        return j6c.u0(i, this.D0);
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable;
        f6c f6cVar = this.D0;
        if (f6cVar != null) {
            drawable = f6cVar.getDrawable(str);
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
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                if (X1 != null) {
                    long j = chatParticipant.user_id;
                    this.E2 = j;
                    if (j == getUserConfig().e()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (dg2.T(this.I2)) {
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
                        z10 = dg2.w(4, this.I2);
                        if (dg2.w(25, this.I2) && (!z7 || ((!z8 && channelParticipant.can_edit) || z4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z8 || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit)) {
                            z10 = false;
                            z11 = false;
                        }
                        if ((z4 || (channelParticipant instanceof TLRPC.TL_channelParticipantSelf)) && dg2.h(this.I2)) {
                            z11 = true;
                        }
                        if (dg2.w(2, this.I2) && ((!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !z8) || channelParticipant.can_edit)) {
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
                        if (!chat2.creator && (!(chatParticipant instanceof TLRPC.TL_chatParticipant) || (!dg2.w(2, chat2) && chatParticipant.inviter_id != getUserConfig().e()))) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        TLRPC.Chat chat3 = this.I2;
                        z10 = chat3.creator;
                        if ((dg2.w(25, chat3) && (!z7 || ((!z8 && chatParticipant.inviter_id == getUserConfig().e()) || z4))) || (z4 && dg2.h(this.I2))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chat = this.I2;
                        z12 = chat.creator;
                        channelParticipant = null;
                    }
                    if (z4) {
                        if (!dg2.h(chat) && (!z7 || !dg2.w(25, this.I2))) {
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
                        t49 t49Var = new t49(this, channelParticipant2, X1, chatParticipant, z15, str);
                        String str2 = str;
                        if (view.getParent() instanceof bn9) {
                            drawable = ((bn9) view.getParent()).b1(view, false);
                        } else {
                            drawable = null;
                        }
                        y56 K = y56.K(this, view);
                        K.Z(drawable);
                        K.w = false;
                        K.l(2131232127, on6.M0(2131745199, null), new u49(this, X1, (byte) 0), !z4);
                        if (!z4 && (z10 || z11 || z12 || z13)) {
                            K.k();
                        }
                        if (!z7 && TextUtils.isEmpty(str2)) {
                            i = 2131231912;
                        } else {
                            i = 2131231910;
                        }
                        int i4 = i;
                        if (z7) {
                            i2 = 2131751261;
                        } else if (TextUtils.isEmpty(str2)) {
                            i2 = 2131754393;
                        } else {
                            i2 = 2131751234;
                        }
                        K.l(i4, on6.M0(i2, null), new ka7(this, X1, str2, z7, z8), z11);
                        if (z15) {
                            i3 = 2131751263;
                        } else {
                            i3 = 2131745145;
                        }
                        K.l(2131232063, on6.M0(i3, null), new pr8(t49Var, (byte) 20), z10);
                        K.l(2131232290, on6.M0(2131752515, null), new uf8(this, channelParticipant2, chatParticipant, X1, t49Var, (byte) 9), z12);
                        K.m(2131232342, new k39(this, chatParticipant, (byte) 3), on6.M0(2131748740, null), z13, true);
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

    public final boolean h2() {
        co9 co9Var;
        View view;
        if ((this.M0 || (!cm.R1() && !this.r2)) && this.i0.getImageReceiver().D() && !cm.D1()) {
            this.J0 = true;
            this.s2 = true;
            int i = 0;
            while (true) {
                co9Var = null;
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
                u59 u59Var = this.a;
                View I = u59Var.I(view);
                if (I != null) {
                    co9Var = u59Var.W(I);
                }
                if (co9Var != null) {
                    Integer num = (Integer) this.c2.get(Integer.valueOf(co9Var.b()));
                    if (num != null) {
                        this.S1 = true;
                        this.a.C0(0, -(((this.a.getPaddingTop() - view.getTop()) - this.actionBar.getMeasuredHeight()) + num.intValue()), i83.h);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void h3(int r11, float r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.h3(int, float, boolean):void");
    }

    public final void h4() {
        if (!this.t1 && dg2.c0(this.I2)) {
            t38 notificationsController = getNotificationsController();
            notificationsController.getMessagesStorage().a.b(new ei2(notificationsController, -this.i1, new l59(this, (byte) 0), (byte) 6));
        }
    }

    public final void i2() {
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

    public final void i4(float f) {
        u79 u79Var;
        ValueAnimator valueAnimator;
        if (this.t2 || ((u79Var = this.Q) != null && (valueAnimator = u79Var.h) != null && valueAnimator.isRunning())) {
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            layoutParams.width = this.a.getMeasuredWidth();
            layoutParams.height = (int) (this.T1 + f);
            this.Q.requestLayout();
        }
        h89 h89Var = this.g1;
        if (h89Var != null) {
            h89Var.I.setTranslate(0.0f, this.e2 - h89Var.y);
            h89 h89Var2 = this.g1;
            RadialGradient radialGradient = h89Var2.H;
            if (radialGradient != null) {
                radialGradient.setLocalMatrix(h89Var2.I);
            }
            this.g1.invalidate();
        }
        g4();
        Z3();
        s4();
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
            if (aVar != null && aVar.B()) {
                u0 = j6c.u0(j6c.q8, this.D0);
            } else if (!this.O5 || n2() <= 0.5f) {
                if (!this.r6 && this.X5 <= 0.5f) {
                    uo7 uo7Var = this.I6;
                    if (uo7Var != null) {
                        u0 = uo7Var.d(j6c.I.o());
                    } else {
                        u0 = j6c.u0(j6c.m8, this.D0);
                    }
                } else {
                    u0 = j6c.u0(j6c.X5, this.D0);
                }
            } else {
                return false;
            }
            if (lq2.h(u0) > 0.699999988079071d) {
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

    public final boolean j2() {
        aw5 aw5Var;
        if (this.M1 != 0 && (aw5Var = this.parentLayout) != null && aw5Var.getFragmentStack() != null && this.parentLayout.getFragmentStack().size() >= 2 && (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2) instanceof zw1)) {
            finishFragment();
            return true;
        }
        return false;
    }

    public final void j3(boolean z) {
        boolean z2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
        if (X1 != null) {
            if (this.v2 && !ep7.K2(X1)) {
                if (this.n1 && !z) {
                    getMessagesController().u5(new wh6(this, (byte) 28), this.h1);
                    finishFragment();
                    return;
                }
                TLRPC.Chat chat = this.I2;
                if (this.H2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ek.r(this, false, chat, X1, z2, true, false, true, new p59(this, X1));
            } else if (this.n1) {
                getMessagesController().u5(null, this.h1);
                if (d51.a(this)) {
                    d51.d(this, false).j();
                }
            } else if (this.o1) {
                ek.g0(this, this.h1, X1, null, this.H2, false, null, new gh1(this, (byte) 5), this.D0);
            } else {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                String M0 = on6.M0(2131753678, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = cm.V2(on6.a0("AreYouSureBlockContact2", null, 2131754104, gz2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(on6.M0(2131753679, null), new s49(this, (byte) 11));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, this.D0);
                }
            }
        }
    }

    public final void j4() {
        float min = Math.min(this.g2, 0.25f) / 0.25f;
        boolean z = this.t1;
        ka9 ka9Var = this.x0;
        float f = 1.0f;
        if (z) {
            ka9Var.setAlpha(1.0f - min);
            this.x0.setBlurIntensity(0.0f);
            int i = 0;
            this.x0.setGooeyEnabled(false);
            ka9 ka9Var2 = this.x0;
            if (this.g2 >= 1.0f) {
                i = 8;
            }
            ka9Var2.setVisibility(i);
        } else {
            ka9Var.setHideProgress(this.g2);
        }
        g69 g69Var = this.y0;
        if (g69Var != null && this.M1 != 2) {
            float f2 = this.g2;
            if (f2 > 0.0f) {
                f = cm.U1(1.0f, 0.0f, cm.A1(f2, 0.0f, 0.5f));
            }
            g69Var.setAlpha(f);
        }
        l4();
    }

    @Override
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k2() {
        if (this.a == null) {
            return;
        }
        float f = fr1.f(((FrameLayout.LayoutParams) this.b0.getLayoutParams()).width, this.f2, 0.5f, this.a.getMeasuredWidth() / 2.0f);
        this.d2 = f;
        if (this.J1) {
            f = cm.U1(this.F6, f, this.W1);
            this.d2 = f;
        }
        this.b0.setTranslationX(f);
    }

    public final void k3(boolean z) {
        boolean z2 = false;
        if (this.h1 != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
            if (X1 != null) {
                TLRPC.UserFull userFull = this.z2;
                if (userFull != null && userFull.video_calls_available) {
                    z2 = true;
                }
                u5d.m(X1, z, z2, getParentActivity(), this.z2, getAccountInstance());
            }
        } else if (this.i1 != 0) {
            bg2 g1 = getMessagesController().g1(this.i1, false, null);
            TLRPC.Chat chat = this.I2;
            if (g1 == null) {
                k5 accountInstance = getAccountInstance();
                if (getParentActivity() != null) {
                    v76.x0(getParentActivity(), -chat.id, accountInstance, new xj8(chat, this, accountInstance, (byte) 20));
                    return;
                }
                return;
            }
            u5d.l(chat, null, false, null, getParentActivity(), this, getAccountInstance());
        }
    }

    public final void k4() {
        if (this.simpleActionBar != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null && aVar.getVisibility() != 4) {
                this.actionBar.setVisibility(4);
            }
            float Q1 = 1.0f - ((1.0f - Q1()) * this.simpleActionBar.getActionModeFactor());
            gfa gfaVar = this.c0;
            if (gfaVar != null && this.U1 != Q1) {
                this.U1 = Q1;
                gfaVar.invalidate();
            }
        }
    }

    public final int l2() {
        int i = 0;
        if (this.h1 != 0 && this.u0 != null && !this.v1) {
            return 0;
        }
        return cm.M(74 + ((this.O4 || this.P4) ? 25 : 25));
    }

    public final void l3() {
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && muc.c(userFull)) {
            org.telegram.ui.ActionBar.e S = LaunchActivity.S();
            if (S != null) {
                y40.w(on6.a0(null, null, 2131743264, gl3.s(a())), d51.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        if (this.I2 != null) {
            rr5.h.a();
        }
        showDialog(new u75(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void l4() {
        boolean z;
        boolean z2;
        boolean z3;
        float a;
        float f = 0.0f;
        if (!this.t1 && !this.J1) {
            int l2 = l2();
            if (l2 > 0) {
                a = dff.a(1.0f - (this.T1 / l2), 0.0f, 1.0f);
            } else {
                a = dff.a((this.g2 - 0.6f) / 0.4f, 0.0f, 1.0f);
            }
            f = a;
        }
        float f2 = this.X5;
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
            this.X5 = f;
            mu1 mu1Var = this.f;
            if (mu1Var != null) {
                mu1Var.setTextColor(this.a6);
            }
            f69 f69Var = this.r;
            if (f69Var != null) {
                f69Var.setTextColor(this.b6);
            }
            e4();
            if (z3) {
                v18.e().k(v18.w4, Boolean.TRUE);
            }
            h89 h89Var = this.g1;
            if (h89Var != null) {
                h89Var.invalidate();
            }
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        o4();
        n4();
    }

    public final int m2(ImageReceiver imageReceiver) {
        if (imageReceiver.s() instanceof rwc) {
            return ((rwc) imageReceiver.s()).a.a();
        }
        return cm.p(this.i0.getImageReceiver().m());
    }

    public final void m3(boolean z) {
        boolean[] zArr = {true};
        getMessagesController().k(this.I2.id, getUserConfig().f(), null, this, true, new w37(this, z, zArr, (byte) 16), new vg(this, zArr, z, this.parentLayout.getLastFragment(), (byte) 5));
        v18.e().k(v18.N4, new Object[0]);
    }

    public final void m4() {
        int i;
        s59 s59Var = this.R;
        if (s59Var != null && this.v6 != 0) {
            int i2 = 0;
            if (s59Var.isAttachedToWindow()) {
                if (this.K5) {
                    i = cm.M(44.0f);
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
            int i3 = this.v6 + i2;
            M3(i3, this.Y5);
            M3(i3, this.t6);
        }
    }

    public final float n2() {
        if (this.J5.a != null) {
            return this.L5;
        }
        return 0.0f;
    }

    public final void n3(android.view.View r17, float r18, float r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.n3(android.view.View, float, float, boolean):void");
    }

    public final void n4() {
        float f;
        int pixel;
        if (this.Y5 != null && this.t6 != null) {
            boolean z = true;
            int i = 0;
            float f2 = 0.0f;
            if (this.K5) {
                int u0 = j6c.u0(j6c.U6, this.D0);
                float n2 = n2();
                if (n2 > 0.0f) {
                    Bitmap bitmap = this.J5.a;
                    if (bitmap == null) {
                        pixel = 0;
                    } else {
                        pixel = bitmap.getPixel(bitmap.getWidth() / 2, 0);
                    }
                    u0 = lq2.f(n2, u0, pixel);
                }
                y95 y95Var = this.U5;
                if (y95Var.b != u0) {
                    y95Var.a(u0);
                    h95[] h95VarArr = {this.V5, this.W5};
                    for (int i2 = 0; i2 < 2; i2++) {
                        h95 h95Var = h95VarArr[i2];
                        if (h95Var != null) {
                            h95Var.updateColors();
                            h95Var.invalidateSelf();
                        }
                    }
                }
            }
            s59 s59Var = this.R;
            z = (s59Var != null && s59Var.getParent() == this.a && this.R.isAttachedToWindow()) ? false : false;
            float max = Math.max(Math.min(this.X5, this.l6), this.q6);
            View view = this.Y5;
            if (z) {
                f = 0.0f;
            } else {
                f = max;
            }
            view.setAlpha(f);
            this.Y5.setVisibility((z || max <= 0.0f) ? 8 : 8);
            View view2 = this.t6;
            if (z) {
                f2 = max;
            }
            view2.setAlpha(f2);
            if (z) {
                this.t6.setTranslationY(-(this.R.getY() + this.a.getY()));
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.M1 == 0) {
            return true;
        }
        return false;
    }

    public final pm o2(long j) {
        if (this.K == null) {
            pm pmVar = new pm(cm.M(17.0f), 2, this.f, false);
            this.K = pmVar;
            int M = cm.M(1.0f);
            pmVar.M = 0;
            pmVar.N = M;
            if (this.K0) {
                this.K.a();
            }
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        pm pmVar2 = this.K;
        if (i != 0) {
            pmVar2.j(j, false);
        } else {
            pmVar2.g(null, false);
        }
        e4();
        return this.K;
    }

    public final void o3() {
        String str;
        TLRPC.UserFull userFull;
        try {
            if (this.h1 != 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
                if (X1 != null) {
                    if (this.J2 != null && (userFull = this.z2) != null && !TextUtils.isEmpty(userFull.about)) {
                        str = String.format("%s https://" + getMessagesController().S2 + "/%s", this.z2.about, muc.p(X1));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", muc.p(X1));
                    }
                } else {
                    return;
                }
            } else if (this.i1 != 0) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.i1));
                if (M0 != null) {
                    TLRPC.ChatFull chatFull = this.y2;
                    if (chatFull != null && !TextUtils.isEmpty(chatFull.about)) {
                        str = String.format("%s\nhttps://" + getMessagesController().S2 + "/%s", this.y2.about, dg2.K(M0, false));
                    } else {
                        str = String.format("https://" + getMessagesController().S2 + "/%s", dg2.K(M0, false));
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
            startActivityForResult(Intent.createChooser(intent, on6.M0(2131752957, null)), 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void o4() {
        if (this.simpleActionBar != null && this.d6 != null) {
            q89 q89Var = this.i6;
            if (q89Var != null) {
                float u2 = u2();
                if (q89Var.n != u2) {
                    q89Var.n = u2;
                    q89Var.b();
                }
                q89 q89Var2 = this.i6;
                float n2 = n2();
                if (q89Var2.o != n2) {
                    q89Var2.o = n2;
                    q89Var2.b();
                }
            }
            int f = lq2.f(Math.max(this.X5, this.q6), this.Z5, q2(j6c.A6));
            if (this.c6 != f) {
                this.c6 = f;
                this.simpleActionBar.b0(f, false);
            }
            int j = this.e6.j();
            if (this.k6 != j) {
                this.k6 = j;
                this.simpleActionBar.f0();
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        s59 s59Var;
        hya hyaVar;
        if (super.onBackPressed(z)) {
            s59 s59Var2 = this.R;
            if (s59Var2 != null && (hyaVar = s59Var2.z0) != null && hyaVar.s0) {
                if (z) {
                    X3();
                    return false;
                }
            } else if (s59Var2 != null && s59Var2.t0()) {
                if (z) {
                    if (this.R.h0()) {
                        if (getParentActivity() != null && this.visibleDialog == null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.D0, getParentActivity());
                            String M0 = on6.M0(2131745882, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = on6.M0(2131745883, null);
                            alertDialog$Builder.j(on6.M0(2131751365, null), new s49(this, (byte) 7));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, this.D0);
                                return false;
                            }
                        }
                    } else {
                        this.R.I();
                        return false;
                    }
                }
            } else if (this.Q4 != -1 && (s59Var = this.R) != null && s59Var.p1) {
                if (z) {
                    s59Var.E(true);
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
        this.Q6 = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        F4();
        this.Q6 = true;
        a2();
        if (this.M0 && !this.u5 && (view = this.fragmentView) != null) {
            this.u5 = true;
            this.b5 = true;
            view.requestLayout();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        View m;
        super.onConfigurationChanged(configuration);
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.onConfigurationChanged(configuration);
        }
        G2();
        if (this.r2 && this.t2 && (m = this.c.m(0)) != null) {
            this.a.scrollBy(0, m.getTop() - v2());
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
        u59 u59Var = this.a;
        if (u59Var != null) {
            u59Var.m1();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.Q0();
        }
        e0b e0bVar = this.U;
        if (e0bVar != null) {
            e0bVar.b(this);
        }
        e0b e0bVar2 = this.U;
        if (e0bVar2 != null) {
            e0bVar2.y.remove(this);
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.s);
        getNotificationCenter().n(this, v18.u);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.v5);
        getNotificationCenter().n(this, v18.F1);
        getNotificationCenter().n(this, v18.e0);
        getNotificationCenter().n(this, v18.A5);
        getNotificationCenter().n(this, v18.K5);
        getNotificationCenter().n(this, v18.l3);
        getNotificationCenter().n(this, v18.k5);
        getNotificationCenter().n(this, v18.B3);
        getNotificationCenter().n(this, v18.F3);
        getNotificationCenter().n(this, v18.G3);
        getNotificationCenter().n(this, v18.A1);
        getNotificationCenter().n(this, v18.i3);
        getNotificationCenter().n(this, v18.J3);
        getNotificationCenter().n(this, v18.Z3);
        getNotificationCenter().n(this, v18.a4);
        v18.e().n(this, v18.n4);
        e69 e69Var = this.r0;
        if (e69Var != null) {
            e69Var.K();
        }
        w89 w89Var = this.q0;
        if (w89Var != null) {
            w89Var.c();
        }
        this.z6 = null;
        if (this.h1 != 0) {
            getNotificationCenter().n(this, v18.u1);
            getNotificationCenter().n(this, v18.N);
            getNotificationCenter().n(this, v18.c0);
            getNotificationCenter().n(this, v18.a0);
            getNotificationCenter().n(this, v18.i0);
            getNotificationCenter().n(this, v18.F0);
            getNotificationCenter().n(this, v18.G0);
            getNotificationCenter().n(this, v18.m0);
            v18.e().n(this, v18.C4);
            getMessagesController().m1.remove(Long.valueOf(this.h1));
        } else if (this.i1 != 0) {
            v18.e().n(this, v18.G5);
            getNotificationCenter().n(this, v18.s3);
            getNotificationCenter().n(this, v18.V);
            getNotificationCenter().n(this, v18.i1);
            getNotificationCenter().n(this, v18.x2);
            getNotificationCenter().n(this, v18.d1);
        }
        d69 d69Var = this.i0;
        if (d69Var != null) {
            d69Var.setImageDrawable(null);
        }
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.c();
        }
        j69 j69Var = this.c5;
        if (j69Var != null) {
            j69Var.c();
        }
        k89 k89Var = this.C2;
        if (k89Var != null && this.B2) {
            k89Var.b(true);
            this.C2 = null;
        }
        m81 m81Var = this.G5;
        if (m81Var != null) {
            this.G5 = null;
            cm.f3(m81Var);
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
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.i();
        }
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.h();
        }
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.w();
            rya ryaVar = s59Var.M;
            if (ryaVar != null) {
                ryaVar.e = false;
                if (ryaVar.c != null) {
                    ryaVar.a.onPause();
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
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.j(i, strArr, iArr);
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
                    bg2 g1 = getMessagesController().g1(this.i1, false, null);
                    TLRPC.Chat chat = this.I2;
                    if (g1 == null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    u5d.l(chat, null, z5, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                u5d.h(getParentActivity(), null, i);
                return;
            }
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.h1));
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
            TLRPC.UserFull userFull = this.z2;
            if (userFull != null && userFull.video_calls_available) {
                z3 = true;
            } else {
                z3 = false;
            }
            u5d.m(X1, z2, z3, getParentActivity(), this.z2, getAccountInstance());
            return;
        }
        u5d.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        TLRPC.User X1;
        l69 l69Var;
        super.onResume();
        s59 s59Var = this.R;
        if (s59Var != null) {
            s59Var.S0 = true;
            g0b g0bVar = s59Var.n;
            if (g0bVar != null) {
                g0bVar.f();
            }
            zza zzaVar = s59Var.s;
            if (zzaVar != null) {
                zzaVar.f();
            }
            a0b a0bVar = s59Var.r;
            if (a0bVar != null) {
                a0bVar.X(false);
            }
            for (int i = 0; i < s59Var.b0.length; i++) {
                s59Var.N(i);
            }
            rya ryaVar = s59Var.M;
            if (ryaVar != null) {
                ryaVar.e = true;
                if (ryaVar.c != null) {
                    ryaVar.a.onResume();
                }
            }
        }
        G2();
        s79 s79Var = this.d;
        if (s79Var != null) {
            this.a5 = true;
            s79Var.f();
        }
        if (!((ActionBarLayout) this.parentLayout).v() && (l69Var = this.X) != null && l69Var.getVisibility() == 0) {
            this.X.setVisibility(8);
            this.X.setBackground(null);
        }
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.k();
            setParentActivityTitle(on6.M0(2131745093, null));
        }
        w4(true);
        View view = this.fragmentView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 9));
        }
        mu1 mu1Var = this.f;
        if (mu1Var != null) {
            setParentActivityTitle(mu1Var.getText());
        }
        if (this.h1 != 0 && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null && X1.photo == null && this.T1 >= v2()) {
            this.n2.cancel();
            float[] fArr = this.q2;
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            G3(1.0f);
            this.r0.setVisibility(8);
            this.T1 = v2();
            this.s2 = false;
            this.c.g1(0, v2() - this.a.getPaddingTop());
        }
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.a();
        }
        q4();
        g3(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.C0.setColor(j6c.u0(j6c.c6, this.D0));
            Y3();
            B4();
            O1();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        z2b z2bVar;
        if (z && (z2bVar = this.simpleActionBar) != null) {
            z2bVar.setAlpha(1.0f);
        }
        if (z) {
            if (!z2) {
                byte b = this.M1;
                if (b != 0 && this.P1) {
                    if (b == 1) {
                        this.o2 = 0.0f;
                        bdb bdbVar = this.W;
                        if (bdbVar != null) {
                            bdbVar.setParentExpanded(0.0f);
                        }
                        r49 r49Var = this.d0;
                        if (r49Var != null) {
                            r49Var.setParentExpanded(0.0f);
                        }
                        I3(0.0f);
                        ta9 ta9Var = this.f0;
                        if (ta9Var != null) {
                            ta9Var.setParentExpanded(0.0f);
                        }
                    }
                    this.J1 = false;
                    T1();
                    if (this.L1) {
                        Y1(true);
                    }
                }
                if (!this.u5) {
                    this.u5 = true;
                    this.b5 = true;
                    this.fragmentView.requestLayout();
                }
            }
            getNotificationCenter().j(this.W4);
            l69 l69Var = this.X;
            if (l69Var != null && l69Var.getVisibility() == 0) {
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
        l69 l69Var = this.X;
        if (l69Var != null && l69Var.getVisibility() == 0) {
            l69 l69Var2 = this.X;
            if (z) {
                l69Var2.setAlpha(1.0f - f);
            } else {
                l69Var2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        f89 f89Var;
        ImageView imageView;
        r49 r49Var;
        super.onTransitionAnimationStart(z, z2);
        this.D6 = z;
        if (z && (r49Var = this.d0) != null) {
            ArrayList arrayList = r49Var.a;
            if (r49Var.I == 6) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    o49 o49Var = (o49) arrayList.get(i);
                    bi9 bi9Var = o49Var.k;
                    if (bi9Var != null) {
                        if (o49Var.a == 15) {
                            bi9Var.I(14);
                        } else {
                            bi9Var.I(0);
                        }
                        o49Var.k.start();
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
                    float[] fArr = this.z6;
                    if (fArr == null) {
                        fArr = new float[14];
                        this.z6 = fArr;
                    }
                    this.I1 = this.T1;
                    fArr[0] = this.b0.getScaleX();
                    this.z6[1] = this.b0.getTranslationX();
                    this.z6[2] = this.b0.getTranslationY();
                    r49 r49Var2 = this.d0;
                    if (r49Var2 != null) {
                        this.z6[3] = r49Var2.getAlpha();
                    }
                    ga9 ga9Var = this.z0;
                    if (ga9Var != null) {
                        float[] fArr2 = this.z6;
                        fArr2[4] = ga9Var.h;
                        fArr2[5] = ga9Var.n;
                    }
                    if (this.b7 != null) {
                        this.z6[6] = f89Var.getAlpha();
                    }
                    this.z6[7] = this.f.getScaleX();
                    this.z6[8] = this.f.getTranslationY();
                    this.z6[9] = this.r.getTranslationY();
                    this.z6[10] = this.f.getLayoutParams().width;
                    float[] fArr3 = this.z6;
                    fArr3[11] = this.g2;
                    fArr3[12] = this.f.getTranslationX();
                    this.z6[13] = this.r.getTranslationX();
                    pr5 pr5Var = this.d7;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                    }
                }
            }
        }
        if (z) {
            if (this.u0 != null) {
                this.W4 = getNotificationCenter().p(new int[]{v18.r, v18.s, v18.Y, v18.Z, v18.G0, v18.w4}, this.W4, true);
            } else {
                this.W4 = getNotificationCenter().p(new int[]{v18.r, v18.s, v18.Y, v18.Z, v18.w4}, this.W4, true);
            }
            if (!z2 && getParentActivity() != null) {
                this.g5 = getParentActivity().getWindow().getNavigationBarColor();
            }
        }
        this.K1 = true;
        V1();
    }

    public final void p2(boolean z) {
        cu6 cu6Var;
        final int i;
        if (!this.E1 && (cu6Var = this.F1) != null && this.y2 != null) {
            this.E1 = true;
            int i2 = 0;
            if (cu6Var.m() != 0 && z) {
                i = 300;
            } else {
                i = 0;
            }
            final TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
            tL_channels_getParticipants.channel = getMessagesController().h1(this.i1);
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            if (!z) {
                i2 = this.F1.m();
            }
            tL_channels_getParticipants.offset = i2;
            tL_channels_getParticipants.limit = 200;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_channels_getParticipants, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    RectF rectF = ProfileActivity.v7;
                    cm.g3(new w49(ProfileActivity.this, tL_error, tLObject, tL_channels_getParticipants, (byte) 1), i);
                }
            }), this.classGuid);
        }
    }

    public final void p3(View view) {
        View view2 = (View) view.getParent();
        if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.P3) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.i1);
            bundle.putLong("user_id", this.h1);
            presentFragment(new tf9(bundle));
        } else if (view2.getTag() != null && ((Integer) view2.getTag()).intValue() == this.Y2) {
            if (this.h1 == getUserConfig().e()) {
                presentFragment(new PremiumPreviewFragment(0, "my_profile_gift"));
            } else if (muc.c(this.z2)) {
                y40.w(on6.a0(null, null, 2131743264, gl3.s(this.h1)), d51.b0(this), 2131624012, 36);
            } else {
                showDialog(new u75(getParentActivity(), this.currentAccount, this.h1, null, null));
            }
        }
    }

    public final void p4(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        s59 s59Var;
        if (this.W0 != null) {
            boolean z8 = false;
            if (!this.r6 && ((s59Var = this.R) == null || !s59Var.t0())) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = this.t2;
            g3b g3bVar = this.T0;
            if (z2 && !z9 && this.P0) {
                z3 = true;
            } else {
                z3 = false;
            }
            N3(g3bVar, z3, z);
            g3b g3bVar2 = this.U0;
            if (z2 && !z9 && this.Q0) {
                z4 = true;
            } else {
                z4 = false;
            }
            N3(g3bVar2, z4, z);
            g3b g3bVar3 = this.V0;
            if (z2 && this.R0) {
                z5 = true;
            } else {
                z5 = false;
            }
            N3(g3bVar3, z5, z);
            s59 s59Var2 = this.R;
            if (s59Var2 != null && s59Var2.h != null && s59Var2.g0(s59Var2.getClosestTab()) && !this.R.t0()) {
                z6 = true;
            } else {
                z6 = false;
            }
            g3b g3bVar4 = this.W0;
            if (z && !z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            N3(g3bVar4, z2, z7);
            s59 s59Var3 = this.R;
            if (s59Var3 != null) {
                boolean z10 = this.r6;
                if (z && !z6) {
                    z8 = true;
                }
                if (s59Var3.e2 != z10) {
                    s59Var3.e2 = z10;
                    s59Var3.B(z, z8);
                }
            }
        }
    }

    public final int q2(int i) {
        int i2;
        int u0 = j6c.u0(i, this.D0);
        float f = this.N5;
        if (f > 0.0f) {
            if (i != j6c.A6 && i != j6c.d5 && i != j6c.h6 && i != j6c.i6 && i != j6c.j6 && i != j6c.k6 && i != j6c.l6 && i != j6c.m6 && i != j6c.n6 && i != j6c.o6 && i != j6c.p6 && i != j6c.R8 && i != j6c.D6 && i != j6c.p8 && i != j6c.P6 && i != j6c.oi && i != j6c.Rc && i != j6c.Rl && i != j6c.ti && i != j6c.ri && i != j6c.o7 && i != j6c.n7 && i != j6c.q7 && i != j6c.Ql) {
                i2 = -922746881;
                if (i != j6c.i9 && i != j6c.j9 && i != j6c.g9 && i != j6c.r7) {
                    if (i != j6c.di && i != j6c.Wd && i != j6c.Di) {
                        if (i != j6c.we && i != j6c.E6) {
                            if (i == j6c.G6) {
                                i2 = 1090519039;
                            } else if (i == j6c.W6) {
                                i2 = 452984831;
                            } else if (i == j6c.si) {
                                i2 = 352321535;
                            } else if (i == j6c.Y6) {
                                i2 = 268435455;
                            } else if (i == j6c.ni) {
                                i2 = -1275068417;
                            } else if (i == j6c.f8) {
                                i2 = -4655688;
                            } else if (i == j6c.j7) {
                                i2 = -18248;
                            } else if (i != j6c.F6 && i != j6c.C6) {
                                if (i != j6c.s6 && i != j6c.t6 && i != j6c.u6 && i != j6c.v6 && i != j6c.w6 && i != j6c.x6 && i != j6c.y6 && i != j6c.z6 && i != j6c.B6 && i != j6c.g6 && i != j6c.j5 && i != j6c.k5 && i != j6c.l5 && i != j6c.a9 && i != j6c.k9 && i != j6c.Z6) {
                                    if (i == j6c.X6) {
                                        i2 = 620756991;
                                    } else if (i != j6c.c6 && i != j6c.d6) {
                                        if (i != j6c.A8 && i != j6c.ui) {
                                            if (i == j6c.U5) {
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
            return lq2.f(f, u0, i2);
        }
        return u0;
    }

    public final void q3() {
        boolean z;
        bi9 bi9Var;
        if (this.h1 != 0) {
            if (this.u0 != null) {
                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
                if (X1 == null) {
                    X1 = ztc.h(this.currentAccount).f();
                }
                if (X1 != null) {
                    fz5 fz5Var = this.u0;
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fz5Var.n(z, new wh6(this, (byte) 25), new rp8(this, (byte) 3), 0);
                    this.Y.I(0);
                    this.Y.L(43);
                    this.Z.I(0);
                    this.Z.L(43);
                    r49 r49Var = this.d0;
                    if (r49Var != null) {
                        o49 i = r49.i(14, r49Var.a);
                        if (i != null && (bi9Var = i.k) != null) {
                            bi9Var.start();
                        }
                    } else {
                        this.s.d();
                    }
                    b3c b3cVar = this.Q2;
                    if (b3cVar != null) {
                        b3cVar.getImageView().d();
                        return;
                    }
                    return;
                }
                return;
            }
            t3();
            return;
        }
        u3();
    }

    public final void q4() {
        TLRPC.User X1;
        boolean z;
        int i;
        int i2;
        if (this.v1 && this.a1 != null && this.Z0 != null && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null) {
            int i3 = 0;
            if (muc.p(X1) != null) {
                z = true;
            } else {
                z = false;
            }
            c8 c8Var = this.a1;
            if (z) {
                i = 2131231921;
            } else {
                i = 2131231922;
            }
            c8Var.setIcon(i);
            c8 c8Var2 = this.a1;
            if (z) {
                i2 = 2131746226;
            } else {
                i2 = 2131746225;
            }
            c8Var2.setText(on6.M0(i2, null));
            c8 c8Var3 = this.Z0;
            if (muc.p(X1) == null) {
                i3 = 8;
            }
            c8Var3.setVisibility(i3);
        }
    }

    public final pm r2(TLRPC.EmojiStatus emojiStatus, boolean z) {
        if (this.J == null) {
            pm pmVar = new pm(cm.M(24.0f), 2, this.f, false);
            this.J = pmVar;
            if (this.K0) {
                pmVar.a();
            }
        }
        if (this.J.d()) {
            z = false;
        }
        this.I = null;
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(z2(), z);
                this.J.m(false, z);
            } else {
                this.J.j(tL_emojiStatus.document_id, z);
                this.J.m(false, z);
            }
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                this.J.g(z2(), z);
                this.J.m(false, z);
            } else {
                this.I = Long.valueOf(tL_emojiStatusCollectible.collectible_id);
                this.J.j(tL_emojiStatusCollectible.document_id, z);
                this.J.m(true, z);
            }
        } else {
            this.J.g(z2(), z);
            this.J.m(false, z);
        }
        e4();
        return this.J;
    }

    public final void r3() {
        Bundle m = xv2.m("addToGroup", true);
        m.putLong("chatId", this.I2.id);
        xn5 xn5Var = new xn5(m);
        TLRPC.ChatFull chatFull = this.y2;
        xn5Var.M = chatFull;
        if (chatFull != null && chatFull.participants != null) {
            cu6 cu6Var = new cu6();
            for (int i = 0; i < this.y2.participants.participants.size(); i++) {
                cu6Var.k(this.y2.participants.participants.get(i).user_id, null);
            }
            xn5Var.N = cu6Var;
        }
        xn5Var.y = new s49(this, (byte) 9);
        presentFragment(xn5Var);
    }

    public final void r4(boolean z, boolean z2) {
        if (this.d == null) {
            if (z) {
                u4(false);
            }
            x4();
        } else if (!z2 && this.a.isInLayout()) {
            u59 u59Var = this.a;
            if (!u59Var.K) {
                return;
            }
            u59Var.post(new lb8((byte) 3, this, z));
        } else {
            f79 f79Var = new f79(this);
            f79Var.a = this.R2;
            f79Var.e(f79Var.b);
            ArrayList arrayList = f79Var.d;
            arrayList.clear();
            ArrayList arrayList2 = f79Var.e;
            arrayList2.clear();
            arrayList.addAll(this.X4);
            arrayList2.addAll(this.Y4);
            f79Var.f = this.A4;
            f79Var.g = this.B4;
            if (z) {
                u4(false);
            }
            B3();
            x4();
            f79Var.e(f79Var.c);
            try {
                h18.a(f79Var, true).c(this.d);
            } catch (Exception e) {
                pj4.g(e, true);
                this.d.f();
            }
            int i = this.M6;
            if (i >= 0) {
                this.c.g1(i, this.N6 - this.a.getPaddingTop());
            }
            cm.Y3(this.a);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.u0;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
    }

    public final void s2(float[] fArr) {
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

    public final void s3(boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.s3(boolean):void");
    }

    public final void s4() {
        int i;
        if (this.f0 != null && this.r != null) {
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (this.actionBar.getOccupyStatusBar()) {
                i = cm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            boolean z = this.J1;
            if (z && this.M1 == 2 && this.b0 != null) {
                this.f0.setAlpha(this.W1);
                this.f0.f(cm.M(74.0f) + this.a.getMeasuredWidth(), l2() - cm.M(74.0f));
                return;
            }
            if (z) {
                this.f0.setAlpha(this.W1);
            }
            float f = i2;
            float M = this.T1 + f + cm.M(74.0f);
            float min = Math.min(l2(), M - f);
            this.f0.f(M - min, min - cm.M(74.0f));
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.u0;
        if (fz5Var != null && (str = fz5Var.f) != null) {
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
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setAlpha(f);
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.getBackButton().setTranslationX(cm.U1(B2(cm.M(2.0f), 2, this.actionBar.getBackButton()), cm.M(2.0f), f));
        }
        if (this.M1 == 2) {
            this.i0.setProgressToExpand(f);
            r49 r49Var = this.d0;
            if (r49Var != null) {
                r49Var.setParentExpanded(f);
            }
            I3(f);
            ta9 ta9Var = this.f0;
            if (ta9Var != null) {
                ta9Var.setParentExpanded(f);
            }
            bdb bdbVar = this.W;
            if (bdbVar != null) {
                bdbVar.setParentExpanded(f);
            }
            Z3();
            s4();
        }
        this.a.setAlpha(f);
        this.a.setTranslationX(cm.M(48.0f) - (cm.M(48.0f) * f));
        if (this.M1 != 2 || (u0 = this.v0) == 0) {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z = this.I2.megagroup;
                }
            }
            f6c f6cVar = this.D0;
            int[][] iArr = ld0.L;
            u0 = j6c.u0(j6c.U6, f6cVar);
        }
        int i2 = this.f5;
        if (i2 == 0) {
            i2 = j6c.u0(j6c.m8, this.D0);
        }
        this.g1.setBackgroundColor(lq2.f(f, lq2.o(i2, 0), u0));
        mbc mbcVar = this.p0;
        int f2 = lq2.f(f, i2, u0);
        mbcVar.k = true;
        mbcVar.b.setColor(f2);
        int i3 = -1;
        if (this.I6 != null) {
            u02 = -1;
        } else {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z2 = this.I2.megagroup;
                }
            }
            f6c f6cVar2 = this.D0;
            int[][] iArr2 = ld0.L;
            u02 = j6c.u0(j6c.a8, f6cVar2);
        }
        this.actionBar.J(lq2.f(this.W1, j6c.u0(j6c.p8, this.D0), u02), false);
        if (this.I6 == null) {
            i3 = j6c.u0(j6c.ei, this.D0);
        }
        int u04 = j6c.u0(j6c.u8, this.D0);
        mu1 mu1Var = this.f;
        if (mu1Var != null && this.M1 != 2) {
            mu1Var.setTextColor(lq2.f(f, u04, i3));
        }
        boolean[] zArr = this.N0;
        if (zArr[0]) {
            u03 = j6c.u0(j6c.ki, this.D0);
        } else {
            if (this.h1 == 0) {
                if (dg2.S(this.currentAccount, this.i1)) {
                    boolean z3 = this.I2.megagroup;
                }
            }
            f6c f6cVar3 = this.D0;
            int[][] iArr3 = ld0.L;
            u03 = j6c.u0(j6c.b8, f6cVar3);
        }
        if (zArr[0]) {
            i = j6c.ja;
        } else {
            i = j6c.v8;
        }
        int u05 = j6c.u0(i, this.D0);
        f69 f69Var = this.r;
        if (f69Var != null && this.M1 != 2) {
            f69Var.setTextColor(lq2.f(f, u05, N1(u03, Boolean.valueOf(zArr[0]))));
        }
        this.T1 = this.V1 * f;
        long j = this.h1;
        if (j == 0) {
            j = this.i1;
        }
        f6c f6cVar4 = this.D0;
        int[][] iArr4 = ld0.L;
        int u06 = j6c.u0(j6c.j8[ld0.d(j)], f6cVar4);
        long j2 = this.h1;
        if (j2 == 0) {
            j2 = this.i1;
        }
        int c = ld0.c(j2);
        if (u06 != c) {
            this.t0.g(lq2.f(f, c, u06));
            this.i0.invalidate();
        }
        int i4 = this.g5;
        if (i4 != 0) {
            setNavigationBarColor(lq2.f(f, i4, getNavigationBarColor()));
        }
        this.g1.invalidate();
        g3(true);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        m79 m79Var = this.E6;
        if (m79Var != null) {
            m79Var.invalidate();
        }
        if (a() > 0) {
            d69 d69Var = this.i0;
            if (d69Var != null) {
                d69Var.setProgressToStoriesInsets(this.W1);
            }
            g69 g69Var = this.y0;
            if (g69Var != null) {
                g69Var.setProgressToStoriesInsets(this.W1);
            }
            ga9 ga9Var = this.z0;
            if (ga9Var != null) {
                ga9Var.setProgressToStoriesInsets(this.W1);
            }
        }
    }

    @Override
    public final void setParentLayout(aw5 aw5Var) {
        super.setParentLayout(aw5Var);
        w84 w84Var = this.b2;
        if (w84Var != null) {
            w84Var.h();
            this.b2 = null;
        }
        if (aw5Var != null && aw5Var.getParentActivity() != null) {
            this.b2 = new w84(aw5Var.getParentActivity().getWindow(), new s49(this, (byte) 0));
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        long j = ((rr7) arrayList.get(0)).a;
        Bundle m = xv2.m("scrollToTopOnResume", true);
        if (gl3.B(j)) {
            m.putInt("enc_id", (int) (4294967295L & j));
        } else if (gl3.D(j)) {
            m.putLong("user_id", j);
        } else if (gl3.y(j)) {
            m.putLong("chat_id", -j);
        }
        if (!getMessagesController().C(m, bp3Var, null, null)) {
            return false;
        }
        v18 notificationCenter = getNotificationCenter();
        int i3 = v18.s;
        notificationCenter.n(this, i3);
        getNotificationCenter().k(i3, new Object[0]);
        presentFragment(new zw1(m), true);
        removeSelfFromStack();
        getSendMessagesHelper().q0(loa.g(getMessagesController().X1(Long.valueOf(this.h1)), j, null, null, null, null, z2, i, i2));
        if (!TextUtils.isEmpty(charSequence)) {
            noa.Z(k5.a(this.currentAccount), charSequence, j, 0L, z2, i, i2);
        }
        return true;
    }

    public final int t2() {
        int i;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
    }

    public final void t3() {
        TLRPC.User X1;
        if (this.h1 != 0 && !j2() && (X1 = getMessagesController().X1(Long.valueOf(this.h1))) != null && !(X1 instanceof TLRPC.TL_userEmpty)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.h1);
            if (getMessagesController().C(bundle, this, null, null)) {
                boolean z = this.arguments.getBoolean("removeFragmentOnChatOpen", true);
                if (!cm.R1() && z) {
                    v18 notificationCenter = getNotificationCenter();
                    int i = v18.s;
                    notificationCenter.n(this, i);
                    getNotificationCenter().k(i, new Object[0]);
                }
                int i2 = getArguments().getInt("nearby_distance", -1);
                if (i2 >= 0) {
                    bundle.putInt("nearby_distance", i2);
                }
                zw1 zw1Var = new zw1(bundle);
                l47 mediaDataController = getMediaDataController();
                TLRPC.Document document = mediaDataController.C0;
                mediaDataController.p1();
                zw1Var.ha = document;
                zw1Var.ia = false;
                presentFragment(zw1Var, z);
                if (cm.R1() && !this.M0) {
                    finishFragment();
                }
            }
        }
    }

    public final void t4(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.t4(boolean):void");
    }

    public final float u2() {
        return (1.0f - n2()) * Math.max(this.X5, this.q6);
    }

    public final void u3() {
        TLRPC.ChatFull chatFull = this.y2;
        if (chatFull != null && chatFull.linked_chat_id != 0) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.y2.linked_chat_id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new zw1(bundle));
            }
        }
    }

    public final void u4(boolean z) {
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
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.y2.participants.participants.get(i2).user_id));
            if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == getUserConfig().e()) && X1.status.expires > 10000)) {
                this.F2++;
            }
            this.G2.add(Integer.valueOf(i2));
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
                i2 = ny6.e(i, i2, 1, arrayList);
            }
            i = Integer.MIN_VALUE;
            i2 = ny6.e(i, i2, 1, arrayList);
        }
        try {
            Collections.sort(this.G2, Comparator$EL.reversed(Comparator$CC.comparingInt(new sp1(arrayList, (byte) 1))));
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (z && this.d != null && this.A4 > 0) {
            cm.Y3(this.a);
        }
        if (this.R != null && this.Q4 != -1) {
            if ((this.G2.size() > 5 || this.Z4 == 2) && this.Z4 != 1) {
                this.R.m1(this.G2, this.y2);
            }
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public final int v2() {
        return l2() + w2();
    }

    public final void v3(boolean z) {
        TLRPC.TL_businessLocation tL_businessLocation;
        TLRPC.UserFull userFull = this.z2;
        if (userFull != null && (tL_businessLocation = userFull.business_location) != null) {
            if (tL_businessLocation.geo_point != null && !z) {
                v69 v69Var = new v69(3, (byte) 0);
                v69Var.setResourceProvider(this.D0);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = getMessagesController().y1(a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_businessLocation tL_businessLocation2 = this.z2.business_location;
                tL_messageMediaGeo.geo = tL_businessLocation2.geo_point;
                tL_messageMediaGeo.address = tL_businessLocation2.address;
                tL_message.media = tL_messageMediaGeo;
                v69Var.Y0 = false;
                v69Var.O0(new ug7(ztc.w0, tL_message, false, false));
                presentFragment(v69Var);
                return;
            }
            boolean z2 = g31.a;
            org.telegram.messenger.a.q();
            try {
                Locale locale = Locale.US;
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(locale, "http://maps.google.com/maps?q=" + this.z2.business_location.address, new Object[0]))));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void v4() {
        CharSequence charSequence;
        f69 f69Var = this.r;
        if (f69Var != null) {
            if ((!this.r6 || (charSequence = this.w6) == null) && (!this.W6 || (charSequence = this.V6) == null)) {
                charSequence = this.U6;
            }
            if (f69Var.o(charSequence, !this.J1) && this.fragmentView != null) {
                g3(false);
            }
        }
    }

    @Override
    public final boolean w() {
        return this.D6;
    }

    public final int w2() {
        if (l2() == 0) {
            return cm.M(168.0f);
        }
        return cm.M(152.0f);
    }

    public final void w3(int i, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        boolean[] zArr = new boolean[1];
        p69 p69Var = new p69(this, user.id, this.i1, tL_chatAdminRights, this.I2.default_banned_rights, tL_chatBannedRights, str, i, zArr, user);
        p69Var.b1 = new r69(this, i, chatParticipant, z, zArr);
        presentFragment(p69Var);
    }

    public final void w4(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.w4(boolean):void");
    }

    @Override
    public final void x() {
        this.a.E0(0);
    }

    public final float x2(float f, float f2) {
        float f3;
        float f4;
        this.X6 = f;
        this.Z6 = f2;
        byte b = this.M1;
        if (b == 2) {
            f3 = 1.0f;
        } else if (this.W1 < 1.0f && b != 0) {
            f3 = 0.0f;
        } else {
            f3 = this.o2;
        }
        float l = Utilities.l(f3);
        bdb bdbVar = this.W;
        if (bdbVar != null) {
            f4 = bdbVar.getVisibilityFactor();
        } else {
            f4 = 0.0f;
        }
        return Math.max(0.0f, (C2() + this.x5) * l) + nk4.z(1.0f, l, f2 * f4, f);
    }

    public final void x3(String str, p1 p1Var) {
        if (str.startsWith("@")) {
            getMessagesController().I3(str.substring(1), this, 0, p1Var);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/") && this.parentLayout.getFragmentStack().size() > 1) {
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if (eVar instanceof zw1) {
                    finishFragment();
                    ((zw1) eVar).d0.N1(null, str, false, false);
                }
            }
        } else {
            bp3 bp3Var = new bp3(null);
            bp3Var.s2 = str;
            presentFragment(bp3Var);
        }
    }

    public final void x4() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.x4():void");
    }

    public final float y2(float f) {
        float f2;
        this.a7 = f;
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
            f3 = this.W.getVisibilityFactor() * cm.M(3.0f);
        }
        return nk4.z(1.0f, l, f3, f);
    }

    public final boolean y3(float r20, float r21, int r22, android.view.View r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ProfileActivity.y3(float, float, int, android.view.View):boolean");
    }

    public final void y4(boolean z) {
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
        bn9 bn9Var = this.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        bn9Var.setVisibility(i2);
        FrameLayout searchContainer = this.X0.getSearchContainer();
        if (!z) {
            i3 = 8;
        }
        searchContainer.setVisibility(i3);
        ga9 ga9Var = this.z0;
        if (ga9Var != null) {
            ga9Var.setActive(!z);
        }
        this.actionBar.E(z);
        this.b0.setVisibility(i);
        g69 g69Var = this.y0;
        if (g69Var != null) {
            g69Var.setVisibility(i);
        }
        this.f.setVisibility(i);
        this.r.setVisibility(i);
        g3b g3bVar = this.W0;
        if (g3bVar != null) {
            g3bVar.setAlpha(1.0f);
            this.W0.setVisibility(i);
        }
        this.X0.setVisibility(i);
        this.i0.setAlpha(1.0f);
        this.b0.setAlpha(1.0f);
        g69 g69Var2 = this.y0;
        if (g69Var2 != null) {
            g69Var2.setAlpha(1.0f);
        }
        ga9 ga9Var2 = this.z0;
        if (ga9Var2 != null) {
            ga9Var2.setAlpha(1.0f);
        }
        this.f.setAlpha(1.0f);
        f69 f69Var = this.r;
        if (this.r6) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        f69Var.setAlpha(f);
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

    public final c83 z2() {
        c83 c83Var = this.N;
        if (c83Var == null) {
            Drawable mutate = getParentActivity().getDrawable(2131232321).mutate();
            this.H = mutate;
            mutate.setColorFilter(j6c.u0(j6c.ii, this.D0), PorterDuff.Mode.MULTIPLY);
            c83 c83Var2 = new c83(this.H, getParentActivity().getDrawable(2131232324).mutate());
            this.N = c83Var2;
            return c83Var2;
        }
        return c83Var;
    }

    public final void z3() {
        int i;
        ValueAnimator valueAnimator;
        if (this.t2 && (valueAnimator = this.n2) != null && valueAnimator.isRunning()) {
            this.i2 = this.A6;
            this.k2 = this.B6;
            return;
        }
        int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        if (this.actionBar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        A3(Q1(), currentActionBarHeight + i);
    }

    public final void z4() {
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
    public final void J() {
    }

    @Override
    public final void a0() {
    }

    public ProfileActivity(Bundle bundle) {
        this(bundle, null);
    }
}
