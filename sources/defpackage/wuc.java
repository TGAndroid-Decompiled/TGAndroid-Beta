package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;
public final class wuc implements VoIPService.StateListener, nv7 {
    public static wuc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ku5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public nwc G;
    public boolean G0;
    public vuc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public jvc M0;
    public ylc N;
    public hxc N0;
    public qyb O;
    public hxc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public r64 V;
    public float V0;
    public float W0;
    public float X0;
    public suc Y;
    public float Y0;
    public euc Z;
    public float Z0;
    public final int a;
    public euc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public fxb c0;
    public float c1;
    public final TLRPC.User d;
    public qwc d0;
    public int d1;
    public oxc e;
    public qwc e0;
    public int e1;
    public oxc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public oxc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public ttc j0;
    public boolean j1;
    public qwc k1;
    public boolean l1;
    public boolean m0;
    public tuc n;
    public boolean n0;
    public quc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public ruc s;
    public boolean s0;
    public float t0;
    public puc u0;
    public int v0;
    public gxc w;
    public AccessibilityManager w0;
    public dxc x;
    public ixc y;
    public boolean z0;
    public final stc r = new stc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final tjb Q0 = new tjb(this, (byte) 21);
    public final huc S0 = new huc(this, (byte) 12);
    public final huc T0 = new huc(this, (byte) 13);
    public float f1 = 1.0f;

