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
public final class yuc implements VoIPService.StateListener, ov7 {
    public static yuc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public lu5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public qwc G;
    public boolean G0;
    public xuc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public lvc M0;
    public amc N;
    public kxc N0;
    public syb O;
    public kxc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public s64 V;
    public float V0;
    public float W0;
    public float X0;
    public uuc Y;
    public float Y0;
    public guc Z;
    public float Z0;
    public final int a;
    public guc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public hxb c0;
    public float c1;
    public final TLRPC.User d;
    public twc d0;
    public int d1;
    public rxc e;
    public twc e0;
    public int e1;
    public rxc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public rxc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public vtc j0;
    public boolean j1;
    public twc k1;
    public boolean l1;
    public boolean m0;
    public vuc n;
    public boolean n0;
    public suc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public tuc s;
    public boolean s0;
    public float t0;
    public ruc u0;
    public int v0;
    public jxc w;
    public AccessibilityManager w0;
    public gxc x;
    public lxc y;
    public boolean z0;
    public final utc r = new utc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final wjb Q0 = new wjb(this, (byte) 21);
    public final juc S0 = new juc(this, (byte) 12);
    public final juc T0 = new juc(this, (byte) 13);
    public float f1 = 1.0f;

    public yuc(int i) {
        this.a = i;
        this.c = mj7.s1(i).X1(Long.valueOf(glc.h(i).e()));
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
        sv7.e().b(this, sv7.T4);
        sv7.f(i).b(this, sv7.R4);
        sv7.e().b(this, sv7.n4);
        sv7.e().b(this, sv7.F2);
        sv7.e().b(this, sv7.L5);
    }

