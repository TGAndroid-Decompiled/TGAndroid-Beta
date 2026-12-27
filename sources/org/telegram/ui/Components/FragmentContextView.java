package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public class FragmentContextView extends FrameLayout implements a38, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, hrd {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ns5 E0;
    public ViewGroup F0;
    public long G0;
    public qj9 H;
    public e4a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public c8b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final b38[] N0;
    public ImageView O;
    public t5f O0;
    public vz0 P;
    public float P0;
    public int Q;
    public float Q0;
    public dh1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public vh7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final is9 X0;
    public int Y0;
    public final ae1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public hw8 c;
    public boolean c0;
    public ky4 d;
    public boolean d0;
    public ky4 e;
    public bf0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final hp m0;
    public final j22 n;
    public p71 n0;
    public boolean o0;
    public final iy4 p0;
    public final int q0;
    public jy4 r;
    public final boolean r0;
    public b6 s;
    public oy4 s0;
    public final krd t0;
    public boolean u0;
    public int v0;
    public View w;
    public final u04 w0;
    public tj9 x;
    public final pp x0;
    public my4 y;
    public final pp y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, krd krdVar) {
        super(context);
        this.a = new ae1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new hp(false, true, true);
        this.p0 = new iy4(this);
        this.q0 = mfe.w0;
        this.v0 = -1;
        this.w0 = new u04(this, (byte) 9);
        this.x0 = new pp((int[]) null);
        this.y0 = new pp(new int[]{e38.C});
        this.N0 = new b38[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new is9(new dy4(this), d93.h, 450L);
        this.Y0 = 0;
        this.t0 = krdVar;
        this.h = eVar;
        if (eVar instanceof j22) {
            this.n = (j22) eVar;
        }
        this.W = true;
        this.r0 = z;
        if (frameLayout == null) {
            ((ViewGroup) eVar.getFragmentView()).setClipToPadding(false);
        }
        setTag(1);
    }

    private int getTitleTextColor() {
        int i = this.a0;
        krd krdVar = this.t0;
        if (i == 4) {
            return ord.u0(ord.n7, krdVar);
        }
        if (i != 1 && i != 3) {
            return ord.u0(ord.o7, krdVar);
        }
        return ord.u0(ord.u7, krdVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7.d5(vh7Var.k)) {
            return true;
        }
        return false;
    }

    public final void a(boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.a(boolean):void");
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        jy4 jy4Var = new jy4(this, context);
        this.r = jy4Var;
        this.n0 = new p71(jy4Var);
        int i = an.q.x;
        hp hpVar = this.m0;
        hpVar.N = i;
        hpVar.B = 0.4f;
        hpVar.setCallback(jy4Var);
        hpVar.u(-1);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        addView(this.r, tzg.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, tzg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = ord.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        krd krdVar = this.t0;
        qsd.s(imageView2, i2, krdVar, mode);
        ImageView imageView3 = this.b;
        hw8 hw8Var = new hw8(16);
        this.c = hw8Var;
        imageView3.setImageDrawable(hw8Var);
        this.b.setBackground(ord.d0(ord.u0(i2, krdVar) & 436207615, 1, an.M(14.0f)));
        addView(this.b, tzg.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                wg2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                int i4;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        j22 j22Var = fragmentContextView.n;
                        krd krdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, eVar.getParentActivity());
                            String M0 = qo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof zp3) {
                                dfVar.X = qo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = j22Var.e();
                                TLRPC.User j2 = j22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, zfe.k(j2, true)));
                                } else {
                                    dfVar.X = qo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(qo6.M0(2131744294, null), new dy4(fragmentContextView));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, krdVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        j22 j22Var2 = fragmentContextView.n;
                        krd krdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            ym6 ym6Var = ym6.Q;
                            if (ym6Var != null) {
                                long j3 = ym6Var.b;
                                int i6 = ym6Var.e;
                                if (i6 != mfe.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = kq7.w1(i6).S1().t(ym6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j4 = 0;
                        if (i5 == 0) {
                            vh7 vh7Var = MediaController.x().y0;
                            if (eVar2 != null && vh7Var != null) {
                                if (vh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, krdVar3).show();
                                        return;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, krdVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j22Var2 != null) {
                                    j4 = j22Var2.a();
                                }
                                if (vh7.E0(vh7Var.k) == j4) {
                                    fragmentContextView.n.l(vh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                Bundle bundle = new Bundle();
                                if (dm3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (dm3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", vh7Var.i1());
                                eVar2.presentFragment(new rx1(bundle), eVar2 instanceof rx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = mfe.w0;
                            if (j22Var2 != null) {
                                j = j22Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (lq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!lq6.f(i8).M.isEmpty()) {
                                            kq6 kq6Var = (kq6) lq6.f(i8).M.get(0);
                                            j = kq6Var.a;
                                            i3 = kq6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(lq6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new p2b(fragmentContextView.getContext(), new dy4(fragmentContextView), krdVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                pl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                lre.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(rx1Var.a()) != null) {
                                i16 i16Var = new i16(fragmentContextView.getContext(), null, rx1Var, krdVar3);
                                i16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(i16Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                return;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                wg2 wg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            qj9 qj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (qj9Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                qj9 qj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    qj9Var2.I(0);
                                } else {
                                    qj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ord.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
        ?? imageView4 = new ImageView(context);
        this.x = imageView4;
        imageView4.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(2131624081, 30, 30, null);
        qsd.B(this.x, ord.I(an.M(22.0f), ord.u0(i2, krdVar)), qsd.M(i2), krdVar);
        addView(this.x, tzg.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        ky4 ky4Var = new ky4(this, context, context, (byte) 0);
        this.d = ky4Var;
        addView(ky4Var, tzg.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ky4 ky4Var2 = new ky4(this, context, context, (byte) 1);
        this.e = ky4Var2;
        addView(ky4Var2, tzg.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        dh1 dh1Var = new dh1();
        this.R = dh1Var;
        dh1Var.g = 1.0f;
        dh1Var.j = false;
        vz0 vz0Var = new vz0((byte) 3, context, this);
        this.P = vz0Var;
        vz0Var.setText(qo6.M0(2131742887, null));
        qsd.X(this.P, ord.Bi, krdVar);
        vz0 vz0Var2 = this.P;
        int M = an.M(16.0f);
        int i3 = ord.xi;
        int u0 = ord.u0(i3, krdVar);
        int i4 = ord.zi;
        int u02 = ord.u0(i4, krdVar);
        qsd.R(vz0Var2, ord.h0(M, M, M, M, u0, u02, u02), qsd.M(i3), qsd.M(i4), krdVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(an.o());
        this.P.setGravity(17);
        this.P.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(this.P, tzg.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                wg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        j22 j22Var = fragmentContextView.n;
                        krd krdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, eVar.getParentActivity());
                            String M0 = qo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof zp3) {
                                dfVar.X = qo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = j22Var.e();
                                TLRPC.User j2 = j22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, zfe.k(j2, true)));
                                } else {
                                    dfVar.X = qo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(qo6.M0(2131744294, null), new dy4(fragmentContextView));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, krdVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        j22 j22Var2 = fragmentContextView.n;
                        krd krdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            ym6 ym6Var = ym6.Q;
                            if (ym6Var != null) {
                                long j3 = ym6Var.b;
                                int i6 = ym6Var.e;
                                if (i6 != mfe.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = kq7.w1(i6).S1().t(ym6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j4 = 0;
                        if (i5 == 0) {
                            vh7 vh7Var = MediaController.x().y0;
                            if (eVar2 != null && vh7Var != null) {
                                if (vh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, krdVar3).show();
                                        return;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, krdVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j22Var2 != null) {
                                    j4 = j22Var2.a();
                                }
                                if (vh7.E0(vh7Var.k) == j4) {
                                    fragmentContextView.n.l(vh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                Bundle bundle = new Bundle();
                                if (dm3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (dm3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", vh7Var.i1());
                                eVar2.presentFragment(new rx1(bundle), eVar2 instanceof rx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = mfe.w0;
                            if (j22Var2 != null) {
                                j = j22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (lq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!lq6.f(i8).M.isEmpty()) {
                                            kq6 kq6Var = (kq6) lq6.f(i8).M.get(0);
                                            j = kq6Var.a;
                                            i32 = kq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(lq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new p2b(fragmentContextView.getContext(), new dy4(fragmentContextView), krdVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                pl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                lre.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(rx1Var.a()) != null) {
                                i16 i16Var = new i16(fragmentContextView.getContext(), null, rx1Var, krdVar3);
                                i16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(i16Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                return;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                wg2 wg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            qj9 qj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (qj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                qj9 qj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    qj9Var2.I(0);
                                } else {
                                    qj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ord.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
        if (this.R0) {
            n();
        }
        this.N = new FrameLayout(context);
        ImageView imageView5 = new ImageView(context);
        this.O = imageView5;
        imageView5.setImageResource(2131232271);
        ImageView imageView6 = this.O;
        int i5 = ord.r7;
        qsd.s(imageView6, i5, krdVar, mode);
        this.N.addView(this.O, tzg.e(20, 20, 17));
        this.N.setBackground(ord.d0(ord.u0(i5, krdVar) & 436207615, 1, an.M(14.0f)));
        this.N.setContentDescription(qo6.M0(2131743298, null));
        this.N.setOnClickListener(new o30((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, tzg.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        bf0 bf0Var = new bf0(context, false);
        this.e0 = bf0Var;
        bf0Var.setAvatarsTextSize(an.M(21.0f));
        this.e0.setDelegate(new gy4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, tzg.e(108, 36, 51));
        this.H = new qj9(2131624348, an.M(16.0f), an.M(20.0f), true, null);
        my4 my4Var = new my4(this, context);
        this.y = my4Var;
        qsd.s(my4Var, ord.u7, krdVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(ord.d0(ord.u0(i5, krdVar) & 436207615, 1, an.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, tzg.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                wg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        j22 j22Var = fragmentContextView.n;
                        krd krdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, eVar.getParentActivity());
                            String M0 = qo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof zp3) {
                                dfVar.X = qo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = j22Var.e();
                                TLRPC.User j2 = j22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, zfe.k(j2, true)));
                                } else {
                                    dfVar.X = qo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(qo6.M0(2131744294, null), new dy4(fragmentContextView));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, krdVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        j22 j22Var2 = fragmentContextView.n;
                        krd krdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            ym6 ym6Var = ym6.Q;
                            if (ym6Var != null) {
                                long j3 = ym6Var.b;
                                int i6 = ym6Var.e;
                                if (i6 != mfe.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = kq7.w1(i6).S1().t(ym6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j4 = 0;
                        if (i52 == 0) {
                            vh7 vh7Var = MediaController.x().y0;
                            if (eVar2 != null && vh7Var != null) {
                                if (vh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, krdVar3).show();
                                        return;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, krdVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j22Var2 != null) {
                                    j4 = j22Var2.a();
                                }
                                if (vh7.E0(vh7Var.k) == j4) {
                                    fragmentContextView.n.l(vh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                Bundle bundle = new Bundle();
                                if (dm3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (dm3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", vh7Var.i1());
                                eVar2.presentFragment(new rx1(bundle), eVar2 instanceof rx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = mfe.w0;
                            if (j22Var2 != null) {
                                j = j22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (lq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!lq6.f(i8).M.isEmpty()) {
                                            kq6 kq6Var = (kq6) lq6.f(i8).M.get(0);
                                            j = kq6Var.a;
                                            i32 = kq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(lq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new p2b(fragmentContextView.getContext(), new dy4(fragmentContextView), krdVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                pl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                lre.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(rx1Var.a()) != null) {
                                i16 i16Var = new i16(fragmentContextView.getContext(), null, rx1Var, krdVar3);
                                i16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(i16Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                return;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                wg2 wg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            qj9 qj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (qj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                qj9 qj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    qj9Var2.I(0);
                                } else {
                                    qj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ord.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
        ImageView imageView7 = new ImageView(context);
        this.I = imageView7;
        imageView7.setImageResource(2131231997);
        qsd.s(this.I, i5, krdVar, mode);
        this.I.setBackground(ord.d0(ord.u0(i5, krdVar) & 436207615, 1, an.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, tzg.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                wg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        j22 j22Var = fragmentContextView.n;
                        krd krdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, eVar.getParentActivity());
                            String M0 = qo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof zp3) {
                                dfVar.X = qo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = j22Var.e();
                                TLRPC.User j2 = j22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, zfe.k(j2, true)));
                                } else {
                                    dfVar.X = qo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(qo6.M0(2131744294, null), new dy4(fragmentContextView));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, krdVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        j22 j22Var2 = fragmentContextView.n;
                        krd krdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            ym6 ym6Var = ym6.Q;
                            if (ym6Var != null) {
                                long j3 = ym6Var.b;
                                int i6 = ym6Var.e;
                                if (i6 != mfe.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = kq7.w1(i6).S1().t(ym6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j4 = 0;
                        if (i52 == 0) {
                            vh7 vh7Var = MediaController.x().y0;
                            if (eVar2 != null && vh7Var != null) {
                                if (vh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, krdVar3).show();
                                        return;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, krdVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j22Var2 != null) {
                                    j4 = j22Var2.a();
                                }
                                if (vh7.E0(vh7Var.k) == j4) {
                                    fragmentContextView.n.l(vh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                Bundle bundle = new Bundle();
                                if (dm3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (dm3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", vh7Var.i1());
                                eVar2.presentFragment(new rx1(bundle), eVar2 instanceof rx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = mfe.w0;
                            if (j22Var2 != null) {
                                j = j22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (lq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!lq6.f(i8).M.isEmpty()) {
                                            kq6 kq6Var = (kq6) lq6.f(i8).M.get(0);
                                            j = kq6Var.a;
                                            i32 = kq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(lq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new p2b(fragmentContextView.getContext(), new dy4(fragmentContextView), krdVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                pl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                lre.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(rx1Var.a()) != null) {
                                i16 i16Var = new i16(fragmentContextView.getContext(), null, rx1Var, krdVar3);
                                i16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(i16Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                return;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                wg2 wg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            qj9 qj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (qj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                qj9 qj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    qj9Var2.I(0);
                                } else {
                                    qj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ord.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
        b6 b6Var = new b6(getContext(), (byte) 15);
        this.s = b6Var;
        addView(b6Var, tzg.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                wg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        j22 j22Var = fragmentContextView.n;
                        krd krdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, eVar.getParentActivity());
                            String M0 = qo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof zp3) {
                                dfVar.X = qo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = j22Var.e();
                                TLRPC.User j2 = j22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(qo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, zfe.k(j2, true)));
                                } else {
                                    dfVar.X = qo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(qo6.M0(2131744294, null), new dy4(fragmentContextView));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, krdVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        j22 j22Var2 = fragmentContextView.n;
                        krd krdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            ym6 ym6Var = ym6.Q;
                            if (ym6Var != null) {
                                long j3 = ym6Var.b;
                                int i6 = ym6Var.e;
                                if (i6 != mfe.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = kq7.w1(i6).S1().t(ym6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j4 = 0;
                        if (i52 == 0) {
                            vh7 vh7Var = MediaController.x().y0;
                            if (eVar2 != null && vh7Var != null) {
                                if (vh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, krdVar3).show();
                                        return;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, krdVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j22Var2 != null) {
                                    j4 = j22Var2.a();
                                }
                                if (vh7.E0(vh7Var.k) == j4) {
                                    fragmentContextView.n.l(vh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                Bundle bundle = new Bundle();
                                if (dm3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (dm3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", vh7Var.i1());
                                eVar2.presentFragment(new rx1(bundle), eVar2 instanceof rx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = mfe.w0;
                            if (j22Var2 != null) {
                                j = j22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (lq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!lq6.f(i8).M.isEmpty()) {
                                            kq6 kq6Var = (kq6) lq6.f(i8).M.get(0);
                                            j = kq6Var.a;
                                            i32 = kq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(lq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new p2b(fragmentContextView.getContext(), new dy4(fragmentContextView), krdVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                pl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                lre.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(rx1Var.a()) != null) {
                                i16 i16Var = new i16(fragmentContextView.getContext(), null, rx1Var, krdVar3);
                                i16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(i16Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                return;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                wg2 wg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            qj9 qj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (qj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                qj9 qj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    qj9Var2.I(0);
                                } else {
                                    qj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ord.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
        setLeftMargin(this.W0);
    }

    public final void c(boolean z) {
        int i;
        j22 j22Var = this.n;
        if (j22Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                npa A = eVar.getSendMessagesHelper().A(j22Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || j22Var.p() || ((visibleDialog instanceof i16) && !((i16) visibleDialog).L)) && A != null) {
                    A = null;
                }
                pp ppVar = this.x0;
                if (A == null) {
                    if (this.W && ((z && this.a0 == -1) || this.a0 == 5)) {
                        this.W = false;
                        if (z) {
                            if (getVisibility() != 8) {
                                setVisibility(8);
                            }
                            setTopPadding(0.0f);
                            return;
                        }
                        AnimatorSet animatorSet = this.f;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                            this.f = null;
                        }
                        ppVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(d93.f);
                        this.f.addListener(new hy4(this, (byte) 3));
                        this.f.start();
                        return;
                    }
                    int i2 = this.a0;
                    if (i2 == -1 || i2 == 5) {
                        this.W = false;
                        setVisibility(8);
                    }
                } else if (this.a0 != 5 && this.f != null && !z) {
                    this.C0 = true;
                } else {
                    r(5);
                    if (z && this.V == 0.0f) {
                        setTopPadding(an.N(getStyleHeight()));
                        oy4 oy4Var = this.s0;
                        if (oy4Var != null) {
                            ((zxa) oy4Var).b(true);
                            ((zxa) this.s0).b(false);
                        }
                    }
                    if (!this.W) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            ppVar.d();
                            this.f = new AnimatorSet();
                            oy4 oy4Var2 = this.s0;
                            if (oy4Var2 != null) {
                                ((zxa) oy4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new hy4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(an.X2(qo6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        boolean i;
        String G;
        String M0;
        TextView nextTextView;
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z = true;
        }
        boolean z2 = eVar instanceof zp3;
        if (z2) {
            if (lq6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = lq6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        u04 u04Var = this.w0;
        if (!i) {
            this.v0 = -1;
            an.r(u04Var);
            if (!this.W && !z) {
                return;
            }
            this.W = false;
            if (z) {
                if (getVisibility() != 8) {
                    setVisibility(8);
                }
                setTopPadding(0.0f);
                return;
            }
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            this.f.addListener(new hy4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new fxa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(an.N(getStyleHeight()));
        }
        if (!this.W) {
            if (!z) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                this.f = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new hy4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = qo6.M0(2131748479, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(lq6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                kq6 kq6Var = (kq6) arrayList.get(0);
                long E0 = vh7.E0(kq6Var.h.k);
                boolean D = dm3.D(E0);
                vh7 vh7Var = kq6Var.h;
                if (D) {
                    G = zfe.k(kq7.w1(vh7Var.K1).b2(Long.valueOf(E0)), true);
                    M0 = qo6.M0(2131753918, null);
                } else {
                    TLRPC.Chat O0 = kq7.w1(vh7Var.K1).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = qo6.M0(2131753917, null);
                }
            } else {
                G = qo6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = qo6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                ky4 ky4Var = this.d;
                if (i3 == 0) {
                    nextTextView = ky4Var.getTextView();
                } else {
                    nextTextView = ky4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new ice(an.o(), ord.u0(ord.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        u04Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == e38.M4) {
            d(false);
        } else if (i == e38.H2) {
            e(false);
        } else {
            int i4 = e38.O4;
            j22 j22Var = this.n;
            if (i == i4) {
                if (j22Var != null) {
                    if (j22Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != e38.j2 && i != e38.i2 && i != e38.h2 && i != e38.E2) {
                int i5 = e38.w2;
                if (i != i5 && i != e38.x2 && i != e38.G2) {
                    if (i == e38.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            wg2 groupCall = j22Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(qo6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    ky4 ky4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742981;
                                        } else {
                                            i3 = 2131748253;
                                        }
                                        ky4Var.b(qo6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        ky4Var.b(qo6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == e38.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == e38.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = e38.W4;
                        ae1 ae1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                ord.E0().a(Math.max(this.P0, this.Q0));
                                ae1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == e38.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                ord.E0().a(Math.max(this.P0, this.Q0));
                                ae1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == e38.g2 && this.a0 == 0) {
                            invalidate();
                            return;
                        } else {
                            return;
                        }
                    }
                }
                a(false);
                if (this.a0 == 3 && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null) {
                    if (i == i5) {
                        sharedInstance.registerStateListener(this);
                    }
                    int callState = sharedInstance.getCallState();
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !yg2.w(14, sharedInstance.getChat())) {
                        sharedInstance.setMicMute(true, false, false);
                        long uptimeMillis = SystemClock.uptimeMillis();
                        this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                    }
                }
            } else {
                int i9 = this.a0;
                if (i9 == 1 || i9 == 3 || i9 == 4) {
                    a(false);
                }
                g(false);
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r36) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void e(boolean z) {
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z = true;
        }
        ym6 ym6Var = ym6.Q;
        pp ppVar = this.x0;
        int i = 0;
        if (ym6Var != null) {
            b();
            int i2 = this.a0;
            if (6 != i2 && this.f != null && !z) {
                this.A0 = true;
                return;
            } else if (6 != i2 && this.W && !z) {
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                ppVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(d93.f);
                this.f.addListener(new hy4(this, (byte) 6));
                this.f.start();
                return;
            } else {
                r(6);
                if (!this.W) {
                    if (!z) {
                        AnimatorSet animatorSet3 = this.f;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.f = null;
                        }
                        this.f = new AnimatorSet();
                        this.y0.d();
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(d93.f);
                        this.f.addListener(new hy4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(an.N(getStyleHeight()));
                        n();
                    }
                    this.W = true;
                    setVisibility(0);
                } else {
                    setTopPadding(an.N(getStyleHeight()));
                    setVisibility(0);
                }
            }
        } else {
            boolean z2 = this.W;
            if (z2 && ((z && this.a0 == -1) || this.a0 == 6)) {
                this.W = false;
                if (z) {
                    if (getVisibility() != 8) {
                        setVisibility(8);
                    }
                    setTopPadding(0.0f);
                } else {
                    AnimatorSet animatorSet4 = this.f;
                    if (animatorSet4 != null) {
                        animatorSet4.cancel();
                        this.f = null;
                    }
                    ppVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(d93.f);
                    this.f.addListener(new hy4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        ym6 ym6Var2 = ym6.Q;
        if (ym6Var2 != null && this.a0 == 6) {
            ky4 ky4Var = this.d;
            TLRPC.GroupCall groupCall = ym6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            ky4Var.setText(qo6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        j22 j22Var = this.n;
        if (j22Var != null && this.d != null) {
            b();
            long a = j22Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) lq6.f(currentAccount).c.f(a);
            if (!this.u0) {
                lq6 f = lq6.f(currentAccount);
                fv6 fv6Var = f.K;
                if (fv6Var.h(a) < 0) {
                    fv6Var.k(a, Boolean.TRUE);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = f.getMessagesController().n1(a);
                    tLMethod.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod, new pz2(f, a, (byte) 2));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = mfe.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long F1 = vh7.F1(message.from_id);
                        if (user == null && F1 != e) {
                            user = kq7.w1(currentAccount).b2(Long.valueOf(F1));
                        }
                        i2++;
                    }
                }
                i = 0;
            } else {
                i = 0;
                user = null;
                i2 = 0;
            }
            if (this.v0 != i2) {
                this.v0 = i2;
                String M0 = qo6.M0(2131748479, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (lq6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = zfe.k(user, true);
                                String a0 = qo6.a0("SharingYouAndOtherName", null, 2131744924, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = qo6.M0(2131752107, null);
                                int i5 = i;
                                String G = qo6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = qo6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = zfe.k(user, true);
                            String G2 = qo6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = zfe.k(user, true);
                            Object[] objArr6 = new Object[2];
                            objArr6[i6] = M0;
                            objArr6[1] = k2;
                            format = String.format("%1$s - %2$s", objArr6);
                        }
                    }
                }
                if (!format.equals(this.b0)) {
                    this.b0 = format;
                    int indexOf = format.indexOf(M0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    for (int i7 = 0; i7 < 2; i7++) {
                        ky4 ky4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = ky4Var.getTextView();
                        } else {
                            nextTextView = ky4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new ice(an.o(), ord.u0(ord.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        j22 j22Var;
        SpannableStringBuilder spannableStringBuilder;
        TextView nextTextView;
        TextView nextTextView2;
        boolean z4 = true;
        if (this.W) {
            int i = this.a0;
            if (i != 1 && i != 3) {
                if ((i == 4 || i == 5) && !j()) {
                    return;
                }
            } else {
                return;
            }
        }
        vh7 vh7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        pp ppVar = this.x0;
        if (vh7Var != null && vh7Var.i1() != 0 && !vh7.X4(vh7Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(an.N(getStyleHeight()));
                oy4 oy4Var = this.s0;
                if (oy4Var != null) {
                    ((zxa) oy4Var).b(true);
                    ((zxa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    ppVar.d();
                    this.f = new AnimatorSet();
                    oy4 oy4Var2 = this.s0;
                    if (oy4Var2 != null) {
                        ((zxa) oy4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new hy4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            hw8 hw8Var = this.c;
            if (G) {
                hw8Var.a(false, !z2);
                this.b.setContentDescription(qo6.M0(2131754925, null));
            } else {
                hw8Var.a(true, !z2);
                this.b.setContentDescription(qo6.M0(2131754926, null));
            }
            if (this.U == vh7Var && i2 == 0) {
                return;
            }
            this.U = vh7Var;
            if (!vh7.d5(vh7Var.k) && !this.U.s4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (vh7Var.P0() > 600.0d ? 1 : (vh7Var.P0() == 600.0d ? 0 : -1));
                    t7 t7Var = this.J;
                    if (i3 >= 0) {
                        t7Var.setAlpha(1.0f);
                        this.J.setEnabled(true);
                        this.d.setPadding(0, 0, an.M(44.0f) + this.Q, 0);
                        q(false);
                    } else {
                        t7Var.setAlpha(0.0f);
                        this.J.setEnabled(false);
                        this.d.setPadding(0, 0, this.Q, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.Q, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(kl4.r(vh7Var.A1(true), " - ", vh7Var.C1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    ky4 ky4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = ky4Var.getTextView();
                    } else {
                        nextTextView2 = ky4Var.getNextTextView();
                    }
                    if (nextTextView2 != null) {
                        nextTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            } else {
                this.c0 = false;
                t7 t7Var2 = this.J;
                if (t7Var2 != null) {
                    t7Var2.setAlpha(1.0f);
                    this.J.setEnabled(true);
                }
                this.d.setPadding(0, 0, an.M(44.0f) + this.Q, 0);
                spannableStringBuilder = new SpannableStringBuilder(kl4.r(vh7Var.A1(true), " ", vh7Var.C1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    ky4 ky4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = ky4Var2.getTextView();
                    } else {
                        nextTextView = ky4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new ice(an.o(), ord.u0(ord.n7, this.t0)), 0, vh7Var.A1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !wm5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (j22Var = this.n) != null && !wm5.d()) {
            wg2 groupCall = j22Var.getGroupCall();
            if (groupCall != null && groupCall.A()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            a(false);
        } else if (this.W) {
            t7 t7Var3 = this.J;
            if (t7Var3 != null && t7Var3.y()) {
                this.J.U(null, null);
            }
            this.W = false;
            if (z2) {
                if (getVisibility() != 8) {
                    setVisibility(8);
                }
                setTopPadding(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = this.f;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                this.f = null;
            }
            ppVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            oy4 oy4Var3 = this.s0;
            if (oy4Var3 != null) {
                ((zxa) oy4Var3).b(true);
            }
            this.f.addListener(new hy4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public ae1 getCapsuleBlobDrawable() {
        return this.a;
    }

    public int getCurrentStyle() {
        return this.a0;
    }

    public int getStyleHeight() {
        if (this.a0 == 4) {
            return 48;
        }
        return 36;
    }

    public float getTopPadding() {
        return this.V;
    }

    public final void h() {
        if (this.J != null) {
            return;
        }
        Context context = getContext();
        int i = ord.d5;
        krd krdVar = this.t0;
        t7 t7Var = new t7(context, null, 0, ord.u0(i, krdVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            qsd.s(this.J.getIconView(), i, krdVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(an.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(qo6.M0(2131754800, null));
        this.J.setDelegate(new dy4(this));
        t7 t7Var2 = this.J;
        c8b c8bVar = new c8b();
        this.K = c8bVar;
        t7Var2.setIcon(c8bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), krdVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new hc2(this, (byte) 29));
        r7 A = this.J.A(0, 2131232388, qo6.M0(2131744719, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, 2131232387, qo6.M0(2131744720, null));
        r7VarArr[2] = this.J.A(2, 2131232386, qo6.M0(2131744721, null));
        r7VarArr[3] = this.J.A(3, 2131232385, qo6.M0(2131744723, null));
        r7VarArr[4] = this.J.A(4, 2131232390, qo6.M0(2131744717, null));
        r7VarArr[5] = this.J.A(5, 2131232389, qo6.M0(2131744718, null));
        if (an.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(an.M(8.0f));
        addView(this.J, tzg.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new qk3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new yu(this, (byte) 4));
        q(false);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = this.a0;
        if ((i == 3 || i == 1) && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(kq6 kq6Var) {
        if (kq6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(kq6Var.h.K1);
                xp6 xp6Var = new xp6(2);
                xp6Var.O0(kq6Var.h);
                xp6Var.P0 = new e32(kq6Var, vh7.E0(kq6Var.h.k), (byte) 6);
                launchActivity.u0(xp6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        t5f t5fVar = this.O0;
        if (t5fVar != null) {
            t5fVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            b38[] b38VarArr = this.N0;
            b38 b38Var = b38VarArr[i];
            if (b38Var != null) {
                b38Var.a();
                b38VarArr[i] = null;
            }
        }
    }

    public final void n() {
        dh1 dh1Var = this.R;
        if (dh1Var != null && dh1Var.g >= 1.0f) {
            this.R0 = false;
            an.i3(new gy4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        wg2 wg2Var;
        int i;
        TLRPC.User user;
        int i2;
        int i3;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        af0 af0Var = this.e0.a;
        if (af0Var.f == null) {
            int i4 = this.a0;
            int i5 = this.q0;
            j22 j22Var = this.n;
            if (i4 == 4) {
                if (j22Var != null) {
                    wg2Var = j22Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    wg2Var = null;
                }
                i = i5;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                wg2Var = VoIPService.getSharedInstance().groupCall;
                if (j22Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                wg2Var = null;
                i = i5;
                user = null;
            }
            int i6 = 0;
            if (wg2Var != null) {
                ArrayList arrayList = wg2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    bf0 bf0Var = this.e0;
                    if (i7 < size) {
                        bf0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        bf0Var.b(i7, i, null);
                    }
                }
            } else if (user != null) {
                this.e0.b(0, i, user);
                for (int i8 = 1; i8 < 3; i8++) {
                    this.e0.b(i8, i, null);
                }
            } else {
                for (int i9 = 0; i9 < 3; i9++) {
                    this.e0.b(i9, i, null);
                }
            }
            this.e0.a(z);
            if (this.a0 == 4 && wg2Var != null) {
                if (!wg2Var.b.rtmp_stream) {
                    i6 = Math.min(3, wg2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = xr1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                ky4 ky4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) ky4Var.getLayoutParams()).leftMargin;
                    if (an.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - an.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        d93 d93Var = d93.f;
                        duration.setInterpolator(d93Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(d93Var);
                    }
                } else {
                    ky4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                ky4 ky4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (wg2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                ky4Var2.setLayoutParams(tzg.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                ky4 ky4Var3 = this.e;
                if (wg2Var.k()) {
                    i12 = 90;
                }
                ky4Var3.setLayoutParams(tzg.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
                return;
            }
            return;
        }
        af0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.r0) {
            t5f t5fVar = new t5f(e38.e(), this);
            t5fVar.b(e38.M4);
            t5fVar.b(e38.O4);
            this.O0 = t5fVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                t5f t5fVar2 = new t5f(e38.f(i2), this);
                t5fVar2.b(e38.h2);
                t5fVar2.b(e38.i2);
                t5fVar2.b(e38.j2);
                t5fVar2.b(e38.x2);
                t5fVar2.b(e38.D2);
                t5fVar2.b(e38.x1);
                t5fVar2.b(e38.H2);
                t5fVar2.b(e38.g2);
                this.N0[i2] = t5fVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            t5f t5fVar3 = new t5f(e38.e(), this);
            t5fVar3.b(e38.S4);
            t5fVar3.b(e38.w2);
            t5fVar3.b(e38.E2);
            t5fVar3.b(e38.X4);
            t5fVar3.b(e38.W4);
            t5fVar3.b(e38.G2);
            this.O0 = t5fVar3;
            if (ym6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !wm5.d()) {
                a(true);
            } else {
                j22 j22Var = this.n;
                if (j22Var != null && this.h.getSendMessagesHelper().A(j22Var.a()) != null && !j()) {
                    c(true);
                } else if (j22Var != null && j22Var.getGroupCall() != null && j22Var.getGroupCall().A() && !wm5.d() && !j()) {
                    a(true);
                } else {
                    a(true);
                    g(true);
                    q(false);
                }
            }
        }
        int i3 = this.a0;
        if (i3 != 3 && i3 != 1) {
            if (i3 == 4 && !this.o0) {
                this.o0 = true;
                this.p0.run();
            }
        } else {
            ArrayList arrayList = ord.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ae1 ae1Var = this.a;
            if (!ae1Var.u) {
                ae1Var.u = true;
                ae1Var.t = SystemClock.elapsedRealtime();
                ql2.e().a(60, ae1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                z = true;
            } else {
                z = false;
            }
            if (this.S != z && this.y != null) {
                this.S = z;
                qj9 qj9Var = this.H;
                if (!z) {
                    i = 29;
                }
                qj9Var.L(i);
                qj9 qj9Var2 = this.H;
                qj9Var2.J(qj9Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(an.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override
    public final void onAudioSettingsChanged() {
        boolean z;
        int i;
        if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.S;
        ae1 ae1Var = this.a;
        if (z2 != z) {
            this.S = z;
            qj9 qj9Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            qj9Var.L(i);
            qj9 qj9Var2 = this.H;
            qj9Var2.J(qj9Var2.f - 1, false, true);
            this.y.invalidate();
            ord.E0().c(this.W);
            ae1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            ord.E0().a(0.0f);
            ae1Var.f(0.0f);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
        if (this.o0) {
            an.r(this.p0);
            this.o0 = false;
        }
        this.W = false;
        this.x0.e();
        this.V = 0.0f;
        m();
        if (!this.r0) {
            for (int i = 0; i < 4; i++) {
                GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(0L, this);
            }
        }
        int i2 = this.a0;
        if (i2 == 3 || i2 == 1) {
            r E0 = ord.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ae1 ae1Var = this.a;
            if (ae1Var.u) {
                ae1Var.u = false;
                ql2.e().h(ae1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, an.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.a0;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.Y0++;
                if (!groupCallMessage.isOut()) {
                    this.X0.c(new ny4(this.s, groupCallMessage), true);
                }
            }
        }
    }

    @Override
    public final void onPopGroupCallMessage() {
        int i = this.Y0;
        if (i > 0) {
            int i2 = i - 1;
            this.Y0 = i2;
            if (i2 == 0) {
                this.X0.c(null, true);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        wg2 wg2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(qo6.M0(2131742837, null), false);
                } else if (sharedInstance.isConference() && (wg2Var = sharedInstance.groupCall) != null) {
                    if (wg2Var.e.size() <= 1) {
                        this.d.b(qo6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(dm3.r(sharedInstance.getAccount(), dm3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(qo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    j22 j22Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (j22Var != null && j22Var.e() != null && j22Var.e().id == sharedInstance.getChat().id) {
                            TLRPC.Chat e = j22Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(qo6.M0(2131742893, null), false);
                                return;
                            }
                            boolean W = yg2.W(e);
                            ky4 ky4Var = this.d;
                            if (W) {
                                ky4Var.b(qo6.M0(2131742893, null), false);
                            } else {
                                ky4Var.b(qo6.M0(2131742752, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (j22Var != null && j22Var.j() != null && j22Var.j().id == user.id) {
                            this.d.setText(qo6.M0(2131745607, null));
                        } else {
                            this.d.setText(b03.m(0, user.first_name, user.last_name));
                        }
                    }
                }
            }
        }
    }

    public final void q(boolean z) {
        if (this.K == null) {
            return;
        }
        float y = MediaController.x().y(this.c0);
        this.K.b(z, y);
        updateColors();
        boolean z2 = this.D0;
        int i = 0;
        this.D0 = false;
        while (true) {
            r7[] r7VarArr = this.M;
            if (i < r7VarArr.length) {
                krd krdVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = ord.zi;
                    r7Var.a(ord.u0(i2, krdVar), ord.u0(i2, krdVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = ord.y8;
                    r7Var2.a(ord.u0(i3, krdVar), ord.u0(i3, krdVar));
                }
                i++;
            } else {
                this.L.e(z, y);
                return;
            }
        }
    }

    public final void r(int i) {
        boolean z;
        ky4 ky4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        ky4 ky4Var2;
        TextView nextTextView2;
        ky4 ky4Var3;
        int i5;
        TextView nextTextView3;
        ky4 ky4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            ae1 ae1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = ord.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (ae1Var.u) {
                    ae1Var.u = false;
                    ql2.e().h(ae1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                is9 is9Var = this.X0;
                if (is9Var != null) {
                    is9Var.c(null, true);
                }
            }
            this.a0 = i;
            jy4 jy4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            jy4Var.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            bf0 bf0Var = this.e0;
            if (bf0Var != null) {
                bf0Var.setStyle(this.a0);
                this.e0.setLayoutParams(tzg.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(tzg.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != an.N(getStyleHeight())) {
                setTopPadding(an.N(getStyleHeight()));
            }
            krd krdVar = this.t0;
            if (i == 6) {
                this.w.setBackground(ord.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.u0(ord.Wk, krdVar), ord.u0(ord.Xk, krdVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(ord.u7));
                while (true) {
                    ky4 ky4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = ky4Var5.getTextView();
                        } else {
                            nextTextView5 = ky4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            qsd.X(nextTextView5, ord.u7, krdVar);
                            nextTextView5.setTypeface(an.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        ky4Var5.setLayoutParams(tzg.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(ord.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ord.p7));
                int i8 = 0;
                while (true) {
                    ky4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = ky4Var4.getTextView();
                    } else {
                        nextTextView4 = ky4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        qsd.X(nextTextView4, ord.o7, krdVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                ky4Var4.setTag(Integer.valueOf(ord.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(qo6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(tzg.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(ord.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(ord.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        ky4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = ky4Var3.getTextView();
                        } else {
                            nextTextView3 = ky4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            qsd.X(nextTextView3, ord.n7, krdVar);
                            nextTextView3.setTypeface(an.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    ky4Var3.setTag(Integer.valueOf(ord.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    j22 j22Var = this.n;
                    if (j22Var == null || j22Var.getGroupCall() == null || j22Var.getGroupCall().b == null || !j22Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    bf0 bf0Var2 = this.e0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    bf0Var2.setVisibility(i5);
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-an.M(36.0f));
                        this.e.setTranslationX(-an.M(36.0f));
                    }
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    t7 t7Var2 = this.J;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                        this.J.setTag(null);
                    }
                } else if (i == 1 || i == 3) {
                    this.w.setBackground(null);
                    p();
                    boolean hasRtmpStream = VoIPService.hasRtmpStream();
                    bf0 bf0Var3 = this.e0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    bf0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    my4 my4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    my4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    qj9 qj9Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    qj9Var.L(i4);
                    qj9 qj9Var2 = this.H;
                    qj9Var2.J(qj9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = ord.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!ae1Var.u) {
                        ae1Var.u = true;
                        ae1Var.t = SystemClock.elapsedRealtime();
                        ql2.e().a(60, ae1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        ky4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = ky4Var2.getTextView();
                        } else {
                            nextTextView2 = ky4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            qsd.X(nextTextView2, ord.u7, krdVar);
                            nextTextView2.setTypeface(an.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    ky4Var2.setTag(Integer.valueOf(ord.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(tzg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(an.M(88.0f), 0, an.M(88.0f) + this.Q, 0);
                    t7 t7Var3 = this.J;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(ord.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ord.p7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(0);
                this.b.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                int i11 = 0;
                while (true) {
                    ky4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = ky4Var.getTextView();
                    } else {
                        nextTextView = ky4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        qsd.X(nextTextView, ord.o7, krdVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                ky4Var.setTag(Integer.valueOf(ord.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(tzg.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(tzg.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(tzg.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(tzg.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.J;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(qo6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(tzg.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(tzg.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(qo6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(oy4 oy4Var) {
        this.s0 = oy4Var;
    }

    public void setDrawOverlay(boolean z) {
        this.U0 = z;
    }

    public void setLeftMargin(float f) {
        if (this.r == null) {
            this.W0 = f;
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        tj9 tj9Var = this.x;
        if (tj9Var != null) {
            tj9Var.setTranslationX(f);
        }
        ky4 ky4Var = this.d;
        if (ky4Var != null) {
            ky4Var.setTranslationX(f);
        }
        ky4 ky4Var2 = this.e;
        if (ky4Var2 != null) {
            ky4Var2.setTranslationX(f);
        }
        bf0 bf0Var = this.e0;
        if (bf0Var != null) {
            bf0Var.setTranslationX(f);
        }
    }

    public void setSpeedHintViewParent(ViewGroup viewGroup) {
        this.F0 = viewGroup;
    }

    public void setSupportsCalls(boolean z) {
        this.d0 = z;
    }

    public void setTopPadding(float f) {
        this.V = f;
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        setTopPadding(this.V);
        if (i == 8) {
            this.S0 = false;
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextView nextTextView;
        ice[] iceVarArr;
        TextView nextTextView2;
        ae1 ae1Var = this.a;
        int i2 = ae1Var.A;
        if (i2 >= 0) {
            ae1Var.E = 1.0f;
            ae1Var.a(ae1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = ord.zi;
        } else {
            i = ord.r7;
        }
        krd krdVar = this.t0;
        int u0 = ord.u0(i, krdVar);
        c8b c8bVar = this.K;
        if (c8bVar != null) {
            c8bVar.a.u(u0);
            Paint paint = c8bVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.J;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background != null && background == this.H0) {
                if (u0 != this.M0) {
                    this.M0 = u0;
                    ord.G1(background, u0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.J;
                e4a d0 = ord.d0(436207615 & u0, 1, an.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = ord.u0(ord.q7, krdVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = ord.u0(ord.r7, krdVar);
            if (this.J0 == null || u03 != this.L0) {
                ImageView imageView2 = this.I;
                this.L0 = u03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.J0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ky4 ky4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = ky4Var.getTextView();
                } else {
                    nextTextView2 = ky4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(ord.u0(ord.r7, krdVar));
                }
            }
        }
        ky4 ky4Var2 = this.d;
        if (ky4Var2 != null) {
            Object tag = ky4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    ky4 ky4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = ky4Var3.getTextView();
                    } else {
                        nextTextView = ky4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(ord.u0(intValue, krdVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (iceVarArr = (ice[]) ((Spanned) text).getSpans(0, text.length(), ice.class)) != null) {
                            for (ice iceVar : iceVarArr) {
                                iceVar.b = ord.u0(ord.n7, krdVar);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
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

    public FragmentContextView(Context context, zp3 zp3Var, boolean z) {
        this(context, zp3Var, null, z, null);
    }
}
