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
public final class yqe implements VoIPService.StateListener, a38 {
    public static yqe p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public g06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public use J;
    public boolean J0;
    public xqe K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public x61 O;
    public int P;
    public ore P0;
    public gge Q;
    public nte Q0;
    public csd R;
    public nte R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public dr0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public vz0 X;
    public boolean X0;
    public pa4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public uqe b0;
    public float b1;
    public final TLRPC.User c;
    public gqe c0;
    public float c1;
    public final TLRPC.User d;
    public gqe d0;
    public boolean d1;
    public ute e;
    public boolean e0;
    public float e1;
    public ute f;
    public rqd f0;
    public float f1;
    public xse g0;
    public int g1;
    public ute h;
    public xse h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public vpe m0;
    public boolean m1;
    public vqe n;
    public xse n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public sqe r0;
    public tqe s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public mte w;
    public float w0;
    public jte x;
    public rqe x0;
    public ote y;
    public int y0;
    public AccessibilityManager z0;
    public final upe r = new upe();
    public final vg0[] Z = new vg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final pp O0 = new pp((int[]) null);
    public final yrb T0 = new yrb(this, (byte) 24);
    public final jqe V0 = new jqe(this, (byte) 12);
    public final jqe W0 = new jqe(this, (byte) 13);
    public float i1 = 1.0f;