    public static void h(int[] iArr, int i) {
        yuc yucVar = m1;
        if (yucVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    yucVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    yucVar.i(new hxa((byte) 12));
                } else if (!yucVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    jvc.h(yucVar.b, new juc(yucVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    yucVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    yucVar.t();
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
        yuc yucVar = m1;
        if (yucVar != null && yucVar.u0.getParent() == null) {
            yuc yucVar2 = m1;
            if (yucVar2 != null) {
                yucVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                ruc rucVar = m1.u0;
                if (rucVar != null) {
                    rucVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (pvc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                yuc yucVar3 = new yuc(i);
                yucVar3.b = activity;
                m1 = yucVar3;
                ruc rucVar2 = new ruc(activity, !z, yucVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                rucVar2.setLockOnScreen(m1.J0);
                yucVar3.u0 = rucVar2;
                iuc iucVar = new iuc(yucVar3, (byte) 3);
                WeakHashMap weakHashMap = trc.a;
                lrc.i(rucVar2, iucVar);
                ((WindowManager) activity.getSystemService("window")).addView(rucVar2, dxc.a());
                yucVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                yucVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                tuc tucVar = new tuc(yucVar3, activity);
                tucVar.setClipToPadding(false);
                tucVar.setClipChildren(false);
                tucVar.setBackgroundColor(-16777216);
                yucVar3.x();
                yucVar3.s = tucVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                utc utcVar = yucVar3.r;
                yucVar3.w = new jxc(activity, z2, utcVar);
                twc twcVar = new twc(activity, false, true, false, false);
                yucVar3.d0 = twcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                twcVar.d.setScalingType(scalingType);
                yucVar3.d0.d.setEnableHardwareScaler(true);
                yucVar3.d0.d.setRotateTextureWithScreen(true);
                yucVar3.d0.b0 = (byte) 1;
                tucVar.addView(yucVar3.w, j3f.c(-1.0f, -1));
                TLRPC.User user = yucVar3.d;
                gxc gxcVar = new gxc(activity, user, utcVar);
                yucVar3.x = gxcVar;
                tucVar.addView(gxcVar, j3f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ze6.e(512)) {
                    int i3 = eyb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new nxa(0);
                    }
                }
                yucVar3.y = view;
                tucVar.addView((View) view, j3f.c(220.0f, -1));
                tucVar.addView(yucVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new hf0(orientation, new int[]{-14994098, -14328963}).f(ckd.J2(1), new h0c(yucVar3, (byte) 1), 0L);
                guc gucVar = new guc(activity);
                yucVar3.Z = gucVar;
                gucVar.setDelegate(new iuc(yucVar3, (byte) 2));
                yucVar3.Z.d(1.0f, 1.0f);
                yucVar3.b0 = true;
                twc twcVar2 = new twc(activity, true, false);
                yucVar3.e0 = twcVar2;
                twcVar2.d.setIsCamera(true);
                yucVar3.e0.d.setUseCameraRotation(true);
                yucVar3.Z.setOnTapListener(new kuc(yucVar3, (byte) 1));
                yucVar3.e0.d.setMirror(true);
                yucVar3.Z.addView(yucVar3.e0);
                guc gucVar2 = new guc(activity);
                yucVar3.a0 = gucVar2;
                gucVar2.T = true;
                gucVar2.c(true, false);
                hxb hxbVar = new hxb(activity);
                yucVar3.c0 = hxbVar;
                hxbVar.setEnableHardwareScaler(true);
                yucVar3.c0.setIsCamera(false);
                yucVar3.c0.setFpsReduction(30.0f);
                yucVar3.c0.setScalingType(scalingType);
                yucVar3.a0.addView(yucVar3.c0, j3f.e(-1, -2, 17));
                yucVar3.a0.setOnTapListener(new kuc(yucVar3, (byte) 2));
                yucVar3.a0.setVisibility(8);
                tucVar.addView(yucVar3.Z, j3f.c(-2.0f, -2));
                tucVar.addView(yucVar3.a0);
                View view2 = new View(activity);
                yucVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, hp2.o(-16777216, 127)}));
                tucVar.addView(yucVar3.h0, j3f.e(-1, 160, 80));
                View view3 = new View(activity);
                yucVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{hp2.o(-16777216, 102), 0}));
                tucVar.addView(yucVar3.i0, j3f.e(-1, 160, 48));
                syb sybVar = new syb((byte) 21, activity, yucVar3);
                yucVar3.O = sybVar;
                sybVar.setOrientation(0);
                yucVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
                yucVar3.O.setClipToPadding(false);
                yucVar3.O.setContentDescription(ii6.M0(2131742856, null));
                yucVar3.O.setOnClickListener(new kuc(yucVar3, (byte) 3));
                yucVar3.Q = new w8(activity, utcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                yucVar3.P = frameLayout;
                frameLayout.addView(yucVar3.Q, j3f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                yucVar3.P.setVisibility(8);
                yucVar3.P.setOnClickListener(new kuc(yucVar3, (byte) 4));
                h7 h7Var = new h7(activity, utcVar);
                yucVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                yucVar3.T = textView;
                textView.setText(ii6.M0(2131743045, null));
                yucVar3.T.setTextSize(1, 15.0f);
                yucVar3.T.setTypeface(bm.o());
                yucVar3.T.setTextColor(-1);
                yucVar3.T.setGravity(17);
                ny0 ny0Var = new ny0((byte) 9, activity, yucVar3);
                yucVar3.U = ny0Var;
                ny0Var.setTextSize(1, 15.0f);
                yucVar3.U.setTextColor(-1);
                yucVar3.U.setGravity(17);
                yucVar3.U.setText(ii6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(tlc.k(user, true), yucVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
                yucVar3.S.setVisibility(8);
                yucVar3.S.addView(yucVar3.T);
                yucVar3.S.addView(yucVar3.U, j3f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                yucVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    mf0 mf0Var = new mf0(activity);
                    mf0[] mf0VarArr = yucVar3.W;
                    mf0VarArr[i6] = mf0Var;
                    mf0VarArr[i6].getImageReceiver().S0 = true;
                    syb sybVar2 = yucVar3.O;
                    mf0 mf0Var2 = mf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    sybVar2.addView(mf0Var2, j3f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                uuc uucVar = new uuc(yucVar3, activity);
                yucVar3.Y = uucVar;
                uucVar.setOrientation(1);
                yucVar3.Y.setFocusable(true);
                yucVar3.Y.setFocusableInTouchMode(true);
                yucVar3.E = new lu5(activity);
                ad0 ad0Var = new ad0((ayb) null);
                ad0Var.q(user);
                lu5 lu5Var = yucVar3.E;
                int i7 = yucVar3.a;
                lu5Var.b.n(tt5.m(i7, 0, user), null, ad0Var, user);
                yucVar3.E.setRoundRadius(bm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                yucVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                yucVar3.F.setText(ry3.m(by2.m(0, user.first_name, user.last_name), yucVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                yucVar3.F.setMaxLines(2);
                yucVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                yucVar3.F.setTextColor(-1);
                yucVar3.F.setGravity(1);
                yucVar3.F.setImportantForAccessibility(2);
                yucVar3.Y.addView(yucVar3.F, j3f.t(-2, -2, 1, 8, 0, 8, 6));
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
                zw8 zw8Var = new zw8(frameLayout2, activity, utcVar);
                zw8Var.setTextSize(1, 15.0f);
                zw8Var.setTextColor(-1);
                zw8Var.setGravity(1);
                zw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
                zw8Var.setText(ii6.M0(2131742771, null));
                frameLayout3.addView(zw8Var, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, j3f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, j3f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131742807, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new duc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                uwc uwcVar = new uwc(activity);
                frameLayout2.d = uwcVar;
                frameLayout2.addView(uwcVar, j3f.c(-2.0f, -1));
                yucVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = trc.a;
                frameLayout2.setImportantForAccessibility(4);
                yucVar3.Y.addView(yucVar3.G, j3f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    xuc xucVar = new xuc(activity);
                    yucVar3.H = xucVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            xucVar.setVisibility(8);
                            yucVar3.Y.addView(yucVar3.H, j3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    rd0 rd0Var = xucVar.b;
                    rd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        rd0Var.j(i11, i7, mj7.s1(i7).b2(si3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    rd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && si3.n(groupParticipants.get(0).peer) == j2))) {
                        xucVar.setVisibility(8);
                    } else {
                        xucVar.c = new vub(ii6.H(',', "Participants", max), 14.0f, bm.o());
                        xucVar.setVisibility(0);
                        xucVar.invalidate();
                    }
                    yucVar3.Y.addView(yucVar3.H, j3f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                yucVar3.Y.setClipChildren(false);
                yucVar3.Y.setClipToPadding(false);
                yucVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
                yucVar3.V = new s64(activity);
                yucVar3.R = new sp0(activity, utcVar);
                yucVar3.V.setAlpha(0.0f);
                yucVar3.R.setVisibility(8);
                tucVar.addView(yucVar3.E, j3f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.Y, j3f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.P, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.S, j3f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.O, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.V, j3f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                tucVar.addView(yucVar3.R, j3f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                yucVar3.j0 = new vtc(activity);
                yucVar3.e = new rxc(activity, utcVar);
                yucVar3.f = new rxc(activity, utcVar);
                yucVar3.h = new rxc(activity, utcVar);
                yucVar3.n = new wwc(activity, 52.0f);
                yucVar3.e.setTranslationY(bm.M(100.0f));
                yucVar3.e.setScaleX(0.0f);
                yucVar3.e.setScaleY(0.0f);
                yucVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yucVar3.f.setTranslationY(bm.M(100.0f));
                yucVar3.f.setScaleX(0.0f);
                yucVar3.f.setScaleY(0.0f);
                yucVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yucVar3.h.setTranslationY(bm.M(100.0f));
                yucVar3.h.setScaleX(0.0f);
                yucVar3.h.setScaleY(0.0f);
                yucVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yucVar3.n.setTranslationY(bm.M(100.0f));
                yucVar3.n.setScaleX(0.0f);
                yucVar3.n.setScaleY(0.0f);
                yucVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yucVar3.j0.addView(yucVar3.e);
                yucVar3.j0.addView(yucVar3.f);
                yucVar3.j0.addView(yucVar3.h);
                yucVar3.j0.addView(yucVar3.n);
                o4 o4Var = new o4(activity);
                yucVar3.f0 = o4Var;
                o4Var.setListener(new wuc(yucVar3));
                yucVar3.f0.setScaleX(1.15f);
                yucVar3.f0.setScaleY(1.15f);
                tucVar.addView(yucVar3.j0, j3f.e(-1, -2, 80));
                if (bm.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                tucVar.addView(yucVar3.f0, j3f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                yucVar3.J = imageView;
                imageView.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
                yucVar3.J.setImageResource(2131232055);
                yucVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                tucVar.addView(yucVar3.J, j3f.e(56, 56, 53));
                t9f.a(yucVar3.J);
                ImageView imageView2 = new ImageView(activity);
                yucVar3.I = imageView2;
                imageView2.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
                yucVar3.I.setImageResource(2131232090);
                yucVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                yucVar3.I.setContentDescription(ii6.M0(2131753742, null));
                tucVar.addView(yucVar3.I, j3f.e(56, 56, 51));
                t9f.a(yucVar3.I);
                m51 m51Var = new m51(activity, (byte) 5);
                yucVar3.L = m51Var;
                m51Var.setContentDescription(ii6.M0(2131742793, null));
                yucVar3.L.setBackground(eyb.c0(hp2.o(-1, 76), 1, -1));
                yucVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
                tucVar.addView(yucVar3.L, j3f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                yucVar3.L.setAlpha(0.0f);
                yucVar3.L.setOnClickListener(new kuc(yucVar3, (byte) 5));
                yucVar3.I.setOnClickListener(new kuc(yucVar3, (byte) 6));
                yucVar3.J.setOnClickListener(new jsb(yucVar3, activity, (byte) 16));
                if (yucVar3.u0.b) {
                    yucVar3.I.setVisibility(8);
                    yucVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = utcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(bm.M(14.0f));
                yucVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                yucVar3.M0.setOnViewsUpdated(new juc(yucVar3, (byte) 5));
                tucVar.addView(yucVar3.M0, j3f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                kxc kxcVar = new kxc(activity, 3, utcVar, true);
                kxcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                kxcVar.L = alignment;
                kxcVar.d = -1L;
                kxcVar.r0 = new juc(yucVar3, (byte) 6);
                kxcVar.U = true;
                kxcVar.h = bm.M(320.0f);
                kxcVar.e = true;
                kxcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                kxcVar.r(8.0f);
                yucVar3.N0 = kxcVar;
                kxcVar.u(ii6.M0(2131743810, null));
                tucVar.addView(yucVar3.N0, j3f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                kxc kxcVar2 = new kxc(activity, 1, utcVar, false);
                kxcVar2.q(true);
                kxcVar2.L = alignment;
                kxcVar2.d = 4000L;
                kxcVar2.U = true;
                kxcVar2.h = bm.M(320.0f);
                kxcVar2.e = true;
                kxcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                kxcVar2.r(8.0f);
                yucVar3.O0 = kxcVar2;
                kxcVar2.u(ii6.M0(2131742856, null));
                tucVar.addView(yucVar3.O0, j3f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                yucVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!yucVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yucVar3.U0 = z3;
                    }
                    yucVar3.f();
                }
                rucVar2.addView(tucVar);
                if (z) {
                    yucVar3.F0 = 0.0f;
                    yucVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        yucVar3.d0.setStub(pvc.d().s);
                        yucVar3.e0.setStub(pvc.d().r);
                    }
                    yucVar3.u0.setAlpha(0.0f);
                    yucVar3.y();
                    yucVar3.E0 = true;
                    pvc.T = true;
                    if (pvc.V == null) {
                        yucVar3.L0.d();
                        bm.g3(new juc(yucVar3, (byte) 11), 32L);
                    } else {
                        pvc.U.getClass();
                        throw null;
                    }
                } else {
                    yucVar3.F0 = 1.0f;
                    yucVar3.x();
                }
                qvc.b();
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
        float f9 = pvc.d().d.x + pvc.d().F;
        float f10 = pvc.d().d.y + pvc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        pvc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        guc gucVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = gucVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.i(pvc.d().f, 0.25f, 0.4f, (pvc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - bm.M(4.0f);
                f8 = ds1.i(pvc.d().h, 0.25f, 0.4f, (pvc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - bm.M(4.0f);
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
            measuredWidth = f9 - ((gucVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            pvc.U.getClass();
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
                yuc yucVar = yuc.this;
                yucVar.F0 = f15;
                yucVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    yucVar.Z.setScaleX(f16);
                    yucVar.Z.setScaleY(f16);
                    yucVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    yucVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    yucVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    yucVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                yucVar.d0.setScaleX(f17);
                yucVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                yucVar.d0.setTranslationX(f19);
                yucVar.d0.setTranslationY(f20);
                yucVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!yucVar.Z.Q) {
                    yucVar.e0.d(false, floatValue);
                }
                yucVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        sv7.e().n(this, sv7.T4);
        sv7.f(this.a).n(this, sv7.R4);
        sv7.e().n(this, sv7.n4);
        sv7.e().n(this, sv7.F2);
        sv7.e().n(this, sv7.L5);
        amc amcVar = this.N;
        if (amcVar != null) {
            amcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            gxc gxcVar = this.x;
            if (gxcVar.L && z != gxcVar.F) {
                gxcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                gxcVar.c = ofFloat;
                ofFloat.addUpdateListener(new fxc(gxcVar, (byte) 1));
                gxcVar.c.setInterpolator(f73.f);
                gxcVar.c.setDuration(200L);
                gxcVar.c.start();
            }
            if (z) {
                int i = hoa.b1;
                if (i < 2) {
                    hoa.b1 = i + 2;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hoa.b1);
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
                dt8.u(translationY, f73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new ouc(this, (byte) 3)).setInterpolator(f73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                f73 f73Var2 = f73.f;
                duration.setInterpolator(f73Var2).setListener(new gj4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(f73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new ouc(this, (byte) 4)).setDuration(250L).setInterpolator(f73Var2).start();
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
        if (i == sv7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == sv7.n4) {
            v(true);
        } else if (i == sv7.F2) {
            this.u0.b();
        } else if (i == sv7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == sv7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        yuc yucVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            yucVar = this;
            ofFloat.addUpdateListener(new ax4(yucVar, this.f1, this.Y0, this.Z0, (byte) 2));
            yucVar.i1.addListener(new ouc(yucVar, (byte) 0));
            yucVar.i1.setDuration(350L);
            yucVar.i1.setInterpolator(f73.f);
            yucVar.i1.start();
        } else {
            yucVar = this;
        }
        yucVar.h1 = false;
        yucVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new puc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new quc(this), EglBase.CONFIG_PLAIN, new zuc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            suc sucVar = this.o0;
            if (sucVar != null) {
                sucVar.a(false, false);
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
                            yuc yucVar = m1;
                            pvc.f(yucVar.b, yucVar.a, yucVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                pvc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (pvc.d() != null) {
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
                            pvc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new ouc(this, (byte) 1));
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, ii6.M0(2131742965, null), false, false);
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
                yuc yucVar = yuc.this;
                yucVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                yucVar.f0.requestLayout();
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
        animatorSet.addListener(new a98(this, runnable, (byte) 24));
        animatorSet.start();
        bm.g3(new juc(this, (byte) 7), 133L);
    }

    public final void j(rxc rxcVar, VoIPService voIPService) {
        if (!this.n0) {
            rxcVar.d(2, false, false);
            rxcVar.setOnBtnClickedListener(null);
            rxcVar.setEnabled(false);
            return;
        }
        rxcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            rxcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            rxcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        rxcVar.setOnBtnClickedListener(new fd8(this, voIPService, rxcVar, (byte) 19));
    }

    public final void k(rxc rxcVar, VoIPService voIPService, boolean z) {
        rxcVar.d(1, voIPService.isMicMute(), false);
        guc gucVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = gucVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            gucVar.L = f;
            gucVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = gucVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            gucVar.g0 = ofFloat;
            ofFloat.addUpdateListener(gucVar.h0);
            gucVar.g0.setDuration(150L);
            gucVar.g0.start();
        }
        rxcVar.setOnBtnClickedListener(new iuc(this, (byte) 4));
    }

    public final void l(final rxc rxcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            rxcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            rxcVar.d(5, true, false);
        } else {
            rxcVar.d(5, false, false);
            i = 1;
        }
        rxcVar.setEnabled(true);
        rxcVar.setOnBtnClickedListener(new pxc() {
            @Override
            public final void c(qxc qxcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    yuc yucVar = yuc.this;
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(yucVar.b, false, Integer.valueOf(i));
                    yucVar.l(rxcVar, voIPService);
                }
            }
        });
    }

    public final void m(rxc rxcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    rxcVar.d(3, false, z);
                } else {
                    rxcVar.d(3, false, z);
                }
            } else {
                rxcVar.d(3, true, z);
            }
            rxcVar.setOnBtnClickedListener(new iuc(this, (byte) 5));
            rxcVar.setEnabled(true);
            return;
        }
        rxcVar.d(3, true, false);
        rxcVar.setOnClickListener(null);
        rxcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        lu5 lu5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (lu5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        lu5 lu5Var2 = this.E;
                        if (z2) {
                            lu5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                        } else {
                            lu5Var2.setAlpha(0.0f);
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
            } else if (lu5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(f73.f).setListener(new ouc(this, (byte) 8)).start();
            }
        } else {
            lu5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            lu5 lu5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            lu5Var3.setVisibility(i);
        }
        lu5 lu5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        lu5Var4.setTag(num);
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
        qvc.b();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        jxc jxcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (jxcVar = this.w) != null) {
            int i2 = jxcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                bm.g3(new qmc(this, i, (byte) 2), 400L);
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
        deVar.S = ii6.M0(2131742962, null);
        deVar.U = charSequence;
        deVar.m0 = ii6.M0(2131747473, null);
        deVar.n0 = null;
        deVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                gzb.X(textView, eyb.k7, deVar.j1);
            }
        }
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnDismissListener(new zi8(this, (byte) 15));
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
        guc gucVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (gucVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    guc gucVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(gucVar2, View.ALPHA, gucVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        guc gucVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gucVar3, View.SCALE_X, gucVar3.getScaleX(), 0.7f);
                        guc gucVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(gucVar4, View.SCALE_Y, gucVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new ouc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(f73.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                gucVar.setVisibility(8);
            }
        } else {
            if (gucVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            guc gucVar5 = this.Z;
            if (z) {
                if (gucVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                gucVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                guc gucVar6 = this.Z;
                if (gucVar6.E < 0.0f) {
                    gucVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            guc gucVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            gucVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yuc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            juc jucVar = this.S0;
            bm.r(jucVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(jucVar, 3000L);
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
                    M0 = ii6.M0(2131754727, null);
                } else {
                    M0 = ii6.M0(2131754728, null);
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
                    suc sucVar = new suc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = sucVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        sucVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                transitionSet.excludeChildren(wwc.class, true);
                transitionSet.excludeChildren(rxc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, ii6.M0(2131742965, null), false, z);
                this.n.setOnClickListener(new kuc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yuc.v(boolean):void");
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
        tuc tucVar = this.s;
        if (tucVar != null) {
            tucVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yuc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
