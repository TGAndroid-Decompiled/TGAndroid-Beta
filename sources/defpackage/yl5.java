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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_declineConferenceCallInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yl5 extends i01 implements f38, VoIPService.StateListener, hg4 {
    public static yl5 r5;
    public static boolean s5;
    public static boolean t5;
    public static boolean u5;
    public static boolean v5;
    public final ImageView A1;
    public final ArrayList A2;
    public final Paint A3;
    public GradientDrawable A4;
    public final ImageView B1;
    public int B2;
    public final Paint B3;
    public final int[] B4;
    public bm9 C1;
    public final vj9 C2;
    public final xl5[] C3;
    public final qj5 C4;
    public final fl5 D1;
    public final vj9 D2;
    public float D3;
    public boolean D4;
    public final kp E1;
    public boolean E2;
    public xl5 E3;
    public boolean E4;
    public final mj5 F1;
    public final hn0 F2;
    public xl5 F3;
    public RenderNode F4;
    public final rk5 G1;
    public final hn0 G2;
    public long G3;
    public float G4;
    public final tl5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final hl5 I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final mk5 J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final hk5 K4;
    public final kk5 L1;
    public final Matrix L2;
    public int L3;
    public mo5 L4;
    public final p5b M1;
    public final Paint M2;
    public float M3;
    public fm5 M4;
    public final gl5 N1;
    public float N2;
    public int N3;
    public ym5 N4;
    public final p5b O1;
    public float O2;
    public boolean O3;
    public dm5 O4;
    public final ol5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final lm4 Q1;
    public TLRPC.InputPeer Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public TLRPC.Chat R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public fh2 S2;
    public final tj5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final zj5 T3;
    public cl5 T4;
    public final sm5 U1;
    public final String U2;
    public final nk5 U3;
    public int U4;
    public final int V1;
    public final ul5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final kj5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final nj5 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public m06 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public jl5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final l5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final pj5 d4;
    public int d5;
    public xs5 e2;
    public final c8 e3;
    public final uo9 e4;
    public int e5;
    public xs5 f2;
    public final c8 f3;
    public final fo5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final em5 g4;
    public int g5;
    public ml5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final cm6 i3;
    public final jh1 i4;
    public int i5;
    public zk5 j2;
    public final em6 j3;
    public boolean j4;
    public int j5;
    public final vj5 k1;
    public boolean k2;
    public final am6 k3;
    public final ArrayList k4;
    public final dl5 k5;
    public final aj5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final k5 m1;
    public boolean m2;
    public final c8 m3;
    public final ni5 m4;
    public Integer m5;
    public final gj5 n1;
    public boolean n2;
    public final c8 n3;
    public final lj5 n4;
    public final fp0 n5;
    public final u9d o1;
    public final RectF o2;
    public final c8 o3;
    public final xs3 o4;
    public final fp0 o5;
    public final u9d p1;
    public boolean p2;
    public final c8 p3;
    public final ni5 p4;
    public final ig4 p5;
    public final u9d q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final fp0 q5;
    public final u9d r1;
    public float r2;
    public final c8 r3;
    public final xj5 r4;
    public final u9d s1;
    public pk5 s2;
    public final c8 s3;
    public final uj5 s4;
    public final u9d t1;
    public TLRPC.Peer t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final u9d u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final hj5 v1;
    public final Paint v2;
    public final zqd v3;
    public final vj9 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ni5 w3;
    public byte w4;
    public final gk5 x1;
    public final ArrayList x2;
    public dq5 x3;
    public boolean x4;
    public final fk5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final dk5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public yl5(final LaunchActivity launchActivity, k5 k5Var, fh2 fh2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        super((h8c) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        final yl5 yl5Var;
        TLRPC.Chat chat2;
        ConferenceCall conferenceCall;
        this.w1 = new Paint(1);
        this.b2 = new UndoView[2];
        this.i2 = new ArrayList();
        this.o2 = new RectF();
        this.v2 = new Paint(1);
        this.w2 = new ArrayList();
        this.x2 = new ArrayList();
        this.y2 = new ArrayList();
        this.z2 = new ArrayList();
        this.A2 = new ArrayList();
        this.v3 = new zqd(new ni5(this, (byte) 4));
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new xl5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new jh1();
        this.k4 = new ArrayList();
        this.m4 = new ni5(this, (byte) 0);
        this.n4 = new lj5(this);
        this.o4 = new xs3((byte) 12);
        this.p4 = new ni5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        this.k5 = new dl5(this);
        m93 m93Var = m93.f;
        this.n5 = new fp0(2, this, m93Var, 350L);
        this.o5 = new fp0(3, this, m93Var, 220L, true);
        this.p5 = new ig4(4, this, m93Var, 350L);
        this.q5 = new fp0(5, this, m93Var, 350L);
        cn.T(getWindow());
        this.T0 = true;
        this.m1 = k5Var;
        this.S2 = fh2Var;
        this.Q2 = inputPeer;
        this.R2 = chat;
        this.U2 = str;
        this.a = k5Var.a;
        this.T2 = z;
        this.K0 = new bb3();
        this.R0 = true;
        this.S0 = true;
        this.V1 = pq7.v1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new wj5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new hk5(this);
        setOnDismissListener(new si5(this, (byte) 0));
        this.r0 = (byte) 75;
        tl5 tl5Var = new tl5(this, launchActivity);
        this.H1 = tl5Var;
        xl2 xl2Var = new xl2(true);
        int i2 = l8c.Zg;
        xl2Var.b(l8c.t0(i2));
        xl2Var.d();
        rk5 rk5Var = new rk5(this, launchActivity, xl2Var);
        this.G1 = rk5Var;
        rk5Var.setSubtitle("");
        rk5Var.getSubtitleTextView().setVisibility(0);
        rk5Var.v();
        rk5Var.getAdditionalSubtitleTextView().setPadding(cn.M(24.0f), 0, 0, 0);
        cn.U3(1.0f, rk5Var.getAdditionalSubtitleTextView(), this.l4, false);
        rk5Var.getAdditionalSubtitleTextView().setTextColor(l8c.t0(i2));
        int i3 = l8c.Ug;
        n9c.l(rk5Var, 6, i3, null);
        rk5Var.setBackButtonImage(2131231249);
        rk5Var.setOccupyStatusBar(false);
        rk5Var.setAllowOverlayTitle(false);
        int i4 = l8c.Qg;
        n9c.l(rk5Var, 1, i4, null);
        n9c.l(rk5Var, 3, l8c.t8, null);
        n9c.c(rk5Var, i4);
        n9c.l(rk5Var, 6, i3, null);
        rk5Var.setActionBarMenuOnItemClick(new al5(this, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            this.t2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                this.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                this.t2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                this.t2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new oi5(this, (byte) 2);
        k5Var.c().b(this, j38.x2);
        k5Var.c().b(this, j38.O0);
        k5Var.c().b(this, j38.V);
        k5Var.c().b(this, j38.w1);
        k5Var.c().b(this, j38.C2);
        k5Var.c().b(this, j38.G0);
        k5Var.c().b(this, j38.l0);
        k5Var.c().b(this, 2);
        k5Var.c().b(this, j38.A2);
        k5Var.c().b(this, j38.z2);
        k5Var.c().b(this, j38.Y3);
        j38.e().b(this, j38.W4);
        j38.e().b(this, j38.E2);
        this.X1 = launchActivity.getResources().getDrawable(2131232760).mutate();
        vj9 vj9Var = new vj9(2131624360, cn.M(46.0f), cn.M(46.0f), true, null);
        this.C2 = vj9Var;
        this.D2 = new vj9(2131624061, cn.M(46.0f), cn.M(46.0f), true, null);
        fl5 fl5Var = new fl5(this, launchActivity);
        this.D1 = fl5Var;
        this.b = fl5Var;
        fl5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (inputPeer != null) {
            p5b p5bVar = new p5b(launchActivity);
            this.M1 = p5bVar;
            p5bVar.setGravity(17);
            p5bVar.setTextColor(-1);
            p5bVar.setTypeface(cn.o());
            p5bVar.setTextSize(18);
            p5bVar.k(xo6.L0(2131742877));
            this.b.addView(p5bVar, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            gl5 gl5Var = new gl5(this, launchActivity);
            this.N1 = gl5Var;
            gl5Var.setGravity(17);
            gl5Var.setTextColor(-1);
            gl5Var.setTypeface(cn.o());
            gl5Var.setTextSize(60);
            this.b.addView(gl5Var, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            p5b p5bVar2 = new p5b(launchActivity);
            this.O1 = p5bVar2;
            p5bVar2.setGravity(17);
            p5bVar2.setTextColor(-1);
            p5bVar2.setTypeface(cn.o());
            p5bVar2.setTextSize(18);
            this.b.addView(p5bVar2, mgf.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        hl5 hl5Var = new hl5(this, launchActivity);
        this.I1 = hl5Var;
        hl5Var.setClipToPadding(false);
        hl5Var.setClipChildren(false);
        ol5 ol5Var = new ol5(this);
        this.P1 = ol5Var;
        ol5Var.o = m93Var;
        ol5Var.d = (short) 350;
        ol5Var.c = (short) 350;
        ol5Var.e = (short) 350;
        ol5Var.C = false;
        hl5Var.setItemAnimator(ol5Var);
        hl5Var.setOnScrollListener(new il5(this));
        hl5Var.setVerticalScrollBarEnabled(false);
        getContext();
        lm4 lm4Var = new lm4(t5 ? 6 : 2, hl5Var);
        this.Q1 = lm4Var;
        hl5Var.setLayoutManager(lm4Var);
        aj5 aj5Var = new aj5(this);
        this.l1 = aj5Var;
        lm4Var.O = aj5Var;
        hl5Var.i(new bj5(this));
        lm4Var.W = false;
        this.b.addView(hl5Var, mgf.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        hl5Var.setAdapter(tl5Var);
        hl5Var.setTopBottomSelectorRadius(13);
        n9c.I(l8c.Ng, hl5Var);
        hl5Var.setOnItemClickListener(new ez2(this, launchActivity, fh2Var, (byte) 13));
        hl5Var.setOnItemLongClickListener(new oi5(this, (byte) 3));
        uo9 uo9Var = new uo9(launchActivity);
        this.e4 = uo9Var;
        this.b.addView(uo9Var, mgf.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        fo5 fo5Var = new fo5(fh2Var, this.a, this);
        this.f4 = fo5Var;
        uo9Var.setAdapter(fo5Var);
        ai5 ai5Var = new ai5(6, false);
        uo9Var.setLayoutManager(ai5Var);
        ai5Var.O = new dj5(this);
        uo9Var.setOnItemClickListener(new io9(this) {
            public final yl5 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i6, View view) {
                byte b = r2;
                yl5 yl5Var2 = this.b;
                switch (b) {
                    case 0:
                        dm5 dm5Var = (dm5) view;
                        if (dm5Var.getVideoParticipant() == null) {
                            yl5Var2.R0(new gh2(dm5Var.getParticipant(), false));
                            return;
                        } else {
                            yl5Var2.R0(dm5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        fm5 fm5Var = (fm5) view;
                        if (fm5Var.getParticipant() != null) {
                            yl5Var2.R0(fm5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        th3 th3Var = new th3();
        th3Var.C = false;
        th3Var.o = m93Var;
        th3Var.d = (short) 350;
        th3Var.c = (short) 350;
        th3Var.e = (short) 350;
        uo9Var.setItemAnimator(new ej5(this));
        uo9Var.setOnScrollListener(new fj5(this));
        fo5Var.H(uo9Var, false, false);
        uo9Var.setVisibility(8);
        gj5 gj5Var = new gj5(this, launchActivity);
        this.n1 = gj5Var;
        int t0 = l8c.t0(l8c.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, cn.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        hn0 hn0Var = new hn0(9);
        this.F2 = hn0Var;
        hn0 hn0Var2 = new hn0(12);
        this.G2 = hn0Var2;
        hn0Var.a = cn.M(62.0f) * 0.45454547f;
        hn0Var.b = cn.M(72.0f) * 0.45454547f;
        hn0Var.b();
        hn0Var2.a = cn.M(65.0f) * 0.45454547f;
        hn0Var2.b = cn.M(75.0f) * 0.45454547f;
        hn0Var2.b();
        int i6 = l8c.rh;
        hn0Var.d.setColor(or2.p(l8c.t0(i6), 38));
        hn0Var2.d.setColor(or2.p(l8c.t0(i6), 76));
        u9d u9dVar = new u9d(launchActivity, 50.0f);
        this.r1 = u9dVar;
        u9dVar.setCheckable(true);
        u9dVar.setTextSize(12);
        gj5Var.a(u9dVar);
        u9dVar.setOnClickListener(new li5(this, (byte) 6));
        u9d u9dVar2 = new u9d(launchActivity, 50.0f);
        this.q1 = u9dVar2;
        u9dVar2.setCheckable(true);
        u9dVar2.setTextSize(12);
        u9dVar2.d(false, false);
        u9dVar2.setCrossOffset(-cn.O(3.5f));
        u9dVar2.c(2131230930, -1, 0, 1.0f, true, xo6.L0(2131742931), false, false);
        u9d u9dVar3 = new u9d(launchActivity, 50.0f);
        this.o1 = u9dVar3;
        u9dVar3.setCheckable(true);
        u9dVar3.setTextSize(12);
        u9dVar3.d(false, false);
        ?? imageView = new ImageView(launchActivity);
        u9dVar3.addView((View) imageView, mgf.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        vj9 vj9Var2 = new vj9(2131623962, cn.M(24.0f), cn.M(24.0f), true, null);
        this.v4 = vj9Var2;
        imageView.setAnimation(vj9Var2);
        u9dVar3.setOnClickListener(new li5(this, (byte) 9));
        gj5Var.a(u9dVar3);
        u9d u9dVar4 = new u9d(launchActivity, 50.0f);
        this.p1 = u9dVar4;
        u9dVar4.setCheckable(true);
        u9dVar4.setTextSize(12);
        u9dVar4.d(false, false);
        ImageView imageView2 = new ImageView(launchActivity);
        this.T1 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = 2131231177;
        imageView2.setImageResource(2131231177);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView2.setScaleX(1.11f);
        imageView2.setScaleY(1.11f);
        u9dVar4.addView(imageView2, mgf.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        u9dVar4.setOnClickListener(new li5(this, (byte) 10));
        gj5Var.a(u9dVar4);
        gj5Var.a(u9dVar2);
        u9d u9dVar5 = new u9d(launchActivity, 50.0f);
        this.s1 = u9dVar5;
        u9dVar5.setTextSize(12);
        u9dVar5.c(2131230922, -1, l8c.t0(l8c.mh), 0.3f, false, xo6.L0(2131742806), false, false);
        u9dVar5.setOnClickListener(new View.OnClickListener(this) {
            public final yl5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                boolean z2 = true;
                LaunchActivity launchActivity3 = launchActivity;
                yl5 yl5Var2 = this.b;
                switch (b) {
                    case 0:
                        LaunchActivity launchActivity4 = yl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            yl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                yl5Var2.b2[0].d(1, false);
                                if (yl5Var2.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z2 = false;
                                    }
                                    pk5 pk5Var = new pk5(yl5Var2, launchActivity3, z2);
                                    yl5Var2.s2 = pk5Var;
                                    pk5Var.setBottomPadding(yl5Var2.b.getPaddingBottom());
                                    yl5Var2.c.addView(yl5Var2.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            yl5Var2.H1(true, false);
                            yl5Var2.G1(false);
                            yl5Var2.S2.B();
                            yl5Var2.z0(true);
                            yl5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        tj5 tj5Var = yl5Var2.S3;
                        z04 z04Var = tj5Var.l0;
                        if (tj5Var.k0) {
                            cn.r(z04Var);
                        }
                        cn.h3(z04Var, 3000L);
                        tj5Var.k0 = true;
                        fh2 fh2Var2 = yl5Var2.S2;
                        if (fh2Var2 != null && !fh2Var2.k()) {
                            yl5Var2.A1();
                            yl5.h1(launchActivity3, new ni5(yl5Var2, (byte) 5), false, false);
                            return;
                        }
                        yl5Var2.dismiss();
                        return;
                }
            }
        });
        u9d u9dVar6 = new u9d(launchActivity, 50.0f);
        this.t1 = u9dVar6;
        u9dVar6.setCheckable(true);
        u9dVar6.b(true, false);
        u9dVar6.setTextSize(12);
        u9dVar6.c(2131231193, -1, 0, 1.0f, true, xo6.L0(2131742736), false, false);
        hj5 hj5Var = new hj5(this, launchActivity);
        this.v1 = hj5Var;
        hj5Var.setAnimation(vj9Var);
        hj5Var.setScaleType(ImageView.ScaleType.CENTER);
        u9d u9dVar7 = new u9d(launchActivity, 50.0f);
        this.u1 = u9dVar7;
        u9dVar7.setDrawBackground(false);
        u9dVar7.setTextSize(12);
        u9dVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        u9dVar7.addView(hj5Var, mgf.e(50, 50, 49));
        gj5Var.a(u9dVar7);
        u9dVar7.setOnClickListener(new jj5(this));
        gj5Var.a(u9dVar6);
        gj5Var.a(u9dVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(cn.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(l8c.t0(l8c.xh));
        rk5Var.setAlpha(0.0f);
        rk5Var.getBackButton().setScaleX(0.9f);
        rk5Var.getBackButton().setScaleY(0.9f);
        rk5Var.getBackButton().setTranslationX(-cn.M(14.0f));
        rk5Var.getTitleTextView().setTranslationY(cn.M(23.0f));
        rk5Var.getSubtitleTextView().setTranslationY(cn.M(20.0f));
        rk5Var.getAdditionalSubtitleTextView().setTranslationY(cn.M(20.0f));
        t7 t7Var = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(xo6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new oi5(this, (byte) 5));
        int i7 = l8c.Rg;
        n9c.Q(t7Var, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var.setOnClickListener(new li5(this, (byte) 11));
        t7Var.O(l8c.t0(i), false);
        t7Var.O(l8c.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(2131232444);
        t7Var2.setContentDescription(xo6.L0(2131754803));
        n9c.Q(t7Var2, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var2.setOnClickListener(new li5(this, (byte) 12));
        t7 t7Var3 = new t7(launchActivity, (s6) null, l8c.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(2131232367);
        t7Var3.setContentDescription(xo6.L0(2131754803));
        n9c.Q(t7Var3, l8c.c0(l8c.t0(i7), 6), null, n9c.M(i7));
        t7Var3.setOnClickListener(new li5(this, (byte) 0));
        kj5 kj5Var = new kj5(this, launchActivity, launchActivity);
        this.W2 = kj5Var;
        ?? view = new View(launchActivity);
        this.F1 = view;
        view.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        nj5 nj5Var = new nj5(this, getContext());
        this.X2 = nj5Var;
        n9c.X(nj5Var, i, this.K0);
        nj5Var.setTextSize(1, 11.0f);
        nj5Var.setText(xo6.L0(2131742916));
        nj5Var.setMaxLines(1);
        nj5Var.setGravity(17);
        nj5Var.setTypeface(cn.o());
        nj5Var.setPadding(cn.M(8.0f), cn.M(0.0f), cn.M(8.0f), cn.M(0.0f));
        if (!e1()) {
            nj5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(kj5Var, mgf.l(1.0f, 0, -2));
        linearLayout.addView(nj5Var, mgf.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView((View) view, mgf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, mgf.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(rk5Var, mgf.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, mgf.o(48, 48));
        linearLayout2.addView(t7Var2, mgf.o(48, 48));
        linearLayout2.addView(t7Var, mgf.o(48, 48));
        this.b.addView(linearLayout2, mgf.e(-2, 48, 53));
        View view2 = new View(launchActivity);
        this.Y1 = view2;
        view2.setAlpha(0.0f);
        n9c.h(l8c.P5, null, view2);
        this.b.addView(view2, mgf.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new oj5(this, launchActivity);
            this.b2[i8].setAdditionalTranslationY(cn.M(10.0f));
            this.b2[i8].setTranslationZ(cn.M(5.0f));
            this.b.addView(this.b2[i8], mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        this.c2 = l5Var;
        l5Var.setTag(2131296439, 240);
        this.a3.h(l5Var, cn.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = l8c.Ng;
        n9c.Q(l5Var, l8c.W(l8c.t0(i9), 6, 6), null, n9c.M(i9));
        t7 t7Var4 = this.a3;
        c8 d = t7Var4.d(1, 0, null, xo6.L0(2131742843), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, xo6.L0(2131742796), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = l8c.fh;
        d.setCheckColor(i10);
        d.d(l8c.t0(i10), l8c.t0(i10));
        d2.setCheckColor(i10);
        d2.d(l8c.t0(i10), l8c.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(l8c.t0(l8c.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cn.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, xo6.L0(2131742841), 10, true, 2131232445);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, xo6.L0(2131742724), 11, true, 2131232276);
        this.g3 = f2;
        f2.setItemHeight(56);
        cm6 cm6Var = new cm6(am6.a());
        this.i3 = cm6Var;
        c8 f3 = this.a3.f(cm6Var, xo6.L0(2131744762), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(2131232375);
        f3.setSubtext(xo6.L0(am6.a() ? 2131744760 : 2131744761));
        f3.getRightIcon().setBackground(l8c.c0(l8c.t0(i9), 1));
        int i11 = (xo6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = xo6.a0;
        rightIcon.setLayoutParams(mgf.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view3 = new View(launchActivity);
        view3.setBackgroundColor(or2.f(0.3f, l8c.t0(l8c.Pg), -16777216));
        boolean z3 = xo6.a0;
        FrameLayout.LayoutParams d3 = mgf.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view3.setLayoutParams(d3);
        f3.addView(view3);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view4 = viewArr[i12];
            if (view4 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                layoutParams.leftMargin = xo6.a0 ? cn.M(60.0f) : 0;
                layoutParams.rightMargin = xo6.a0 ? 0 : cn.M(60.0f);
                view4.setLayoutParams(layoutParams);
            }
        }
        this.h3.getRightIcon().setContentDescription(xo6.L0(2131744733));
        this.h3.getRightIcon().setOnClickListener(new li5(this, (byte) 1));
        TextView b = this.a3.b(or2.f(0.3f, l8c.t0(l8c.Pg), -16777216));
        this.u3 = b;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, xo6.L0(hh2.W(this.R2) ? 2131742927 : 2131742826), 6, true, 2131232131);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, xo6.L0(2131742827), 7, false, 2131232291);
        this.l3 = f5;
        c8 e = this.a3.e(3, 2131232218, xo6.L0(2131742779));
        this.d3 = e;
        ul5 ul5Var = new ul5();
        this.V2 = ul5Var;
        c8 e2 = this.a3.e(9, 2131232367, xo6.L0(2131742878));
        this.n3 = e2;
        c8 f6 = this.a3.f(ul5Var, xo6.L0(2131742790), 5, true, 0);
        this.m3 = f6;
        ul5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, 2131231908, xo6.L0(2131742926));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, 2131230781, xo6.L0(2131742928));
        this.s3 = e4;
        c8 e5 = this.a3.e(4, 2131232102, xo6.L0(c1() ? 2131742821 : hh2.W(this.R2) ? 2131742923 : 2131742822));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(l8c.t0(l8c.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i13 = l8c.Qg;
        e3.d(l8c.t0(i13), l8c.t0(i13));
        e4.d(l8c.t0(i13), l8c.t0(i13));
        this.f3.d(l8c.t0(i13), l8c.t0(i13));
        this.g3.d(l8c.t0(i13), l8c.t0(i13));
        v1(this.h3, l8c.t0(i13));
        int i14 = l8c.eh;
        e5.d(l8c.t0(i14), l8c.t0(i14));
        e.d(l8c.t0(i13), l8c.t0(i13));
        f4.d(l8c.t0(i13), l8c.t0(i13));
        f5.d(l8c.t0(i13), l8c.t0(i13));
        f6.d(l8c.t0(i13), l8c.t0(i13));
        e2.d(l8c.t0(i13), l8c.t0(i13));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new ml5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new li5(this, (byte) 2));
        pj5 pj5Var = new pj5(this, launchActivity);
        this.d4 = pj5Var;
        qj5 qj5Var = new qj5(this);
        this.C4 = qj5Var;
        pj5Var.setClipToPadding(false);
        qj5Var.C = false;
        qj5Var.o = m93.f;
        qj5Var.d = (short) 350;
        qj5Var.c = (short) 350;
        qj5Var.e = (short) 350;
        pj5Var.setItemAnimator(qj5Var);
        pj5Var.setOnScrollListener(new rj5(this));
        pj5Var.setClipChildren(false);
        di6 di6Var = new di6();
        di6Var.i1(0);
        pj5Var.setLayoutManager(di6Var);
        em5 em5Var = new em5(fh2Var, this.a, this);
        this.g4 = em5Var;
        pj5Var.setAdapter(em5Var);
        em5Var.F(pj5Var, false);
        pj5Var.setOnItemClickListener(new io9(this) {
            public final yl5 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i62, View view5) {
                byte b2 = r2;
                yl5 yl5Var2 = this.b;
                switch (b2) {
                    case 0:
                        dm5 dm5Var = (dm5) view5;
                        if (dm5Var.getVideoParticipant() == null) {
                            yl5Var2.R0(new gh2(dm5Var.getParticipant(), false));
                            return;
                        } else {
                            yl5Var2.R0(dm5Var.getVideoParticipant());
                            return;
                        }
                    default:
                        fm5 fm5Var = (fm5) view5;
                        if (fm5Var.getParticipant() != null) {
                            yl5Var2.R0(fm5Var.getParticipant());
                            return;
                        }
                        return;
                }
            }
        });
        pj5Var.setOnItemLongClickListener(new oi5(this, (byte) 0));
        pj5Var.setVisibility(8);
        pj5Var.i(new Object());
        tj5 tj5Var = new tj5(this, launchActivity, this.I1, pj5Var, this.Q3, this.S2, this);
        this.S3 = tj5Var;
        tj5Var.setClipChildren(false);
        em5Var.E(this.Q3, tj5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, tj5Var);
        }
        uj5 uj5Var = new uj5(this, launchActivity);
        this.s4 = uj5Var;
        vj5 vj5Var = new vj5(this, launchActivity, this.G1, this.I1, uj5Var);
        this.k1 = vj5Var;
        vj5Var.setImagesLayerNum(Integer.MAX_VALUE);
        vj5Var.setInvalidateWithParent(true);
        uj5Var.setProfileGalleryView(vj5Var);
        xj5 xj5Var = new xj5(this, launchActivity);
        this.r4 = xj5Var;
        xj5Var.setVisibility(8);
        vj5Var.setVisibility(0);
        vj5Var.b(new yj5(this));
        zj5 zj5Var = new zj5(this, launchActivity);
        this.T3 = zj5Var;
        this.b.addView(tj5Var);
        tj5Var.addView(pj5Var, mgf.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view5 = new View(launchActivity);
        this.y4 = view5;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view5.setBackground(gradientDrawable);
        this.b.addView(view5, mgf.e(-1, 60, 83));
        View view6 = new View(launchActivity);
        this.z4 = view6;
        view6.setBackgroundColor(this.B4[0]);
        this.b.addView(view6, mgf.e(-1, 0, 83));
        sm5 sm5Var = new sm5(launchActivity);
        this.U1 = sm5Var;
        sm5Var.setDelegate(new ak5(this));
        sm5Var.setClickCellDelegate(new bk5(this));
        fh2 fh2Var2 = this.S2;
        if (fh2Var2 != null) {
            sm5Var.J0(this.m1.a, fh2Var2.h(false));
        }
        this.b.addView(sm5Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        em6 em6Var = new em6(launchActivity);
        this.j3 = em6Var;
        em6Var.setOnContentHeightChanged(new ni5(this, (byte) 1));
        this.b.addView(em6Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new am6(new ck5(this));
        kp kpVar = new kp(launchActivity, false, true, true);
        this.E1 = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, m93.h);
        kpVar.setTypeface(cn.o());
        this.b.addView(this.n1);
        dk5 dk5Var = new dk5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = dk5Var;
        dk5Var.N = true;
        dk5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        dk5Var.getEditText().setLinkTextColor(-11683585);
        dk5Var.setHint(xo6.L0(2131743374));
        dk5Var.getEditText().addTextChangedListener(new ek5(this));
        dk5Var.v();
        fk5 fk5Var = new fk5(this, launchActivity);
        this.y1 = fk5Var;
        this.b.addView(fk5Var, mgf.c(-1.0f, -1));
        ?? frameLayout = new FrameLayout(launchActivity);
        this.x1 = frameLayout;
        frameLayout.addView(dk5Var, mgf.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        frameLayout.addView(kpVar, mgf.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        kpVar.setTranslationY(-cn.M(20.0f));
        this.b.addView((View) frameLayout, mgf.e(-1, -2, 80));
        ImageView imageView3 = new ImageView(launchActivity);
        this.B1 = imageView3;
        int i15 = l8c.c6;
        n9c.R(imageView3, l8c.d0(P(i15), 1, -1), null, n9c.M(i15), this.K0);
        int i16 = l8c.Z6;
        h8c h8cVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView3, i16, h8cVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131230875);
        imageView3.setOnClickListener(new li5(this, (byte) 3));
        ImageView imageView4 = new ImageView(launchActivity);
        this.A1 = imageView4;
        n9c.R(imageView4, l8c.d0(P(i15), 1, -1), null, n9c.M(i15), this.K0);
        n9c.s(imageView4, l8c.p6, this.K0, mode);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(2131231469);
        imageView4.setOnClickListener(new li5(this, (byte) 4));
        frameLayout.addView(imageView3, mgf.e(48, 48, 85));
        frameLayout.addView(imageView4, mgf.e(48, 48, 85));
        this.b.addView(zj5Var);
        xj5Var.addView(vj5Var, mgf.c(-1.0f, -1));
        xj5Var.addView(uj5Var, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(xj5Var, mgf.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        z0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (hh2.T(this.R2) && (chat2 = this.R2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, mgf.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            h68 h68Var = new h68(launchActivity);
            h68Var.setTextColor(-1);
            h68Var.setSelectorColor(-9598483);
            h68Var.setTextOffset(cn.M(10.0f));
            h68Var.setItemCount(5);
            ?? h68Var2 = new h68(launchActivity);
            h68Var2.setItemCount(5);
            h68Var2.setTextColor(-1);
            h68Var2.setSelectorColor(-9598483);
            h68Var2.setTextOffset(-cn.M(10.0f));
            ?? h68Var3 = new h68(launchActivity);
            h68Var3.setItemCount(5);
            h68Var3.setTextColor(-1);
            h68Var3.setSelectorColor(-9598483);
            h68Var3.setTextOffset(-cn.M(34.0f));
            kk5 kk5Var = new kk5(launchActivity);
            this.L1 = kk5Var;
            kk5Var.setLines(1);
            kk5Var.setSingleLine(true);
            kk5Var.setEllipsize(TextUtils.TruncateAt.END);
            kk5Var.setGravity(17);
            kk5Var.setTextColor(-1);
            kk5Var.setTypeface(cn.o());
            kk5Var.setTextSize(1, 14.0f);
            this.b.addView(kk5Var, mgf.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            kk5Var.setOnClickListener(new pi5(this, h68Var, h68Var2, h68Var3, chat, k5Var, inputPeer2, (byte) 0));
            mk5 mk5Var = new mk5(launchActivity2, h68Var, h68Var2, h68Var3);
            this.J1 = mk5Var;
            mk5Var.setWeightSum(1.0f);
            mk5Var.setOrientation(0);
            this.b.addView(mk5Var, mgf.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            mk5Var.addView(h68Var, mgf.l(0.5f, 0, 270));
            h68Var.setMinValue(0);
            h68Var.setMaxValue(365);
            h68Var.setWrapSelectorWheel(false);
            h68Var.setFormatter(new pp0(currentTimeMillis, calendar, i17, (byte) 1));
            ov ovVar = new ov(this, h68Var, (Object) h68Var2, (Object) h68Var3, (byte) 12);
            yl5Var = this;
            h68Var.setOnValueChangedListener(ovVar);
            h68Var2.setMinValue(0);
            h68Var2.setMaxValue(23);
            mk5Var.addView((View) h68Var2, mgf.l(0.2f, 0, 270));
            h68Var2.setFormatter(new ff5((byte) 4));
            h68Var2.setOnValueChangedListener(ovVar);
            h68Var3.setMinValue(0);
            h68Var3.setMaxValue(59);
            h68Var3.setValue(0);
            h68Var3.setFormatter(new ff5((byte) 5));
            mk5Var.addView((View) h68Var3, mgf.l(0.3f, 0, 270));
            h68Var3.setOnValueChangedListener(ovVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            h68Var.setValue(i18 != i19 ? 1 : 0);
            h68Var3.setValue(i20);
            h68Var2.setValue(i21);
            el.g(kk5Var, textView, 0L, 604800L, 2, h68Var, h68Var2, h68Var3);
        } else {
            launchActivity2 = launchActivity;
            yl5Var = this;
        }
        nk5 nk5Var = new nk5(yl5Var, (ViewGroup) yl5Var.getWindow().getDecorView(), yl5Var.b);
        yl5Var.U3 = nk5Var;
        nk5Var.E = new ok5(yl5Var);
        vj5Var.setPinchToZoomHelper(nk5Var);
        yl5Var.q1.setOnClickListener(new View.OnClickListener(yl5Var) {
            public final yl5 b;

            {
                this.b = yl5Var;
            }

            @Override
            public final void onClick(View view7) {
                byte b2 = r3;
                boolean z22 = true;
                LaunchActivity launchActivity3 = launchActivity2;
                yl5 yl5Var2 = this.b;
                switch (b2) {
                    case 0:
                        LaunchActivity launchActivity4 = yl5Var2.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            yl5Var2.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, 104);
                            return;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) != 2) {
                                yl5Var2.b2[0].d(1, false);
                                if (yl5Var2.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    if (VoIPService.getSharedInstance().getVideoState(true) == 2) {
                                        z22 = false;
                                    }
                                    pk5 pk5Var = new pk5(yl5Var2, launchActivity3, z22);
                                    yl5Var2.s2 = pk5Var;
                                    pk5Var.setBottomPadding(yl5Var2.b.getPaddingBottom());
                                    yl5Var2.c.addView(yl5Var2.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            VoIPService.getSharedInstance().setVideoState(false, 0);
                            yl5Var2.H1(true, false);
                            yl5Var2.G1(false);
                            yl5Var2.S2.B();
                            yl5Var2.z0(true);
                            yl5Var2.n1.requestLayout();
                            return;
                        } else {
                            return;
                        }
                    default:
                        tj5 tj5Var2 = yl5Var2.S3;
                        z04 z04Var = tj5Var2.l0;
                        if (tj5Var2.k0) {
                            cn.r(z04Var);
                        }
                        cn.h3(z04Var, 3000L);
                        tj5Var2.k0 = true;
                        fh2 fh2Var22 = yl5Var2.S2;
                        if (fh2Var22 != null && !fh2Var22.k()) {
                            yl5Var2.A1();
                            yl5.h1(launchActivity3, new ni5(yl5Var2, (byte) 5), false, false);
                            return;
                        }
                        yl5Var2.dismiss();
                        return;
                }
            }
        });
        yl5Var.F1(false);
        yl5Var.A1();
        yl5Var.G1(false);
        yl5Var.H1(false, false);
        yl5Var.q1(0.0f);
        yl5Var.I1();
        yl5Var.b.addView(new FrameLayout(launchActivity2), mgf.e(-1, 200, 87));
        yl5Var.t1.setOnClickListener(new li5(yl5Var, (byte) 5));
        yl5Var.F0();
        anf.a(yl5Var.q1);
        anf.a(yl5Var.r1);
        anf.a(yl5Var.o1);
        anf.a(yl5Var.p1);
        anf.a(yl5Var.u1);
        anf.a(yl5Var.s1);
        anf.a(yl5Var.t1);
        ViewGroup viewGroup2 = yl5Var.b;
        oi5 oi5Var = new oi5(yl5Var, (byte) 1);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(viewGroup2, oi5Var);
    }

    public static void O0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        yl5 yl5Var;
        TLRPC.GroupCall groupCall;
        fh2 fh2Var;
        if (r5 == null && f9a.T0 == null) {
            if (inputPeer == null) {
                if (VoIPService.getSharedInstance() != null && (fh2Var = VoIPService.getSharedInstance().groupCall) != null) {
                    TLRPC.GroupCall groupCall2 = fh2Var.b;
                    if (groupCall2 != null && groupCall2.rtmp_stream && !fh2Var.k()) {
                        if (f9a.T0 == null && launchActivity != null) {
                            f9a f9aVar = new f9a(launchActivity, k5Var, fh2Var, pq7.v1(k5Var.a).N0(Long.valueOf(fh2Var.c)));
                            f9a.T0 = f9aVar;
                            f9aVar.show();
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat N0 = pq7.v1(k5Var.a).N0(Long.valueOf(fh2Var.c));
                    fh2Var.b(true);
                    yl5Var = new yl5(launchActivity, k5Var, fh2Var, N0, null, z, str);
                    r5 = yl5Var;
                    launchActivity2 = launchActivity;
                } else {
                    return;
                }
            } else {
                fh2 h1 = pq7.v1(k5Var.a).h1(chat.id, false, null);
                if (h1 == null || (groupCall = h1.b) == null || !groupCall.rtmp_stream || h1.k()) {
                    launchActivity2 = launchActivity;
                    yl5 yl5Var2 = new yl5(launchActivity2, k5Var, h1, chat, inputPeer, z, str);
                    r5 = yl5Var2;
                    yl5Var = yl5Var2;
                } else {
                    return;
                }
            }
            yl5Var.a2 = launchActivity2;
            cn.g3(new xs3((byte) 11));
        }
    }

    public static String S0(int i) {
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
                return xo6.M0(2131742945, null);
            } else if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return xo6.M0(2131742943, null);
            } else {
                return xo6.M0(2131742942, null);
            }
        }
        return xo6.M0(2131742941, null);
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 2) {
            if (sharedInstance != null && (str = sharedInstance.currentBluetoothDeviceName) != null) {
                return xo6.a0(null, null, 2131742939, str);
            }
            return xo6.M0(2131742940, null);
        } else if (i == 1) {
            if (sharedInstance != null && sharedInstance.isHeadsetPlugged()) {
                return xo6.M0(2131742938, null);
            }
            return xo6.M0(2131742937, null);
        } else {
            return xo6.M0(2131742936, null);
        }
    }

    public static String X0() {
        String[] strArr = n44.h[(int) Math.floor(Math.random() * 8.0d)];
        return strArr[(int) Math.floor(Math.random() * strArr.length)];
    }

    public static boolean d1(int i) {
        if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
            return false;
        }
        return true;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        int M;
        int M2;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            TLRPC.Chat chat = sharedInstance.getChat();
            fh2 fh2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (!z2 && hh2.w(14, chat)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                boolean isConference = sharedInstance.isConference();
                ef efVar = alertDialog$Builder.a;
                if (isConference) {
                    efVar.V = xo6.M0(2131742910, null);
                    efVar.X = xo6.M0(2131742911, null);
                } else if (hh2.W(chat)) {
                    efVar.V = xo6.M0(2131742913, null);
                    efVar.X = xo6.M0(2131742914, null);
                } else {
                    efVar.V = xo6.M0(2131742803, null);
                    efVar.X = xo6.M0(2131742804, null);
                }
                sharedInstance.getAccount();
                jl2[] jl2VarArr = new jl2[1];
                LinearLayout j = dg9.j(context, 1);
                if (!sharedInstance.isConference() || (fh2Var != null && (groupCall = fh2Var.b) != null && groupCall.creator)) {
                    jl2 jl2Var = new jl2(context, 1);
                    jl2VarArr[0] = jl2Var;
                    jl2Var.setBackground(l8c.L0(false));
                    if (z) {
                        jl2VarArr[0].setTextColor(l8c.v0(null, l8c.d5, false));
                    } else {
                        jl2VarArr[0].setTextColor(l8c.v0(null, l8c.Qg, false));
                        CheckBoxSquare checkBoxSquare = (CheckBoxSquare) jl2VarArr[0].getCheckBoxView();
                        int i = l8c.ah;
                        int i2 = l8c.Yg;
                        int i3 = l8c.Wg;
                        checkBoxSquare.s = i;
                        checkBoxSquare.w = i2;
                        checkBoxSquare.x = i3;
                        checkBoxSquare.invalidate();
                    }
                    jl2VarArr[0].setTag(0);
                    if (sharedInstance.isConference()) {
                        jl2VarArr[0].e(xo6.M0(2131742912, null), "", false, false, false);
                    } else if (hh2.W(chat)) {
                        jl2VarArr[0].e(xo6.M0(2131742915, null), "", false, false, false);
                    } else {
                        jl2VarArr[0].e(xo6.M0(2131742805, null), "", false, false, false);
                    }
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
                    j.addView(jl2VarArr[0], mgf.o(-1, -2));
                    jl2VarArr[0].setOnClickListener(new fg(jl2VarArr, (byte) 2));
                }
                alertDialog$Builder.n(j);
                efVar.M = l8c.Yg;
                alertDialog$Builder.j(xo6.M0(2131742806, null), new vq1(fh2Var, jl2VarArr, selfId, runnable, (byte) 4));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                if (z) {
                    efVar.Q0 = false;
                }
                if (z) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        efVar.getWindow().setType(2038);
                    } else {
                        efVar.getWindow().setType(2003);
                    }
                    efVar.getWindow().clearFlags(2);
                }
                if (!z) {
                    efVar.k(l8c.v0(null, l8c.dh, false));
                }
                efVar.show();
                if (!z) {
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        n9c.X(textView, l8c.eh, null);
                    }
                    efVar.p(l8c.v0(null, l8c.Qg, false));
                    return;
                }
                return;
            }
            m1(fh2Var, false, selfId, runnable);
        }
    }

    public static void m1(fh2 fh2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (fh2Var != null) {
            ArrayList arrayList = fh2Var.f;
            ArrayList arrayList2 = fh2Var.e;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(j);
            if (groupCallParticipant != null) {
                fh2Var.d.e(j);
                arrayList2.remove(groupCallParticipant);
                fh2Var.g.remove(groupCallParticipant);
                int i = 0;
                while (i < arrayList.size()) {
                    if (fi7.F1(((gh2) arrayList.get(i)).a.peer) == fi7.F1(groupCallParticipant.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                TLRPC.GroupCall groupCall = fh2Var.b;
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
        j38.e().k(j38.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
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

    public final void A0(fm5 fm5Var, boolean z) {
        if (!this.L) {
            if (z) {
                if (fm5Var.getRenderer() == null) {
                    fm5Var.setRenderer(ym5.c(this.Q3, this.S3, fm5Var, null, null, fm5Var.getParticipant(), this.S2, this));
                }
            } else if (fm5Var.getRenderer() != null) {
                fm5Var.getRenderer().setPrimaryView(null);
                fm5Var.setRenderer(null);
            }
        }
    }

    public final void A1() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        TLObject N0;
        fh2 fh2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        int i5;
        int i6;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        fh2 fh2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (fh2Var2 == null || fh2Var2.k()) {
            this.b3.setVisibility(4);
            t7Var2.setVisibility(8);
            if (this.S2 == null) {
                t7Var.setVisibility(8);
                return;
            }
        }
        if (this.d2) {
            return;
        }
        k5 k5Var = this.m1;
        TLRPC.Chat N02 = pq7.v1(k5Var.a).N0(Long.valueOf(V0()));
        if (N02 != null) {
            this.R2 = N02;
        }
        boolean y = hh2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (!y && (((hh2.T(this.R2) && ((chat2 = this.R2) == null || !chat2.megagroup)) || (!hh2.t0(this.R2) && !hh2.y(3, this.R2))) && (!hh2.T(this.R2) || (chat = this.R2) == null || chat.megagroup || !hh2.t0(chat)))) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
        fh2 fh2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (fh2Var3 != null && (groupCall2 = fh2Var3.b) != null && groupCall2.can_change_messages_enabled) {
            if (groupCall2.messages_enabled) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            c8Var3.setVisibility(i5);
            if (this.S2.b.messages_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            c8Var2.setVisibility(i6);
        } else {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
        fh2 fh2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (fh2Var4 != null && !fh2Var4.k() && (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            c8Var4.setVisibility(0);
        } else {
            c8Var4.setVisibility(8);
        }
        if (yxa.E0) {
            i = 2131232276;
        } else {
            i = 2131232275;
        }
        c8Var4.setIcon(i);
        if (yxa.E0) {
            i2 = 2131742722;
        } else {
            i2 = 2131742723;
        }
        c8Var4.setSubtext(xo6.M0(i2, null));
        fh2 fh2Var5 = this.S2;
        if (fh2Var5 != null && !fh2Var5.k() && DictationAsr.a0()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i3);
        boolean a = am6.a();
        this.i3.a(a, false);
        if (a) {
            i4 = 2131744760;
        } else {
            i4 = 2131744761;
        }
        c8Var5.setSubtext(xo6.M0(i4, null));
        C1();
        boolean C0 = C0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (C0) {
            c8Var6.setVisibility(0);
            c8Var7.setVisibility(0);
            if (e1()) {
                c8Var8.setVisibility(0);
                c8Var9.setVisibility(8);
            } else if (this.S2.k()) {
                c8Var8.setVisibility(8);
                c8Var9.setVisibility(8);
            } else {
                c8Var8.setVisibility(0);
            }
            if (c1()) {
                c8Var8.setVisibility(8);
                c8Var7.setVisibility(8);
            }
            if (this.S2.c() && !this.S2.k()) {
                c8Var9.setVisibility(0);
            } else {
                c8Var9.setVisibility(8);
            }
            t7Var2.setVisibility(8);
            boolean z4 = this.S2.w;
            ul5 ul5Var = this.V2;
            ul5Var.f = z4;
            ul5Var.d = 1.0f;
            ul5Var.invalidateSelf();
            boolean z5 = this.S2.w;
            ni5 ni5Var = this.w3;
            if (z5) {
                if (ni5Var == null) {
                    ni5 ni5Var2 = new ni5(this, (byte) 6);
                    this.w3 = ni5Var2;
                    cn.h3(ni5Var2, 1000L);
                }
                c8Var8.setText(xo6.M0(2131742765, null));
            } else {
                if (ni5Var != null) {
                    cn.r(ni5Var);
                    this.w3 = null;
                }
                c8Var8.setText(xo6.M0(2131742790, null));
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                c8Var9.k(xo6.M0(2131742876, null), 2131232368, null);
            } else {
                c8Var9.k(xo6.M0(2131742878, null), 2131232367, null);
            }
            E1();
        } else {
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0()) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && ((this.S2.c() || z2) && !this.S2.k())) {
                if (z2) {
                    t7Var2.setVisibility(8);
                    c8Var9.setVisibility(0);
                    c8Var9.k(xo6.M0(2131742876, null), 2131232368, null);
                    c8Var9.setContentDescription(xo6.M0(2131742876, null));
                } else {
                    c8Var9.k(xo6.M0(2131742878, null), 2131232367, null);
                    c8Var9.setContentDescription(xo6.M0(2131742878, null));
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
        boolean C02 = C0();
        c8 c8Var10 = this.l3;
        if (C02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        if (c1() && ((fh2Var = this.S2) == null || (groupCall = fh2Var.b) == null || !groupCall.creator)) {
            z3 = false;
        } else {
            z3 = true;
        }
        t7Var.Q(4, z3);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility != 0 && c8Var10.getVisibility() != 0 && c8Var.getVisibility() != 0 && c8Var9.getVisibility() != 0 && c8Var8.getVisibility() != 0 && c8Var6.getVisibility() != 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        l5 l5Var = this.c2;
        if (((sharedInstance != null && VoIPService.getSharedInstance().hasFewPeers) || this.T2) && !e1() && this.t2 != null) {
            l5Var.setVisibility(0);
            long F1 = fi7.F1(this.t2);
            boolean D = km3.D(F1);
            int i7 = k5Var.a;
            if (D) {
                N0 = pq7.v1(i7).a2(Long.valueOf(F1));
            } else {
                N0 = pq7.v1(i7).N0(Long.valueOf(-F1));
            }
            l5Var.setObject(N0);
        } else {
            l5Var.setVisibility(8);
        }
        TLRPC.Chat chat3 = this.R2;
        if (chat3 != null && !hh2.W(chat3) && e1() && c8Var.getVisibility() == 8) {
            t7Var.setVisibility(8);
        } else {
            t7Var.setVisibility(0);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != cn.M(96.0f)) {
            layoutParams.rightMargin = cn.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
    }

    @Override
    public final boolean B() {
        return !this.S3.b;
    }

    public final int B0() {
        hl5 hl5Var = this.I1;
        int childCount = hl5Var.getChildCount();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hl5Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void B1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.B1():void");
    }

    public final boolean C0() {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
            fh2 fh2Var = this.S2;
            if (fh2Var != null && (groupCall = fh2Var.b) != null && groupCall.creator) {
                return true;
            }
            return false;
        }
        return hh2.w(14, this.R2);
    }

    public final void C1() {
        boolean z;
        long j;
        String str;
        boolean z2;
        fh2 fh2Var;
        if (this.k3 != null) {
            int i = 0;
            if (am6.a() && (fh2Var = this.S2) != null && !fh2Var.k() && r5 == this) {
                z = true;
            } else {
                z = false;
            }
            am6 am6Var = this.k3;
            if (z) {
                if (!am6Var.d) {
                    final am6 am6Var2 = this.k3;
                    Context context = getContext();
                    int i2 = this.m1.a;
                    TLRPC.Chat chat = this.R2;
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = 0;
                    }
                    if (!am6Var2.d) {
                        am6Var2.d = true;
                        final b73 w0 = DictationAsr.w0(au3.f(context, i2, j));
                        boolean M = DictationAsr.M();
                        am6Var2.c = M;
                        if (M) {
                            ExecutorService executorService = DictationLid.a;
                            if (DictationAsr.R()) {
                                ft3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length) {
                                        ft3 ft3Var = k0[i3];
                                        if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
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
                        sb.append(w0);
                        if (am6Var2.c) {
                            str = ", tinylid";
                        } else {
                            str = "";
                        }
                        dg9.s(str, sb);
                        DictationAsr.O0((ft3) w0.b, false, new gt3() {
                            @Override
                            public final void a(boolean z3) {
                                am6 am6Var3 = am6.this;
                                b73 b73Var = w0;
                                if (!am6Var3.d) {
                                    return;
                                }
                                if (!z3) {
                                    am6Var3.d = false;
                                    return;
                                }
                                NativeInstance.setIncomingAudioCapture(true);
                                Thread thread = new Thread(new pc6(am6Var3, b73Var, (byte) 18), "LiveCaptions");
                                am6Var3.e = thread;
                                thread.start();
                            }
                        });
                    }
                }
            } else if (am6Var.d) {
                am6 am6Var3 = this.k3;
                if (am6Var3.d) {
                    am6Var3.d = false;
                    Thread thread = am6Var3.e;
                    if (thread != null) {
                        thread.interrupt();
                        am6Var3.e = null;
                    }
                    try {
                        NativeInstance.setIncomingAudioCapture(false);
                    } catch (Throwable unused) {
                    }
                }
                em6 em6Var = this.j3;
                em6Var.getClass();
                ArrayList arrayList = new ArrayList(em6Var.a);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dm6 dm6Var = (dm6) obj;
                    em6Var.a.remove(dm6Var);
                    em6Var.removeView(dm6Var);
                }
            }
        }
    }

    @Override
    public final void D() {
        LaunchActivity launchActivity;
        fh2 fh2Var;
        fh2 fh2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        tj5 tj5Var = this.S3;
        if (tj5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((ym5) arrayList2.get(i)).f();
                tj5Var.removeView((View) arrayList2.get(i));
                ((ym5) arrayList2.get(i)).e();
                ((ym5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (tj5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(tj5Var);
            }
        }
        am6 am6Var = this.k3;
        if (am6Var.d) {
            am6Var.d = false;
            Thread thread = am6Var.e;
            if (thread != null) {
                thread.interrupt();
                am6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.D();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        fn5.k(getContext());
        fh2 fh2Var3 = this.S2;
        if (fh2Var3 != null) {
            ArrayList arrayList3 = fh2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasCameraFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((TLRPC.GroupCallParticipant) arrayList3.get(i2)).videoIndex = 0;
            }
            fh2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (this.n2 && (launchActivity = this.a2) != null && !launchActivity.isFinishing() && (fh2Var = this.S2) != null) {
            LaunchActivity launchActivity2 = this.a2;
            k5 k5Var = this.m1;
            long j = fh2Var.b.id;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (fh2Var2 = sharedInstance.groupCall) != null && (groupCall = fh2Var2.b) != null && groupCall.id == j) {
                O0(launchActivity2, k5Var, null, null, false, null);
            } else {
                j38.e().a(new yk5(j, launchActivity2, k5Var), j38.w2);
            }
        }
    }

    public final void D0() {
        if (this.J3) {
            this.J3 = false;
            cn.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void D1(int r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.D1(int, boolean):void");
    }

    public final void E0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.E0():void");
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        fh2 fh2Var = this.S2;
        int i = currentTime - fh2Var.b.record_start_date;
        boolean z = fh2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(cn.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        G0();
        H0();
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        mk5 mk5Var = this.J1;
        if ((mk5Var == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (mk5Var == null) {
                return;
            }
        }
        int i = 4;
        if (!z) {
            lj5 lj5Var = this.n4;
            cn.r(lj5Var);
            lj5Var.run();
            fh2 fh2Var = this.S2;
            hl5 hl5Var = this.I1;
            if (fh2Var != null && !fh2Var.k()) {
                hl5Var.setVisibility(0);
            } else {
                hl5Var.setVisibility(4);
            }
            boolean W = hh2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(xo6.M0(2131742930, null));
            } else {
                c8Var.setText(xo6.M0(2131742837, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (m93.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            m93 m93Var = m93.f;
            this.O2 = m93Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * m93Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        mk5Var.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        gl5 gl5Var = this.N1;
        gl5Var.setAlpha(f);
        gl5Var.setScaleX(interpolation);
        gl5Var.setScaleY(interpolation);
        kk5 kk5Var = this.L1;
        kk5Var.setScaleX(f3);
        kk5Var.setScaleY(f3);
        kk5Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        if (f3 != 0.0f) {
            i = 0;
        }
        if (i != mk5Var.getVisibility()) {
            mk5Var.setVisibility(i);
            kk5Var.setVisibility(i);
        }
    }

    public final void G0() {
        int i;
        float f = this.v3.b.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        gk5 gk5Var = this.x1;
        gk5Var.setAlpha(f);
        fk5 fk5Var = this.y1;
        fk5Var.setAlpha(f);
        if (gk5Var.getVisibility() != i) {
            gk5Var.setVisibility(i);
            fk5Var.setVisibility(i);
            if (i == 8) {
                dk5 dk5Var = this.z1;
                if (dk5Var.isFocused()) {
                    dk5Var.clearFocus();
                }
            }
        }
    }

    public final void G1(boolean z) {
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        u9d u9dVar = this.r1;
        if (u9dVar != null && u9dVar.getVisibility() == 0) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            gj5 gj5Var = this.n1;
            boolean z5 = false;
            if (sharedInstance == null) {
                u9dVar.c(2131232450, -1, 0, 0.3f, true, xo6.M0(2131742879, null), false, z);
                if (!hh2.t0(this.R2) && (!hh2.N(this.R2) || !hh2.w(3, this.R2))) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                zl5 zl5Var = (zl5) gj5Var.c.get(u9dVar);
                if (zl5Var != null) {
                    zl5Var.d.a(z4, z);
                    u9dVar.setEnabled(z4);
                }
                u9dVar.b(true, false);
                return;
            }
            zl5 zl5Var2 = (zl5) gj5Var.c.get(u9dVar);
            if (zl5Var2 != null) {
                zl5Var2.d.a(true, z);
                u9dVar.setEnabled(true);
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
                u9dVar.c(2131230920, -1, 0, 0.1f, true, xo6.M0(2131742945, null), false, z);
            } else if (z3) {
                u9dVar.c(2131230928, -1, 0, 0.3f, true, xo6.M0(2131742681, null), false, z);
            } else if (sharedInstance.isHeadsetPlugged()) {
                u9dVar.c(2131230923, -1, 0, 0.1f, true, xo6.M0(2131742943, null), false, z);
            } else {
                u9dVar.c(2131230928, -1, 0, 0.1f, true, xo6.M0(2131742681, null), false, z);
            }
            u9dVar.b(z3, z);
            U0();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.isBluetoothHeadsetConnected()) {
                i = 2131231095;
            } else {
                i = 2131231177;
            }
            if (this.S1 != i) {
                this.S1 = i;
                cn.P3(this.T1, i);
            }
            u9d u9dVar2 = this.p1;
            if (u9dVar2.getVisibility() == 0) {
                u9dVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                if (U0() != 1) {
                    z5 = true;
                }
                u9dVar2.b(z5, z);
            }
        }
    }

    public final void H0() {
        int i;
        bm9 bm9Var = this.C1;
        if (bm9Var != null) {
            float f = this.v3.b.a * this.o5.e;
            bm9Var.setAlpha(f);
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            bm9 bm9Var2 = this.C1;
            if (!bm9Var2.R0 && f == 1.0f) {
                bm9Var2.R0 = true;
            }
        }
    }

    public final void H1(boolean r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.H1(boolean, boolean):void");
    }

    public final void I0() {
        boolean z = u5;
        gj5 gj5Var = this.n1;
        if (z) {
            gj5Var.setTranslationX(0.0f);
            gj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fp0 fp0Var = this.n5;
        if (z2) {
            gj5Var.setTranslationX(fp0Var.e * cn.M(94.0f));
            gj5Var.setTranslationY(0.0f);
            return;
        }
        gj5Var.setTranslationX(0.0f);
        gj5Var.setTranslationY(fp0Var.e * cn.M(94.0f));
    }

    public final void I1() {
        boolean z;
        String str;
        float f;
        float f2;
        TLRPC.Chat N0;
        TLRPC.User user;
        rk5 rk5Var = this.G1;
        if (rk5Var != null && this.S2 != null) {
            SpannableStringBuilder spannableStringBuilder = null;
            int i = 0;
            for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
                long j = this.S2.P.j(i2);
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.P.f(j);
                if (!groupCallParticipant.self) {
                    tj5 tj5Var = this.S3;
                    tj5Var.getClass();
                    if (tj5Var.x.get(fi7.F1(groupCallParticipant.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                        long F1 = fi7.F1(groupCallParticipant.peer);
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i < 2) {
                            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
                            int i4 = this.a;
                            if (i3 > 0) {
                                user = pq7.v1(i4).a2(Long.valueOf(F1));
                                N0 = null;
                            } else {
                                N0 = pq7.v1(i4).N0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || N0 != null) {
                                if (i != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(uwc.k(user, true), new etc(cn.o()), 0);
                                } else {
                                    spannableStringBuilder.append(N0.title, new etc(cn.o()), 0);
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
                String J0 = xo6.J0(i, "MembersAreSpeakingToast");
                int indexOf = J0.indexOf("un1");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
                spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
                rk5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
                z = true;
            } else {
                z = false;
            }
            p5b subtitleTextView = rk5Var.getSubtitleTextView();
            if (e1()) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            subtitleTextView.k(xo6.G(this.S2.b.participants_count + ((!this.H1.P && VoIPService.getSharedInstance() != null) ? !VoIPService.getSharedInstance().isJoined() : 0), str, new Object[0]));
            if (z != this.l4) {
                this.l4 = z;
                rk5Var.invalidate();
                float f3 = 0.0f;
                rk5Var.getSubtitleTextView().setPivotX(0.0f);
                rk5Var.getSubtitleTextView().setPivotY(rk5Var.getMeasuredHeight() >> 1);
                ViewPropertyAnimator animate = rk5Var.getSubtitleTextView().animate();
                if (this.l4) {
                    f = 0.98f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (this.l4) {
                    f2 = 0.9f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!this.l4) {
                    f3 = 1.0f;
                }
                scaleY.alpha(f3).setDuration(150L);
                cn.V3(rk5Var.getAdditionalSubtitleTextView(), this.l4);
            }
        }
    }

    public final void J0() {
        boolean z = u5;
        pj5 pj5Var = this.d4;
        if (z) {
            pj5Var.setTranslationX(0.0f);
            pj5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        fp0 fp0Var = this.n5;
        if (z2) {
            pj5Var.setTranslationX(fp0Var.e * cn.M(94.0f));
            pj5Var.setTranslationY(0.0f);
            return;
        }
        pj5Var.setTranslationX(0.0f);
        pj5Var.setTranslationY(fp0Var.e * cn.M(94.0f));
    }

    public final void J1(boolean z) {
        fh2 fh2Var = this.S2;
        kj5 kj5Var = this.W2;
        if (fh2Var == null) {
            if (hh2.W(this.R2)) {
                kj5Var.b(xo6.M0(2131742904, null), z);
                return;
            } else {
                kj5Var.b(xo6.M0(2131742783, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(fh2Var.b.title);
        rk5 rk5Var = this.G1;
        if (!isEmpty) {
            if (!this.S2.b.title.equals(rk5Var.getTitle())) {
                fh2 fh2Var2 = this.S2;
                rk5 rk5Var2 = this.G1;
                if (z) {
                    rk5Var2.R(fh2Var2.b.title, true, 180L, null);
                    rk5Var.getTitleTextView().setOnClickListener(new li5(this, (byte) 7));
                } else {
                    rk5Var2.setTitle(fh2Var2.b.title);
                }
                kj5Var.b(this.S2.b.title, z);
            }
        } else {
            TLRPC.Chat chat = this.R2;
            if (chat != null && !chat.title.equals(rk5Var.getTitle())) {
                TLRPC.Chat chat2 = this.R2;
                rk5 rk5Var3 = this.G1;
                if (z) {
                    rk5Var3.R(chat2.title, true, 180L, null);
                    rk5Var.getTitleTextView().setOnClickListener(new li5(this, (byte) 8));
                } else {
                    rk5Var3.setTitle(chat2.title);
                }
                if (hh2.W(this.R2)) {
                    if (e1()) {
                        kj5Var.b(this.R2.title, z);
                    } else {
                        kj5Var.b(xo6.M0(2131742889, null), z);
                    }
                } else {
                    kj5Var.b(xo6.M0(2131742748, null), z);
                }
            } else if (this.R2 == null) {
                rk5Var.setTitle(xo6.M0(2131751746, null));
                kj5Var.b(xo6.M0(2131751746, null), z);
            }
        }
        p5b titleTextView = rk5Var.getTitleTextView();
        if (this.S2.w) {
            if (titleTextView.getRightDrawable() == null) {
                titleTextView.i(new vl5(titleTextView));
                TextView textView = kj5Var.getTextView();
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new vl5(textView), (Drawable) null);
                TextView nextTextView = kj5Var.getNextTextView();
                nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new vl5(nextTextView), (Drawable) null);
            }
        } else if (titleTextView.getRightDrawable() != null) {
            titleTextView.i(null);
            kj5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            kj5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public final void K0() {
        float M;
        int i;
        float f = this.p5.f;
        zqd zqdVar = this.v3;
        float f2 = -((zqdVar.d() - this.b.getPaddingBottom()) + f + (cn.M(68.0f) * this.o5.e) + cn.M(10.0f));
        if (u5) {
            M = (1.0f - this.q5.e) * cn.M(-91.0f);
        } else if (t5) {
            M = 0.0f;
        } else {
            M = ((this.n5.e * cn.M(94.0f)) - (cn.M(104.0f) * this.S3.c)) - cn.M(91.0f);
        }
        float V1 = cn.V1(M, f2, zqdVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - cn.M(250.0f));
        em6 em6Var = this.j3;
        if (em6Var != null) {
            i = em6Var.getContentHeight();
            em6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f3 = i;
        sm5 sm5Var = this.U1;
        sm5Var.setTranslationY(V1 - f3);
        sm5Var.setVisibleHeight((int) Math.max(0.0f, max - f3));
    }

    public final void K1() {
        float f;
        a51 a51Var;
        boolean z;
        if (this.H != null) {
            int M = cn.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                int M2 = (M - this.u0) - cn.M(14.0f);
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / M2);
                f2 -= (int) ((a.getCurrentActionBarHeight() - M2) * f);
            } else {
                f = 0.0f;
            }
            float paddingTop = f2 + this.b.getPaddingTop();
            FrameLayout frameLayout = this.H;
            rk5 rk5Var = this.G1;
            frameLayout.setTranslationY(cn.V1(((-frameLayout.getTop()) - this.H.getHeight()) + paddingTop + cn.M(10.0f), rk5Var.getY() + (-this.H.getTop()) + rk5Var.getHeight(), f));
            w51 w51Var = w51.x;
            if (w51Var != null && (a51Var = w51Var.e) != null && a51Var.getParent() != null && a51Var.getParent().getParent() == this.H) {
                if (f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                a51Var.setTop(z);
            }
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * cn.M(64.0f)));
        }
    }

    public final void M0() {
        boolean z;
        float f = this.o5.e;
        float V1 = cn.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(cn.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        boolean z2 = false;
        if (f > 0.9f) {
            z = true;
        } else {
            z = false;
        }
        imageView.setClickable(z);
        float f2 = 1.0f - f;
        float V12 = cn.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(cn.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        if (f2 > 0.9f) {
            z2 = true;
        }
        imageView2.setClickable(z2);
    }

    public final void N0() {
        ym5 ym5Var = this.N4;
        if (ym5Var != null) {
            ym5Var.a.setRoundCorners(cn.M(8.0f));
            ym5 ym5Var2 = this.N4;
            ym5Var2.h = false;
            ym5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        mo5 mo5Var = this.L4;
        if (mo5Var != null && !this.P4 && mo5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        mo5 mo5Var2 = this.L4;
        if (mo5Var2 != null) {
            mo5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        dm5 dm5Var = this.O4;
        if (dm5Var != null) {
            dm5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
    }

    @Override
    public final ArrayList O() {
        return new ArrayList();
    }

    public final void P0(boolean z) {
        if (!this.Q4 && this.X3) {
            if (z) {
                this.Q4 = true;
                o1(false, this.L4);
                return;
            }
            N0();
            this.b.removeView(this.W3);
            this.W3 = null;
            this.r4.setVisibility(8);
            this.b.invalidate();
            this.X3 = false;
            this.Q1.X = true;
            this.I1.invalidate();
            this.T3.setVisibility(8);
            if (this.k2) {
                this.k2 = false;
                z0(true);
            }
            E0();
        }
    }

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = l8c.th;
            iArr[0] = l8c.v0(null, i2, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.uh, false), l8c.v0(null, l8c.ih, false));
            iArr[2] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = l8c.v0(null, l8c.sh, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.hh, false), l8c.v0(null, l8c.ih, false));
            iArr[2] = l8c.v0(null, l8c.gh, false);
        } else if (i == 1) {
            iArr[0] = l8c.v0(null, l8c.ph, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.kh, false), l8c.v0(null, l8c.lh, false));
            iArr[2] = l8c.v0(null, l8c.jh, false);
        } else if (d1(i)) {
            iArr[0] = l8c.v0(null, l8c.Th, false);
            iArr[1] = l8c.v0(null, l8c.Uh, false);
            iArr[2] = l8c.v0(null, l8c.Vh, false);
        } else {
            int i3 = l8c.th;
            iArr[0] = l8c.v0(null, i3, false);
            iArr[1] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.vh, false), l8c.v0(null, l8c.wh, false));
            iArr[2] = cn.U0(this.M3, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = or2.f(0.5f, l8c.v0(null, l8c.Rh, false), l8c.v0(null, l8c.Th, false));
        } else if (i == 1) {
            iArr[3] = or2.f(0.75f, l8c.v0(null, l8c.kh, false), or2.f(0.5f, l8c.v0(null, l8c.oh, false), l8c.v0(null, l8c.qh, false)));
        } else {
            iArr[3] = or2.f(0.5f, l8c.v0(null, l8c.sh, false), l8c.v0(null, l8c.rh, false));
        }
    }

    public final void R0(gh2 gh2Var) {
        gh2 gh2Var2;
        if (gh2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            tj5 tj5Var = this.S3;
            if (tj5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            hl5 hl5Var = this.I1;
            int i = 0;
            if (z) {
                if (onPreDrawListener != null) {
                    hl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                ArrayList arrayList = new ArrayList();
                fo5 fo5Var = this.f4;
                ArrayList arrayList2 = this.Q3;
                ArrayList arrayList3 = this.R3;
                if (gh2Var == null) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ym5 ym5Var = (ym5) arrayList3.get(i2);
                        fm5 fm5Var = ym5Var.c;
                        if (fm5Var != null) {
                            fm5Var.setRenderer(null);
                            dm5 dm5Var = ym5Var.d;
                            if (dm5Var != null) {
                                dm5Var.setRenderer(null);
                            }
                            fm5 fm5Var2 = ym5Var.e;
                            if (fm5Var2 != null) {
                                fm5Var2.setRenderer(null);
                            }
                            arrayList.add(ym5Var.x);
                            ym5Var.b(false);
                            ym5Var.animate().alpha(0.0f).setListener(new qk5(this, ym5Var, (byte) 0));
                        }
                    }
                    this.E4 = false;
                    fo5Var.H(this.e4, true, true);
                } else {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ym5 ym5Var2 = (ym5) arrayList3.get(i3);
                        if (ym5Var2.e != null && ((gh2Var2 = ym5Var2.x) == null || !gh2Var2.equals(gh2Var))) {
                            arrayList.add(ym5Var2.x);
                            ym5Var2.b(false);
                            dm5 dm5Var2 = ym5Var2.d;
                            if (dm5Var2 != null) {
                                dm5Var2.setRenderer(null);
                            }
                            fm5 fm5Var3 = ym5Var2.c;
                            if (fm5Var3 != null) {
                                fm5Var3.setRenderer(null);
                            }
                            ym5Var2.animate().alpha(0.0f).setListener(new qk5(this, ym5Var2, (byte) 1));
                        }
                    }
                    this.E4 = true;
                    fo5Var.r = false;
                    if (!arrayList.isEmpty()) {
                        cn.g3(new ef5(this, arrayList, (byte) 3));
                    }
                }
                ViewTreeObserver viewTreeObserver = hl5Var.getViewTreeObserver();
                ks1 ks1Var = new ks1(this, gh2Var, !tj5Var.b);
                this.h4 = ks1Var;
                viewTreeObserver.addOnPreDrawListener(ks1Var);
                return;
            }
            if (onPreDrawListener != null) {
                hl5Var.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            if (gh2Var != null) {
                pj5 pj5Var = this.d4;
                if (pj5Var.getVisibility() != 0) {
                    pj5Var.setVisibility(0);
                    em5 em5Var = this.g4;
                    em5Var.G(pj5Var, false);
                    this.k2 = true;
                    if (!tj5Var.b) {
                        ArrayList arrayList4 = em5Var.e;
                        di6 di6Var = (di6) pj5Var.getLayoutManager();
                        if (di6Var != null) {
                            while (true) {
                                if (i >= arrayList4.size()) {
                                    break;
                                } else if (((gh2) arrayList4.get(i)).equals(gh2Var)) {
                                    di6Var.g1(i, cn.M(13.0f));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    ViewTreeObserver viewTreeObserver2 = hl5Var.getViewTreeObserver();
                    y yVar = new y(this, gh2Var, (byte) 3);
                    this.h4 = yVar;
                    viewTreeObserver2.addOnPreDrawListener(yVar);
                    return;
                }
                tj5Var.h(gh2Var);
                cn.Z3(pj5Var);
            } else if (hl5Var.getVisibility() != 0) {
                hl5Var.setVisibility(0);
                z0(false);
                this.k2 = true;
                ViewTreeObserver viewTreeObserver3 = hl5Var.getViewTreeObserver();
                wk5 wk5Var = new wk5(this, (byte) 0);
                this.h4 = wk5Var;
                viewTreeObserver3.addOnPreDrawListener(wk5Var);
            } else {
                ViewTreeObserver viewTreeObserver4 = hl5Var.getViewTreeObserver();
                wk5 wk5Var2 = new wk5(this, (byte) 1);
                this.h4 = wk5Var2;
                viewTreeObserver4.addOnPreDrawListener(wk5Var2);
            }
        }
    }

    public final int U0() {
        Integer num = this.m5;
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

    public final long V0() {
        TLRPC.Chat chat = this.R2;
        if (chat == null) {
            return 0L;
        }
        return chat.id;
    }

    public final void W0(boolean z) {
        boolean z2;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(V0()));
        if (N0 != null && !hh2.t0(N0)) {
            TLRPC.ChatFull O0 = pq7.v1(i2).O0(V0());
            String K = hh2.K(this.R2, false);
            if (!TextUtils.isEmpty(K)) {
                str = yz6.o(pq7.v1(i2).S2, "/", K, new StringBuilder());
            } else if (O0 != null && (tL_chatInviteExported = O0.exported_invite) != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                tLMethod_messages_exportChatInvite.peer = pq7.o1(this.R2);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new cm1(this, O0, z, (byte) 4));
                return;
            }
            k1(null, str, true, z);
        } else if (this.S2 != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                fh2 fh2Var = this.S2;
                tLMethod_phone_exportGroupCallInvite.call = fh2Var.h(fh2Var.a);
                if (i3 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tLMethod_phone_exportGroupCallInvite.can_self_unmute = z2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new ti5(this, i3, z, (byte) 0));
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            tj5 tj5Var = this.S3;
            if (tj5Var.b) {
                return tj5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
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

    public final void Z0() {
        VoIPService sharedInstance;
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (!this.m2 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            this.m2 = true;
            this.w2.addAll(this.S2.g);
            this.x2.addAll(this.i2);
            this.y2.addAll(this.S2.j);
            this.z2.addAll(this.S2.m);
            this.A2.addAll(this.S2.l);
            this.L3 = sharedInstance.getCallState();
            fh2 fh2Var = this.S2;
            if (fh2Var == null) {
                fh2 fh2Var2 = sharedInstance.groupCall;
                this.S2 = fh2Var2;
                this.g4.c = fh2Var2;
                this.S3.setGroupCall(fh2Var2);
                fh2Var = this.S2;
                this.f4.c = fh2Var;
            }
            sm5 sm5Var = this.U1;
            if (sm5Var != null) {
                sm5Var.J0(this.m1.a, fh2Var.h(false));
            }
            this.G1.setTitleRightMargin(cn.M(48.0f) << 1);
            ArrayList arrayList = this.S2.e;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((TLRPC.GroupCallParticipant) arrayList.get(i2)).lastActiveDate = groupCallParticipant.active_date;
            }
            VoIPService.getSharedInstance().registerStateListener(this);
            gl5 gl5Var = this.N1;
            if (gl5Var != null && gl5Var.getVisibility() == 0) {
                this.s1.c(2131230922, -1, l8c.v0(null, l8c.mh, false), 0.3f, false, xo6.M0(2131742806, null), false, true);
                G1(true);
                if (hh2.W(this.R2)) {
                    i = 2131742923;
                } else {
                    i = 2131742822;
                }
                this.q3.setText(xo6.M0(i, null));
                hl5 hl5Var = this.I1;
                hl5Var.setVisibility(0);
                t7 t7Var = this.b3;
                t7Var.setVisibility(0);
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hl5Var, property, 0.0f, 1.0f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hl5Var, View.TRANSLATION_Y, cn.M(200.0f), 0.0f);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gl5Var, property2, 0.0f);
                Property property3 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gl5Var, property3, 0.0f);
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gl5Var, property, 0.0f);
                p5b p5bVar = this.M1;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(p5bVar, property2, 0.0f);
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(p5bVar, property3, 0.0f);
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(p5bVar, property, 0.0f);
                p5b p5bVar2 = this.O1;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(p5bVar2, property2, 0.0f), ObjectAnimator.ofFloat(p5bVar2, property3, 0.0f), ObjectAnimator.ofFloat(p5bVar2, property, 0.0f), ObjectAnimator.ofFloat(t7Var, property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, property, 0.0f, 1.0f));
                animatorSet.setInterpolator(m93.g);
                animatorSet.addListener(new xk5(this, (byte) 0));
                animatorSet.setDuration(300L);
                animatorSet.start();
            }
        }
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            k5 k5Var = this.m1;
            TLRPC.User a2 = pq7.v1(k5Var.a).a2(Long.valueOf(j));
            if (a2 != null) {
                ef[] efVarArr = {new ef(3, null, getContext())};
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = new TLMethod_phone_inviteToGroupCall();
                fh2 fh2Var = this.S2;
                tLMethod_phone_inviteToGroupCall.call = fh2Var.h(fh2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = a2.id;
                tL_inputUser.access_hash = a2.access_hash;
                tLMethod_phone_inviteToGroupCall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_inviteToGroupCall, new yi5(this, j, efVarArr, a2, z, tLMethod_phone_inviteToGroupCall));
                if (sendRequest != 0) {
                    cn.h3(new xf5(this, efVarArr, sendRequest, (byte) 1), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        float f;
        int M = cn.M(74.0f);
        float f2 = this.r2 - M;
        if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
            f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - cn.M(14.0f)));
        } else {
            f = 0.0f;
        }
        if (f > 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isConference()) {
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
        gh2 gh2Var;
        boolean z;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i7 = j38.x2;
        hl5 hl5Var = this.I1;
        String[] strArr = null;
        int i8 = 0;
        if (i == i7) {
            Long l = (Long) objArr[1];
            fh2 fh2Var = this.S2;
            if (fh2Var != null && fh2Var.b.id == l.longValue()) {
                fh2 fh2Var2 = this.S2;
                if (fh2Var2.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                    return;
                }
                int i9 = (this.l2 > 0L ? 1 : (this.l2 == 0L ? 0 : -1));
                k5 k5Var = this.m1;
                if (i9 == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !fh2Var2.k())) {
                    try {
                        Intent intent = new Intent(this.a2, VoIPService.class);
                        intent.putExtra("chat_id", V0());
                        intent.putExtra("createGroupCall", false);
                        intent.putExtra("hasFewPeers", this.T2);
                        intent.putExtra("peerChannelId", this.Q2.channel_id);
                        intent.putExtra("peerChatId", this.Q2.chat_id);
                        intent.putExtra("peerUserId", this.Q2.user_id);
                        intent.putExtra("hash", this.U2);
                        intent.putExtra("peerAccessHash", this.Q2.access_hash);
                        intent.putExtra("is_outgoing", true);
                        intent.putExtra("start_incall_activity", false);
                        intent.putExtra("account", k5Var.a);
                        intent.putExtra("scheduleDate", this.b4);
                        this.a2.startService(intent);
                    } catch (Throwable th) {
                        tk4.g(th, true);
                    }
                    this.l2 = SystemClock.elapsedRealtime();
                    cn.h3(new ni5(this, (byte) 3), 3000L);
                }
                if (e1() && !this.S2.k()) {
                    if (!this.n2) {
                        this.n2 = true;
                        dismiss();
                        return;
                    }
                    return;
                }
                if (!this.m2 && VoIPService.getSharedInstance() != null) {
                    this.S2.b(false);
                    Z0();
                    VoIPService.getSharedInstance().playConnectedSound();
                }
                A1();
                int childCount = hl5Var.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = hl5Var.getChildAt(i10);
                    if (childAt instanceof mo5) {
                        ((mo5) childAt).a(true, false);
                    }
                }
                if (this.L4 != null) {
                    this.k2 = true;
                } else {
                    z0(true);
                }
                I1();
                boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                if (this.y3 == 4) {
                    z = true;
                } else {
                    z = false;
                }
                H1(true, booleanValue);
                J1(true);
                if (z && ((b = this.y3) == 1 || b == 0)) {
                    Y0().j(38, 0L, null);
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().playAllowTalkSound();
                    }
                }
                if (objArr.length >= 4) {
                    Long l2 = (Long) objArr[3];
                    long longValue = l2.longValue();
                    if (longValue != 0) {
                        if (!c1() || (sharedInstance = VoIPService.getSharedInstance()) == null || longValue != sharedInstance.convertingFromCallWithUserId) {
                            try {
                                ArrayList arrayList = pq7.v1(k5Var.a).y;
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
                            if (km3.D(longValue)) {
                                TLRPC.User a2 = pq7.v1(k5Var.a).a2(l2);
                                if (a2 != null) {
                                    if (this.S2.b.participants_count < 250 || uwc.y(a2) || a2.verified || i8 != 0) {
                                        Y0().k(0L, 44, a2, this.R2, null, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            TLRPC.Chat N0 = pq7.v1(k5Var.a).N0(Long.valueOf(-longValue));
                            if (N0 != null) {
                                if (this.S2.b.participants_count < 250 || !hh2.r0(N0) || N0.verified || i8 != 0) {
                                    Y0().k(0L, 44, N0, this.R2, null, null);
                                }
                            }
                        }
                    }
                }
            }
        } else if (i == j38.z2) {
            tj5 tj5Var = this.S3;
            if (tj5Var.b && this.S2 != null) {
                boolean c = tj5Var.c();
                fh2 fh2Var3 = this.S2;
                if (fh2Var3 != null && tj5Var.b && (gh2Var = tj5Var.e) != null && fh2Var3.d.f(fi7.F1(gh2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    gh2 gh2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i8 >= arrayList2.size()) {
                            break;
                        }
                        gh2 gh2Var3 = (gh2) arrayList2.get(i8);
                        if (this.S2.P.g(fi7.F1(gh2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = gh2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && tj5Var.d != fi7.F1(groupCallParticipant3.peer)) {
                                gh2Var2 = gh2Var3;
                            }
                        }
                        i8++;
                    }
                    if (gh2Var2 != null) {
                        R0(gh2Var2);
                    }
                }
            }
            tj5Var.setVisibleParticipant(true);
            I1();
        } else if (i == j38.W4) {
            s1(((Float) objArr[0]).floatValue());
        } else if (i == j38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (hh2.W(this.R2)) {
                        M0 = xo6.M0(2131742894, null);
                    } else {
                        M0 = xo6.M0(2131742761, null);
                    }
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y50.k(new StringBuilder(xo6.M0(2131751028, null)), "\n", str);
                } else if (hh2.W(this.R2)) {
                    M0 = xo6.M0(2131742920, null);
                } else {
                    M0 = xo6.M0(2131742812, null);
                }
                AlertDialog$Builder K = el.K(getContext(), xo6.M0(2131742748, null), M0);
                K.i(new si5(this, (byte) 1));
                try {
                    K.o();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        } else if (i == j38.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
            }
        } else if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long F1 = fi7.F1(this.t2);
            fh2 fh2Var4 = this.S2;
            if (fh2Var4 != null && chatFull.id == (-F1) && (groupCallParticipant2 = (TLRPC.GroupCallParticipant) fh2Var4.d.f(F1)) != null) {
                groupCallParticipant2.about = chatFull.about;
                z0(true);
                cn.Z3(hl5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt2 = this.t4.getChildAt(i8);
                        if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                            c8 c8Var = (c8) childAt2;
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i5 = 2131742948;
                            } else {
                                i5 = 2131742858;
                            }
                            String M02 = xo6.M0(i5, null);
                            if (TextUtils.isEmpty(groupCallParticipant2.about)) {
                                i6 = 2131232058;
                            } else {
                                i6 = 2131232200;
                            }
                            c8Var.k(M02, i6, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == j38.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
            }
        } else if (i == j38.C2) {
            int childCount2 = hl5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i8 < childCount2) {
                vp9 J = hl5Var.J(hl5Var.getChildAt(i8));
                if (J != null) {
                    View view = J.a;
                    if (view instanceof mo5) {
                        mo5 mo5Var = (mo5) view;
                        if (mo5Var.getParticipant() != null) {
                            mo5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i8++;
            }
        } else if (i == j38.G0) {
            Long l3 = (Long) objArr[0];
            long F12 = fi7.F1(this.t2);
            if (this.S2 != null && F12 == l3.longValue() && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(F12)) != null) {
                groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
                z0(true);
                cn.Z3(hl5Var);
                if (this.t4 != null) {
                    while (i8 < this.t4.getChildCount()) {
                        View childAt3 = this.t4.getChildAt(i8);
                        if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                            c8 c8Var2 = (c8) childAt3;
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i3 = 2131742949;
                            } else {
                                i3 = 2131742859;
                            }
                            String M03 = xo6.M0(i3, null);
                            if (TextUtils.isEmpty(groupCallParticipant.about)) {
                                i4 = 2131232058;
                            } else {
                                i4 = 2131232200;
                            }
                            c8Var2.k(M03, i4, null);
                        }
                        i8++;
                    }
                }
            }
        } else if (i == j38.l0) {
            z0(true);
            cn.Z3(hl5Var);
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i12 = pq7.A5;
            if ((intValue & 16) != 0) {
                z0(true);
            } else if ((intValue & 524288) == 0) {
                return;
            }
            cn.Z3(hl5Var);
        } else if (i == j38.A2) {
            pk5 pk5Var = this.s2;
            if (pk5Var != null) {
                pk5Var.a(true, true);
            }
            A1();
        } else if (i == j38.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            ml5 ml5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            ml5Var.b(strArr);
        }
    }

    @Override
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        dq5 dq5Var = this.x3;
        if (dq5Var != null) {
            dq5Var.dismiss();
        }
        this.k2 = true;
        j38.e().k(j38.G2, new Object[0]);
        k5 k5Var = this.m1;
        int i = k5Var.a;
        int i2 = k5Var.a;
        j38.f(i).n(this, j38.O0);
        j38.f(i2).n(this, j38.x2);
        j38.f(i2).n(this, j38.V);
        j38.f(i2).n(this, j38.w1);
        j38.f(i2).n(this, j38.C2);
        j38.f(i2).n(this, j38.G0);
        j38.f(i2).n(this, j38.l0);
        j38.f(i2).n(this, 2);
        j38.f(i2).n(this, j38.A2);
        j38.f(i2).n(this, j38.z2);
        j38.f(i2).n(this, j38.Y3);
        j38.e().n(this, j38.W4);
        j38.e().n(this, j38.E2);
        super.dismiss();
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (this.a2 == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && ((keyEvent.getKeyCode() == 24 || keyEvent.getKeyCode() == 25) && VoIPService.getSharedInstance() != null && Build.VERSION.SDK_INT >= 32)) {
            boolean isSpeakerMuted = CallAudioDevice.isSpeakerMuted();
            AudioManager audioManager = (AudioManager) this.a2.getSystemService("audio");
            boolean z = false;
            if (audioManager.getStreamVolume(0) == audioManager.getStreamMinVolume(0) && keyEvent.getKeyCode() == 25) {
                z = true;
            }
            CallAudioDevice.setSpeakerMute(z);
            if (isSpeakerMuted != CallAudioDevice.isSpeakerMuted()) {
                UndoView Y0 = Y0();
                if (z) {
                    i = 42;
                } else {
                    i = 43;
                }
                Y0.j(i, 0L, null);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean e1() {
        fh2 fh2Var = this.S2;
        if (fh2Var != null && fh2Var.b.rtmp_stream) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f0() {
        s5 = true;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, fh2 fh2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final eh2 eh2Var;
        if (view instanceof fm5) {
            R0(((fm5) view).getParticipant());
        } else if (view instanceof mo5) {
            w1((mo5) view);
        } else {
            boolean z2 = view instanceof gm5;
            Collection collection = null;
            tl5 tl5Var = this.H1;
            if (z2) {
                gm5 gm5Var = (gm5) view;
                if (gm5Var.getUser() != null) {
                    if (c1()) {
                        int i2 = i - tl5Var.n;
                        if (i2 >= 0 && i2 < this.S2.m.size()) {
                            l = (Long) this.S2.m.get(i - tl5Var.n);
                        } else {
                            int i3 = i - tl5Var.s;
                            if (i3 >= 0 && i3 < this.S2.l.size()) {
                                l = (Long) this.S2.l.get(i - tl5Var.s);
                            } else {
                                int i4 = i - tl5Var.f;
                                if (this.k2) {
                                    if (i4 >= 0) {
                                        ArrayList arrayList = this.y2;
                                        if (i4 < arrayList.size()) {
                                            l = (Long) arrayList.get(i4);
                                            z = false;
                                        }
                                    }
                                    l = null;
                                    z = false;
                                } else {
                                    if (i4 >= 0 && i4 < this.S2.j.size()) {
                                        l = (Long) this.S2.j.get(i4);
                                        z = false;
                                    }
                                    l = null;
                                    z = false;
                                }
                                if (z && (eh2Var = (eh2) this.S2.k.get(l)) != null) {
                                    g76 I = g76.I(this.c, this.K0, gm5Var);
                                    I.l(2131232144, xo6.M0(2131749099, null), new Runnable(this) {
                                        public final yl5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            eh2 eh2Var2 = eh2Var;
                                            final yl5 yl5Var = this.b;
                                            yl5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = eh2Var2.a;
                                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            yl5 yl5Var2 = yl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    fh2 fh2Var2 = yl5Var.S2;
                                                    if (fh2Var2 != null) {
                                                        eh2Var2.b = false;
                                                        fh2Var2.k.put(l2, eh2Var2);
                                                        yl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = eh2Var2.a;
                                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            yl5 yl5Var2 = yl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(eh2Var2.a));
                                                    pq7.v1(yl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    fh2 fh2Var3 = yl5Var.S2;
                                                    if (fh2Var3 != null) {
                                                        fh2Var3.j.remove(l2);
                                                        yl5Var.S2.n.remove(l2);
                                                        yl5Var.S2.k.remove(l2);
                                                        yl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, eh2Var.a());
                                    I.b(2131232343, xo6.M0(2131749110, null), new Runnable(this) {
                                        public final yl5 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Long l2 = l;
                                            eh2 eh2Var2 = eh2Var;
                                            final yl5 yl5Var = this.b;
                                            yl5Var.getClass();
                                            switch (b) {
                                                case 0:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite.msg_id = eh2Var2.a;
                                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            yl5 yl5Var2 = yl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    fh2 fh2Var2 = yl5Var.S2;
                                                    if (fh2Var2 != null) {
                                                        eh2Var2.b = false;
                                                        fh2Var2.k.put(l2, eh2Var2);
                                                        yl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    TLMethod_phone_declineConferenceCallInvite tLMethod_phone_declineConferenceCallInvite2 = new TLMethod_phone_declineConferenceCallInvite();
                                                    tLMethod_phone_declineConferenceCallInvite2.msg_id = eh2Var2.a;
                                                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_declineConferenceCallInvite2, new RequestDelegate() {
                                                        @Override
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b2 = r2;
                                                            yl5 yl5Var2 = yl5Var;
                                                            switch (b2) {
                                                                case 0:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                                default:
                                                                    if (tLObject instanceof TLRPC.Updates) {
                                                                        pq7.v1(yl5Var2.a).d4((TLRPC.Updates) tLObject, false);
                                                                        return;
                                                                    } else {
                                                                        yl5Var2.getClass();
                                                                        return;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Integer.valueOf(eh2Var2.a));
                                                    pq7.v1(yl5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                                    fh2 fh2Var3 = yl5Var.S2;
                                                    if (fh2Var3 != null) {
                                                        fh2Var3.j.remove(l2);
                                                        yl5Var.S2.n.remove(l2);
                                                        yl5Var.S2.k.remove(l2);
                                                        yl5Var.z0(true);
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    }, false);
                                    I.Z(l8c.a0(cn.M(8.0f), cn.M(8.0f), this.v2.getColor()));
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
                    this.a2.P0(this.a);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", gm5Var.getUser().id);
                    if (gm5Var.a.getImageReceiver().D()) {
                        bundle.putBoolean("expandPhoto", true);
                    }
                    this.a2.u0(new ProfileActivity(bundle, null));
                    dismiss();
                }
            } else if (i == tl5Var.x) {
                if (hh2.T(this.R2) && (chat = this.R2) != null && !chat.megagroup && hh2.t0(chat)) {
                    W0(false);
                    return;
                }
                k5 k5Var = this.m1;
                TLRPC.ChatFull O0 = pq7.v1(k5Var.a).O0(V0());
                if (O0 != null) {
                    this.p2 = false;
                    Context context = getContext();
                    int i5 = k5Var.a;
                    TLRPC.Chat chat2 = this.R2;
                    fh2 fh2Var2 = this.S2;
                    dq5 dq5Var = new dq5(context, i5, chat2, O0, fh2Var2.d, fh2Var2.n);
                    this.x3 = dq5Var;
                    dq5Var.setOnDismissListener(new si5(this, (byte) 3));
                    dq5 dq5Var2 = this.x3;
                    dq5Var2.Z1 = new cj5(this);
                    dq5Var2.show();
                }
            } else if (i == tl5Var.y) {
                fh2 fh2Var3 = this.S2;
                if (fh2Var3 != null && fh2Var3.b != null) {
                    bxc bxcVar = new bxc(launchActivity, this.a, new bb3());
                    fh2 fh2Var4 = this.S2;
                    if (fh2Var4 != null) {
                        collection = (Collection) Collection.EL.stream(fh2Var4.e).map(new m20((byte) 8)).collect(Collectors.toSet());
                    }
                    bxcVar.r2.addAll(collection);
                    bxcVar.b1(false, true);
                    bxcVar.q2 = new ni5(this, (byte) 9);
                    bxcVar.b1(false, true);
                    bxcVar.s2 = new ej2(this, fh2Var, (byte) 26);
                    bxcVar.show();
                }
            } else if (i == tl5Var.H) {
                l1();
            }
        }
    }

    public final void g1(i01 i01Var, ef efVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        if (!this.p2) {
            e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof yx1) {
                boolean la = ((yx1) eVar).la();
                this.p2 = true;
                this.q2 = true;
                gi giVar = new gi(i01Var, editTextBoldCursor, z, efVar, (byte) 19);
                if (la) {
                    j = 200;
                } else {
                    j = 0;
                }
                cn.h3(giVar, j);
                return;
            }
            this.p2 = true;
            this.q2 = true;
            if (i01Var != null) {
                i01Var.r0(true);
            } else if (efVar != null) {
                efVar.l(true);
            }
            if (z) {
                cn.h3(new k(editTextBoldCursor, (byte) 2), 100L);
            }
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(false);
        }
        fl5 fl5Var = this.D1;
        qjd qjdVar = fl5Var.w;
        if (qjdVar != null) {
            qjdVar.b(false);
        }
        fl5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        pj5 pj5Var = this.d4;
        if (pj5Var.getVisibility() == 0) {
            this.g4.G(pj5Var, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(true);
        }
        fl5 fl5Var = this.D1;
        qjd qjdVar = fl5Var.w;
        if (qjdVar != null) {
            qjdVar.b(true);
        }
        fl5Var.J = false;
        this.z1.v();
    }

    public final void k1(java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.k1(java.lang.String, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(l8c.v0(null, l8c.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = l8c.Qg;
                t7Var.O(l8c.v0(null, i, false), false);
                t7Var.O(l8c.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(l8c.v0(null, l8c.Ng, false));
            }
            int v0 = l8c.v0(null, l8c.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, l8c.v0(null, l8c.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void l1() {
        fh2 fh2Var = this.S2;
        if (fh2Var != null && fh2Var.b != null) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(300L);
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            tLMethod_phone_exportGroupCallInvite.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.S2.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_exportGroupCallInvite, new eq0(this, efVar, tLMethod_phone_exportGroupCallInvite, (byte) 29));
        }
    }

    public final void n1(org.telegram.tgnet.TLRPC.GroupCallParticipant r34, final long r35, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.n1(org.telegram.tgnet.TLRPC$GroupCallParticipant, long, int):void");
    }

    public final void o1(boolean r18, defpackage.mo5 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.o1(boolean, mo5):void");
    }

    @Override
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        hl5 hl5Var = this.I1;
        if (hl5Var.getVisibility() == 0) {
            cn.Z3(hl5Var);
        }
        pj5 pj5Var = this.d4;
        if (pj5Var.getVisibility() == 0) {
            cn.Z3(pj5Var);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(true);
        }
    }

    @Override
    public final void onBackPressed() {
        pk5 pk5Var = this.s2;
        if (pk5Var != null) {
            pk5Var.a(false, false);
        } else if (this.X3) {
            P0(true);
        } else if (this.S3.b) {
            R0(null);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((ym5) arrayList.get(i)).j(true);
        }
        pk5 pk5Var = this.s2;
        if (pk5Var != null && VoIPService.getSharedInstance() != null) {
            pk5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.add(this.m4);
    }

    @Override
    public final void onStateChanged(int i) {
        this.L3 = i;
        H1(isShowing(), false);
    }

    public final void p1(TLRPC.TL_textWithEntities tL_textWithEntities) {
        TLRPC.InputGroupCall h;
        long j;
        this.z1.setText("");
        fh2 fh2Var = this.S2;
        if (fh2Var != null && fh2Var.b != null && (h = fh2Var.h(fh2Var.a)) != null) {
            fh2 fh2Var2 = this.S2;
            long j2 = fh2Var2.b.id;
            TLRPC.Peer peer = fh2Var2.J;
            if (peer != null) {
                j = km3.n(peer);
            } else {
                j = hwc.h(this.a).n;
            }
            GroupCallMessagesController.getInstance(this.a).sendCallMessage(j, tL_textWithEntities, j2, h);
        }
    }

    public final void q1(float f) {
        float f2;
        int i;
        int i2;
        this.M3 = f;
        tj5 tj5Var = this.S3;
        if (tj5Var == null) {
            f2 = 0.0f;
        } else {
            f2 = tj5Var.c;
        }
        float max = Math.max(f, f2);
        int i3 = l8c.Sg;
        int v0 = l8c.v0(null, i3, false);
        int i4 = l8c.Pg;
        int U0 = cn.U0(f, 1.0f, v0, l8c.v0(null, i4, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.I(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = cn.U0(max, 1.0f, l8c.v0(null, i3, false), l8c.v0(null, i4, false));
        int U02 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Tg, false), l8c.v0(null, l8c.ch, false));
        ml5 ml5Var = this.h2;
        if (ml5Var != null) {
            ml5Var.j = U02;
            wb wbVar = ml5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        hl5 hl5Var = this.I1;
        hl5Var.setGlowColor(U02);
        byte b = this.y3;
        if (b == 3 || d1(b)) {
            this.u1.invalidate();
        }
        View view = this.y4;
        if (view != null) {
            int i5 = this.N3;
            int[] iArr = this.B4;
            iArr[0] = i5;
            iArr[1] = 0;
            if (Build.VERSION.SDK_INT > 29) {
                this.A4.setColors(iArr);
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
                this.A4 = gradientDrawable;
                view.setBackground(gradientDrawable);
            }
            this.z4.setBackgroundColor(iArr[0]);
        }
        int U03 = cn.U0(f, 1.0f, l8c.v0(null, l8c.mh, false), l8c.v0(null, l8c.nh, false));
        this.s1.a(U03, U03);
        int U04 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Ug, false), l8c.v0(null, l8c.Xg, false));
        int U05 = cn.U0(f, 1.0f, l8c.v0(null, l8c.Vg, false), l8c.v0(null, l8c.ah, false));
        int u0 = l8c.u0(l8c.xi, this.K0);
        int childCount = hl5Var.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = hl5Var.getChildAt(i6);
            if (childAt instanceof go5) {
                go5 go5Var = (go5) childAt;
                if (c1()) {
                    go5Var.a(u0, u0);
                } else {
                    go5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof mo5;
                rk5 rk5Var = this.G1;
                if (z) {
                    mo5 mo5Var = (mo5) childAt;
                    if (rk5Var.getTag() != null) {
                        i2 = l8c.ah;
                    } else {
                        i2 = l8c.Vg;
                    }
                    mo5Var.f(i2, U05);
                } else if (childAt instanceof gm5) {
                    gm5 gm5Var = (gm5) childAt;
                    if (rk5Var.getTag() != null) {
                        i = l8c.ah;
                    } else {
                        i = l8c.Vg;
                    }
                    gm5Var.a(i, U05);
                }
            }
        }
        this.b.invalidate();
        hl5Var.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
        fh2 fh2Var = this.S2;
        togglegroupcallsettings.call = fh2Var.h(fh2Var.a);
        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        pv3 pv3Var = Utilities.d;
        Objects.requireNonNull(pv3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new dj2(pv3Var, (byte) 0), new ui5(this, (byte) 0));
    }

    public final void s1(float f) {
        hl5 hl5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ArrayList arrayList;
        vp9 N;
        f = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) ? 0.0f : 0.0f;
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        fh2 fh2Var = this.S2;
        if (fh2Var != null && (hl5Var = this.I1) != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(fi7.F1(this.t2))) != null) {
            tj5 tj5Var = this.S3;
            if (!tj5Var.b) {
                if (this.k2) {
                    arrayList = this.w2;
                } else {
                    arrayList = this.S2.g;
                }
                int indexOf = arrayList.indexOf(groupCallParticipant);
                if (indexOf >= 0 && (N = hl5Var.N(indexOf + this.H1.d)) != null) {
                    View view = N.a;
                    if (view instanceof mo5) {
                        ((mo5) view).setAmplitude(f * 15.0f);
                        if (view == this.L4 && !this.c4) {
                            this.b.invalidate();
                        }
                    }
                }
            } else {
                int i = 0;
                while (true) {
                    pj5 pj5Var = this.d4;
                    if (i >= pj5Var.getChildCount()) {
                        break;
                    }
                    dm5 dm5Var = (dm5) pj5Var.getChildAt(i);
                    if (fi7.F1(dm5Var.getParticipant().peer) == fi7.F1(groupCallParticipant.peer)) {
                        dm5Var.setAmplitude(f * 15.0f);
                    }
                    i++;
                }
            }
            tj5Var.i(groupCallParticipant, f * 15.0f);
        }
    }

    @Override
    public final void show() {
        super.show();
        C1();
    }

    public final void t1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.U4 = i;
        this.V4 = i2;
        this.W4 = i3;
        this.X4 = i4;
        this.Y4 = i5;
        this.Z4 = i6;
        this.a5 = i7;
        this.b5 = i8;
        this.c5 = i9;
        this.d5 = i10;
        this.e5 = i11;
        this.f5 = i12;
        this.g5 = i13;
        this.h5 = i14;
        this.i5 = i15;
        this.j5 = i16;
    }

    public final void u1(float f) {
        hl5 hl5Var;
        int M;
        int i;
        float f2;
        this.r2 = f;
        this.I1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) hl5Var.getLayoutParams()).topMargin));
        float M2 = f - cn.M(74.0f);
        int i2 = ((this.u0 + M2) > (a.getCurrentActionBarHeight() << 1) ? 1 : ((this.u0 + M2) == (a.getCurrentActionBarHeight() << 1) ? 0 : -1));
        tj5 tj5Var = this.S3;
        nj5 nj5Var = this.X2;
        kj5 kj5Var = this.W2;
        if (i2 < 0) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M2) - this.u0) / (a.getCurrentActionBarHeight() + ((M - this.u0) - cn.M(14.0f))));
            if (cn.S1()) {
                f2 = 17.0f;
            } else {
                f2 = 13.0f;
            }
            i = (int) (cn.M(f2) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = ds1.f(min, 0.1f, 1.2f, 1.0f);
            kj5Var.setScaleX(Math.max(0.9f, f3));
            kj5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            kj5Var.setAlpha((1.0f - tj5Var.c) * Math.max(0.0f, f4));
            nj5Var.setScaleX(Math.max(0.9f, f3));
            nj5Var.setScaleY(Math.max(0.9f, f3));
            nj5Var.setAlpha((1.0f - tj5Var.c) * Math.max(0.0f, f4));
        } else {
            kj5Var.setScaleX(1.0f);
            kj5Var.setScaleY(1.0f);
            kj5Var.setAlpha(1.0f - tj5Var.c);
            nj5Var.setScaleX(1.0f);
            nj5Var.setScaleY(1.0f);
            nj5Var.setAlpha(1.0f - tj5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        mk5 mk5Var = this.J1;
        if (mk5Var != null) {
            mk5Var.setTranslationY(Math.max(cn.M(4.0f), (f - cn.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            gj5 gj5Var = this.n1;
            gj5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            gj5Var.invalidate();
        }
        if (i == 3) {
            L0();
            K0();
            M0();
            H0();
            this.b.invalidate();
        }
        if (i == 4) {
            K0();
            this.y1.invalidate();
            this.z1.invalidate();
        }
        if (i == 5) {
            K0();
            this.b.invalidate();
        }
    }

    public final boolean w1(android.view.View r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.w1(android.view.View):boolean");
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            xs5 xs5Var = new xs5(8, null, getContext(), true);
            this.e2 = xs5Var;
            xs5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, mgf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = hh2.W(this.R2);
            xs5 xs5Var2 = this.e2;
            if (W) {
                xs5Var2.setText(xo6.M0(2131742907, null));
            } else {
                xs5Var2.setText(xo6.M0(2131742789, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-cn.m);
        this.e2.c(view);
    }

    public final void y1() {
        fh2 fh2Var = this.S2;
        if (fh2Var != null && fh2Var.b != null) {
            TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
            fh2 fh2Var2 = this.S2;
            togglegroupcallsettings.call = fh2Var2.h(fh2Var2.a);
            togglegroupcallsettings.join_muted = Boolean.valueOf(this.S2.b.join_muted);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
            pv3 pv3Var = Utilities.d;
            Objects.requireNonNull(pv3Var);
            connectionsManager.sendRequestTyped(togglegroupcallsettings, new dj2(pv3Var, (byte) 0), new ui5(this, (byte) 1));
        }
    }

    public final void z0(boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.z0(boolean):void");
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        fh2 fh2Var = this.S2;
        u9d u9dVar = this.t1;
        u9d u9dVar2 = this.p1;
        u9d u9dVar3 = this.r1;
        u9d u9dVar4 = this.o1;
        u9d u9dVar5 = this.q1;
        u9d u9dVar6 = this.s1;
        u9d u9dVar7 = this.u1;
        boolean z11 = true;
        gj5 gj5Var = this.n1;
        boolean z12 = false;
        if (fh2Var != null && !fh2Var.k()) {
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.S2.d.f(fi7.F1(this.t2));
            if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !C0()) {
                z5 = true;
            } else {
                z5 = false;
            }
            Boolean bool = this.l5;
            if (bool != null) {
                z6 = bool.booleanValue();
            } else {
                TLRPC.GroupCall groupCall = this.S2.b;
                if (groupCall != null && groupCall.messages_enabled) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if ((!z5 && this.S2.c()) || z4) {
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
            if (t5) {
                z9 = false;
            } else {
                z12 = z10;
            }
            gj5Var.c(u9dVar7, true, z);
            gj5Var.c(u9dVar6, true, z);
            gj5Var.c(u9dVar5, z8, z);
            gj5Var.c(u9dVar4, z12, z);
            gj5Var.c(u9dVar3, z7, z);
            gj5Var.c(u9dVar2, z9, z);
            gj5Var.c(u9dVar, z6, z);
            return;
        }
        if (this.N2 > 0.1f) {
            z2 = true;
        } else {
            z2 = false;
        }
        gj5Var.c(u9dVar7, z2, z);
        if (this.N2 > 0.1f) {
            z3 = true;
        } else {
            z3 = false;
        }
        gj5Var.c(u9dVar6, z3, z);
        if (this.N2 <= 0.1f) {
            z11 = false;
        }
        gj5Var.c(u9dVar3, z11, z);
        gj5Var.c(u9dVar5, false, z);
        gj5Var.c(u9dVar4, false, z);
        gj5Var.c(u9dVar2, false, z);
        gj5Var.c(u9dVar, false, z);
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
    public final void onMediaStateUpdated(int i, int i2) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