    public yqe(int i) {
        this.a = i;
        this.c = kq7.w1(i).b2(Long.valueOf(mfe.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.t0 = -1;
        this.s0 = sharedState.getCallState();
        e38.e().b(this, e38.X4);
        e38.f(i).b(this, e38.V4);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.F2);
        e38.e().b(this, e38.P5);
    }

    public static void h(int[] iArr, int i) {
        yqe yqeVar = p1;
        if (yqeVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    yqeVar.x0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    yqeVar.i(new wbb((byte) 10));
                } else if (!yqeVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    lre.h(yqeVar.b, new jqe(yqeVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    yqeVar.x0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    yqeVar.t();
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
        yqe yqeVar = p1;
        if (yqeVar != null && yqeVar.x0.getParent() == null) {
            yqe yqeVar2 = p1;
            if (yqeVar2 != null) {
                yqeVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                rqe rqeVar = p1.x0;
                if (rqeVar != null) {
                    rqeVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 == null && !activity.isFinishing()) {
            if (sre.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                yqe yqeVar3 = new yqe(i);
                yqeVar3.b = activity;
                p1 = yqeVar3;
                rqe rqeVar2 = new rqe(activity, !z, yqeVar3);
                p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                p1.getClass();
                rqeVar2.setLockOnScreen(p1.M0);
                yqeVar3.x0 = rqeVar2;
                iqe iqeVar = new iqe(yqeVar3, (byte) 3);
                WeakHashMap weakHashMap = sne.a;
                kne.i(rqeVar2, iqeVar);
                ((WindowManager) activity.getSystemService("window")).addView(rqeVar2, gte.a());
                yqeVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                yqeVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                tqe tqeVar = new tqe(yqeVar3, activity);
                tqeVar.setClipToPadding(false);
                tqeVar.setClipChildren(false);
                tqeVar.setBackgroundColor(-16777216);
                yqeVar3.x();
                yqeVar3.s = tqeVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                upe upeVar = yqeVar3.r;
                yqeVar3.w = new mte(activity, z2, upeVar);
                xse xseVar = new xse(activity, false, true, false, false);
                yqeVar3.g0 = xseVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                xseVar.d.setScalingType(scalingType);
                yqeVar3.g0.d.setEnableHardwareScaler(true);
                yqeVar3.g0.d.setRotateTextureWithScreen(true);
                yqeVar3.g0.e0 = (byte) 1;
                tqeVar.addView(yqeVar3.w, tzg.c(-1.0f, -1));
                TLRPC.User user = yqeVar3.d;
                jte jteVar = new jte(activity, user, upeVar);
                yqeVar3.x = jteVar;
                tqeVar.addView(jteVar, tzg.c(-1.0f, -1));
                ?? view = new View(activity);
                if (il6.e(512)) {
                    int i3 = ord.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new a7b(0);
                    }
                }
                yqeVar3.y = view;
                tqeVar.addView((View) view, tzg.c(220.0f, -1));
                tqeVar.addView(yqeVar3.g0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new pg0(orientation, new int[]{-14994098, -14328963}).f(mgf.X0(1), new std(yqeVar3, (byte) 1), 0L);
                gqe gqeVar = new gqe(activity);
                yqeVar3.c0 = gqeVar;
                gqeVar.setDelegate(new iqe(yqeVar3, (byte) 2));
                yqeVar3.c0.d(1.0f, 1.0f);
                yqeVar3.e0 = true;
                xse xseVar2 = new xse(activity, true, false);
                yqeVar3.h0 = xseVar2;
                xseVar2.d.setIsCamera(true);
                yqeVar3.h0.d.setUseCameraRotation(true);
                yqeVar3.c0.setOnTapListener(new kqe(yqeVar3, (byte) 1));
                yqeVar3.h0.d.setMirror(true);
                yqeVar3.c0.addView(yqeVar3.h0);
                gqe gqeVar2 = new gqe(activity);
                yqeVar3.d0 = gqeVar2;
                gqeVar2.W = true;
                gqeVar2.c(true, false);
                rqd rqdVar = new rqd(activity);
                yqeVar3.f0 = rqdVar;
                rqdVar.setEnableHardwareScaler(true);
                yqeVar3.f0.setIsCamera(false);
                yqeVar3.f0.setFpsReduction(30.0f);
                yqeVar3.f0.setScalingType(scalingType);
                yqeVar3.d0.addView(yqeVar3.f0, tzg.e(-1, -2, 17));
                yqeVar3.d0.setOnTapListener(new kqe(yqeVar3, (byte) 2));
                yqeVar3.d0.setVisibility(8);
                tqeVar.addView(yqeVar3.c0, tzg.c(-2.0f, -2));
                tqeVar.addView(yqeVar3.d0);
                View view2 = new View(activity);
                yqeVar3.k0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, gr2.p(-16777216, 127)}));
                tqeVar.addView(yqeVar3.k0, tzg.e(-1, 160, 80));
                View view3 = new View(activity);
                yqeVar3.l0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{gr2.p(-16777216, 102), 0}));
                tqeVar.addView(yqeVar3.l0, tzg.e(-1, 160, 48));
                csd csdVar = new csd((byte) 22, activity, yqeVar3);
                yqeVar3.R = csdVar;
                csdVar.setOrientation(0);
                yqeVar3.R.setPadding(0, 0, 0, an.M(30.0f));
                yqeVar3.R.setClipToPadding(false);
                yqeVar3.R.setContentDescription(qo6.M0(2131742747, null));
                yqeVar3.R.setOnClickListener(new kqe(yqeVar3, (byte) 3));
                yqeVar3.T = new w8(activity, upeVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                yqeVar3.S = frameLayout;
                frameLayout.addView(yqeVar3.T, tzg.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                yqeVar3.S.setVisibility(8);
                yqeVar3.S.setOnClickListener(new kqe(yqeVar3, (byte) 4));
                h7 h7Var = new h7(activity, upeVar);
                yqeVar3.V = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                yqeVar3.W = textView;
                textView.setText(qo6.M0(2131742936, null));
                yqeVar3.W.setTextSize(1, 15.0f);
                yqeVar3.W.setTypeface(an.o());
                yqeVar3.W.setTextColor(-1);
                yqeVar3.W.setGravity(17);
                vz0 vz0Var = new vz0((byte) 9, activity, yqeVar3);
                yqeVar3.X = vz0Var;
                vz0Var.setTextSize(1, 15.0f);
                yqeVar3.X.setTextColor(-1);
                yqeVar3.X.setGravity(17);
                yqeVar3.X.setText(qo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(zfe.k(user, true), yqeVar3.X.getPaint(), an.M(300.0f), TextUtils.TruncateAt.END)));
                yqeVar3.V.setVisibility(8);
                yqeVar3.V.addView(yqeVar3.W);
                yqeVar3.V.addView(yqeVar3.X, tzg.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                yqeVar3.V.setPadding(an.M(18.0f), an.M(80.0f), an.M(18.0f), an.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    vg0 vg0Var = new vg0(activity);
                    vg0[] vg0VarArr = yqeVar3.Z;
                    vg0VarArr[i6] = vg0Var;
                    vg0VarArr[i6].getImageReceiver().V0 = true;
                    csd csdVar2 = yqeVar3.R;
                    vg0 vg0Var2 = vg0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    csdVar2.addView(vg0Var2, tzg.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                uqe uqeVar = new uqe(yqeVar3, activity);
                yqeVar3.b0 = uqeVar;
                uqeVar.setOrientation(1);
                yqeVar3.b0.setFocusable(true);
                yqeVar3.b0.setFocusableInTouchMode(true);
                yqeVar3.H = new g06(activity);
                je0 je0Var = new je0((krd) null);
                je0Var.q(user);
                g06 g06Var = yqeVar3.H;
                int i7 = yqeVar3.a;
                g06Var.b.m(oz5.m(i7, 0, user), null, je0Var, user);
                yqeVar3.H.setRoundRadius(an.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                yqeVar3.I = textView2;
                textView2.setTextSize(1, 28.0f);
                yqeVar3.I.setText(p24.m(b03.m(0, user.first_name, user.last_name), yqeVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
                yqeVar3.I.setMaxLines(2);
                yqeVar3.I.setEllipsize(TextUtils.TruncateAt.END);
                yqeVar3.I.setTextColor(-1);
                yqeVar3.I.setGravity(1);
                yqeVar3.I.setImportantForAccessibility(2);
                yqeVar3.b0.addView(yqeVar3.I, tzg.t(-2, -2, 1, 8, 0, 8, 6));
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
                c59 c59Var = new c59(frameLayout2, activity, upeVar);
                c59Var.setTextSize(1, 15.0f);
                c59Var.setTextColor(-1);
                c59Var.setGravity(1);
                c59Var.setPadding(an.M(12.0f), an.M(2.0f), an.M(12.0f), an.M(2.0f));
                c59Var.setText(qo6.M0(2131742662, null));
                frameLayout3.addView(c59Var, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, tzg.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, tzg.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131742698, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new cqe(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                yse yseVar = new yse(activity);
                frameLayout2.d = yseVar;
                frameLayout2.addView(yseVar, tzg.c(-2.0f, -1));
                yqeVar3.J = frameLayout2;
                WeakHashMap weakHashMap2 = sne.a;
                frameLayout2.setImportantForAccessibility(4);
                yqeVar3.b0.addView(yqeVar3.J, tzg.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    xqe xqeVar = new xqe(activity);
                    yqeVar3.K = xqeVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            xqeVar.setVisibility(8);
                            yqeVar3.b0.addView(yqeVar3.K, tzg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    af0 af0Var = xqeVar.b;
                    af0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        af0Var.j(i11, i7, kq7.w1(i7).f2(dm3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    af0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && dm3.n(groupParticipants.get(0).peer) == j2))) {
                        xqeVar.setVisibility(8);
                    } else {
                        xqeVar.c = new eod(qo6.H(',', "Participants", max), 14.0f, an.o());
                        xqeVar.setVisibility(0);
                        xqeVar.invalidate();
                    }
                    yqeVar3.b0.addView(yqeVar3.K, tzg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                yqeVar3.b0.setClipChildren(false);
                yqeVar3.b0.setClipToPadding(false);
                yqeVar3.b0.setPadding(0, 0, 0, an.M(15.0f));
                yqeVar3.Y = new pa4(activity);
                yqeVar3.U = new dr0(activity, upeVar);
                yqeVar3.Y.setAlpha(0.0f);
                yqeVar3.U.setVisibility(8);
                tqeVar.addView(yqeVar3.H, tzg.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.b0, tzg.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.S, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.V, tzg.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.R, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.Y, tzg.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                tqeVar.addView(yqeVar3.U, tzg.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                yqeVar3.m0 = new vpe(activity);
                yqeVar3.e = new ute(activity, upeVar);
                yqeVar3.f = new ute(activity, upeVar);
                yqeVar3.h = new ute(activity, upeVar);
                yqeVar3.n = new ate(activity, 52.0f);
                yqeVar3.e.setTranslationY(an.M(100.0f));
                yqeVar3.e.setScaleX(0.0f);
                yqeVar3.e.setScaleY(0.0f);
                yqeVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yqeVar3.f.setTranslationY(an.M(100.0f));
                yqeVar3.f.setScaleX(0.0f);
                yqeVar3.f.setScaleY(0.0f);
                yqeVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yqeVar3.h.setTranslationY(an.M(100.0f));
                yqeVar3.h.setScaleX(0.0f);
                yqeVar3.h.setScaleY(0.0f);
                yqeVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yqeVar3.n.setTranslationY(an.M(100.0f));
                yqeVar3.n.setScaleX(0.0f);
                yqeVar3.n.setScaleY(0.0f);
                yqeVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                yqeVar3.m0.addView(yqeVar3.e);
                yqeVar3.m0.addView(yqeVar3.f);
                yqeVar3.m0.addView(yqeVar3.h);
                yqeVar3.m0.addView(yqeVar3.n);
                o4 o4Var = new o4(activity);
                yqeVar3.i0 = o4Var;
                o4Var.setListener(new wqe(yqeVar3));
                yqeVar3.i0.setScaleX(1.15f);
                yqeVar3.i0.setScaleY(1.15f);
                tqeVar.addView(yqeVar3.m0, tzg.e(-1, -2, 80));
                if (an.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                tqeVar.addView(yqeVar3.i0, tzg.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                yqeVar3.M = imageView;
                imageView.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
                yqeVar3.M.setImageResource(2131232060);
                yqeVar3.M.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                tqeVar.addView(yqeVar3.M, tzg.e(56, 56, 53));
                m6h.a(yqeVar3.M);
                ImageView imageView2 = new ImageView(activity);
                yqeVar3.L = imageView2;
                imageView2.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
                yqeVar3.L.setImageResource(2131232095);
                yqeVar3.L.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                yqeVar3.L.setContentDescription(qo6.M0(2131753710, null));
                tqeVar.addView(yqeVar3.L, tzg.e(56, 56, 51));
                m6h.a(yqeVar3.L);
                x61 x61Var = new x61(activity, (byte) 6);
                yqeVar3.O = x61Var;
                x61Var.setContentDescription(qo6.M0(2131742684, null));
                yqeVar3.O.setBackground(ord.d0(gr2.p(-1, 76), 1, -1));
                yqeVar3.O.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
                tqeVar.addView(yqeVar3.O, tzg.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                yqeVar3.O.setAlpha(0.0f);
                yqeVar3.O.setOnClickListener(new kqe(yqeVar3, (byte) 5));
                yqeVar3.L.setOnClickListener(new kqe(yqeVar3, (byte) 6));
                yqeVar3.M.setOnClickListener(new tld(yqeVar3, activity, (byte) 16));
                if (yqeVar3.x0.b) {
                    yqeVar3.L.setVisibility(8);
                    yqeVar3.M.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = upeVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(an.M(14.0f));
                yqeVar3.P0 = linearLayout;
                linearLayout.setGravity(80);
                yqeVar3.P0.setOnViewsUpdated(new jqe(yqeVar3, (byte) 5));
                tqeVar.addView(yqeVar3.P0, tzg.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                nte nteVar = new nte(activity, 3, upeVar, true);
                nteVar.r(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                nteVar.O = alignment;
                nteVar.d = -1L;
                nteVar.u0 = new jqe(yqeVar3, (byte) 6);
                nteVar.a0 = true;
                nteVar.h = an.M(320.0f);
                nteVar.e = true;
                nteVar.o(10.0f, 6.0f, 10.0f, 6.0f);
                nteVar.s(8.0f);
                yqeVar3.Q0 = nteVar;
                nteVar.v(qo6.M0(2131743703, null));
                tqeVar.addView(yqeVar3.Q0, tzg.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                nte nteVar2 = new nte(activity, 1, upeVar, false);
                nteVar2.r(true);
                nteVar2.O = alignment;
                nteVar2.d = 4000L;
                nteVar2.a0 = true;
                nteVar2.h = an.M(320.0f);
                nteVar2.e = true;
                nteVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
                nteVar2.s(8.0f);
                yqeVar3.R0 = nteVar2;
                nteVar2.v(qo6.M0(2131742747, null));
                tqeVar.addView(yqeVar3.R0, tzg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                yqeVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!yqeVar3.X0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yqeVar3.X0 = z3;
                    }
                    yqeVar3.f();
                }
                rqeVar2.addView(tqeVar);
                if (z) {
                    yqeVar3.I0 = 0.0f;
                    yqeVar3.L0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        yqeVar3.g0.setStub(sre.d().s);
                        yqeVar3.h0.setStub(sre.d().r);
                    }
                    yqeVar3.x0.setAlpha(0.0f);
                    yqeVar3.y();
                    yqeVar3.H0 = true;
                    sre.W = true;
                    if (sre.Y == null) {
                        yqeVar3.O0.d();
                        an.i3(new jqe(yqeVar3, (byte) 11), 32L);
                    } else {
                        sre.X.getClass();
                        throw null;
                    }
                } else {
                    yqeVar3.I0 = 1.0f;
                    yqeVar3.x();
                }
                tre.d();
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
        this.c0.animate().cancel();
        float f9 = sre.d().d.x + sre.d().I;
        float f10 = sre.d().d.y + sre.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        sre.X.getClass();
        final float measuredWidth2 = f9 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        gqe gqeVar = this.c0;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = gqeVar.getMeasuredWidth();
            if (this.q0 && measuredWidth3 != 0) {
                f7 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = xr1.f(sre.d().f, 0.25f, 0.4f, (sre.d().f * 0.25f) + (f9 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f7)) / 2.0f))) - an.M(4.0f);
                f8 = xr1.f(sre.d().h, 0.25f, 0.4f, (sre.d().h * 0.25f) + (f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f7)) / 2.0f))) - an.M(4.0f);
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
            measuredWidth = f9 - ((gqeVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.p0) {
            f2 = an.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (an.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            sre.X.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.c0.setScaleX(f);
                this.c0.setScaleY(f);
                this.c0.setTranslationX(f13);
                this.c0.setTranslationY(measuredHeight);
                this.c0.setCornerRadius(M);
                this.c0.setAlpha(f11);
            }
            this.g0.setScaleX(0.25f);
            this.g0.setScaleY(0.25f);
            this.g0.setTranslationX(measuredWidth2);
            this.g0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.g0.setRoundCorners((an.M(6.0f) * 1.0f) / 0.25f);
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
        this.I0 = f6;
        x();
        final float f14 = f3;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f15 = 1.0f - floatValue;
                yqe yqeVar = yqe.this;
                yqeVar.I0 = f15;
                yqeVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    yqeVar.c0.setScaleX(f16);
                    yqeVar.c0.setScaleY(f16);
                    yqeVar.c0.setTranslationX((f13 * floatValue) + (x * f15));
                    yqeVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    yqeVar.c0.setCornerRadius((M * floatValue) + (f2 * f15));
                    yqeVar.c0.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                yqeVar.g0.setScaleX(f17);
                yqeVar.g0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                yqeVar.g0.setTranslationX(f19);
                yqeVar.g0.setTranslationY(f20);
                yqeVar.g0.setRoundCorners(((an.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!yqeVar.c0.T) {
                    yqeVar.h0.d(false, floatValue);
                }
                yqeVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        e38.e().n(this, e38.X4);
        e38.f(this.a).n(this, e38.V4);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.F2);
        e38.e().n(this, e38.P5);
        gge ggeVar = this.Q;
        if (ggeVar != null) {
            ggeVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            jte jteVar = this.x;
            if (jteVar.O && z != jteVar.I) {
                jteVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                jteVar.c = ofFloat;
                ofFloat.addUpdateListener(new ite(jteVar, (byte) 1));
                jteVar.c.setInterpolator(d93.f);
                jteVar.c.setDuration(200L);
                jteVar.c.start();
            }
            if (z) {
                int i = pxa.b1;
                if (i < 2) {
                    pxa.b1 = i + 2;
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", pxa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                an.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(an.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(d93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(d93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(an.M(140.0f));
                d93 d93Var = d93.f;
                g19.u(translationY, d93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-an.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new oqe(this, (byte) 3)).setInterpolator(d93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(d93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                d93 d93Var2 = d93.f;
                duration.setInterpolator(d93Var2).setListener(new pp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(d93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-an.M(120.0f)).setListener(new oqe(this, (byte) 4)).setDuration(250L).setInterpolator(d93Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V4) {
            if (this.s0 == 17 && VoIPService.getSharedInstance() != null) {
                this.h0.d.e();
                this.g0.d.e();
                this.f0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == e38.r4) {
            v(true);
        } else if (i == e38.F2) {
            this.x0.b();
        } else if (i == e38.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == e38.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        yqe yqeVar;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            yqeVar = this;
            ofFloat.addUpdateListener(new d25(yqeVar, this.i1, this.b1, this.c1, (byte) 2));
            yqeVar.l1.addListener(new oqe(yqeVar, (byte) 0));
            yqeVar.l1.setDuration(350L);
            yqeVar.l1.setInterpolator(d93.f);
            yqeVar.l1.start();
        } else {
            yqeVar = this;
        }
        yqeVar.k1 = false;
        yqeVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new pqe(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new qqe(this), EglBase.CONFIG_PLAIN, new are());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.J0 && !this.H0) {
            sqe sqeVar = this.r0;
            if (sqeVar != null) {
                sqeVar.a(false, false);
            } else if (this.p0 && this.q0 && this.K0) {
                this.K0 = false;
                this.c0.setRelativePosition(this.d0);
                this.e0 = false;
                this.t0 = this.s0;
                y();
            } else if (this.F0) {
                c(false);
            } else if (this.V.getVisibility() == 8) {
                if (this.G0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting()) {
                    if (!this.J0 && p1 != null) {
                        this.J0 = true;
                        if (VoIPService.getSharedInstance() != null) {
                            int measuredHeight = p1.x0.getMeasuredHeight();
                            yqe yqeVar = p1;
                            sre.f(yqeVar.b, yqeVar.a, yqeVar.x0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = p1.u0;
                            if (windowInsets != null) {
                                sre.Z = windowInsets.getSystemWindowInsetTop();
                                p1.u0.getSystemWindowInsetBottom();
                            }
                        }
                        if (sre.d() != null) {
                            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                            d93 d93Var = d93.f;
                            duration.setInterpolator(d93Var).start();
                            this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                            this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                            this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                            this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                            this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                            this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                            this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                            this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                            this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).start();
                            sre.W = true;
                            this.H0 = true;
                            ValueAnimator a = a(false);
                            this.O0.d();
                            a.addListener(new oqe(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(d93Var);
                            a.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.x0.b();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.i0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.i0;
            ValueAnimator valueAnimator = o4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.f0 = null;
                o4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.i0;
        ValueAnimator valueAnimator2 = o4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.f0 = null;
            o4Var2.b0.stop();
        }
        this.n.c(2131230922, -1, -1041108, 1.0f, true, qo6.M0(2131742856, null), false, false);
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
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = an.M(24.0f);
        final int M2 = an.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                yqe yqeVar = yqe.this;
                yqeVar.i0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                yqeVar.i0.requestLayout();
            }
        });
        o4 o4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, View.ALPHA, o4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ah8(this, runnable, (byte) 24));
        animatorSet.start();
        an.i3(new jqe(this, (byte) 7), 133L);
    }

    public final void j(ute uteVar, VoIPService voIPService) {
        if (!this.q0) {
            uteVar.d(2, false, false);
            uteVar.setOnBtnClickedListener(null);
            uteVar.setEnabled(false);
            return;
        }
        uteVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            uteVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            uteVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        uteVar.setOnBtnClickedListener(new fl8(this, voIPService, uteVar, (byte) 19));
    }

    public final void k(ute uteVar, VoIPService voIPService, boolean z) {
        uteVar.d(1, voIPService.isMicMute(), false);
        gqe gqeVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = gqeVar.j0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            gqeVar.O = f;
            gqeVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = gqeVar.O;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            gqeVar.j0 = ofFloat;
            ofFloat.addUpdateListener(gqeVar.k0);
            gqeVar.j0.setDuration(150L);
            gqeVar.j0.start();
        }
        uteVar.setOnBtnClickedListener(new iqe(this, (byte) 4));
    }

    public final void l(final ute uteVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            uteVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            uteVar.d(5, true, false);
        } else {
            uteVar.d(5, false, false);
            i = 1;
        }
        uteVar.setEnabled(true);
        uteVar.setOnBtnClickedListener(new ste() {
            @Override
            public final void c(tte tteVar) {
                if (VoIPService.getSharedInstance() != null) {
                    yqe yqeVar = yqe.this;
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(yqeVar.b, false, Integer.valueOf(i));
                    yqeVar.l(uteVar, voIPService);
                }
            }
        });
    }

    public final void m(ute uteVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.q0 && !this.p0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.q0) {
                if (voIPService.isScreencast()) {
                    uteVar.d(3, false, z);
                } else {
                    uteVar.d(3, false, z);
                }
            } else {
                uteVar.d(3, true, z);
            }
            uteVar.setOnBtnClickedListener(new iqe(this, (byte) 5));
            uteVar.setEnabled(true);
            return;
        }
        uteVar.d(3, true, false);
        uteVar.setOnClickListener(null);
        uteVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.q0 && !this.p0) {
            z3 = true;
        } else {
            z3 = false;
        }
        g06 g06Var = this.H;
        Integer num = null;
        if (z) {
            if (z3) {
                if (g06Var.getTag() == null) {
                    this.H.animate().setListener(null).cancel();
                    this.H.setVisibility(0);
                    if (!this.F0) {
                        g06 g06Var2 = this.H;
                        if (z2) {
                            g06Var2.setAlpha(0.0f);
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(d93.f).start();
                        } else {
                            g06Var2.setAlpha(0.0f);
                            this.H.setTranslationY(-an.M(135.0f));
                            this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(d93.f).start();
                        }
                    } else if (z2) {
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(an.M(48.0f));
                        this.H.setScaleX(0.1f);
                        this.H.setScaleY(0.1f);
                    }
                }
            } else if (g06Var.getTag() != null) {
                this.H.animate().setListener(null).cancel();
                this.H.setTranslationY(0.0f);
                this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(d93.f).setListener(new oqe(this, (byte) 8)).start();
            }
        } else {
            g06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            g06 g06Var3 = this.H;
            if (!z3) {
                i = 8;
            }
            g06Var3.setVisibility(i);
        }
        g06 g06Var4 = this.H;
        if (z3) {
            num = 1;
        }
        g06Var4.setTag(num);
    }

    @Override
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        this.t0 = this.s0;
        y();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        this.t0 = this.s0;
        if (i2 == 2 && !this.X0) {
            this.X0 = true;
        }
        tre.d();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        mte mteVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J != null && (mteVar = this.w) != null) {
            int i2 = mteVar.c0;
            if ((i2 == 2 || i2 == 3) && this.m1) {
                an.i3(new hhe(this, i, (byte) 2), 400L);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        int i2 = this.s0;
        if (i2 != i) {
            this.t0 = i2;
            this.s0 = i;
            if (this.x0 != null) {
                y();
            }
        }
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
        this.t0 = this.s0;
        if (z && !this.X0) {
            this.X0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        df dfVar = new df(0, null, this.b);
        boolean[] zArr = new boolean[3];
        dfVar.V = qo6.M0(2131742853, null);
        dfVar.X = charSequence;
        dfVar.p0 = qo6.M0(2131747396, null);
        dfVar.q0 = null;
        dfVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) dfVar.d(-(i + 1))) != null) {
                qsd.X(textView, ord.k7, dfVar.m1);
            }
        }
        dfVar.setCanceledOnTouchOutside(true);
        dfVar.setOnDismissListener(new ar8(this, (byte) 16));
    }

    public final void q(int i, boolean z) {
        boolean z2;
        boolean z3;
        AnimatorSet animatorSet;
        if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
            this.c0.setUiVisible(this.A0);
        }
        if (!z && (animatorSet = this.D0) != null) {
            animatorSet.removeAllListeners();
            this.D0.cancel();
        }
        gqe gqeVar = this.c0;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (gqeVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.D0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    gqe gqeVar2 = this.c0;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(gqeVar2, View.ALPHA, gqeVar2.getAlpha(), 0.0f));
                    if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                        gqe gqeVar3 = this.c0;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gqeVar3, View.SCALE_X, gqeVar3.getScaleX(), 0.7f);
                        gqe gqeVar4 = this.c0;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(gqeVar4, View.SCALE_Y, gqeVar4.getScaleX(), 0.7f));
                    }
                    this.D0 = animatorSet3;
                    animatorSet3.addListener(new oqe(this, (byte) 7));
                    this.D0.setDuration(250L).setInterpolator(d93.f);
                    this.D0.setStartDelay(50L);
                    this.D0.start();
                }
            } else {
                gqeVar.setVisibility(8);
            }
        } else {
            if (gqeVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            gqe gqeVar5 = this.c0;
            if (z) {
                if (gqeVar5.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
                    if (this.c0.getVisibility() == 8) {
                        this.c0.setAlpha(0.0f);
                        this.c0.setScaleX(0.7f);
                        this.c0.setScaleY(0.7f);
                        this.c0.setVisibility(0);
                    }
                    AnimatorSet animatorSet4 = this.D0;
                    if (animatorSet4 != null) {
                        animatorSet4.removeAllListeners();
                        this.D0.cancel();
                    }
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.c0, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, View.SCALE_Y, 0.7f, 1.0f));
                    this.D0 = animatorSet5;
                    animatorSet5.setDuration(150L).start();
                }
            } else {
                gqeVar5.setVisibility(0);
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                gqe gqeVar6 = this.c0;
                if (gqeVar6.H < 0.0f) {
                    gqeVar6.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            gqe gqeVar7 = this.c0;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            gqeVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.e0 = z4;
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqe.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            jqe jqeVar = this.V0;
            an.r(jqeVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                an.i3(jqeVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        String M0;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                if (!this.q0) {
                    M0 = qo6.M0(2131754727, null);
                } else {
                    M0 = qo6.M0(2131754728, null);
                }
                this.s.announceForAccessibility(M0);
            }
            if (!this.q0) {
                if (this.r0 == null) {
                    sharedInstance.createCaptureDevice(false);
                    if (!sharedInstance.isFrontFaceCamera()) {
                        sharedInstance.switchCamera();
                    }
                    this.x0.setLockOnScreen(true);
                    int[] iArr = new int[2];
                    this.f.getLocationOnScreen(iArr);
                    sqe sqeVar = new sqe(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.r0 = sqeVar;
                    WindowInsets windowInsets = this.u0;
                    if (windowInsets != null) {
                        sqeVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                    }
                    this.s.addView(this.r0);
                    return;
                }
                return;
            }
            this.h0.c();
            sharedInstance.setVideoState(false, 0);
            sharedInstance.clearCamera();
            this.t0 = this.s0;
            y();
        }
    }

    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new j7((byte) 4).setDuration(250L);
                d93 d93Var = d93.f;
                transitionSet.addTransition(duration.setInterpolator(d93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(d93Var));
                transitionSet.excludeChildren(ate.class, true);
                transitionSet.excludeChildren(ute.class, true);
                TransitionManager.beginDelayedTransition(this.m0, transitionSet);
            }
            int i = this.s0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i != 15 && i != 17) {
                if (p1 == null) {
                    return;
                }
                if (!sharedInstance.isScreencast() && (this.q0 || this.p0)) {
                    j(this.e, sharedInstance);
                    if (this.A0) {
                        this.O.setTag(1);
                        this.O.animate().alpha(1.0f).start();
                    }
                } else {
                    l(this.e, sharedInstance);
                    this.O.setTag(null);
                    this.O.animate().alpha(0.0f).start();
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(2131230922, -1, -1041108, 1.0f, true, qo6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new kqe(this, (byte) 0));
            } else {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (!sharedInstance.isScreencast() && (this.q0 || this.p0)) {
                        j(this.e, sharedInstance);
                        if (this.A0) {
                            this.O.animate().alpha(1.0f).start();
                        }
                    } else {
                        l(this.e, sharedInstance);
                        this.O.animate().alpha(0.0f).start();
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
                this.n.J = i2;
            }
            w();
        }
    }

    public final void v(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqe.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230920;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230928;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230924;
        } else {
            i = 2131230925;
        }
        int i2 = this.N;
        x61 x61Var = this.O;
        if (i2 != i) {
            an.Q3(x61Var, i);
        } else {
            x61Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(gr2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(gr2.p(-16777216, (int) (127.5f * this.I0)));
        tqe tqeVar = this.s;
        if (tqeVar != null) {
            tqeVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yqe.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