    public wuc(int i) {
        this.a = i;
        this.c = lj7.s1(i).X1(Long.valueOf(dlc.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.q0 = -1;
        this.p0 = sharedState.getCallState();
        rv7.e().b(this, rv7.T4);
        rv7.f(i).b(this, rv7.R4);
        rv7.e().b(this, rv7.n4);
        rv7.e().b(this, rv7.F2);
        rv7.e().b(this, rv7.L5);
    }

    public static void h(int[] iArr, int i) {
        wuc wucVar = m1;
        if (wucVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    wucVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    wucVar.i(new gxa((byte) 12));
                } else if (!wucVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    hvc.h(wucVar.b, new huc(wucVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    wucVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    wucVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int size;
        int size2;
        float f;
        wuc wucVar = m1;
        if (wucVar != null && wucVar.u0.getParent() == null) {
            wuc wucVar2 = m1;
            if (wucVar2 != null) {
                wucVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                puc pucVar = m1.u0;
                if (pucVar != null) {
                    pucVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (nvc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                wuc wucVar3 = new wuc(i);
                wucVar3.b = activity;
                m1 = wucVar3;
                puc pucVar2 = new puc(activity, !z, wucVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                pucVar2.setLockOnScreen(m1.J0);
                wucVar3.u0 = pucVar2;
                guc gucVar = new guc(wucVar3, (byte) 3);
                WeakHashMap weakHashMap = rrc.a;
                jrc.i(pucVar2, gucVar);
                ((WindowManager) activity.getSystemService("window")).addView(pucVar2, axc.a());
                wucVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                wucVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                ruc rucVar = new ruc(wucVar3, activity);
                rucVar.setClipToPadding(false);
                rucVar.setClipChildren(false);
                rucVar.setBackgroundColor(-16777216);
                wucVar3.x();
                wucVar3.s = rucVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                stc stcVar = wucVar3.r;
                wucVar3.w = new gxc(activity, z2, stcVar);
                qwc qwcVar = new qwc(activity, false, true, false, false);
                wucVar3.d0 = qwcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                qwcVar.d.setScalingType(scalingType);
                wucVar3.d0.d.setEnableHardwareScaler(true);
                wucVar3.d0.d.setRotateTextureWithScreen(true);
                wucVar3.d0.b0 = (byte) 1;
                rucVar.addView(wucVar3.w, h3f.c(-1.0f, -1));
                TLRPC.User user = wucVar3.d;
                dxc dxcVar = new dxc(activity, user, stcVar);
                wucVar3.x = dxcVar;
                rucVar.addView(dxcVar, h3f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ye6.e(512)) {
                    int i3 = cyb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new mxa(0);
                    }
                }
                wucVar3.y = view;
                rucVar.addView((View) view, h3f.c(220.0f, -1));
                rucVar.addView(wucVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new hf0(orientation, new int[]{-14994098, -14328963}).f(akd.J2(1), new f0c(wucVar3, (byte) 1), 0L);
                euc eucVar = new euc(activity);
                wucVar3.Z = eucVar;
                eucVar.setDelegate(new guc(wucVar3, (byte) 2));
                wucVar3.Z.d(1.0f, 1.0f);
                wucVar3.b0 = true;
                qwc qwcVar2 = new qwc(activity, true, false);
                wucVar3.e0 = qwcVar2;
                qwcVar2.d.setIsCamera(true);
                wucVar3.e0.d.setUseCameraRotation(true);
                wucVar3.Z.setOnTapListener(new iuc(wucVar3, (byte) 1));
                wucVar3.e0.d.setMirror(true);
                wucVar3.Z.addView(wucVar3.e0);
                euc eucVar2 = new euc(activity);
                wucVar3.a0 = eucVar2;
                eucVar2.T = true;
                eucVar2.c(true, false);
                fxb fxbVar = new fxb(activity);
                wucVar3.c0 = fxbVar;
                fxbVar.setEnableHardwareScaler(true);
                wucVar3.c0.setIsCamera(false);
                wucVar3.c0.setFpsReduction(30.0f);
                wucVar3.c0.setScalingType(scalingType);
                wucVar3.a0.addView(wucVar3.c0, h3f.e(-1, -2, 17));
                wucVar3.a0.setOnTapListener(new iuc(wucVar3, (byte) 2));
                wucVar3.a0.setVisibility(8);
                rucVar.addView(wucVar3.Z, h3f.c(-2.0f, -2));
                rucVar.addView(wucVar3.a0);
                View view2 = new View(activity);
                wucVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, hp2.o(-16777216, 127)}));
                rucVar.addView(wucVar3.h0, h3f.e(-1, 160, 80));
                View view3 = new View(activity);
                wucVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{hp2.o(-16777216, 102), 0}));
                rucVar.addView(wucVar3.i0, h3f.e(-1, 160, 48));
                qyb qybVar = new qyb((byte) 21, activity, wucVar3);
                wucVar3.O = qybVar;
                qybVar.setOrientation(0);
                wucVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
                wucVar3.O.setClipToPadding(false);
                wucVar3.O.setContentDescription(hi6.M0(2131742856, null));
                wucVar3.O.setOnClickListener(new iuc(wucVar3, (byte) 3));
                wucVar3.Q = new w8(activity, stcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                wucVar3.P = frameLayout;
                frameLayout.addView(wucVar3.Q, h3f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                wucVar3.P.setVisibility(8);
                wucVar3.P.setOnClickListener(new iuc(wucVar3, (byte) 4));
                h7 h7Var = new h7(activity, stcVar);
                wucVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                wucVar3.T = textView;
                textView.setText(hi6.M0(2131743045, null));
                wucVar3.T.setTextSize(1, 15.0f);
                wucVar3.T.setTypeface(bm.o());
                wucVar3.T.setTextColor(-1);
                wucVar3.T.setGravity(17);
                ny0 ny0Var = new ny0((byte) 9, activity, wucVar3);
                wucVar3.U = ny0Var;
                ny0Var.setTextSize(1, 15.0f);
                wucVar3.U.setTextColor(-1);
                wucVar3.U.setGravity(17);
                wucVar3.U.setText(hi6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(rlc.k(user, true), wucVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
                wucVar3.S.setVisibility(8);
                wucVar3.S.addView(wucVar3.T);
                wucVar3.S.addView(wucVar3.U, h3f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                wucVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    mf0 mf0Var = new mf0(activity);
                    mf0[] mf0VarArr = wucVar3.W;
                    mf0VarArr[i6] = mf0Var;
                    mf0VarArr[i6].getImageReceiver().S0 = true;
                    qyb qybVar2 = wucVar3.O;
                    mf0 mf0Var2 = mf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    qybVar2.addView(mf0Var2, h3f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                suc sucVar = new suc(wucVar3, activity);
                wucVar3.Y = sucVar;
                sucVar.setOrientation(1);
                wucVar3.Y.setFocusable(true);
                wucVar3.Y.setFocusableInTouchMode(true);
                wucVar3.E = new ku5(activity);
                ad0 ad0Var = new ad0((yxb) null);
                ad0Var.q(user);
                ku5 ku5Var = wucVar3.E;
                int i7 = wucVar3.a;
                ku5Var.b.n(st5.m(i7, 0, user), null, ad0Var, user);
                wucVar3.E.setRoundRadius(bm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                wucVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                wucVar3.F.setText(qy3.m(by2.m(0, user.first_name, user.last_name), wucVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                wucVar3.F.setMaxLines(2);
                wucVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                wucVar3.F.setTextColor(-1);
                wucVar3.F.setGravity(1);
                wucVar3.F.setImportantForAccessibility(2);
                wucVar3.Y.addView(wucVar3.F, h3f.t(-2, -2, 1, 8, 0, 8, 6));
                ?? frameLayout2 = new FrameLayout(activity);
                frameLayout2.a = new TextView[2];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    frameLayout2.a[i8] = new TextView(activity);
                    frameLayout2.a[i8].setTextSize(1, 15.0f);
                    frameLayout2.a[i8].setTextColor(-1);
                    frameLayout2.a[i8].setGravity(1);
                    frameLayout2.addView(frameLayout2.a[i8]);
                    i8++;
                }
                FrameLayout frameLayout3 = new FrameLayout(activity);
                frameLayout2.c = frameLayout3;
                yw8 yw8Var = new yw8(frameLayout2, activity, stcVar);
                yw8Var.setTextSize(1, 15.0f);
                yw8Var.setTextColor(-1);
                yw8Var.setGravity(1);
                yw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
                yw8Var.setText(hi6.M0(2131742771, null));
                frameLayout3.addView(yw8Var, h3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, h3f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, h3f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131742807, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new buc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                rwc rwcVar = new rwc(activity);
                frameLayout2.d = rwcVar;
                frameLayout2.addView(rwcVar, h3f.c(-2.0f, -1));
                wucVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = rrc.a;
                frameLayout2.setImportantForAccessibility(4);
                wucVar3.Y.addView(wucVar3.G, h3f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    vuc vucVar = new vuc(activity);
                    wucVar3.H = vucVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            vucVar.setVisibility(8);
                            wucVar3.Y.addView(wucVar3.H, h3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                        } else {
                            size = 0;
                        }
                    } else {
                        size = groupParticipants.size();
                    }
                    int max = Math.max(i10, size);
                    if (groupParticipants == null) {
                        size2 = 0;
                    } else {
                        size2 = groupParticipants.size();
                    }
                    int min = Math.min(3, size2);
                    rd0 rd0Var = vucVar.b;
                    rd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        rd0Var.j(i11, i7, lj7.s1(i7).b2(si3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    rd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && si3.n(groupParticipants.get(0).peer) == j2))) {
                        vucVar.setVisibility(8);
                    } else {
                        vucVar.c = new tub(hi6.H(',', "Participants", max), 14.0f, bm.o());
                        vucVar.setVisibility(0);
                        vucVar.invalidate();
                    }
                    wucVar3.Y.addView(wucVar3.H, h3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                wucVar3.Y.setClipChildren(false);
                wucVar3.Y.setClipToPadding(false);
                wucVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
                wucVar3.V = new r64(activity);
                wucVar3.R = new sp0(activity, stcVar);
                wucVar3.V.setAlpha(0.0f);
                wucVar3.R.setVisibility(8);
                rucVar.addView(wucVar3.E, h3f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.Y, h3f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.P, h3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.S, h3f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.O, h3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.V, h3f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                rucVar.addView(wucVar3.R, h3f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                wucVar3.j0 = new ttc(activity);
                wucVar3.e = new oxc(activity, stcVar);
                wucVar3.f = new oxc(activity, stcVar);
                wucVar3.h = new oxc(activity, stcVar);
                wucVar3.n = new twc(activity, 52.0f);
                wucVar3.e.setTranslationY(bm.M(100.0f));
                wucVar3.e.setScaleX(0.0f);
                wucVar3.e.setScaleY(0.0f);
                wucVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                wucVar3.f.setTranslationY(bm.M(100.0f));
                wucVar3.f.setScaleX(0.0f);
                wucVar3.f.setScaleY(0.0f);
                wucVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                wucVar3.h.setTranslationY(bm.M(100.0f));
                wucVar3.h.setScaleX(0.0f);
                wucVar3.h.setScaleY(0.0f);
                wucVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                wucVar3.n.setTranslationY(bm.M(100.0f));
                wucVar3.n.setScaleX(0.0f);
                wucVar3.n.setScaleY(0.0f);
                wucVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                wucVar3.j0.addView(wucVar3.e);
                wucVar3.j0.addView(wucVar3.f);
                wucVar3.j0.addView(wucVar3.h);
                wucVar3.j0.addView(wucVar3.n);
                o4 o4Var = new o4(activity);
                wucVar3.f0 = o4Var;
                o4Var.setListener(new uuc(wucVar3));
                wucVar3.f0.setScaleX(1.15f);
                wucVar3.f0.setScaleY(1.15f);
                rucVar.addView(wucVar3.j0, h3f.e(-1, -2, 80));
                if (bm.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                rucVar.addView(wucVar3.f0, h3f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                wucVar3.J = imageView;
                imageView.setBackground(cyb.c0(hp2.o(-1, 76), 1, -1));
                wucVar3.J.setImageResource(2131232055);
                wucVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                rucVar.addView(wucVar3.J, h3f.e(56, 56, 53));
                r9f.a(wucVar3.J);
                ImageView imageView2 = new ImageView(activity);
                wucVar3.I = imageView2;
                imageView2.setBackground(cyb.c0(hp2.o(-1, 76), 1, -1));
                wucVar3.I.setImageResource(2131232090);
                wucVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                wucVar3.I.setContentDescription(hi6.M0(2131753742, null));
                rucVar.addView(wucVar3.I, h3f.e(56, 56, 51));
                r9f.a(wucVar3.I);
                m51 m51Var = new m51(activity, (byte) 5);
                wucVar3.L = m51Var;
                m51Var.setContentDescription(hi6.M0(2131742793, null));
                wucVar3.L.setBackground(cyb.c0(hp2.o(-1, 76), 1, -1));
                wucVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
                rucVar.addView(wucVar3.L, h3f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                wucVar3.L.setAlpha(0.0f);
                wucVar3.L.setOnClickListener(new iuc(wucVar3, (byte) 5));
                wucVar3.I.setOnClickListener(new iuc(wucVar3, (byte) 6));
                wucVar3.J.setOnClickListener(new fsb(wucVar3, activity, (byte) 16));
                if (wucVar3.u0.b) {
                    wucVar3.I.setVisibility(8);
                    wucVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = stcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(bm.M(14.0f));
                wucVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                wucVar3.M0.setOnViewsUpdated(new huc(wucVar3, (byte) 5));
                rucVar.addView(wucVar3.M0, h3f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                hxc hxcVar = new hxc(activity, 3, stcVar, true);
                hxcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                hxcVar.L = alignment;
                hxcVar.d = -1L;
                hxcVar.r0 = new huc(wucVar3, (byte) 6);
                hxcVar.U = true;
                hxcVar.h = bm.M(320.0f);
                hxcVar.e = true;
                hxcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                hxcVar.r(8.0f);
                wucVar3.N0 = hxcVar;
                hxcVar.u(hi6.M0(2131743810, null));
                rucVar.addView(wucVar3.N0, h3f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                hxc hxcVar2 = new hxc(activity, 1, stcVar, false);
                hxcVar2.q(true);
                hxcVar2.L = alignment;
                hxcVar2.d = 4000L;
                hxcVar2.U = true;
                hxcVar2.h = bm.M(320.0f);
                hxcVar2.e = true;
                hxcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                hxcVar2.r(8.0f);
                wucVar3.O0 = hxcVar2;
                hxcVar2.u(hi6.M0(2131742856, null));
                rucVar.addView(wucVar3.O0, h3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                wucVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!wucVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wucVar3.U0 = z3;
                    }
                    wucVar3.f();
                }
                pucVar2.addView(rucVar);
                if (z) {
                    wucVar3.F0 = 0.0f;
                    wucVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        wucVar3.d0.setStub(nvc.d().s);
                        wucVar3.e0.setStub(nvc.d().r);
                    }
                    wucVar3.u0.setAlpha(0.0f);
                    wucVar3.y();
                    wucVar3.E0 = true;
                    nvc.T = true;
                    if (nvc.V == null) {
                        wucVar3.L0.d();
                        bm.g3(new huc(wucVar3, (byte) 11), 32L);
                    } else {
                        nvc.U.getClass();
                        throw null;
                    }
                } else {
                    wucVar3.F0 = 1.0f;
                    wucVar3.x();
                }
                ovc.b();
            }
        }
    }

    public final ValueAnimator a(boolean z) {
        char c;
        float measuredWidth;
        final float measuredHeight;
        final float f;
        final boolean z2;
        final float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        boolean z3;
        this.Z.animate().cancel();
        float f9 = nvc.d().d.x + nvc.d().F;
        float f10 = nvc.d().d.y + nvc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        nvc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        euc eucVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = eucVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.i(nvc.d().f, 0.25f, 0.4f, (nvc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - bm.M(4.0f);
                f8 = ds1.i(nvc.d().h, 0.25f, 0.4f, (nvc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - bm.M(4.0f);
                z3 = true;
            } else {
                c = 0;
                f7 = 0.0f;
                measuredWidth = 1.0f;
                f8 = 1.0f;
                z3 = false;
            }
            float f12 = f7;
            measuredHeight = f8;
            z2 = z3;
            f = f12;
        } else {
            c = 0;
            measuredWidth = f9 - ((eucVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = bm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (bm.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            nvc.U.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f13);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(M);
                this.Z.setAlpha(f11);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.d0.setRoundCorners((bm.M(6.0f) * 1.0f) / 0.25f);
        } else {
            f3 = 0.25f;
        }
        if (z) {
            f5 = 1.0f;
            f4 = 0.0f;
        } else {
            f4 = 1.0f;
            f5 = 0.0f;
        }
        float[] fArr = new float[2];
        fArr[c] = f5;
        fArr[1] = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            f6 = 0.0f;
        } else {
            f6 = 1.0f;
        }
        this.F0 = f6;
        x();
        final float f14 = f3;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f15 = 1.0f - floatValue;
                wuc wucVar = wuc.this;
                wucVar.F0 = f15;
                wucVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    wucVar.Z.setScaleX(f16);
                    wucVar.Z.setScaleY(f16);
                    wucVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    wucVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    wucVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    wucVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                wucVar.d0.setScaleX(f17);
                wucVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                wucVar.d0.setTranslationX(f19);
                wucVar.d0.setTranslationY(f20);
                wucVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!wucVar.Z.Q) {
                    wucVar.e0.d(false, floatValue);
                }
                wucVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        rv7.e().n(this, rv7.T4);
        rv7.f(this.a).n(this, rv7.R4);
        rv7.e().n(this, rv7.n4);
        rv7.e().n(this, rv7.F2);
        rv7.e().n(this, rv7.L5);
        ylc ylcVar = this.N;
        if (ylcVar != null) {
            ylcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            dxc dxcVar = this.x;
            if (dxcVar.L && z != dxcVar.F) {
                dxcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                dxcVar.c = ofFloat;
                ofFloat.addUpdateListener(new cxc(dxcVar, (byte) 1));
                dxcVar.c.setInterpolator(f73.f);
                dxcVar.c.setDuration(200L);
                dxcVar.c.start();
            }
            if (z) {
                int i = goa.b1;
                if (i < 2) {
                    goa.b1 = i + 2;
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", goa.b1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(f73.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                f73 f73Var = f73.f;
                ct8.u(translationY, f73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new muc(this, (byte) 3)).setInterpolator(f73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                f73 f73Var2 = f73.f;
                duration.setInterpolator(f73Var2).setListener(new fj4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(f73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new muc(this, (byte) 4)).setDuration(250L).setInterpolator(f73Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == rv7.n4) {
            v(true);
        } else if (i == rv7.F2) {
            this.u0.b();
        } else if (i == rv7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == rv7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        wuc wucVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            wucVar = this;
            ofFloat.addUpdateListener(new zw4(wucVar, this.f1, this.Y0, this.Z0, (byte) 2));
            wucVar.i1.addListener(new muc(wucVar, (byte) 0));
            wucVar.i1.setDuration(350L);
            wucVar.i1.setInterpolator(f73.f);
            wucVar.i1.start();
        } else {
            wucVar = this;
        }
        wucVar.h1 = false;
        wucVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new nuc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ouc(this), EglBase.CONFIG_PLAIN, new xuc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            quc qucVar = this.o0;
            if (qucVar != null) {
                qucVar.a(false, false);
            } else if (this.m0 && this.n0 && this.H0) {
                this.H0 = false;
                this.Z.setRelativePosition(this.a0);
                this.b0 = false;
                this.q0 = this.p0;
                y();
            } else if (this.C0) {
                c(false);
            } else if (this.S.getVisibility() == 8) {
                if (this.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting()) {
                    if (!this.G0 && m1 != null) {
                        this.G0 = true;
                        if (VoIPService.getSharedInstance() != null) {
                            int measuredHeight = m1.u0.getMeasuredHeight();
                            wuc wucVar = m1;
                            nvc.f(wucVar.b, wucVar.a, wucVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                nvc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (nvc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            f73 f73Var = f73.f;
                            duration.setInterpolator(f73Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            nvc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new muc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(f73Var);
                            a.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.u0.b();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.f0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.f0;
            ValueAnimator valueAnimator = o4Var.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.c0 = null;
                o4Var.V.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.f0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.f0;
        ValueAnimator valueAnimator2 = o4Var2.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.c0 = null;
            o4Var2.V.stop();
        }
        this.n.c(2131230921, -1, -1041108, 1.0f, true, hi6.M0(2131742965, null), false, false);
        this.e.d(5, false, false);
        this.h.d(1, false, false);
        this.f.d(3, true, false);
        this.n.setVisibility(0);
        this.e.setVisibility(0);
        this.h.setVisibility(0);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.e.setAlpha(0.0f);
        this.h.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = bm.M(24.0f);
        final int M2 = bm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                wuc wucVar = wuc.this;
                wucVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                wucVar.f0.requestLayout();
            }
        });
        o4 o4Var3 = this.f0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.f0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.f0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, View.ALPHA, o4Var5.getAlpha(), this.f0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new z88(this, runnable, (byte) 24));
        animatorSet.start();
        bm.g3(new huc(this, (byte) 7), 133L);
    }

    public final void j(oxc oxcVar, VoIPService voIPService) {
        if (!this.n0) {
            oxcVar.d(2, false, false);
            oxcVar.setOnBtnClickedListener(null);
            oxcVar.setEnabled(false);
            return;
        }
        oxcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            oxcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            oxcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        oxcVar.setOnBtnClickedListener(new ed8(this, voIPService, oxcVar, (byte) 19));
    }

    public final void k(oxc oxcVar, VoIPService voIPService, boolean z) {
        oxcVar.d(1, voIPService.isMicMute(), false);
        euc eucVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = eucVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            eucVar.L = f;
            eucVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = eucVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            eucVar.g0 = ofFloat;
            ofFloat.addUpdateListener(eucVar.h0);
            eucVar.g0.setDuration(150L);
            eucVar.g0.start();
        }
        oxcVar.setOnBtnClickedListener(new guc(this, (byte) 4));
    }

    public final void l(final oxc oxcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            oxcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            oxcVar.d(5, true, false);
        } else {
            oxcVar.d(5, false, false);
            i = 1;
        }
        oxcVar.setEnabled(true);
        oxcVar.setOnBtnClickedListener(new mxc() {
            @Override
            public final void c(nxc nxcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    wuc wucVar = wuc.this;
                    bm.r(wucVar.S0);
                    wucVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(wucVar.b, false, Integer.valueOf(i));
                    wucVar.l(oxcVar, voIPService);
                }
            }
        });
    }

    public final void m(oxc oxcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    oxcVar.d(3, false, z);
                } else {
                    oxcVar.d(3, false, z);
                }
            } else {
                oxcVar.d(3, true, z);
            }
            oxcVar.setOnBtnClickedListener(new guc(this, (byte) 5));
            oxcVar.setEnabled(true);
            return;
        }
        oxcVar.d(3, true, false);
        oxcVar.setOnClickListener(null);
        oxcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ku5 ku5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ku5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ku5 ku5Var2 = this.E;
                        if (z2) {
                            ku5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                        } else {
                            ku5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-bm.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(bm.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ku5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(f73.f).setListener(new muc(this, (byte) 8)).start();
            }
        } else {
            ku5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ku5 ku5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ku5Var3.setVisibility(i);
        }
        ku5 ku5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ku5Var4.setTag(num);
    }

    @Override
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        this.q0 = this.p0;
        y();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        this.q0 = this.p0;
        if (i2 == 2 && !this.U0) {
            this.U0 = true;
        }
        ovc.b();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        gxc gxcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (gxcVar = this.w) != null) {
            int i2 = gxcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                bm.g3(new omc(this, i, (byte) 2), 400L);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        int i2 = this.p0;
        if (i2 != i) {
            this.q0 = i2;
            this.p0 = i;
            if (this.u0 != null) {
                y();
            }
        }
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
        this.q0 = this.p0;
        if (z && !this.U0) {
            this.U0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        de deVar = new de(0, null, this.b);
        boolean[] zArr = new boolean[3];
        deVar.S = hi6.M0(2131742962, null);
        deVar.U = charSequence;
        deVar.m0 = hi6.M0(2131747473, null);
        deVar.n0 = null;
        deVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                ezb.X(textView, cyb.k7, deVar.j1);
            }
        }
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnDismissListener(new yi8(this, (byte) 15));
    }

    public final void q(int i, boolean z) {
        boolean z2;
        boolean z3;
        AnimatorSet animatorSet;
        if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
            this.Z.setUiVisible(this.x0);
        }
        if (!z && (animatorSet = this.A0) != null) {
            animatorSet.removeAllListeners();
            this.A0.cancel();
        }
        euc eucVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (eucVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    euc eucVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(eucVar2, View.ALPHA, eucVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        euc eucVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(eucVar3, View.SCALE_X, eucVar3.getScaleX(), 0.7f);
                        euc eucVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(eucVar4, View.SCALE_Y, eucVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new muc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(f73.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                eucVar.setVisibility(8);
            }
        } else {
            if (eucVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            euc eucVar5 = this.Z;
            if (z) {
                if (eucVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
                    if (this.Z.getVisibility() == 8) {
                        this.Z.setAlpha(0.0f);
                        this.Z.setScaleX(0.7f);
                        this.Z.setScaleY(0.7f);
                        this.Z.setVisibility(0);
                    }
                    AnimatorSet animatorSet4 = this.A0;
                    if (animatorSet4 != null) {
                        animatorSet4.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.Z, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_Y, 0.7f, 1.0f));
                    this.A0 = animatorSet5;
                    animatorSet5.setDuration(150L).start();
                }
            } else {
                eucVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                euc eucVar6 = this.Z;
                if (eucVar6.E < 0.0f) {
                    eucVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            euc eucVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            eucVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            huc hucVar = this.S0;
            bm.r(hucVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(hucVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        String M0;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                if (!this.n0) {
                    M0 = hi6.M0(2131754727, null);
                } else {
                    M0 = hi6.M0(2131754728, null);
                }
                this.s.announceForAccessibility(M0);
            }
            if (!this.n0) {
                if (this.o0 == null) {
                    sharedInstance.createCaptureDevice(false);
                    if (!sharedInstance.isFrontFaceCamera()) {
                        sharedInstance.switchCamera();
                    }
                    this.u0.setLockOnScreen(true);
                    int[] iArr = new int[2];
                    this.f.getLocationOnScreen(iArr);
                    quc qucVar = new quc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = qucVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        qucVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                    }
                    this.s.addView(this.o0);
                    return;
                }
                return;
            }
            this.e0.c();
            sharedInstance.setVideoState(false, 0);
            sharedInstance.clearCamera();
            this.q0 = this.p0;
            y();
        }
    }

    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new j7((byte) 4).setDuration(250L);
                f73 f73Var = f73.f;
                transitionSet.addTransition(duration.setInterpolator(f73Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(f73Var));
                transitionSet.excludeChildren(twc.class, true);
                transitionSet.excludeChildren(oxc.class, true);
                TransitionManager.beginDelayedTransition(this.j0, transitionSet);
            }
            int i = this.p0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i != 15 && i != 17) {
                if (m1 == null) {
                    return;
                }
                if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                    j(this.e, sharedInstance);
                    if (this.x0) {
                        this.L.setTag(1);
                        this.L.animate().alpha(1.0f).start();
                    }
                } else {
                    l(this.e, sharedInstance);
                    this.L.setTag(null);
                    this.L.animate().alpha(0.0f).start();
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(2131230921, -1, -1041108, 1.0f, true, hi6.M0(2131742965, null), false, z);
                this.n.setOnClickListener(new iuc(this, (byte) 0));
            } else {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                        j(this.e, sharedInstance);
                        if (this.x0) {
                            this.L.animate().alpha(1.0f).start();
                        }
                    } else {
                        l(this.e, sharedInstance);
                        this.L.animate().alpha(0.0f).start();
                    }
                    m(this.f, sharedInstance, false);
                    k(this.h, sharedInstance, z);
                } else {
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.h.setVisibility(8);
                }
                this.n.setVisibility(8);
            }
            if (this.e.getVisibility() == 0) {
                this.e.f = 0;
                i2 = 16;
            }
            if (this.f.getVisibility() == 0) {
                this.f.f = i2;
                i2 += 16;
            }
            if (this.h.getVisibility() == 0) {
                this.h.f = i2;
                i2 += 16;
            }
            if (this.n.getVisibility() == 0) {
                this.n.G = i2;
            }
            w();
        }
    }

    public final void v(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuc.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230919;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230927;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230923;
        } else {
            i = 2131230924;
        }
        int i2 = this.K;
        m51 m51Var = this.L;
        if (i2 != i) {
            bm.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(hp2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(hp2.o(-16777216, (int) (127.5f * this.F0)));
        ruc rucVar = this.s;
        if (rucVar != null) {
            rucVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wuc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
