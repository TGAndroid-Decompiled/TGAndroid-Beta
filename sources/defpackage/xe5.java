package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class xe5 extends vy0 implements zu7, VoIPService.StateListener, ab4 {
    public static xe5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final ee5 A1;
    public final ia9 A2;
    public float A3;
    public boolean A4;
    public final io B1;
    public boolean B2;
    public we5 B3;
    public boolean B4;
    public final mc5 C1;
    public final pl0 C2;
    public we5 C3;
    public RenderNode C4;
    public final rd5 D1;
    public final pl0 D2;
    public long D3;
    public float D4;
    public final se5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final ge5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final md5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final hd5 H4;
    public final kd5 I1;
    public final Matrix I2;
    public int I3;
    public mh5 I4;
    public final qua J1;
    public final Paint J2;
    public float J3;
    public ef5 J4;
    public final fe5 K1;
    public float K2;
    public int K3;
    public yf5 K4;
    public final qua L1;
    public float L2;
    public boolean L3;
    public cf5 L4;
    public final ne5 M1;
    public ValueAnimator M2;
    public final int[] M3;
    public boolean M4;
    public final dh4 N1;
    public TLRPC.InputPeer N2;
    public final ArrayList N3;
    public boolean N4;
    public final ImageReceiver O1;
    public TLRPC.Chat O2;
    public final ArrayList O3;
    public int O4;
    public int P1;
    public ue2 P2;
    public final tc5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final zc5 Q3;
    public be5 Q4;
    public final rf5 R1;
    public final String R2;
    public final nd5 R3;
    public int R4;
    public final int S1;
    public final te5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final kc5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final nc5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public mt5 W3;
    public int W4;
    public LaunchActivity X1;
    public final t7 X2;
    public ie5 X3;
    public int X4;
    public final UndoView[] Y1;
    public final t7 Y2;
    public int Y3;
    public int Y4;
    public final l5 Z1;
    public final t7 Z2;
    public boolean Z3;
    public int Z4;
    public boolean a2;
    public final c8 a3;
    public final pc5 a4;
    public int a5;
    public zl5 b2;
    public final c8 b3;
    public final hf9 b4;
    public int b5;
    public zl5 c2;
    public final c8 c3;
    public final fh5 c4;
    public int c5;
    public int d2;
    public final c8 d3;
    public final df5 d4;
    public int d5;
    public le5 e2;
    public final c8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final pe6 f3;
    public final qf1 f4;
    public int f5;
    public yd5 g2;
    public final re6 g3;
    public boolean g4;
    public int g5;
    public final vc5 h1;
    public boolean h2;
    public final ne6 h3;
    public final ArrayList h4;
    public final ce5 h5;
    public final ac5 i1;
    public long i2;
    public final c8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final c8 j3;
    public final lb5 j4;
    public Integer j5;
    public final gc5 k1;
    public boolean k2;
    public final c8 k3;
    public final lc5 k4;
    public final nn0 k5;
    public final bvc l1;
    public final RectF l2;
    public final c8 l3;
    public final qo3 l4;
    public final nn0 l5;
    public final bvc m1;
    public boolean m2;
    public final c8 m3;
    public final lb5 m4;
    public final bb4 m5;
    public final bvc n1;
    public boolean n2;
    public final c8 n3;
    public final LongSparseIntArray n4;
    public final nn0 n5;
    public final bvc o1;
    public float o2;
    public final c8 o3;
    public final xc5 o4;
    public final bvc p1;
    public pd5 p2;
    public final c8 p3;
    public final uc5 p4;
    public final bvc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final bvc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final hc5 s1;
    public final Paint s2;
    public final bcd s3;
    public final ia9 s4;
    public final Paint t1;
    public final ArrayList t2;
    public lb5 t3;
    public byte t4;
    public final gd5 u1;
    public final ArrayList u2;
    public fj5 u3;
    public boolean u4;
    public final fd5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final dd5 w1;
    public final ArrayList w2;
    public boolean w3;
    public final View w4;
    public final ImageView x1;
    public final ArrayList x2;
    public final Paint x3;
    public GradientDrawable x4;
    public final ImageView y1;
    public int y2;
    public final Paint y3;
    public final int[] y4;
    public nc9 z1;
    public final ia9 z2;
    public final we5[] z3;
    public final qc5 z4;

    public xe5(final LaunchActivity launchActivity, k5 k5Var, ue2 ue2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((iwb) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.t1 = new Paint(1);
        this.Y1 = new UndoView[2];
        this.f2 = new ArrayList();
        this.l2 = new RectF();
        this.s2 = new Paint(1);
        this.t2 = new ArrayList();
        this.u2 = new ArrayList();
        this.v2 = new ArrayList();
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.s3 = new bcd(new lb5(this, (byte) 4));
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new we5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new qf1();
        this.h4 = new ArrayList();
        this.j4 = new lb5(this, (byte) 0);
        this.k4 = new lc5(this);
        this.l4 = new qo3((byte) 13);
        this.m4 = new lb5(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ce5(this);
        t63 t63Var = t63.f;
        this.k5 = new nn0(2, this, t63Var, 350L);
        this.l5 = new nn0(3, this, t63Var, 220L, true);
        this.m5 = new bb4(4, this, t63Var, 350L);
        final xe5 xe5Var = this;
        xe5Var.n5 = new nn0(5, this, t63Var, 350L);
        bm.T(xe5Var.getWindow());
        xe5Var.Q0 = true;
        xe5Var.j1 = k5Var;
        xe5Var.P2 = ue2Var;
        xe5Var.N2 = inputPeer;
        xe5Var.O2 = chat;
        xe5Var.R2 = str;
        xe5Var.a = k5Var.a;
        xe5Var.Q2 = z;
        xe5Var.H0 = new f83();
        xe5Var.O0 = true;
        xe5Var.P0 = true;
        xe5Var.S1 = xi7.s1(xe5Var.a).n4.F.f();
        xe5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        xe5Var.x0 = new wc5(xe5Var);
        xe5Var.r = true;
        xe5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            xe5Var.getWindow().setNavigationBarColor(-16777216);
        }
        xe5Var.s = true;
        xe5Var.E0 = -1;
        xe5Var.H4 = new hd5(xe5Var);
        xe5Var.setOnDismissListener(new rb5(xe5Var, (byte) 0));
        xe5Var.o0 = (byte) 75;
        se5 se5Var = new se5(xe5Var, launchActivity);
        xe5Var.E1 = se5Var;
        fj2 fj2Var = new fj2(true);
        int i2 = nwb.fh;
        fj2Var.b(nwb.v0(i2));
        fj2Var.d();
        rd5 rd5Var = new rd5(xe5Var, launchActivity, fj2Var);
        xe5Var.D1 = rd5Var;
        rd5Var.setSubtitle("");
        rd5Var.getSubtitleTextView().setVisibility(0);
        rd5Var.v();
        rd5Var.getAdditionalSubtitleTextView().setPadding(bm.M(24.0f), 0, 0, 0);
        bm.T3(1.0f, rd5Var.getAdditionalSubtitleTextView(), xe5Var.i4, false);
        rd5Var.getAdditionalSubtitleTextView().setTextColor(nwb.v0(i2));
        int i3 = nwb.ah;
        lxb.l(rd5Var, 6, i3, null);
        rd5Var.setBackButtonImage(2131231246);
        rd5Var.setOccupyStatusBar(false);
        rd5Var.setAllowOverlayTitle(false);
        int i4 = nwb.Wg;
        lxb.l(rd5Var, 1, i4, null);
        lxb.l(rd5Var, 3, nwb.z8, null);
        lxb.c(rd5Var, i4);
        lxb.l(rd5Var, 6, i3, null);
        rd5Var.setActionBarMenuOnItemClick(new zd5(xe5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            xe5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                xe5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                xe5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                xe5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new mb5(xe5Var, (byte) 2);
        k5Var.c().b(xe5Var, dv7.x2);
        k5Var.c().b(xe5Var, dv7.O0);
        k5Var.c().b(xe5Var, dv7.V);
        k5Var.c().b(xe5Var, dv7.w1);
        k5Var.c().b(xe5Var, dv7.C2);
        k5Var.c().b(xe5Var, dv7.G0);
        k5Var.c().b(xe5Var, dv7.l0);
        k5Var.c().b(xe5Var, 2);
        k5Var.c().b(xe5Var, dv7.A2);
        k5Var.c().b(xe5Var, dv7.z2);
        k5Var.c().b(xe5Var, dv7.V3);
        dv7.e().b(xe5Var, dv7.S4);
        dv7.e().b(xe5Var, dv7.E2);
        xe5Var.U1 = launchActivity.getResources().getDrawable(2131232755).mutate();
        ia9 ia9Var = new ia9(2131624343, bm.M(46.0f), bm.M(46.0f), true, null);
        xe5Var.z2 = ia9Var;
        xe5Var.A2 = new ia9(2131624046, bm.M(46.0f), bm.M(46.0f), true, null);
        ee5 ee5Var = new ee5(xe5Var, launchActivity);
        xe5Var.A1 = ee5Var;
        xe5Var.b = ee5Var;
        ee5Var.setClipToPadding(false);
        xe5Var.b.setFocusable(true);
        xe5Var.b.setFocusableInTouchMode(true);
        xe5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = xe5Var.b;
        int i5 = xe5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        xe5Var.b.setKeepScreenOn(true);
        xe5Var.b.setClipChildren(false);
        xe5Var.O1 = new ImageReceiver(xe5Var.b);
        if (inputPeer != null) {
            qua quaVar = new qua(launchActivity);
            xe5Var.J1 = quaVar;
            quaVar.setGravity(17);
            quaVar.setTextColor(-1);
            quaVar.setTypeface(bm.o());
            quaVar.setTextSize(18);
            quaVar.k(kh6.L0(2131743020));
            xe5Var.b.addView(quaVar, k1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            fe5 fe5Var = new fe5(xe5Var, launchActivity);
            xe5Var.K1 = fe5Var;
            fe5Var.setGravity(17);
            fe5Var.setTextColor(-1);
            fe5Var.setTypeface(bm.o());
            fe5Var.setTextSize(60);
            xe5Var.b.addView(fe5Var, k1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            qua quaVar2 = new qua(launchActivity);
            xe5Var.L1 = quaVar2;
            quaVar2.setGravity(17);
            quaVar2.setTextColor(-1);
            quaVar2.setTypeface(bm.o());
            quaVar2.setTextSize(18);
            xe5Var.b.addView(quaVar2, k1f.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        ge5 ge5Var = new ge5(xe5Var, launchActivity);
        xe5Var.F1 = ge5Var;
        ge5Var.setClipToPadding(false);
        ge5Var.setClipChildren(false);
        ne5 ne5Var = new ne5(xe5Var);
        xe5Var.M1 = ne5Var;
        ne5Var.o = t63Var;
        ne5Var.d = (short) 350;
        ne5Var.c = (short) 350;
        ne5Var.e = (short) 350;
        ne5Var.C = false;
        ge5Var.setItemAnimator(ne5Var);
        ge5Var.setOnScrollListener(new he5(xe5Var));
        ge5Var.setVerticalScrollBarEnabled(false);
        xe5Var.getContext();
        dh4 dh4Var = new dh4(q5 ? 6 : 2, ge5Var);
        xe5Var.N1 = dh4Var;
        ge5Var.setLayoutManager(dh4Var);
        ac5 ac5Var = new ac5(xe5Var);
        xe5Var.i1 = ac5Var;
        dh4Var.O = ac5Var;
        ge5Var.i(new bc5(xe5Var));
        dh4Var.W = false;
        xe5Var.b.addView(ge5Var, k1f.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        ge5Var.setAdapter(se5Var);
        ge5Var.setTopBottomSelectorRadius(13);
        lxb.I(nwb.Tg, ge5Var);
        ge5Var.setOnItemClickListener(new lw2(xe5Var, launchActivity, ue2Var, (byte) 13));
        ge5Var.setOnItemLongClickListener(new mb5(xe5Var, (byte) 3));
        hf9 hf9Var = new hf9(launchActivity);
        xe5Var.b4 = hf9Var;
        xe5Var.b.addView(hf9Var, k1f.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        fh5 fh5Var = new fh5(ue2Var, xe5Var.a, xe5Var);
        xe5Var.c4 = fh5Var;
        hf9Var.setAdapter(fh5Var);
        gb5 gb5Var = new gb5(6, false);
        hf9Var.setLayoutManager(gb5Var);
        gb5Var.O = new dc5(xe5Var);
        hf9Var.setOnItemClickListener(new ve9(xe5Var) {
            public final xe5 b;

            {
                this.b = xe5Var;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                xe5 xe5Var2 = this.b;
                switch (b) {
                    case 0:
                        cf5 cf5Var = (cf5) view;
                        if (cf5Var.getVideoParticipant() == null) {
                            xe5Var2.Q0(new ve2(cf5Var.getParticipant(), false));
                            return;
                        } else {
                            xe5Var2.Q0(cf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ef5 ef5Var = (ef5) view;
                        if (ef5Var.getParticipant() != null) {
                            xe5Var2.Q0(ef5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        je3 je3Var = new je3();
        je3Var.C = false;
        je3Var.o = t63Var;
        je3Var.d = (short) 350;
        je3Var.c = (short) 350;
        je3Var.e = (short) 350;
        hf9Var.setItemAnimator(new ec5(xe5Var));
        hf9Var.setOnScrollListener(new fc5(xe5Var));
        fh5Var.H(hf9Var, false, false);
        hf9Var.setVisibility(8);
        gc5 gc5Var = new gc5(xe5Var, launchActivity);
        xe5Var.k1 = gc5Var;
        int v0 = nwb.v0(nwb.yh);
        int red = Color.red(v0);
        int green = Color.green(v0);
        int blue = Color.blue(v0);
        xe5Var.I2 = new Matrix();
        xe5Var.H2 = new RadialGradient(0.0f, 0.0f, bm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        xe5Var.J2 = paint;
        paint.setShader(xe5Var.H2);
        pl0 pl0Var = new pl0(9);
        xe5Var.C2 = pl0Var;
        pl0 pl0Var2 = new pl0(12);
        xe5Var.D2 = pl0Var2;
        pl0Var.a = bm.M(62.0f) * 0.45454547f;
        pl0Var.b = bm.M(72.0f) * 0.45454547f;
        pl0Var.b();
        pl0Var2.a = bm.M(65.0f) * 0.45454547f;
        pl0Var2.b = bm.M(75.0f) * 0.45454547f;
        pl0Var2.b();
        int i6 = nwb.xh;
        pl0Var.d.setColor(vo2.o(nwb.v0(i6), 38));
        pl0Var2.d.setColor(vo2.o(nwb.v0(i6), 76));
        bvc bvcVar = new bvc(launchActivity, 50.0f);
        xe5Var.o1 = bvcVar;
        bvcVar.setCheckable(true);
        bvcVar.setTextSize(12);
        gc5Var.a(bvcVar);
        bvcVar.setOnClickListener(new jb5(xe5Var, (byte) 6));
        bvc bvcVar2 = new bvc(launchActivity, 50.0f);
        xe5Var.n1 = bvcVar2;
        bvcVar2.setCheckable(true);
        bvcVar2.setTextSize(12);
        bvcVar2.d(false, false);
        bvcVar2.setCrossOffset(-bm.O(3.5f));
        bvcVar2.c(2131230929, -1, 0, 1.0f, true, kh6.L0(2131743074), false, false);
        bvc bvcVar3 = new bvc(launchActivity, 50.0f);
        xe5Var.l1 = bvcVar3;
        bvcVar3.setCheckable(true);
        bvcVar3.setTextSize(12);
        bvcVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        bvcVar3.addView((View) imageView, k1f.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        ia9 ia9Var2 = new ia9(2131623962, bm.M(24.0f), bm.M(24.0f), true, null);
        xe5Var.s4 = ia9Var2;
        imageView.setAnimation(ia9Var2);
        bvcVar3.setOnClickListener(new jb5(xe5Var, (byte) 9));
        gc5Var.a(bvcVar3);
        bvc bvcVar4 = new bvc(launchActivity, 50.0f);
        xe5Var.m1 = bvcVar4;
        bvcVar4.setCheckable(true);
        bvcVar4.setTextSize(12);
        bvcVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        xe5Var.Q1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        xe5Var.P1 = 2131231176;
        imageView2.setImageResource(2131231176);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        bvcVar4.addView(imageView2, k1f.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        bvcVar4.setOnClickListener(new jb5(xe5Var, (byte) 10));
        gc5Var.a(bvcVar4);
        gc5Var.a(bvcVar2);
        bvc bvcVar5 = new bvc(launchActivity, 50.0f);
        xe5Var.p1 = bvcVar5;
        bvcVar5.setTextSize(12);
        bvcVar5.c(2131230921, -1, nwb.v0(nwb.sh), 0.3f, false, kh6.L0(2131742949), false, false);
        bvcVar5.setOnClickListener(new View.OnClickListener(xe5Var) {
            public final xe5 b;

            {
                this.b = xe5Var;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                xe5 xe5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = xe5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            xe5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                xe5Var2.Y1[0].d(1, false);
                                if (xe5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    pd5 pd5Var = new pd5(xe5Var2, launchActivity3, z2);
                                    xe5Var2.p2 = pd5Var;
                                    pd5Var.setBottomPadding(xe5Var2.b.getPaddingBottom());
                                    xe5Var2.c.addView(xe5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            xe5Var2.G1(true, false);
                            xe5Var2.F1(false);
                            xe5Var2.P2.B();
                            xe5Var2.y0(true);
                            xe5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        tc5 tc5Var = xe5Var2.P3;
                        qw3 qw3Var = tc5Var.i0;
                        if (tc5Var.h0) {
                            bm.r(qw3Var);
                        }
                        bm.g3(qw3Var, 3000L);
                        tc5Var.h0 = true;
                        ue2 ue2Var2 = xe5Var2.P2;
                        if (ue2Var2 != null && !ue2Var2.k()) {
                            xe5Var2.z1();
                            xe5.g1(launchActivity3, new lb5(xe5Var2, (byte) 5), false, false);
                            return;
                        }
                        xe5Var2.dismiss();
                        return;
                }
            }
        });
        bvc bvcVar6 = new bvc(launchActivity, 50.0f);
        xe5Var.q1 = bvcVar6;
        bvcVar6.setCheckable(true);
        bvcVar6.b(true, false);
        bvcVar6.setTextSize(12);
        bvcVar6.c(2131231191, -1, 0, 1.0f, true, kh6.L0(2131742879), false, false);
        hc5 hc5Var = new hc5(xe5Var, launchActivity);
        xe5Var.s1 = hc5Var;
        hc5Var.setAnimation(ia9Var);
        hc5Var.setScaleType(ImageView.ScaleType.CENTER);
        bvc bvcVar7 = new bvc(launchActivity, 50.0f);
        xe5Var.r1 = bvcVar7;
        bvcVar7.setDrawBackground(false);
        bvcVar7.setTextSize(12);
        bvcVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        bvcVar7.addView(hc5Var, k1f.e(50, 50, 49));
        gc5Var.a(bvcVar7);
        bvcVar7.setOnClickListener(new jc5(xe5Var));
        gc5Var.a(bvcVar6);
        gc5Var.a(bvcVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        xe5Var.T1 = radialProgressView;
        radialProgressView.setSize(bm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(nwb.v0(nwb.Dh));
        rd5Var.setAlpha(0.0f);
        rd5Var.getBackButton().setScaleX(0.9f);
        rd5Var.getBackButton().setScaleY(0.9f);
        rd5Var.getBackButton().setTranslationX(-bm.M(14.0f));
        rd5Var.getTitleTextView().setTranslationY(bm.M(23.0f));
        rd5Var.getSubtitleTextView().setTranslationY(bm.M(20.0f));
        rd5Var.getAdditionalSubtitleTextView().setTranslationY(bm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, nwb.v0(i));
        xe5Var.X2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231250);
        t7Var.setContentDescription(kh6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new mb5(xe5Var, (byte) 5));
        int i7 = nwb.Xg;
        lxb.Q(t7Var, nwb.e0(nwb.v0(i7), 6), null, lxb.M(i7));
        t7Var.setOnClickListener(new jb5(xe5Var, (byte) 11));
        t7Var.O(nwb.v0(i), false);
        t7Var.O(nwb.v0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, nwb.v0(i));
        xe5Var.Y2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232439);
        t7Var2.setContentDescription(kh6.L0(2131754803));
        lxb.Q(t7Var2, nwb.e0(nwb.v0(i7), 6), null, lxb.M(i7));
        t7Var2.setOnClickListener(new jb5(xe5Var, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, nwb.v0(i));
        xe5Var.Z2 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232362);
        t7Var3.setContentDescription(kh6.L0(2131754803));
        lxb.Q(t7Var3, nwb.e0(nwb.v0(i7), 6), null, lxb.M(i7));
        t7Var3.setOnClickListener(new jb5(xe5Var, (byte) 0));
        kc5 kc5Var = new kc5(xe5Var, launchActivity, launchActivity);
        xe5Var.T2 = kc5Var;
        ?? view = new View(launchActivity);
        xe5Var.C1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        xe5Var.V2 = paint2;
        paint2.setColor(-12761513);
        nc5 nc5Var = new nc5(xe5Var, xe5Var.getContext());
        xe5Var.U2 = nc5Var;
        lxb.X(nc5Var, i, xe5Var.H0);
        nc5Var.setTextSize(1, 11.0f);
        nc5Var.setText(kh6.L0(2131743059));
        nc5Var.setMaxLines(1);
        nc5Var.setGravity(17);
        nc5Var.setTypeface(bm.o());
        nc5Var.setPadding(bm.M(8.0f), bm.M(0.0f), bm.M(8.0f), bm.M(0.0f));
        if (!xe5Var.d1()) {
            nc5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(xe5Var.getContext());
        xe5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(kc5Var, k1f.l(1.0f, 0, -2));
        linearLayout.addView(nc5Var, k1f.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        xe5Var.b.addView((View) view, k1f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.b.addView(linearLayout, k1f.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        xe5Var.b.addView(rd5Var, k1f.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        xe5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, k1f.o(48, 48));
        linearLayout2.addView(t7Var2, k1f.o(48, 48));
        linearLayout2.addView(t7Var, k1f.o(48, 48));
        xe5Var.b.addView(linearLayout2, k1f.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        xe5Var.V1 = view2;
        view2.setAlpha(0.0f);
        lxb.h(nwb.V5, null, view2);
        xe5Var.b.addView(view2, k1f.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            xe5Var.Y1[i8] = new oc5(xe5Var, launchActivity);
            xe5Var.Y1[i8].setAdditionalTranslationY(bm.M(10.0f));
            xe5Var.Y1[i8].setTranslationZ(bm.M(5.0f));
            xe5Var.b.addView(xe5Var.Y1[i8], k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        xe5Var.Z1 = l5Var;
        l5Var.setTag(2131296439, 240);
        xe5Var.X2.h(l5Var, bm.M(48.0f));
        xe5Var.X2.setShowSubmenuByMove(false);
        int i9 = nwb.Tg;
        lxb.Q(l5Var, nwb.Y(nwb.v0(i9), 6, 6), null, lxb.M(i9));
        t7 t7Var4 = xe5Var.X2;
        c8 d = t7Var4.d(1, 0, null, kh6.L0(2131742986), true, true, t7Var4.n0);
        xe5Var.l3 = d;
        d.o(true, false);
        t7 t7Var5 = xe5Var.X2;
        c8 d2 = t7Var5.d(2, 0, null, kh6.L0(2131742939), true, true, t7Var5.n0);
        xe5Var.m3 = d2;
        d2.o(false, true);
        int i10 = nwb.lh;
        d.setCheckColor(i10);
        d.d(nwb.v0(i10), nwb.v0(i10));
        d2.setCheckColor(i10);
        d2.d(nwb.v0(i10), nwb.v0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(nwb.v0(nwb.Wg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = xe5Var.X2.f(null, kh6.L0(2131742984), 10, true, 2131232440);
        xe5Var.c3 = f;
        f.setItemHeight(56);
        c8 f2 = xe5Var.X2.f(null, kh6.L0(2131742867), 11, true, 2131232271);
        xe5Var.d3 = f2;
        f2.setItemHeight(56);
        pe6 pe6Var = new pe6(ne6.a());
        xe5Var.f3 = pe6Var;
        c8 f3 = xe5Var.X2.f(pe6Var, kh6.L0(2131744902), 14, false, 0);
        xe5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232370);
        f3.setSubtext(kh6.L0(ne6.a() ? 2131744900 : 2131744901));
        f3.getRightIcon().setBackground(nwb.e0(nwb.v0(i9), 1));
        int i11 = (kh6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = kh6.a0;
        rightIcon.setLayoutParams(k1f.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(vo2.f(0.3f, nwb.v0(nwb.Vg), -16777216));
        boolean z3 = kh6.a0;
        FrameLayout.LayoutParams d3 = k1f.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = kh6.a0 ? bm.M(60.0f) : 0;
                layoutParams.rightMargin = kh6.a0 ? 0 : bm.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        xe5Var.e3.getRightIcon().setContentDescription(kh6.L0(2131744873));
        xe5Var.e3.getRightIcon().setOnClickListener(new jb5(xe5Var, (byte) 1));
        TextView b = xe5Var.X2.b(vo2.f(0.3f, nwb.v0(nwb.Vg), -16777216));
        xe5Var.r3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = xe5Var.X2.f(xe5Var.S2, kh6.L0(we2.W(xe5Var.O2) ? 2131743070 : 2131742969), 6, true, 2131232126);
        xe5Var.b3 = f4;
        c8 f5 = xe5Var.X2.f(xe5Var.S2, kh6.L0(2131742970), 7, false, 2131232286);
        xe5Var.i3 = f5;
        c8 e = xe5Var.X2.e(3, 2131232213, kh6.L0(2131742922));
        xe5Var.a3 = e;
        te5 te5Var = new te5();
        xe5Var.S2 = te5Var;
        c8 e2 = xe5Var.X2.e(9, 2131232362, kh6.L0(2131743021));
        xe5Var.k3 = e2;
        c8 f6 = xe5Var.X2.f(te5Var, kh6.L0(2131742933), 5, true, 0);
        xe5Var.j3 = f6;
        te5Var.g = f6.getImageView();
        c8 e3 = xe5Var.X2.e(12, 2131231903, kh6.L0(2131743069));
        xe5Var.o3 = e3;
        c8 e4 = xe5Var.X2.e(13, 2131230781, kh6.L0(2131743071));
        xe5Var.p3 = e4;
        c8 e5 = xe5Var.X2.e(4, 2131232097, kh6.L0(xe5Var.b1() ? 2131742964 : we2.W(xe5Var.O2) ? 2131743066 : 2131742965));
        xe5Var.n3 = e5;
        xe5Var.X2.setPopupItemsSelectorColor(nwb.v0(nwb.Tg));
        xe5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = nwb.Wg;
        e3.d(nwb.v0(i13), nwb.v0(i13));
        e4.d(nwb.v0(i13), nwb.v0(i13));
        xe5Var.c3.d(nwb.v0(i13), nwb.v0(i13));
        xe5Var.d3.d(nwb.v0(i13), nwb.v0(i13));
        u1(xe5Var.e3, nwb.v0(i13));
        int i14 = nwb.kh;
        e5.d(nwb.v0(i14), nwb.v0(i14));
        e.d(nwb.v0(i13), nwb.v0(i13));
        f4.d(nwb.v0(i13), nwb.v0(i13));
        f5.d(nwb.v0(i13), nwb.v0(i13));
        f6.d(nwb.v0(i13), nwb.v0(i13));
        e2.d(nwb.v0(i13), nwb.v0(i13));
        if (xe5Var.P2 != null) {
            xe5Var.Y0();
        }
        if (xe5Var.b1()) {
            xe5Var.e2 = new le5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            xe5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        xe5Var.I1(false);
        xe5Var.D1.getTitleTextView().setOnClickListener(new jb5(xe5Var, (byte) 2));
        pc5 pc5Var = new pc5(xe5Var, launchActivity);
        xe5Var.a4 = pc5Var;
        qc5 qc5Var = new qc5(xe5Var);
        xe5Var.z4 = qc5Var;
        pc5Var.setClipToPadding(false);
        qc5Var.C = false;
        qc5Var.o = t63.f;
        qc5Var.d = (short) 350;
        qc5Var.c = (short) 350;
        qc5Var.e = (short) 350;
        pc5Var.setItemAnimator(qc5Var);
        pc5Var.setOnScrollListener(new rc5(xe5Var));
        pc5Var.setClipChildren(false);
        ra6 ra6Var = new ra6();
        ra6Var.i1(0);
        pc5Var.setLayoutManager(ra6Var);
        df5 df5Var = new df5(ue2Var, xe5Var.a, xe5Var);
        xe5Var.d4 = df5Var;
        pc5Var.setAdapter(df5Var);
        df5Var.F(pc5Var, false);
        pc5Var.setOnItemClickListener(new ve9(xe5Var) {
            public final xe5 b;

            {
                this.b = xe5Var;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                xe5 xe5Var2 = this.b;
                switch (b2) {
                    case 0:
                        cf5 cf5Var = (cf5) view5;
                        if (cf5Var.getVideoParticipant() == null) {
                            xe5Var2.Q0(new ve2(cf5Var.getParticipant(), false));
                            return;
                        } else {
                            xe5Var2.Q0(cf5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        ef5 ef5Var = (ef5) view5;
                        if (ef5Var.getParticipant() != null) {
                            xe5Var2.Q0(ef5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        pc5Var.setOnItemLongClickListener(new mb5(xe5Var, (byte) 0));
        pc5Var.setVisibility(8);
        pc5Var.i(new Object());
        tc5 tc5Var = new tc5(xe5Var, launchActivity, xe5Var.F1, pc5Var, xe5Var.N3, xe5Var.P2, this);
        xe5Var.P3 = tc5Var;
        tc5Var.setClipChildren(false);
        df5Var.E(xe5Var.N3, tc5Var);
        if (xe5Var.b4 != null) {
            xe5Var.c4.G(xe5Var.N3, tc5Var);
        }
        uc5 uc5Var = new uc5(xe5Var, launchActivity);
        xe5Var.p4 = uc5Var;
        vc5 vc5Var = new vc5(xe5Var, launchActivity, xe5Var.D1, xe5Var.F1, uc5Var);
        xe5Var.h1 = vc5Var;
        vc5Var.setImagesLayerNum(Integer.MAX_VALUE);
        vc5Var.setInvalidateWithParent(true);
        uc5Var.setProfileGalleryView(vc5Var);
        xc5 xc5Var = new xc5(xe5Var, launchActivity);
        xe5Var.o4 = xc5Var;
        xc5Var.setVisibility(8);
        vc5Var.setVisibility(0);
        vc5Var.b(new yc5(xe5Var));
        zc5 zc5Var = new zc5(xe5Var, launchActivity);
        xe5Var.Q3 = zc5Var;
        xe5Var.b.addView(tc5Var);
        tc5Var.addView(pc5Var, k1f.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        xe5Var.k1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        xe5Var.v4 = view5;
        int[] iArr = xe5Var.y4;
        iArr[0] = xe5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, xe5Var.y4);
        xe5Var.x4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        xe5Var.b.addView(view5, k1f.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        xe5Var.w4 = view6;
        view6.setBackgroundColor(xe5Var.y4[0]);
        xe5Var.b.addView(view6, k1f.e(-1, 0, 83));
        rf5 rf5Var = new rf5(launchActivity);
        xe5Var.R1 = rf5Var;
        rf5Var.setDelegate(new ad5(xe5Var));
        rf5Var.setClickCellDelegate(new bd5(xe5Var));
        ue2 ue2Var2 = xe5Var.P2;
        if (ue2Var2 != null) {
            rf5Var.H0(xe5Var.j1.a, ue2Var2.h(false));
        }
        xe5Var.b.addView(rf5Var, k1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        re6 re6Var = new re6(launchActivity);
        xe5Var.g3 = re6Var;
        re6Var.setOnContentHeightChanged(new lb5(xe5Var, (byte) 1));
        xe5Var.b.addView(re6Var, k1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.h3 = new ne6(new cd5(xe5Var));
        io ioVar = new io(launchActivity, false, true, true);
        xe5Var.B1 = ioVar;
        ioVar.setGravity(17);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTextColor(-1);
        ioVar.b(0.4f, 320L, t63.h);
        ioVar.setTypeface(bm.o());
        xe5Var.b.addView(xe5Var.k1);
        dd5 dd5Var = new dd5(xe5Var, launchActivity, xe5Var.A1, LaunchActivity.Q(), xe5Var.H0);
        xe5Var.w1 = dd5Var;
        dd5Var.K = true;
        dd5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(xe5Var.S1)});
        dd5Var.getEditText().setLinkTextColor(-11683585);
        dd5Var.setHint(kh6.L0(2131743516));
        dd5Var.getEditText().addTextChangedListener(new ed5(xe5Var));
        dd5Var.v();
        fd5 fd5Var = new fd5(xe5Var, launchActivity);
        xe5Var.v1 = fd5Var;
        xe5Var.b.addView(fd5Var, k1f.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        xe5Var.u1 = frameLayout;
        frameLayout.addView(dd5Var, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(ioVar, k1f.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        ioVar.setTranslationY(-bm.M(20.0f));
        xe5Var.b.addView((View) frameLayout, k1f.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        xe5Var.y1 = imageView3;
        int i15 = nwb.i6;
        lxb.R(imageView3, nwb.f0(xe5Var.Q(i15), 1, -1), null, lxb.M(i15), xe5Var.H0);
        int i16 = nwb.f7;
        iwb iwbVar = xe5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView3, i16, iwbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230874);
        imageView3.setOnClickListener(new jb5(xe5Var, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        xe5Var.x1 = imageView4;
        lxb.R(imageView4, nwb.f0(xe5Var.Q(i15), 1, -1), null, lxb.M(i15), xe5Var.H0);
        lxb.s(imageView4, nwb.v6, xe5Var.H0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231466);
        imageView4.setOnClickListener(new jb5(xe5Var, (byte) 4));
        frameLayout.addView(imageView3, k1f.e(48, 48, 85));
        frameLayout.addView(imageView4, k1f.e(48, 48, 85));
        xe5Var.b.addView(zc5Var);
        xc5Var.addView(vc5Var, k1f.c(-1.0f, -1));
        xc5Var.addView(uc5Var, k1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        xe5Var.b.addView(xc5Var, k1f.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        xe5Var.y0(false);
        xe5Var.E1.f();
        if (r5) {
            xe5Var.c4.I(xe5Var.b4, false);
        }
        xe5Var.y2 = xe5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            xe5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (we2.T(xe5Var.O2) && (chat2 = xe5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            xe5Var.b.addView(textView, k1f.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            by7 by7Var = new by7(launchActivity);
            by7Var.setTextColor(-1);
            by7Var.setSelectorColor(-9598483);
            by7Var.setTextOffset(bm.M(10.0f));
            by7Var.setItemCount(5);
            ?? by7Var2 = new by7(launchActivity);
            by7Var2.setItemCount(5);
            by7Var2.setTextColor(-1);
            by7Var2.setSelectorColor(-9598483);
            by7Var2.setTextOffset(-bm.M(10.0f));
            ?? by7Var3 = new by7(launchActivity);
            by7Var3.setItemCount(5);
            by7Var3.setTextColor(-1);
            by7Var3.setSelectorColor(-9598483);
            by7Var3.setTextOffset(-bm.M(34.0f));
            kd5 kd5Var = new kd5(launchActivity);
            xe5Var.I1 = kd5Var;
            kd5Var.setLines(1);
            kd5Var.setSingleLine(true);
            kd5Var.setEllipsize(TextUtils.TruncateAt.END);
            kd5Var.setGravity(17);
            kd5Var.setTextColor(-1);
            kd5Var.setTypeface(bm.o());
            kd5Var.setTextSize(1, 14.0f);
            xe5Var.b.addView(kd5Var, k1f.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            kd5Var.setOnClickListener(new nb5(xe5Var, by7Var, by7Var2, by7Var3, chat, k5Var, inputPeer2, (byte) 0));
            md5 md5Var = new md5(launchActivity2, by7Var, by7Var2, by7Var3);
            xe5Var.G1 = md5Var;
            md5Var.setWeightSum(1.0f);
            md5Var.setOrientation(0);
            xe5Var.b.addView(md5Var, k1f.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            md5Var.addView(by7Var, k1f.l(0.5f, 0, 270));
            by7Var.setMinValue(0);
            by7Var.setMaxValue(365);
            by7Var.setWrapSelectorWheel(false);
            by7Var.setFormatter(new xn0(currentTimeMillis, calendar, i17, (byte) 1));
            lu luVar = new lu(this, by7Var, (Object) by7Var2, (Object) by7Var3, (byte) 12);
            by7Var.setOnValueChangedListener(luVar);
            by7Var2.setMinValue(0);
            by7Var2.setMaxValue(23);
            md5Var.addView((View) by7Var2, k1f.l(0.2f, 0, 270));
            by7Var2.setFormatter(new pb5((byte) 0));
            by7Var2.setOnValueChangedListener(luVar);
            by7Var3.setMinValue(0);
            by7Var3.setMaxValue(59);
            by7Var3.setValue(0);
            by7Var3.setFormatter(new pb5((byte) 1));
            md5Var.addView((View) by7Var3, k1f.l(0.3f, 0, 270));
            by7Var3.setOnValueChangedListener(luVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            by7Var.setValue(i18 != i19 ? 1 : 0);
            by7Var3.setValue(i20);
            by7Var2.setValue(i21);
            xe5Var = this;
            dk.g(kd5Var, textView, 0L, 604800L, 2, by7Var, by7Var2, by7Var3);
        } else {
            launchActivity2 = launchActivity;
        }
        nd5 nd5Var = new nd5(xe5Var, (ViewGroup) xe5Var.getWindow().getDecorView(), xe5Var.b);
        xe5Var.R3 = nd5Var;
        nd5Var.E = new od5(xe5Var);
        vc5Var.setPinchToZoomHelper(nd5Var);
        xe5Var.n1.setOnClickListener(new View.OnClickListener(xe5Var) {
            public final xe5 b;

            {
                this.b = xe5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                xe5 xe5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = xe5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            xe5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                xe5Var2.Y1[0].d(1, false);
                                if (xe5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    pd5 pd5Var = new pd5(xe5Var2, launchActivity3, z22);
                                    xe5Var2.p2 = pd5Var;
                                    pd5Var.setBottomPadding(xe5Var2.b.getPaddingBottom());
                                    xe5Var2.c.addView(xe5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            xe5Var2.G1(true, false);
                            xe5Var2.F1(false);
                            xe5Var2.P2.B();
                            xe5Var2.y0(true);
                            xe5Var2.k1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        tc5 tc5Var2 = xe5Var2.P3;
                        qw3 qw3Var = tc5Var2.i0;
                        if (tc5Var2.h0) {
                            bm.r(qw3Var);
                        }
                        bm.g3(qw3Var, 3000L);
                        tc5Var2.h0 = true;
                        ue2 ue2Var22 = xe5Var2.P2;
                        if (ue2Var22 != null && !ue2Var22.k()) {
                            xe5Var2.z1();
                            xe5.g1(launchActivity3, new lb5(xe5Var2, (byte) 5), false, false);
                            return;
                        }
                        xe5Var2.dismiss();
                        return;
                }
            }
        });
        xe5Var.E1(false);
        xe5Var.z1();
        xe5Var.F1(false);
        xe5Var.G1(false, false);
        xe5Var.p1(0.0f);
        xe5Var.H1();
        xe5Var.b.addView(new FrameLayout(launchActivity2), k1f.e(-1, 200, 87));
        xe5Var.q1.setOnClickListener(new jb5(xe5Var, (byte) 5));
        xe5Var.E0();
        w7f.a(xe5Var.n1);
        w7f.a(xe5Var.o1);
        w7f.a(xe5Var.l1);
        w7f.a(xe5Var.m1);
        w7f.a(xe5Var.r1);
        w7f.a(xe5Var.p1);
        w7f.a(xe5Var.q1);
        ViewGroup viewGroup2 = xe5Var.b;
        mb5 mb5Var = new mb5(xe5Var, (byte) 1);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(viewGroup2, mb5Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        xe5 xe5Var;
        TLRPC.GroupCall groupCall;
        ue2 ue2Var;
        if (o5 == null && dz9.Q0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (ue2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = ue2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !ue2Var.k()) {
                        if (dz9.Q0 == null && launchActivity != null) {
                            dz9 dz9Var = new dz9(launchActivity, k5Var, ue2Var, xi7.s1(k5Var.a).M0(Long.valueOf(ue2Var.c)));
                            dz9.Q0 = dz9Var;
                            dz9Var.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = xi7.s1(k5Var.a).M0(Long.valueOf(ue2Var.c));
                    ue2Var.b(true);
                    xe5Var = new xe5(launchActivity, k5Var, ue2Var, M0, null, z, str);
                    o5 = xe5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                ue2 g1 = xi7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 == null || (groupCall = g1.b) == null || !groupCall.rtmp_stream || g1.k()) {
                    launchActivity2 = launchActivity;
                    xe5 xe5Var2 = new xe5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                    o5 = xe5Var2;
                    xe5Var = xe5Var2;
                } else {
                    return;
                }
            }
            xe5Var.X1 = launchActivity2;
            bm.f3(new qo3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                    return str;
                }
                return kh6.M0(2131743088, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return kh6.M0(2131743086, null);
            } else {
                return kh6.M0(2131743085, null);
            }
        }
        return kh6.M0(2131743084, null);
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return kh6.a0(null, null, 2131743082, str);
            }
            return kh6.M0(2131743083, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return kh6.M0(2131743081, null);
            }
            return kh6.M0(2131743080, null);
        } else {
            return kh6.M0(2131743079, null);
        }
    }

    public static String W0() {
        String[] strArr = wz3.i[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean c1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void g1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            ue2 ue2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && we2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                de deVar = alertDialog$Builder.a;
                if (isConference) {
                    deVar.S = kh6.M0(2131743053, null);
                    deVar.U = kh6.M0(2131743054, null);
                } else if (we2.W(chat)) {
                    deVar.S = kh6.M0(2131743056, null);
                    deVar.U = kh6.M0(2131743057, null);
                } else {
                    deVar.S = kh6.M0(2131742946, null);
                    deVar.U = kh6.M0(2131742947, null);
                }
                sharedInstance.getAccount();
                ri2[] ri2VarArr = new ri2[1];
                LinearLayout j = op9.j(context, 1);
                if (!sharedInstance.isConference() || (ue2Var != null && (groupCall = ue2Var.b) != null && groupCall.creator)) {
                    ri2 ri2Var = new ri2(context, 1);
                    ri2VarArr[0] = ri2Var;
                    ri2Var.setBackground(nwb.M0(false));
                    if (z) {
                        ri2VarArr[0].setTextColor(nwb.x0(null, nwb.j5, false));
                    } else {
                        ri2VarArr[0].setTextColor(nwb.x0(null, nwb.Wg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ri2VarArr[0].getCheckBoxView();
                        int i = nwb.gh;
                        int i2 = nwb.eh;
                        int i3 = nwb.ch;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    ri2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        ri2VarArr[0].e(kh6.M0(2131743055, null), "", false, false, false);
                    } else if (we2.W(chat)) {
                        ri2VarArr[0].e(kh6.M0(2131743058, null), "", false, false, false);
                    } else {
                        ri2VarArr[0].e(kh6.M0(2131742948, null), "", false, false, false);
                    }
                    ri2 ri2Var2 = ri2VarArr[0];
                    if (kh6.a0) {
                        M = bm.M(16.0f);
                    } else {
                        M = bm.M(8.0f);
                    }
                    if (kh6.a0) {
                        M2 = bm.M(8.0f);
                    } else {
                        M2 = bm.M(16.0f);
                    }
                    ri2Var2.setPadding(M, 0, M2, 0);
                    j.addView(ri2VarArr[0], k1f.o(-1, -2));
                    ri2VarArr[0].setOnClickListener(new df(ri2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                deVar.J = nwb.eh;
                alertDialog$Builder.j(kh6.M0(2131742949, null), new kp1(ue2Var, ri2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                if (z) {
                    deVar.N0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        deVar.getWindow().setType(2038);
                    } else {
                        deVar.getWindow().setType(2003);
                    }
                    deVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    deVar.k(nwb.x0(null, nwb.jh, false));
                }
                deVar.show();
                if (!z) {
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.kh, null);
                    }
                    deVar.p(nwb.x0(null, nwb.Wg, false));
                    return;
                }
                return;
            }
            l1(ue2Var, false, selfId, runnable);
        }
    }

    public static void l1(ue2 ue2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ue2Var != null) {
            ArrayList arrayList = ue2Var.f;
            ArrayList arrayList2 = ue2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ue2Var.d.f(j);
            if (groupCallParticipant != null) {
                ue2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                ue2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (pa7.C1(((ve2) arrayList.get(i)).a.peer) == pa7.C1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = ue2Var.b;
                groupCall.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList2.get(i2);
                groupCallParticipant2.lastActiveDate = groupCallParticipant2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        dv7.e().k(dv7.w2, new Object[0]);
    }

    public static void u1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final int A0() {
        ge5 ge5Var = this.F1;
        int childCount = ge5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ge5Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.A1():void");
    }

    @Override
    public final boolean B() {
        return !this.P3.b;
    }

    public final boolean B0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            ue2 ue2Var = this.P2;
            if (ue2Var != null && (groupCall = ue2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return we2.w(14, this.O2);
    }

    public final void B1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        ue2 ue2Var;
        if (this.h3 != null) {
            int i = 0;
            if (ne6.a() && (ue2Var = this.P2) != null && !ue2Var.k() && o5 == this) {
                z = true;
            } else {
                z = false;
            }
            ne6 ne6Var = this.h3;
            if (z) {
                if (!ne6Var.d) {
                    final ne6 ne6Var2 = this.h3;
                    Context context = getContext();
                    int i2 = this.j1.a;
                    TLRPC.Chat chat = this.O2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!ne6Var2.d) {
                        ne6Var2.d = true;
                        final xo3 h0 = DictationAsr.h0(rp3.d(context, i2, j));
                        boolean A = DictationAsr.A();
                        ne6Var2.c = A;
                        if (A) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.A()) {
                                vo3[] W = DictationAsr.W();
                                int length = W.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        vo3 vo3Var = W[i3];
                                        if (DictationAsr.B(vo3Var) && DictationAsr.I(vo3Var)) {
                                            z2 = true;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                DictationLid.a(context, z2, true);
                            }
                        }
                        StringBuilder sb = new StringBuilder("Dictation: live captions: ");
                        sb.append(h0);
                        if (ne6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        op9.s(str, sb);
                        DictationAsr.x0((vo3) h0.b, false, new wo3() {
                            @Override
                            public final void a(boolean z3) {
                                ne6 ne6Var3 = ne6.this;
                                xo3 xo3Var = h0;
                                if (!ne6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    ne6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new g76(ne6Var3, xo3Var, (byte) 9), "LiveCaptions");
                                ne6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (ne6Var.d) {
                ne6 ne6Var3 = this.h3;
                if (ne6Var3.d) {
                    ne6Var3.d = false;
                    Thread thread = ne6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        ne6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                re6 re6Var = this.g3;
                re6Var.getClass();
                ArrayList arrayList = new ArrayList(re6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qe6 qe6Var = (qe6) obj;
                    re6Var.a.remove(qe6Var);
                    re6Var.removeView(qe6Var);
                }
            }
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            bm.r(this.m4);
        }
        if (this.H3) {
            this.H3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.r1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.C1(int, boolean):void");
    }

    public final void D0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.D0():void");
    }

    public final void D1() {
        if (this.P2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.j1.a).getCurrentTime();
        ue2 ue2Var = this.P2;
        int i = currentTime - ue2Var.b.record_start_date;
        boolean z = ue2Var.w;
        c8 c8Var = this.j3;
        if (z) {
            c8Var.setSubtext(bm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void E0() {
        this.u1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom());
        this.v1.invalidate();
        K0();
        J0();
        H0();
        I0();
        L0();
        this.k1.setAlpha(1.0f - this.k5.e);
        F0();
        G0();
    }

    public final void E1(boolean z) {
        float interpolation;
        float f;
        md5 md5Var = this.G1;
        if ((md5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (md5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            lc5 lc5Var = this.k4;
            bm.r(lc5Var);
            lc5Var.run();
            ue2 ue2Var = this.P2;
            ge5 ge5Var = this.F1;
            if (ue2Var != null && !ue2Var.k()) {
                ge5Var.setVisibility(0);
            } else {
                ge5Var.setVisibility(4);
            }
            boolean W = we2.W(this.O2);
            c8 c8Var = this.n3;
            if (W) {
                c8Var.setText(kh6.M0(2131743073, null));
            } else {
                c8Var.setText(kh6.M0(2131742980, null));
            }
        }
        float f2 = this.K2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (t63.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.L2 = 1.0f;
            f = 1.0f;
        } else {
            t63 t63Var = t63.f;
            this.L2 = t63Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * t63Var.getInterpolation(this.K2 / 0.6f);
            f = this.K2 / 0.6f;
        }
        y1(true);
        float f3 = 1.0f - f;
        md5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        fe5 fe5Var = this.K1;
        fe5Var.setAlpha(f);
        fe5Var.setScaleX(interpolation);
        fe5Var.setScaleY(interpolation);
        kd5 kd5Var = this.I1;
        kd5Var.setScaleX(f3);
        kd5Var.setScaleY(f3);
        kd5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != md5Var.getVisibility()) {
            md5Var.setVisibility(i);
            kd5Var.setVisibility(i);
        }
    }

    @Override
    public final void F() {
        LaunchActivity launchActivity;
        ue2 ue2Var;
        ue2 ue2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        tc5 tc5Var = this.P3;
        if (tc5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((yf5) arrayList2.get(i)).f();
                tc5Var.removeView((View) arrayList2.get(i));
                ((yf5) arrayList2.get(i)).e();
                ((yf5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (tc5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(tc5Var);
            }
        }
        ne6 ne6Var = this.h3;
        if (ne6Var.d) {
            ne6Var.d = false;
            Thread thread = ne6Var.e;
            if (thread != null) {
                thread.interrupt();
                ne6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.F();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (o5 == this) {
            o5 = null;
        }
        p5 = false;
        VoIPService.audioLevelsCallback = null;
        fg5.k(getContext());
        ue2 ue2Var3 = this.P2;
        if (ue2Var3 != null) {
            ArrayList arrayList3 = ue2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            ue2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.k2 && (launchActivity = this.X1) != null && !launchActivity.isFinishing() && (ue2Var = this.P2) != null) {
            LaunchActivity launchActivity2 = this.X1;
            k5 k5Var = this.j1;
            long j = ue2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ue2Var2 = sharedInstance.groupCall) != null && (groupCall = ue2Var2.b) != null && groupCall.id == j) {
                N0(launchActivity2, k5Var, null, null, false, null);
            } else {
                dv7.e().a(new xd5(j, launchActivity2, k5Var), dv7.w2);
            }
        }
    }

    public final void F0() {
        int i;
        float f = this.s3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        gd5 gd5Var = this.u1;
        gd5Var.setAlpha(f);
        fd5 fd5Var = this.v1;
        fd5Var.setAlpha(f);
        if (gd5Var.getVisibility() != i) {
            gd5Var.setVisibility(i);
            fd5Var.setVisibility(i);
            if (i == 8) {
                dd5 dd5Var = this.w1;
                if (dd5Var.isFocused()) {
                    dd5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        bvc bvcVar = this.o1;
        if (bvcVar != null && bvcVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            gc5 gc5Var = this.k1;
            boolean z5 = false;
            if (sharedInstance == null) {
                bvcVar.c(2131232445, -1, 0, 0.3f, true, kh6.M0(2131743022, null), false, z);
                if (!we2.t0(this.O2) && (!we2.N(this.O2) || !we2.w(3, this.O2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                ye5 ye5Var = (ye5) gc5Var.c.get(bvcVar);
                if (ye5Var != null) {
                    ye5Var.d.a(z4, z);
                    bvcVar.setEnabled(z4);
                }
                bvcVar.b(true, false);
                return;
            }
            ye5 ye5Var2 = (ye5) gc5Var.c.get(bvcVar);
            if (ye5Var2 != null) {
                ye5Var2.d.a(true, z);
                bvcVar.setEnabled(true);
            }
            if (!sharedInstance.isBluetoothOn() && !sharedInstance.isBluetoothWillOn()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && sharedInstance.isSpeakerphoneOn()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                bvcVar.c(2131230919, -1, 0, 0.1f, true, kh6.M0(2131743088, null), false, z);
            } else if (z3) {
                bvcVar.c(2131230927, -1, 0, 0.3f, true, kh6.M0(2131742824, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                bvcVar.c(2131230922, -1, 0, 0.1f, true, kh6.M0(2131743086, null), false, z);
            } else {
                bvcVar.c(2131230927, -1, 0, 0.1f, true, kh6.M0(2131742824, null), false, z);
            }
            bvcVar.b(z3, z);
            T0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231094;
            } else {
                i = 2131231176;
            }
            if (this.P1 != i) {
                this.P1 = i;
                bm.O3(this.Q1, i);
            }
            bvc bvcVar2 = this.m1;
            if (bvcVar2.getVisibility() == 0) {
                bvcVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                if (T0() != 1) {
                    z5 = true;
                }
                bvcVar2.b(z5, z);
            }
        }
    }

    public final void G0() {
        int i;
        nc9 nc9Var = this.z1;
        if (nc9Var != null) {
            float f = this.s3.b.a * this.l5.e;
            nc9Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            nc9 nc9Var2 = this.z1;
            if (!nc9Var2.O0 && f == 1.0f) {
                nc9Var2.O0 = true;
            }
        }
    }

    public final void G1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.G1(boolean, boolean):void");
    }

    public final void H0() {
        boolean z = r5;
        gc5 gc5Var = this.k1;
        if (z) {
            gc5Var.setTranslationX(0.0f);
            gc5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        nn0 nn0Var = this.k5;
        if (z2) {
            gc5Var.setTranslationX(nn0Var.e * bm.M(94.0f));
            gc5Var.setTranslationY(0.0f);
            return;
        }
        gc5Var.setTranslationX(0.0f);
        gc5Var.setTranslationY(nn0Var.e * bm.M(94.0f));
    }

    public final void H1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat M0;
        TLRPC.User user;
        rd5 rd5Var = this.D1;
        if (rd5Var != null && this.P2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
                long j = this.P2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
                if (!groupCallParticipant.self) {
                    tc5 tc5Var = this.P3;
                    tc5Var.getClass();
                    if (tc5Var.x.get(pa7.C1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                        long C1 = pa7.C1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = xi7.s1(i4).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = xi7.s1(i4).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(bkc.k(user, true), new pgc(bm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new pgc(bm.o()), 0);
                                }
                            }
                        }
                        i++;
                        if (i == 2) {
                            break;
                        }
                    }
                }
            }
            if (i > 0) {
                String J0 = kh6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                rd5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            qua subtitleTextView = rd5Var.getSubtitleTextView();
            if (d1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(kh6.G(this.P2.b.participants_count + ((!this.E1.M && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.i4) {
                this.i4 = z;
                rd5Var.invalidate();
                float f3 = 0.0f;
                rd5Var.getSubtitleTextView().setPivotX(0.0f);
                rd5Var.getSubtitleTextView().setPivotY(rd5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = rd5Var.getSubtitleTextView().animate();
                if (this.i4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.i4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.i4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                bm.U3(rd5Var.getAdditionalSubtitleTextView(), this.i4);
            }
        }
    }

    public final void I0() {
        boolean z = r5;
        pc5 pc5Var = this.a4;
        if (z) {
            pc5Var.setTranslationX(0.0f);
            pc5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        nn0 nn0Var = this.k5;
        if (z2) {
            pc5Var.setTranslationX(nn0Var.e * bm.M(94.0f));
            pc5Var.setTranslationY(0.0f);
            return;
        }
        pc5Var.setTranslationX(0.0f);
        pc5Var.setTranslationY(nn0Var.e * bm.M(94.0f));
    }

    public final void I1(boolean z) {
        ue2 ue2Var = this.P2;
        kc5 kc5Var = this.T2;
        if (ue2Var == null) {
            if (we2.W(this.O2)) {
                kc5Var.b(kh6.M0(2131743047, null), z);
                return;
            } else {
                kc5Var.b(kh6.M0(2131742926, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ue2Var.b.title);
        rd5 rd5Var = this.D1;
        if (!isEmpty) {
            if (!this.P2.b.title.equals(rd5Var.getTitle())) {
                ue2 ue2Var2 = this.P2;
                rd5 rd5Var2 = this.D1;
                if (z) {
                    rd5Var2.R(ue2Var2.b.title, true, 180L, null);
                    rd5Var.getTitleTextView().setOnClickListener(new jb5(this, (byte) 7));
                } else {
                    rd5Var2.setTitle(ue2Var2.b.title);
                }
                kc5Var.b(this.P2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(rd5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                rd5 rd5Var3 = this.D1;
                if (z) {
                    rd5Var3.R(chat2.title, true, 180L, null);
                    rd5Var.getTitleTextView().setOnClickListener(new jb5(this, (byte) 8));
                } else {
                    rd5Var3.setTitle(chat2.title);
                }
                if (we2.W(this.O2)) {
                    if (d1()) {
                        kc5Var.b(this.O2.title, z);
                    } else {
                        kc5Var.b(kh6.M0(2131743032, null), z);
                    }
                } else {
                    kc5Var.b(kh6.M0(2131742891, null), z);
                }
            } else if (this.O2 == null) {
                rd5Var.setTitle(kh6.M0(2131751781, null));
                kc5Var.b(kh6.M0(2131751781, null), z);
            }
        }
        qua titleTextView = rd5Var.getTitleTextView();
        if (this.P2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new ue5(titleTextView));
                TextView textView = kc5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ue5(textView), (Drawable) null);
                TextView nextTextView = kc5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new ue5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            kc5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            kc5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void J0() {
        float M;
        int i;
        float f = this.m5.f;
        bcd bcdVar = this.s3;
        float f2 = -((bcdVar.d() - this.b.getPaddingBottom()) + f + (bm.M(68.0f) * this.l5.e) + bm.M(10.0f));
        if (r5) {
            M = (1.0f - this.n5.e) * bm.M(-91.0f);
        } else if (q5) {
            M = 0.0f;
        } else {
            M = ((this.k5.e * bm.M(94.0f)) - (bm.M(104.0f) * this.P3.c)) - bm.M(91.0f);
        }
        float U1 = bm.U1(M, f2, bcdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + U1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - bm.M(250.0f));
        re6 re6Var = this.g3;
        if (re6Var != null) {
            i = re6Var.getContentHeight();
            re6Var.setTranslationY(U1);
        } else {
            i = 0;
        }
        float f3 = i;
        rf5 rf5Var = this.R1;
        rf5Var.setTranslationY(U1 - f3);
        rf5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void J1() {
        float f;
        i31 i31Var;
        boolean z;
        if (this.E != null) {
            int M = bm.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.r0) - bm.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.E;
            rd5 rd5Var = this.D1;
            frameLayout.setTranslationY(bm.U1(((-frameLayout.getTop()) - this.E.getHeight()) + paddingTop + bm.M(10.0f), rd5Var.getY() + (-this.E.getTop()) + rd5Var.getHeight(), f));
            e41 e41Var = e41.x;
            if (e41Var != null && (i31Var = e41Var.e) != null && i31Var.getParent() != null && i31Var.getParent().getParent() == this.E) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                i31Var.setTop(z);
            }
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * bm.M(64.0f)));
        }
    }

    public final void L0() {
        boolean z;
        float f = this.l5.e;
        float U1 = bm.U1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(U1);
        imageView.setScaleY(bm.U1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float U12 = bm.U1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(U12);
        imageView2.setScaleY(bm.U1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void M0() {
        yf5 yf5Var = this.K4;
        if (yf5Var != null) {
            yf5Var.a.setRoundCorners(bm.M(8.0f));
            yf5 yf5Var2 = this.K4;
            yf5Var2.h = false;
            yf5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        mh5 mh5Var = this.I4;
        if (mh5Var != null && !this.M4 && mh5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        mh5 mh5Var2 = this.I4;
        if (mh5Var2 != null) {
            mh5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        cf5 cf5Var = this.L4;
        if (cf5Var != null) {
            cf5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.I4 = null;
        this.J4 = null;
        this.L4 = null;
        this.K4 = null;
    }

    public final void O0(boolean z) {
        if (!this.N4 && this.U3) {
            if (z) {
                this.N4 = true;
                n1(false, this.I4);
                return;
            }
            M0();
            this.b.removeView(this.T3);
            this.T3 = null;
            this.o4.setVisibility(8);
            this.b.invalidate();
            this.U3 = false;
            this.N1.X = true;
            this.F1.invalidate();
            this.Q3.setVisibility(8);
            if (this.h2) {
                this.h2 = false;
                y0(true);
            }
            D0();
        }
    }

    @Override
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = nwb.zh;
            iArr[0] = nwb.x0(null, i2, false);
            iArr[1] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.Ah, false), nwb.x0(null, nwb.oh, false));
            iArr[2] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.Zg, false), nwb.x0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = nwb.x0(null, nwb.yh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.nh, false), nwb.x0(null, nwb.oh, false));
            iArr[2] = nwb.x0(null, nwb.mh, false);
        } else if (i == 1) {
            iArr[0] = nwb.x0(null, nwb.vh, false);
            iArr[1] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.qh, false), nwb.x0(null, nwb.rh, false));
            iArr[2] = nwb.x0(null, nwb.ph, false);
        } else if (c1(i)) {
            iArr[0] = nwb.x0(null, nwb.Zh, false);
            iArr[1] = nwb.x0(null, nwb.ai, false);
            iArr[2] = nwb.x0(null, nwb.bi, false);
        } else {
            int i3 = nwb.zh;
            iArr[0] = nwb.x0(null, i3, false);
            iArr[1] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.Bh, false), nwb.x0(null, nwb.Ch, false));
            iArr[2] = bm.T0(this.J3, 1.0f, nwb.x0(null, nwb.Zg, false), nwb.x0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = vo2.f(0.5f, nwb.x0(null, nwb.Xh, false), nwb.x0(null, nwb.Zh, false));
        } else if (i == 1) {
            iArr[3] = vo2.f(0.75f, nwb.x0(null, nwb.qh, false), vo2.f(0.5f, nwb.x0(null, nwb.uh, false), nwb.x0(null, nwb.wh, false)));
        } else {
            iArr[3] = vo2.f(0.5f, nwb.x0(null, nwb.yh, false), nwb.x0(null, nwb.xh, false));
        }
    }

    public final void Q0(ve2 ve2Var) {
        ve2 ve2Var2;
        if (ve2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            tc5 tc5Var = this.P3;
            if (tc5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            ge5 ge5Var = this.F1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    ge5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                ArrayList arrayList = new ArrayList();
                fh5 fh5Var = this.c4;
                ArrayList arrayList2 = this.N3;
                ArrayList arrayList3 = this.O3;
                if (ve2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        yf5 yf5Var = (yf5) arrayList3.get(i2);
                        ef5 ef5Var = yf5Var.c;
                        if (ef5Var != null) {
                            ef5Var.setRenderer(null);
                            cf5 cf5Var = yf5Var.d;
                            if (cf5Var != null) {
                                cf5Var.setRenderer(null);
                            }
                            ef5 ef5Var2 = yf5Var.e;
                            if (ef5Var2 != null) {
                                ef5Var2.setRenderer(null);
                            }
                            arrayList.add(yf5Var.x);
                            yf5Var.b(false);
                            yf5Var.animate().alpha(0.0f).setListener(new qd5(this, yf5Var, (byte) 0));
                        }
                    }
                    this.B4 = false;
                    fh5Var.H(this.b4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        yf5 yf5Var2 = (yf5) arrayList3.get(i3);
                        if (yf5Var2.e != null && ((ve2Var2 = yf5Var2.x) == null || !ve2Var2.equals(ve2Var))) {
                            arrayList.add(yf5Var2.x);
                            yf5Var2.b(false);
                            cf5 cf5Var2 = yf5Var2.d;
                            if (cf5Var2 != null) {
                                cf5Var2.setRenderer(null);
                            }
                            ef5 ef5Var3 = yf5Var2.c;
                            if (ef5Var3 != null) {
                                ef5Var3.setRenderer(null);
                            }
                            yf5Var2.animate().alpha(0.0f).setListener(new qd5(this, yf5Var2, (byte) 1));
                        }
                    }
                    this.B4 = true;
                    fh5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        bm.f3(new di4(this, arrayList, (byte) 25));
                    }
                }
                ViewTreeObserver viewTreeObserver = ge5Var.getViewTreeObserver();
                sq1 sq1Var = new sq1(this, ve2Var, !tc5Var.b);
                this.e4 = sq1Var;
                viewTreeObserver.addOnPreDrawListener(sq1Var);
                return;
            }
            if (onPreDrawListener != null) {
                ge5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            if (ve2Var != null) {
                pc5 pc5Var = this.a4;
                if (pc5Var.getVisibility() != 0) {
                    pc5Var.setVisibility(0);
                    df5 df5Var = this.d4;
                    df5Var.G(pc5Var, false);
                    this.h2 = true;
                    if (!tc5Var.b) {
                        ArrayList arrayList4 = df5Var.e;
                        ra6 ra6Var = (ra6) pc5Var.getLayoutManager();
                        if (ra6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((ve2) arrayList4.get(i)).equals(ve2Var)) {
                                    ra6Var.g1(i, bm.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = ge5Var.getViewTreeObserver();
                    z zVar = new z(this, ve2Var, (byte) 3);
                    this.e4 = zVar;
                    viewTreeObserver2.addOnPreDrawListener(zVar);
                    return;
                }
                tc5Var.h(ve2Var);
                bm.Y3(pc5Var);
            } else if (ge5Var.getVisibility() != 0) {
                ge5Var.setVisibility(0);
                y0(false);
                this.h2 = true;
                ViewTreeObserver viewTreeObserver3 = ge5Var.getViewTreeObserver();
                vd5 vd5Var = new vd5(this, (byte) 0);
                this.e4 = vd5Var;
                viewTreeObserver3.addOnPreDrawListener(vd5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = ge5Var.getViewTreeObserver();
                vd5 vd5Var2 = new vd5(this, (byte) 1);
                this.e4 = vd5Var2;
                viewTreeObserver4.addOnPreDrawListener(vd5Var2);
            }
        }
    }

    public final int T0() {
        Integer num = this.j5;
        if (num != null) {
            return num.intValue();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0;
        }
        int currentAudioRoute = sharedInstance.getCurrentAudioRoute();
        if (currentAudioRoute == 0) {
            return 1;
        }
        if (currentAudioRoute == 1) {
            return 0;
        }
        return 2;
    }

    public final long U0() {
        TLRPC.Chat chat = this.O2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void V0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(U0()));
        if (M0 != null && !we2.t0(M0)) {
            TLRPC.ChatFull N0 = xi7.s1(i2).N0(U0());
            String K = we2.K(this.O2, false);
            if (!TextUtils.isEmpty(K)) {
                str = j07.o(xi7.s1(i2).P2, "/", K, new StringBuilder());
            } else if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                tL_messages_exportChatInvite.peer = xi7.l1(this.O2);
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ik1(this, N0, z, (byte) 4));
                return;
            }
            j1(null, str, true, z);
        } else if (this.P2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
                ue2 ue2Var = this.P2;
                exportgroupcallinvite.call = ue2Var.h(ue2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                exportgroupcallinvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new sb5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            tc5 tc5Var = this.P3;
            if (tc5Var.b) {
                return tc5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.Y1;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.b.removeView(undoViewArr[0]);
            this.b.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final void Y0() {
        VoIPService sharedInstance;
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (!this.j2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.j2 = true;
            this.t2.addAll(this.P2.g);
            this.u2.addAll(this.f2);
            this.v2.addAll(this.P2.j);
            this.w2.addAll(this.P2.m);
            this.x2.addAll(this.P2.l);
            this.I3 = sharedInstance.getCallState();
            ue2 ue2Var = this.P2;
            if (ue2Var == null) {
                ue2 ue2Var2 = sharedInstance.groupCall;
                this.P2 = ue2Var2;
                this.d4.c = ue2Var2;
                this.P3.setGroupCall(ue2Var2);
                ue2Var = this.P2;
                this.c4.c = ue2Var;
            }
            rf5 rf5Var = this.R1;
            if (rf5Var != null) {
                rf5Var.H0(this.j1.a, ue2Var.h(false));
            }
            this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
            ArrayList arrayList = this.P2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            fe5 fe5Var = this.K1;
            if (fe5Var != null && fe5Var.getVisibility() == 0) {
                this.p1.c(2131230921, -1, nwb.x0(null, nwb.sh, false), 0.3f, false, kh6.M0(2131742949, null), false, true);
                F1(true);
                if (we2.W(this.O2)) {
                    i = 2131743066;
                } else {
                    i = 2131742965;
                }
                this.n3.setText(kh6.M0(i, null));
                ge5 ge5Var = this.F1;
                ge5Var.setVisibility(0);
                t7 t7Var = this.Y2;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ge5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ge5Var, View.TRANSLATION_Y, bm.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fe5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fe5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fe5Var, property, 0.0f);
                qua quaVar = this.J1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(quaVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(quaVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(quaVar, property, 0.0f);
                qua quaVar2 = this.L1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(quaVar2, property2, 0.0f), ObjectAnimator.ofFloat(quaVar2, property3, 0.0f), ObjectAnimator.ofFloat(quaVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(t63.g);
                animatorSet.addListener(new wd5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = xi7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                de[] deVarArr = {new de(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                ue2 ue2Var = this.P2;
                invitetogroupcall.call = ue2Var.h(ue2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new xb5(this, j, deVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    bm.g3(new yb5(this, deVarArr, sendRequest, (byte) 0), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        float f;
        int M = bm.M(74.0f);
        float f2 = this.o2 - M;
        if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - bm.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            return true;
        }
        return false;
    }

    public final boolean d1() {
        ue2 ue2Var = this.P2;
        if (ue2Var != null && ue2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        int i3;
        int i4;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        int i5;
        int i6;
        String M0;
        ve2 ve2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = dv7.x2;
        ge5 ge5Var = this.F1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            ue2 ue2Var = this.P2;
            if (ue2Var != null && ue2Var.b.id == l.longValue()) {
                ue2 ue2Var2 = this.P2;
                if (ue2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.i2 > 0L ? 1 : (this.i2 == 0L ? 0 : -1));
                k5 k5Var = this.j1;
                if (i9 == 0 && (((b2 = this.v3) == 7 || b2 == 5 || b2 == 6) && !ue2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.X1, VoIPService.class);
                        intent.putExtra("chat_id", U0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.Q2);
                        intent.putExtra("peerChannelId", this.N2.channel_id);
                        intent.putExtra("peerChatId", this.N2.chat_id);
                        intent.putExtra("peerUserId", this.N2.user_id);
                        intent.putExtra("hash", this.R2);
                        intent.putExtra("peerAccessHash", this.N2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.Y3);
                        this.X1.startService(intent);
                    } catch (Throwable th) {
                        mf4.g(th, true);
                    }
                    this.i2 = SystemClock.elapsedRealtime();
                    bm.g3(new lb5(this, (byte) 3), 3000L);
                }
                if (d1() && !this.P2.k()) {
                    if (!this.k2) {
                        this.k2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.j2 && VoIPService.getSharedInstance() != null) {
                    this.P2.b(false);
                    Y0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                z1();
                int childCount = ge5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = ge5Var.getChildAt(i10);
                    if (childAt instanceof mh5) {
                        ((mh5) childAt).a(true, false);
                    }
                }
                if (this.I4 != null) {
                    this.h2 = true;
                } else {
                    y0(true);
                }
                H1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.v3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                G1(true, booleanValue);
                I1(true);
                if (z && ((b = this.v3) == 1 || b == 0)) {
                    X0().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!b1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = xi7.s1(k5Var.a).y;
                                if (arrayList != null) {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        if (((TLRPC.Dialog) obj).id == longValue) {
                                            i8 = 1;
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (gi3.D(longValue)) {
                                TLRPC.User X1 = xi7.s1(k5Var.a).X1(l2);
                                if (X1 != null) {
                                    if (this.P2.b.participants_count < 250 || bkc.y(X1) || X1.verified || i8 != 0) {
                                        X0().k(0L, 44, X1, this.O2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat M02 = xi7.s1(k5Var.a).M0(Long.valueOf(-longValue));
                            if (M02 != null) {
                                if (this.P2.b.participants_count < 250 || !we2.r0(M02) || M02.verified || i8 != 0) {
                                    X0().k(0L, 44, M02, this.O2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == dv7.z2) {
            tc5 tc5Var = this.P3;
            if (tc5Var.b && this.P2 != null) {
                boolean c = tc5Var.c();
                ue2 ue2Var3 = this.P2;
                if (ue2Var3 != null && tc5Var.b && (ve2Var = tc5Var.e) != null && ue2Var3.d.f(pa7.C1(ve2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    ve2 ve2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.f2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        ve2 ve2Var3 = (ve2) arrayList2.get(i8);
                        if (this.P2.P.g(pa7.C1(ve2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = ve2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && tc5Var.d != pa7.C1(groupCallParticipant3.peer)) {
                                ve2Var2 = ve2Var3;
                            }
                        }
                        i8++;
                    }
                    if (ve2Var2 != null) {
                        Q0(ve2Var2);
                    }
                }
            }
            tc5Var.setVisibleParticipant(true);
            H1();
        } else if (i == dv7.S4) {
            r1(((Float) objArr[0]).floatValue());
        } else if (i == dv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (we2.W(this.O2)) {
                        M0 = kh6.M0(2131743037, null);
                    } else {
                        M0 = kh6.M0(2131742904, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = k10.k(new StringBuilder(kh6.M0(2131751063, null)), "\n", str);
                } else if (we2.W(this.O2)) {
                    M0 = kh6.M0(2131743063, null);
                } else {
                    M0 = kh6.M0(2131742955, null);
                }
                AlertDialog$Builder K = dk.K(getContext(), kh6.M0(2131742891, null), M0);
                K.i(new rb5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        } else if (i == dv7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == U0()) {
                z1();
                G1(isShowing(), false);
            }
            long C1 = pa7.C1(this.q2);
            ue2 ue2Var4 = this.P2;
            if (ue2Var4 != null && chatFull.id == (-C1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) ue2Var4.d.f(C1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                y0(true);
                bm.Y3(ge5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt2 = this.q4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131743091;
                            } else {
                                i5 = 2131743001;
                            }
                            String M03 = kh6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232053;
                            } else {
                                i6 = 2131232195;
                            }
                            c8Var.k(M03, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == dv7.w1) {
            if (((Long) objArr[0]).longValue() == U0()) {
                z1();
                G1(isShowing(), false);
            }
        } else if (i == dv7.C2) {
            int childCount2 = ge5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                ig9 H = ge5Var.H(ge5Var.getChildAt(i8));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof mh5) {
                        mh5 mh5Var = (mh5) view;
                        if (mh5Var.getParticipant() != null) {
                            mh5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == dv7.G0) {
            Long l3 = (Long) objArr[0];
            long C12 = pa7.C1(this.q2);
            if (this.P2 != null && C12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(C12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                y0(true);
                bm.Y3(ge5Var);
                if (this.q4 != null) {
                    while (i8 < this.q4.getChildCount()) {
                        View childAt3 = this.q4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131743092;
                            } else {
                                i3 = 2131743002;
                            }
                            String M04 = kh6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232053;
                            } else {
                                i4 = 2131232195;
                            }
                            c8Var2.k(M04, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == dv7.l0) {
            y0(true);
            bm.Y3(ge5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = xi7.w5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            bm.Y3(ge5Var);
        } else if (i == dv7.A2) {
            pd5 pd5Var = this.p2;
            if (pd5Var != null) {
                pd5Var.a(true, true);
            }
            z1();
        } else if (i == dv7.V3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            le5 le5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            le5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        fj5 fj5Var = this.u3;
        if (fj5Var != null) {
            fj5Var.dismiss();
        }
        this.h2 = true;
        dv7.e().k(dv7.G2, new Object[0]);
        k5 k5Var = this.j1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        dv7.f(i).n(this, dv7.O0);
        dv7.f(i2).n(this, dv7.x2);
        dv7.f(i2).n(this, dv7.V);
        dv7.f(i2).n(this, dv7.w1);
        dv7.f(i2).n(this, dv7.C2);
        dv7.f(i2).n(this, dv7.G0);
        dv7.f(i2).n(this, dv7.l0);
        dv7.f(i2).n(this, 2);
        dv7.f(i2).n(this, dv7.A2);
        dv7.f(i2).n(this, dv7.z2);
        dv7.f(i2).n(this, dv7.V3);
        dv7.e().n(this, dv7.S4);
        dv7.e().n(this, dv7.E2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.X1 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.X1.getSystemService("audio");
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                UndoView X0 = X0();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                X0.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e1(LaunchActivity launchActivity, ue2 ue2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final te2 te2Var;
        if (view instanceof ef5) {
            Q0(((ef5) view).getParticipant());
        } else if (view instanceof mh5) {
            v1((mh5) view);
        } else {
            boolean z2 = view instanceof ff5;
            Collection collection = null;
            se5 se5Var = this.E1;
            if (z2) {
                ff5 ff5Var = (ff5) view;
                if (ff5Var.getUser() != null) {
                    if (b1()) {
                        int i2 = i - se5Var.n;
                        if (i2 >= 0 && i2 < this.P2.m.size()) {
                            l = (Long) this.P2.m.get(i - se5Var.n);
                        } else {
                            int i3 = i - se5Var.s;
                            if (i3 >= 0 && i3 < this.P2.l.size()) {
                                l = (Long) this.P2.l.get(i - se5Var.s);
                            } else {
                                int i4 = i - se5Var.f;
                                if (this.h2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.v2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.P2.j.size()) {
                                        l = (Long) this.P2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (te2Var = (te2) this.P2.k.get(l)) != null) {
                                    wz5 I = wz5.I(this.c, this.H0, ff5Var);
                                    I.l(2131232139, kh6.M0(2131749198, null), new Runnable(this) {
                                        public final xe5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            te2 te2Var2 = te2Var;
                                            final xe5 xe5Var = this.b;
                                            xe5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = te2Var2.a;
                                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            xe5 xe5Var2 = xe5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ue2 ue2Var2 = xe5Var.P2;
                                                    if (ue2Var2 != null) {
                                                        te2Var2.b = false;
                                                        ue2Var2.k.put(l2, te2Var2);
                                                        xe5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = te2Var2.a;
                                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            xe5 xe5Var2 = xe5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(te2Var2.a));
                                                    xi7.s1(xe5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ue2 ue2Var3 = xe5Var.P2;
                                                    if (ue2Var3 != null) {
                                                        ue2Var3.j.remove(l2);
                                                        xe5Var.P2.n.remove(l2);
                                                        xe5Var.P2.k.remove(l2);
                                                        xe5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, te2Var.a());
                                    I.b(2131232338, kh6.M0(2131749209, null), new Runnable(this) {
                                        public final xe5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            te2 te2Var2 = te2Var;
                                            final xe5 xe5Var = this.b;
                                            xe5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite.msg_id = te2Var2.a;
                                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            xe5 xe5Var2 = xe5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ue2 ue2Var2 = xe5Var.P2;
                                                    if (ue2Var2 != null) {
                                                        te2Var2.b = false;
                                                        ue2Var2.k.put(l2, te2Var2);
                                                        xe5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                                    declineconferencecallinvite2.msg_id = te2Var2.a;
                                                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            xe5 xe5Var2 = xe5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        xi7.s1(xe5Var2.a).Z3((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        xe5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(te2Var2.a));
                                                    xi7.s1(xe5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    ue2 ue2Var3 = xe5Var.P2;
                                                    if (ue2Var3 != null) {
                                                        ue2Var3.j.remove(l2);
                                                        xe5Var.P2.n.remove(l2);
                                                        xe5Var.P2.k.remove(l2);
                                                        xe5Var.y0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(nwb.c0(bm.M(8.0f), bm.M(8.0f), this.s2.getColor()));
                                    I.s = (short) 96;
                                    I.c0();
                                    return;
                                }
                                return;
                            }
                        }
                        z = true;
                        if (z) {
                            return;
                        }
                        return;
                    }
                    this.X1.N0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", ff5Var.getUser().id);
                    if (ff5Var.a.getImageReceiver().E()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.X1.t0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == se5Var.x) {
                if (we2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && we2.t0(chat)) {
                    V0(false);
                    return;
                }
                k5 k5Var = this.j1;
                TLRPC.ChatFull N0 = xi7.s1(k5Var.a).N0(U0());
                if (N0 != null) {
                    this.m2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.O2;
                    ue2 ue2Var2 = this.P2;
                    fj5 fj5Var = new fj5(context, i5, chat2, N0, ue2Var2.d, ue2Var2.n);
                    this.u3 = fj5Var;
                    fj5Var.setOnDismissListener(new rb5(this, (byte) 3));
                    fj5 fj5Var2 = this.u3;
                    fj5Var2.W1 = new cc5(this);
                    fj5Var2.show();
                }
            } else if (i == se5Var.y) {
                ue2 ue2Var3 = this.P2;
                if (ue2Var3 != null && ue2Var3.b != null) {
                    ikc ikcVar = new ikc(launchActivity, this.a, new f83());
                    ue2 ue2Var4 = this.P2;
                    if (ue2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(ue2Var4.e).map(new h10((byte) 8)).collect(Collectors.toSet());
                    }
                    ikcVar.o2.addAll(collection);
                    ikcVar.a1(false, true);
                    ikcVar.n2 = new lb5(this, (byte) 9);
                    ikcVar.a1(false, true);
                    ikcVar.p2 = new pg2(this, ue2Var, (byte) 25);
                    ikcVar.show();
                }
            } else if (i == se5Var.E) {
                k1();
            }
        }
    }

    @Override
    public final boolean f0() {
        p5 = true;
        dv7.e().k(dv7.G2, new Object[0]);
        fg5.k(getContext());
        return false;
    }

    public final void f1(vy0 vy0Var, de deVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.m2) {
            e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
            if (eVar instanceof kw1) {
                boolean ea = ((kw1) eVar).ea();
                this.m2 = true;
                this.n2 = true;
                fh fhVar = new fh(vy0Var, editTextBoldCursor, z, deVar, (byte) 19);
                if (ea) {
                    j = 200;
                } else {
                    j = 0;
                }
                bm.g3(fhVar, j);
                return;
            }
            this.m2 = true;
            this.n2 = true;
            if (vy0Var != null) {
                vy0Var.r0(true);
            } else if (deVar != null) {
                deVar.l(true);
            }
            if (z) {
                bm.g3(new l(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(false);
        }
        ee5 ee5Var = this.A1;
        w4d w4dVar = ee5Var.w;
        if (w4dVar != null) {
            w4dVar.b(false);
        }
        ee5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        pc5 pc5Var = this.a4;
        if (pc5Var.getVisibility() == 0) {
            this.d4.G(pc5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
        ee5 ee5Var = this.A1;
        w4d w4dVar = ee5Var.w;
        if (w4dVar != null) {
            w4dVar.b(true);
        }
        ee5Var.G = false;
        this.w1.v();
    }

    public final void j1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.j1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    public final void k1() {
        ue2 ue2Var = this.P2;
        if (ue2Var != null && ue2Var.b != null) {
            de deVar = new de(3, null, getContext());
            deVar.r(300L);
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            exportgroupcallinvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.P2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new no0(this, deVar, exportgroupcallinvite, (byte) 29));
        }
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(nwb.x0(null, nwb.Dh, false));
            }
            t7 t7Var = this.X2;
            if (t7Var != null) {
                int i = nwb.Wg;
                t7Var.O(nwb.x0(null, i, false), false);
                t7Var.O(nwb.x0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(nwb.x0(null, nwb.Tg, false));
            }
            int x0 = nwb.x0(null, nwb.Wg, false);
            u1(this.o3, x0);
            u1(this.p3, x0);
            u1(this.c3, x0);
            u1(this.d3, x0);
            u1(this.e3, x0);
            u1(this.n3, nwb.x0(null, nwb.kh, false));
            u1(this.a3, x0);
            u1(this.b3, x0);
            u1(this.i3, x0);
            u1(this.j3, x0);
            u1(this.k3, x0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void m1(TLRPC.GroupCallParticipant groupCallParticipant, final long j, int i) {
        TLObject M0;
        int i2;
        int i3;
        String str;
        int i4;
        String str2;
        int i5;
        int i6;
        int i7;
        ?? r12;
        TextView textView;
        int i8;
        int i9;
        String str3;
        String str4;
        ?? r15;
        int i10;
        int i11;
        int i12;
        String str5;
        int i13;
        EditText editText;
        int i14;
        String M02;
        int i15;
        ?? r23;
        FrameLayout frameLayout;
        String M03;
        int i16;
        int i17;
        int i18;
        int M;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i19 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            k5 k5Var = this.j1;
            if (i19 > 0) {
                M0 = xi7.s1(k5Var.a).X1(Long.valueOf(j));
            } else {
                M0 = xi7.s1(k5Var.a).M0(Long.valueOf(-j));
            }
            TLObject tLObject = M0;
            boolean z = true;
            if (i != 0 && i != 2 && i != 3) {
                if (i == 6) {
                    this.X1.N0(this.a);
                    Bundle bundle = new Bundle();
                    if (i19 > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    this.X1.t0(new kw1(bundle));
                    dismiss();
                } else if (i == 8) {
                    this.X1.N0(this.a);
                    e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
                    if ((eVar instanceof kw1) && ((kw1) eVar).a() == j) {
                        dismiss();
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    if (i19 > 0) {
                        bundle2.putLong("user_id", j);
                    } else {
                        bundle2.putLong("chat_id", -j);
                    }
                    this.X1.t0(new kw1(bundle2));
                    dismiss();
                } else if (i == 7) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, Boolean.FALSE, null);
                    C1(2, true);
                } else if (i == 9) {
                    mt5 mt5Var = this.W3;
                    if (mt5Var == null || !mt5Var.g()) {
                        TLRPC.User f = njc.h(k5Var.a).f();
                        mt5 mt5Var2 = new mt5(0, true, true);
                        this.W3 = mt5Var2;
                        mt5Var2.I = true;
                        mt5Var2.S = true;
                        mt5Var2.H = true;
                        mt5Var2.K = true;
                        mt5Var2.T = true;
                        mt5Var2.a = this.X1.N().getLastFragment();
                        mt5 mt5Var3 = this.W3;
                        ie5 ie5Var = new ie5(this, j);
                        this.X3 = ie5Var;
                        mt5Var3.b = ie5Var;
                        TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                        if (userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                            z = false;
                        }
                        mt5Var3.n(z, new lb5(this, (byte) 10), new h5((byte) 6), 0);
                    }
                } else if (i == 10) {
                    String str6 = groupCallParticipant.about;
                    Context context = getContext();
                    int i20 = this.a;
                    Pattern pattern = dk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    if (i19 > 0) {
                        M02 = kh6.M0(2131743353, null);
                    } else {
                        M02 = kh6.M0(2131751417, null);
                    }
                    String str7 = M02;
                    final de deVar = alertDialog$Builder.a;
                    deVar.S = str7;
                    if (i19 > 0) {
                        i15 = 2131742981;
                    } else {
                        i15 = 2131751420;
                    }
                    deVar.U = kh6.M0(i15, null);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setClipChildren(false);
                    if (i19 < 0) {
                        frameLayout = frameLayout2;
                        long j2 = -j;
                        r23 = false;
                        if (xi7.s1(i20).N0(j2) == null) {
                            xi7.s1(i20).e3(ConnectionsManager.generateClassGuid(), j2, true);
                            r23 = false;
                        }
                    } else {
                        r23 = 0;
                        frameLayout = frameLayout2;
                    }
                    NumberTextView numberTextView = new NumberTextView(context);
                    EditText editText2 = new EditText(context);
                    int i21 = nwb.Wg;
                    lxb.X(editText2, i21, null);
                    if (i19 > 0) {
                        M03 = kh6.M0(2131743353, null);
                    } else {
                        M03 = kh6.M0(2131751417, null);
                    }
                    editText2.setHint(M03);
                    editText2.setTextSize(1, 16.0f);
                    editText2.setBackground(nwb.T(context));
                    editText2.setMaxLines(4);
                    editText2.setRawInputType(147457);
                    editText2.setImeOptions(6);
                    if (i19 > 0) {
                        i16 = 70;
                    } else {
                        i16 = 255;
                    }
                    qi qiVar = new qi(i16, context, numberTextView);
                    InputFilter[] inputFilterArr = new InputFilter[1];
                    inputFilterArr[r23] = qiVar;
                    editText2.setFilters(inputFilterArr);
                    numberTextView.setCenterAlign(true);
                    numberTextView.setTextSize(15);
                    numberTextView.setTextColor(nwb.x0(null, nwb.B6, r23));
                    numberTextView.setImportantForAccessibility(2);
                    if (kh6.a0) {
                        i17 = 3;
                    } else {
                        i17 = 5;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    frameLayout3.addView(numberTextView, k1f.d(20, 20.0f, i17, 0.0f, 14.0f, 21.0f, 0.0f));
                    if (kh6.a0) {
                        i18 = bm.M(24.0f);
                    } else {
                        i18 = 0;
                    }
                    int M2 = bm.M(8.0f);
                    if (kh6.a0) {
                        M = 0;
                    } else {
                        M = bm.M(24.0f);
                    }
                    editText2.setPadding(i18, M2, M, bm.M(8.0f));
                    editText2.addTextChangedListener(new ri(i16, numberTextView));
                    bm.W3(numberTextView, false, 0.0f, true, false);
                    editText2.setText(str6);
                    editText2.setSelection(editText2.getText().toString().length());
                    alertDialog$Builder.n(frameLayout3);
                    final fg fgVar = new fg(j, i20, editText2, (byte) 0);
                    alertDialog$Builder.j(kh6.M0(2131745610, null), fgVar);
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    deVar.O = new rf(editText2, (byte) 1);
                    frameLayout3.addView(editText2, k1f.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                    editText2.requestFocus();
                    bm.H3(editText2);
                    editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                        @Override
                        public final boolean onEditorAction(TextView textView2, int i22, KeyEvent keyEvent) {
                            if (i22 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                                de deVar2 = deVar;
                                if (deVar2.isShowing()) {
                                    fgVar.m(deVar2, 0);
                                    return true;
                                }
                            }
                            return false;
                        }
                    });
                    deVar.k(nwb.x0(null, nwb.jh, false));
                    deVar.show();
                    deVar.p(nwb.x0(null, i21, false));
                } else if (i == 11) {
                    Context context2 = getContext();
                    int i22 = this.a;
                    Pattern pattern2 = dk.a;
                    if (gi3.D(j)) {
                        TLRPC.User X1 = xi7.s1(i22).X1(Long.valueOf(j));
                        str3 = X1.first_name;
                        str4 = X1.last_name;
                    } else {
                        str3 = xi7.s1(i22).M0(Long.valueOf(-j)).title;
                        str4 = null;
                    }
                    ?? alertDialog$Builder2 = new AlertDialog$Builder(context2);
                    if (i19 > 0) {
                        i10 = 2131743000;
                        r15 = 0;
                    } else {
                        r15 = 0;
                        i10 = 2131742999;
                    }
                    String M04 = kh6.M0(i10, r15);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M04;
                    LinearLayout j3 = op9.j(context2, 1);
                    EditText editText3 = new EditText(context2);
                    int i23 = nwb.Wg;
                    lxb.X(editText3, i23, r15);
                    editText3.setTextSize(1, 16.0f);
                    editText3.setMaxLines(1);
                    editText3.setLines(1);
                    editText3.setSingleLine(true);
                    if (kh6.a0) {
                        i11 = 5;
                    } else {
                        i11 = 3;
                    }
                    editText3.setGravity(i11);
                    editText3.setInputType(49152);
                    if (i19 > 0) {
                        i12 = 5;
                    } else {
                        i12 = 6;
                    }
                    editText3.setImeOptions(i12);
                    if (i19 > 0) {
                        i13 = 2131750647;
                        str5 = null;
                    } else {
                        str5 = null;
                        i13 = 2131742998;
                    }
                    editText3.setHint(kh6.M0(i13, str5));
                    editText3.setBackground(nwb.T(context2));
                    editText3.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                    editText3.requestFocus();
                    if (i19 > 0) {
                        editText = new EditText(context2);
                        lxb.X(editText, i23, null);
                        editText.setTextSize(1, 16.0f);
                        editText.setMaxLines(1);
                        editText.setLines(1);
                        editText.setSingleLine(true);
                        if (kh6.a0) {
                            i14 = 5;
                        } else {
                            i14 = 3;
                        }
                        editText.setGravity(i14);
                        editText.setInputType(49152);
                        editText.setImeOptions(6);
                        editText.setHint(kh6.M0(2131748767, null));
                        editText.setBackground(nwb.T(context2));
                        editText.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                    } else {
                        editText = null;
                    }
                    bm.H3(editText3);
                    j3.addView(editText3, k1f.t(-1, -2, 0, 23, 12, 23, 21));
                    if (editText != null) {
                        j3.addView(editText, k1f.t(-1, -2, 0, 23, 12, 23, 21));
                    }
                    editText3.setText(str3);
                    editText3.setSelection(editText3.getText().toString().length());
                    if (editText != null) {
                        editText.setText(str4);
                        editText.setSelection(editText.getText().toString().length());
                    }
                    alertDialog$Builder2.n(j3);
                    EditText editText4 = editText;
                    ag agVar = new ag(editText3, j, i22, editText4);
                    alertDialog$Builder2.j(kh6.M0(2131745610, null), agVar);
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                    deVar2.O = new bg(editText3, editText4, (byte) 0);
                    deVar2.k(nwb.x0(null, nwb.jh, false));
                    deVar2.show();
                    deVar2.p(nwb.x0(null, i23, false));
                    cg cgVar = new cg(deVar2, agVar, (byte) 0);
                    if (editText4 != null) {
                        editText4.setOnEditorActionListener(cgVar);
                    } else {
                        editText3.setOnEditorActionListener(cgVar);
                    }
                } else if (i == 5) {
                    sharedInstance.editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    X0().m(0L, tLObject, 35);
                    sharedInstance.setParticipantVolume(groupCallParticipant, 0);
                } else {
                    if ((groupCallParticipant.flags & 128) != 0 && groupCallParticipant.volume == 0) {
                        groupCallParticipant.volume = 10000;
                        groupCallParticipant.volume_by_admin = false;
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, 10000, null, null);
                    } else {
                        i8 = 1;
                        sharedInstance.editCallMember(tLObject, Boolean.FALSE, null, null, null, null);
                    }
                    sharedInstance.setParticipantVolume(groupCallParticipant, we2.H(groupCallParticipant));
                    UndoView X0 = X0();
                    if (i == i8) {
                        i9 = 31;
                    } else {
                        i9 = 36;
                    }
                    X0.k(0L, i9, tLObject, null, null, null);
                }
            } else if (i == 0) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().editCallMember(tLObject, Boolean.TRUE, null, null, null, null);
                    X0().k(0L, 30, tLObject, null, null, null);
                }
            } else {
                ?? alertDialog$Builder3 = new AlertDialog$Builder(getContext());
                int i24 = nwb.eh;
                de deVar3 = alertDialog$Builder3.a;
                deVar3.J = i24;
                TextView textView2 = new TextView(getContext());
                int i25 = nwb.Wg;
                lxb.X(textView2, i25, null);
                textView2.setTextSize(1, 16.0f);
                if (kh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2 | 48);
                ?? frameLayout4 = new FrameLayout(getContext());
                alertDialog$Builder3.n(frameLayout4);
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.s(bm.M(12.0f));
                lf0 lf0Var = new lf0(getContext());
                lf0Var.setRoundRadius(bm.M(20.0f));
                if (kh6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout4.addView(lf0Var, k1f.d(40, 40.0f, i3 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                zc0Var.o(tLObject);
                boolean z2 = tLObject instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    lf0Var.g(user, zc0Var);
                    str = bkc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    lf0Var.g(chat, zc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                bh4.w(textView3, i25, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                if (kh6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView3.setGravity(i4 | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                if (chat2 != null) {
                    str2 = chat2.title;
                } else {
                    str2 = "";
                }
                if (i == 2) {
                    if (b1()) {
                        textView3.setText(kh6.M0(2131743006, null));
                        op9.r(null, null, 2131743007, new Object[]{str}, textView2);
                    } else {
                        textView3.setText(kh6.M0(2131742930, null));
                        if (we2.W(this.O2)) {
                            op9.r(null, null, 2131743049, new Object[]{str, str2}, textView2);
                        } else {
                            op9.r(null, null, 2131742931, new Object[]{str, str2}, textView2);
                        }
                    }
                } else {
                    textView3.setText(kh6.M0(2131742987, null));
                    op9.r(null, null, 2131742988, new Object[]{str, str2}, textView2);
                }
                boolean z3 = kh6.a0;
                if (z3) {
                    i5 = 5;
                } else {
                    i5 = 3;
                }
                int i26 = i5 | 48;
                int i27 = 76;
                if (z3) {
                    i6 = 21;
                } else {
                    i6 = 76;
                }
                float f2 = i6;
                if (!z3) {
                    i27 = 21;
                }
                frameLayout4.addView(textView3, k1f.d(-1, -2.0f, i26, f2, 11.0f, i27, 0.0f));
                if (kh6.a0) {
                    i7 = 5;
                } else {
                    i7 = 3;
                }
                frameLayout4.addView(textView2, k1f.d(-2, -2.0f, i7 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder3.j(kh6.M0(2131742896, null), new g64(this, tLObject, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder3.j(kh6.M0(2131742989, null), new yt0(this, (TLRPC.User) tLObject, j, (byte) 4));
                    }
                }
                alertDialog$Builder3.g(kh6.M0(2131752563, r12), r12);
                deVar3.k(nwb.x0(r12, nwb.jh, false));
                deVar3.show();
                if (i == 2 && (textView = (TextView) deVar3.d(-1)) != null) {
                    lxb.X(textView, nwb.kh, r12);
                }
            }
        }
    }

    public final void n1(boolean r18, defpackage.mh5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.n1(boolean, mh5):void");
    }

    public final void o1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.w1.setText("");
        ue2 ue2Var = this.P2;
        if (ue2Var != null && ue2Var.b != null && (h = ue2Var.h(ue2Var.a)) != null) {
            ue2 ue2Var2 = this.P2;
            long j2 = ue2Var2.b.id;
            TLRPC.Peer peer = ue2Var2.J;
            if (peer != null) {
                j = gi3.n(peer);
            } else {
                j = njc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        ge5 ge5Var = this.F1;
        if (ge5Var.getVisibility() == 0) {
            bm.Y3(ge5Var);
        }
        pc5 pc5Var = this.a4;
        if (pc5Var.getVisibility() == 0) {
            bm.Y3(pc5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        pd5 pd5Var = this.p2;
        if (pd5Var != null) {
            pd5Var.a(false, false);
        } else if (this.U3) {
            O0(true);
        } else if (this.P3.b) {
            Q0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((yf5) arrayList.get(i)).j(true);
        }
        pd5 pd5Var = this.p2;
        if (pd5Var != null && VoIPService.getSharedInstance() != null) {
            pd5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.add(this.j4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.I3 = i;
        G1(isShowing(), false);
    }

    public final void p1(float f) {
        float f2;
        int i;
        int i2;
        this.J3 = f;
        tc5 tc5Var = this.P3;
        if (tc5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = tc5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = nwb.Yg;
        int x0 = nwb.x0(null, i3, false);
        int i4 = nwb.Vg;
        int T0 = bm.T0(f, 1.0f, x0, nwb.x0(null, i4, false));
        this.K3 = T0;
        this.C1.setBackgroundColor(T0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = bm.T0(max, 1.0f, nwb.x0(null, i3, false), nwb.x0(null, i4, false));
        int T02 = bm.T0(f, 1.0f, nwb.x0(null, nwb.Zg, false), nwb.x0(null, nwb.ih, false));
        le5 le5Var = this.e2;
        if (le5Var != null) {
            le5Var.j = T02;
            wb wbVar = le5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.s2.setColor(T02);
        this.t1.setColor(T02);
        this.u1.invalidate();
        ge5 ge5Var = this.F1;
        ge5Var.setGlowColor(T02);
        byte b = this.v3;
        if (b == 3 || c1(b)) {
            this.r1.invalidate();
        }
        View view = this.v4;
        if (view != null) {
            int i5 = this.K3;
            int[] iArr = this.y4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.x4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.x4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.w4.setBackgroundColor(iArr[0]);
        }
        int T03 = bm.T0(f, 1.0f, nwb.x0(null, nwb.sh, false), nwb.x0(null, nwb.th, false));
        this.p1.a(T03, T03);
        int T04 = bm.T0(f, 1.0f, nwb.x0(null, nwb.ah, false), nwb.x0(null, nwb.dh, false));
        int T05 = bm.T0(f, 1.0f, nwb.x0(null, nwb.bh, false), nwb.x0(null, nwb.gh, false));
        int w0 = nwb.w0(nwb.Di, this.H0);
        int childCount = ge5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = ge5Var.getChildAt(i6);
            if (childAt instanceof gh5) {
                gh5 gh5Var = (gh5) childAt;
                if (b1()) {
                    gh5Var.a(w0, w0);
                } else {
                    gh5Var.a(T05, T04);
                }
            } else {
                boolean z = childAt instanceof mh5;
                rd5 rd5Var = this.D1;
                if (z) {
                    mh5 mh5Var = (mh5) childAt;
                    if (rd5Var.getTag() != null) {
                        i2 = nwb.gh;
                    } else {
                        i2 = nwb.bh;
                    }
                    mh5Var.f(i2, T05);
                } else if (childAt instanceof ff5) {
                    ff5 ff5Var = (ff5) childAt;
                    if (rd5Var.getTag() != null) {
                        i = nwb.gh;
                    } else {
                        i = nwb.bh;
                    }
                    ff5Var.a(i, T05);
                }
            }
        }
        this.b.invalidate();
        ge5Var.invalidate();
        this.c.invalidate();
    }

    public final void q1(boolean z) {
        if (this.P2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        ue2 ue2Var = this.P2;
        togglegroupcallsettings.call = ue2Var.h(ue2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.i5 = Boolean.valueOf(z);
        y1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
        dr3 dr3Var = Utilities.d;
        Objects.requireNonNull(dr3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new og2(dr3Var, (byte) 0), new ub5(this, (byte) 0));
    }

    public final void r1(float f) {
        ge5 ge5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        ig9 L;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        ue2 ue2Var = this.P2;
        if (ue2Var != null && (ge5Var = this.F1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) ue2Var.d.f(pa7.C1(this.q2))) != null) {
            tc5 tc5Var = this.P3;
            if (!tc5Var.b) {
                if (this.h2) {
                    arrayList = this.t2;
                } else {
                    arrayList = this.P2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (L = ge5Var.L(indexOf + this.E1.d)) != null) {
                    View view = L.a;
                    if (view instanceof mh5) {
                        ((mh5) view).setAmplitude(f * 15.0f);
                        if (view == this.I4 && !this.Z3) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    pc5 pc5Var = this.a4;
                    if (i >= pc5Var.getChildCount()) {
                        break;
                    }
                    cf5 cf5Var = (cf5) pc5Var.getChildAt(i);
                    if (pa7.C1(cf5Var.getParticipant().peer) == pa7.C1(groupCallParticipant.peer)) {
                        cf5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            tc5Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    public final void s1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.R4 = i;
        this.S4 = i2;
        this.T4 = i3;
        this.U4 = i4;
        this.V4 = i5;
        this.W4 = i6;
        this.X4 = i7;
        this.Y4 = i8;
        this.Z4 = i9;
        this.a5 = i10;
        this.b5 = i11;
        this.c5 = i12;
        this.d5 = i13;
        this.e5 = i14;
        this.f5 = i15;
        this.g5 = i16;
    }

    @Override
    public final void show() {
        super.show();
        B1();
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 2) {
            J0();
            H0();
            I0();
            float f3 = 1.0f - this.k5.e;
            gc5 gc5Var = this.k1;
            gc5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            gc5Var.invalidate();
        }
        if (i == 3) {
            K0();
            J0();
            L0();
            G0();
            this.b.invalidate();
        }
        if (i == 4) {
            J0();
            this.v1.invalidate();
            this.w1.invalidate();
        }
        if (i == 5) {
            J0();
            this.b.invalidate();
        }
    }

    public final void t1(float f) {
        ge5 ge5Var;
        int M;
        int i;
        float f2;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) ge5Var.getLayoutParams()).topMargin));
        float M2 = f - bm.M(74.0f);
        int i2 = ((this.r0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.r0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        tc5 tc5Var = this.P3;
        nc5 nc5Var = this.U2;
        kc5 kc5Var = this.T2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.r0) / (a.getCurrentActionBarHeight() + ((M - this.r0) - bm.M(14.0f))));
            if (bm.R1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (bm.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float h = nq1.h(min, 0.1f, 1.2f, 1.0f);
            kc5Var.setScaleX(Math.max(0.9f, h));
            kc5Var.setScaleY(Math.max(0.9f, h));
            float f3 = 1.0f - (min * 1.2f);
            kc5Var.setAlpha((1.0f - tc5Var.c) * Math.max(0.0f, f3));
            nc5Var.setScaleX(Math.max(0.9f, h));
            nc5Var.setScaleY(Math.max(0.9f, h));
            nc5Var.setAlpha((1.0f - tc5Var.c) * Math.max(0.0f, f3));
        } else {
            kc5Var.setScaleX(1.0f);
            kc5Var.setScaleY(1.0f);
            kc5Var.setAlpha(1.0f - tc5Var.c);
            nc5Var.setScaleX(1.0f);
            nc5Var.setScaleY(1.0f);
            nc5Var.setAlpha(1.0f - tc5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        md5 md5Var = this.G1;
        if (md5Var != null) {
            md5Var.setTranslationY(Math.max(bm.M(4.0f), (f - bm.M(44.0f)) - f4));
        }
        this.b.invalidate();
        J1();
    }

    public final boolean v1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.v1(android.view.View):boolean");
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            zl5 zl5Var = new zl5(8, null, getContext(), true);
            this.b2 = zl5Var;
            zl5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, k1f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = we2.W(this.O2);
            zl5 zl5Var2 = this.b2;
            if (W) {
                zl5Var2.setText(kh6.M0(2131743050, null));
            } else {
                zl5Var2.setText(kh6.M0(2131742932, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-bm.m);
        this.b2.c(view);
    }

    public final void x1() {
        ue2 ue2Var = this.P2;
        if (ue2Var != null && ue2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            ue2 ue2Var2 = this.P2;
            togglegroupcallsettings.call = ue2Var2.h(ue2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.P2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.j1.a);
            dr3 dr3Var = Utilities.d;
            Objects.requireNonNull(dr3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new og2(dr3Var, (byte) 0), new ub5(this, (byte) 1));
        }
    }

    public final void y0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.y0(boolean):void");
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        ue2 ue2Var = this.P2;
        bvc bvcVar = this.q1;
        bvc bvcVar2 = this.m1;
        bvc bvcVar3 = this.o1;
        bvc bvcVar4 = this.l1;
        bvc bvcVar5 = this.n1;
        bvc bvcVar6 = this.p1;
        bvc bvcVar7 = this.r1;
        boolean z11 = true;
        gc5 gc5Var = this.k1;
        boolean z12 = false;
        if (ue2Var != null && !ue2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(pa7.C1(this.q2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.i5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                TLRPC.GroupCall groupCall = this.P2.b;
                if (groupCall != null && groupCall.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.P2.c()) || z4) {
                z8 = true;
                z7 = false;
            } else {
                z7 = true;
                z8 = false;
            }
            if (z4) {
                z10 = true;
                z9 = false;
            } else {
                z9 = !z5;
                z10 = false;
            }
            if (q5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            gc5Var.c(bvcVar7, true, z);
            gc5Var.c(bvcVar6, true, z);
            gc5Var.c(bvcVar5, z8, z);
            gc5Var.c(bvcVar4, z12, z);
            gc5Var.c(bvcVar3, z7, z);
            gc5Var.c(bvcVar2, z9, z);
            gc5Var.c(bvcVar, z6, z);
            return;
        }
        if (this.K2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        gc5Var.c(bvcVar7, z2, z);
        if (this.K2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        gc5Var.c(bvcVar6, z3, z);
        if (this.K2 <= 0.1f) {
            z11 = false;
        }
        gc5Var.c(bvcVar3, z11, z);
        gc5Var.c(bvcVar5, false, z);
        gc5Var.c(bvcVar4, false, z);
        gc5Var.c(bvcVar2, false, z);
        gc5Var.c(bvcVar, false, z);
    }

    public final void z0(ef5 ef5Var, boolean z) {
        if (!this.I) {
            if (z) {
                if (ef5Var.getRenderer() == null) {
                    ef5Var.setRenderer(yf5.c(this.N3, this.P3, ef5Var, null, null, ef5Var.getParticipant(), this.P2, this));
                }
            } else if (ef5Var.getRenderer() != null) {
                ef5Var.getRenderer().setPrimaryView(null);
                ef5Var.setRenderer(null);
            }
        }
    }

    public final void z1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject M0;
        ue2 ue2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        ue2 ue2Var2 = this.P2;
        t7 t7Var = this.X2;
        t7 t7Var2 = this.Z2;
        if (ue2Var2 == null || ue2Var2.k()) {
            this.Y2.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.P2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.a2) {
            return;
        }
        k5 k5Var = this.j1;
        TLRPC.Chat M02 = xi7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M02 != null) {
            this.O2 = M02;
        }
        boolean y = we2.y(3, this.O2);
        c8 c8Var = this.a3;
        if (!y && (((we2.T(this.O2) && ((chat2 = this.O2) == null || !chat2.megagroup)) || (!we2.t0(this.O2) && !we2.y(3, this.O2))) && (!we2.T(this.O2) || (chat = this.O2) == null || chat.megagroup || !we2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        ue2 ue2Var3 = this.P2;
        c8 c8Var2 = this.p3;
        c8 c8Var3 = this.o3;
        if (ue2Var3 != null && (groupCall2 = ue2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            c8Var3.setVisibility(i5);
            if (this.P2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            c8Var2.setVisibility(i6);
        } else {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(pa7.C1(this.q2));
        ue2 ue2Var4 = this.P2;
        c8 c8Var4 = this.d3;
        if (ue2Var4 != null && !ue2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (bna.D0) {
            i = 2131232271;
        } else {
            i = 2131232270;
        }
        c8Var4.setIcon(i);
        if (bna.D0) {
            i2 = 2131742865;
        } else {
            i2 = 2131742866;
        }
        c8Var4.setSubtext(kh6.M0(i2, null));
        ue2 ue2Var5 = this.P2;
        if (ue2Var5 != null && !ue2Var5.k() && DictationAsr.N()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.e3;
        c8Var5.setVisibility(i3);
        boolean a = ne6.a();
        this.f3.a(a, false);
        if (a) {
            i4 = 2131744900;
        } else {
            i4 = 2131744901;
        }
        c8Var5.setSubtext(kh6.M0(i4, null));
        B1();
        boolean B0 = B0();
        c8 c8Var6 = this.n3;
        c8 c8Var7 = this.b3;
        c8 c8Var8 = this.j3;
        c8 c8Var9 = this.k3;
        if (B0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (d1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.P2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (b1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (this.P2.c() && !this.P2.k()) {
                c8Var9.setVisibility(0);
            } else {
                c8Var9.setVisibility(8);
            }
            t7Var2.setVisibility(8);
            boolean z4 = this.P2.w;
            te5 te5Var = this.S2;
            te5Var.f = z4;
            te5Var.d = 1.0f;
            te5Var.invalidateSelf();
            boolean z5 = this.P2.w;
            lb5 lb5Var = this.t3;
            if (z5) {
                if (lb5Var == null) {
                    lb5 lb5Var2 = new lb5(this, (byte) 6);
                    this.t3 = lb5Var2;
                    bm.g3(lb5Var2, 1000L);
                }
                c8Var8.setText(kh6.M0(2131742908, null));
            } else {
                if (lb5Var != null) {
                    bm.r(lb5Var);
                    this.t3 = null;
                }
                c8Var8.setText(kh6.M0(2131742933, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(kh6.M0(2131743019, null), 2131232363, null);
            } else {
                c8Var9.k(kh6.M0(2131743021, null), 2131232362, null);
            }
            D1();
        } else {
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !B0()) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && ((this.P2.c() || z2) && !this.P2.k())) {
                if (z2) {
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(kh6.M0(2131743019, null), 2131232363, null);
                    c8Var9.setContentDescription(kh6.M0(2131743019, null));
                } else {
                    c8Var9.k(kh6.M0(2131743021, null), 2131232362, null);
                    c8Var9.setContentDescription(kh6.M0(2131743021, null));
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                }
            } else {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.i3;
        if (B02 && this.P2.b.can_change_join_muted && !b1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (b1() && ((ue2Var = this.P2) == null || (groupCall = ue2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        t7Var.Q(4, z3);
        this.c3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.r3;
        if (visibility != 0 && c8Var10.getVisibility() != 0 && c8Var.getVisibility() != 0 && c8Var9.getVisibility() != 0 && c8Var8.getVisibility() != 0 && c8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.Z1;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.Q2) && !d1() && this.q2 != null) {
            l5Var.setVisibility(0);
            long C1 = pa7.C1(this.q2);
            boolean D = gi3.D(C1);
            int i7 = k5Var.a;
            if (D) {
                M0 = xi7.s1(i7).X1(Long.valueOf(C1));
            } else {
                M0 = xi7.s1(i7).M0(Long.valueOf(-C1));
            }
            l5Var.setObject(M0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 != null && !we2.W(chat3) && d1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != bm.M(96.0f)) {
            layoutParams.rightMargin = bm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(bm.M(48.0f) << 1);
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
