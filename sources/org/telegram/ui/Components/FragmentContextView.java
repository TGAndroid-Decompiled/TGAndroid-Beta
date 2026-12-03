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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public class FragmentContextView extends FrameLayout implements zr7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, otb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ek5 B0;
    public ViewGroup C0;
    public long D0;
    public k79 E;
    public eg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public qua H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final as7[] K0;
    public ImageView L;
    public gea L0;
    public cy0 M;
    public float M0;
    public int N;
    public float N0;
    public gf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public s87 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final gg9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final cc1 a;
    public boolean a0;
    public ImageView b;
    public gd0 b0;
    public rk8 c;
    public Paint c0;
    public ks4 d;
    public LinearGradient d0;
    public ks4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final tn j0;
    public t51 k0;
    public boolean l0;
    public final is4 m0;
    public final l02 n;
    public final int n0;
    public final boolean o0;
    public os4 p0;
    public final rtb q0;
    public js4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final fw3 t0;
    public final bo u0;
    public final bo v0;
    public View w;
    public boolean w0;
    public n79 x;
    public boolean x0;
    public ms4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, rtb rtbVar) {
        super(context);
        this.a = new cc1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new tn(false, true, true);
        this.m0 = new is4(this);
        this.n0 = xgc.t0;
        this.s0 = -1;
        this.t0 = new fw3(this, (byte) 9);
        this.u0 = new bo((int[]) null);
        this.v0 = new bo(new int[]{ds7.C});
        this.K0 = new as7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new gg9(new ds4(this), j63.h, 450L);
        this.V0 = 0;
        this.q0 = rtbVar;
        this.h = eVar;
        if (eVar instanceof l02) {
            this.n = (l02) eVar;
        }
        this.T = true;
        this.o0 = z;
        if (frameLayout == null) {
            ((ViewGroup) eVar.getFragmentView()).setClipToPadding(false);
        }
        setTag(1);
    }

    private int getTitleTextColor() {
        int i = this.U;
        rtb rtbVar = this.q0;
        if (i == 4) {
            return wtb.v0(wtb.t7, rtbVar);
        }
        if (i != 1 && i != 3) {
            return wtb.v0(wtb.u7, rtbVar);
        }
        return wtb.v0(wtb.A7, rtbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && s87.Q4(s87Var.k)) {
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
        js4 js4Var = new js4(this, context);
        this.r = js4Var;
        this.k0 = new t51(js4Var);
        int i = ol.q.x;
        tn tnVar = this.j0;
        tnVar.N = i;
        tnVar.B = 0.4f;
        tnVar.setCallback(js4Var);
        tnVar.u(-1);
        tnVar.w(ol.M(14.0f));
        tnVar.x(ol.o());
        addView(this.r, sye.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, sye.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = wtb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rtb rtbVar = this.q0;
        uub.s(imageView2, i2, rtbVar, mode);
        ImageView imageView3 = this.b;
        rk8 rk8Var = new rk8(16);
        this.c = rk8Var;
        imageView3.setImageDrawable(rk8Var);
        this.b.setBackground(wtb.f0(wtb.v0(i2, rtbVar) & 436207615, 1, ol.M(14.0f)));
        addView(this.b, sye.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                le2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                int i4;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        rtb rtbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, eVar.getParentActivity());
                            String M0 = of6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = of6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i5 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i5 != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToUserText", null, 2131744477, lhc.k(i5, true)));
                                } else {
                                    pdVar.U = of6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(of6.M0(2131744484, null), new ds4(fragmentContextView));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, rtbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        rtb rtbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wd6 wd6Var = wd6.N;
                            if (wd6Var != null) {
                                long j2 = wd6Var.b;
                                int i7 = wd6Var.e;
                                if (i7 != xgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = yg7.s1(i7).O1().t(wd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            s87 s87Var = MediaController.y().v0;
                            if (eVar2 != null && s87Var != null) {
                                if (s87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, rtbVar3).show();
                                        return;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, rtbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (s87.B0(s87Var.k) == j3) {
                                    fragmentContextView.n.k(s87Var.e1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = s87.B0(s87Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s87Var.e1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = xgc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ih6.f(i9).J.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i9).J.get(0);
                                            j = hh6Var.a;
                                            i3 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new spa(fragmentContextView.getContext(), new ds4(fragmentContextView), rtbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                dd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                arc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                xs5 xs5Var = new xs5(fragmentContextView.getContext(), null, bw1Var, rtbVar3);
                                xs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(xs5Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            k79 k79Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (k79Var.L(i4)) {
                                boolean z3 = fragmentContextView.P;
                                k79 k79Var2 = fragmentContextView.E;
                                if (z3) {
                                    k79Var2.I(0);
                                } else {
                                    k79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        this.x.f(2131624065, 30, 30, null);
        uub.B(this.x, wtb.K(ol.M(22.0f), wtb.v0(i2, rtbVar)), uub.M(i2), rtbVar);
        addView(this.x, sye.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        ks4 ks4Var = new ks4(this, context, context, (byte) 0);
        this.d = ks4Var;
        addView(ks4Var, sye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ks4 ks4Var2 = new ks4(this, context, context, (byte) 1);
        this.e = ks4Var2;
        addView(ks4Var2, sye.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.O = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        cy0 cy0Var = new cy0((byte) 3, context, this);
        this.M = cy0Var;
        cy0Var.setText(of6.M0(2131743080, null));
        uub.X(this.M, wtb.Ji, rtbVar);
        cy0 cy0Var2 = this.M;
        int M = ol.M(16.0f);
        int i3 = wtb.Fi;
        int v0 = wtb.v0(i3, rtbVar);
        int i4 = wtb.Hi;
        int v02 = wtb.v0(i4, rtbVar);
        uub.R(cy0Var2, wtb.i0(M, M, M, M, v0, v02, v02), uub.M(i3), uub.M(i4), rtbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(ol.o());
        this.M.setGravity(17);
        this.M.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(this.M, sye.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        rtb rtbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, eVar.getParentActivity());
                            String M0 = of6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = of6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i5 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i5 != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToUserText", null, 2131744477, lhc.k(i5, true)));
                                } else {
                                    pdVar.U = of6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(of6.M0(2131744484, null), new ds4(fragmentContextView));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, rtbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        rtb rtbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wd6 wd6Var = wd6.N;
                            if (wd6Var != null) {
                                long j2 = wd6Var.b;
                                int i7 = wd6Var.e;
                                if (i7 != xgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = yg7.s1(i7).O1().t(wd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            s87 s87Var = MediaController.y().v0;
                            if (eVar2 != null && s87Var != null) {
                                if (s87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, rtbVar3).show();
                                        return;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, rtbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (s87.B0(s87Var.k) == j3) {
                                    fragmentContextView.n.k(s87Var.e1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = s87.B0(s87Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s87Var.e1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = xgc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ih6.f(i9).J.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i9).J.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new spa(fragmentContextView.getContext(), new ds4(fragmentContextView), rtbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                dd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                arc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                xs5 xs5Var = new xs5(fragmentContextView.getContext(), null, bw1Var, rtbVar3);
                                xs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(xs5Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            k79 k79Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (k79Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                k79 k79Var2 = fragmentContextView.E;
                                if (z3) {
                                    k79Var2.I(0);
                                } else {
                                    k79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        if (this.O0) {
            n();
        }
        this.K = new FrameLayout(context);
        ImageView imageView5 = new ImageView(context);
        this.L = imageView5;
        imageView5.setImageResource(2131232264);
        ImageView imageView6 = this.L;
        int i5 = wtb.x7;
        uub.s(imageView6, i5, rtbVar, mode);
        this.K.addView(this.L, sye.e(20, 20, 17));
        this.K.setBackground(wtb.f0(wtb.v0(i5, rtbVar) & 436207615, 1, ol.M(14.0f)));
        this.K.setContentDescription(of6.M0(2131743490, null));
        this.K.setOnClickListener(new v10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        gd0 gd0Var = new gd0(context, false);
        this.b0 = gd0Var;
        gd0Var.setAvatarsTextSize(ol.M(21.0f));
        this.b0.setDelegate(new gs4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, sye.e(108, 36, 51));
        this.E = new k79(2131624330, ol.M(16.0f), ol.M(20.0f), true, null);
        ms4 ms4Var = new ms4(this, context);
        this.y = ms4Var;
        uub.s(ms4Var, wtb.A7, rtbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(wtb.f0(wtb.v0(i5, rtbVar) & 436207615, 1, ol.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        rtb rtbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, eVar.getParentActivity());
                            String M0 = of6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = of6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i52 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i52 != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToUserText", null, 2131744477, lhc.k(i52, true)));
                                } else {
                                    pdVar.U = of6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(of6.M0(2131744484, null), new ds4(fragmentContextView));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, rtbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        rtb rtbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wd6 wd6Var = wd6.N;
                            if (wd6Var != null) {
                                long j2 = wd6Var.b;
                                int i7 = wd6Var.e;
                                if (i7 != xgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = yg7.s1(i7).O1().t(wd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            s87 s87Var = MediaController.y().v0;
                            if (eVar2 != null && s87Var != null) {
                                if (s87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, rtbVar3).show();
                                        return;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, rtbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (s87.B0(s87Var.k) == j3) {
                                    fragmentContextView.n.k(s87Var.e1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = s87.B0(s87Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s87Var.e1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = xgc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ih6.f(i9).J.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i9).J.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new spa(fragmentContextView.getContext(), new ds4(fragmentContextView), rtbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                dd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                arc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                xs5 xs5Var = new xs5(fragmentContextView.getContext(), null, bw1Var, rtbVar3);
                                xs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(xs5Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            k79 k79Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (k79Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                k79 k79Var2 = fragmentContextView.E;
                                if (z3) {
                                    k79Var2.I(0);
                                } else {
                                    k79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        this.F = imageView7;
        imageView7.setImageResource(2131231990);
        uub.s(this.F, i5, rtbVar, mode);
        this.F.setBackground(wtb.f0(wtb.v0(i5, rtbVar) & 436207615, 1, ol.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        rtb rtbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, eVar.getParentActivity());
                            String M0 = of6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = of6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i52 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i52 != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToUserText", null, 2131744477, lhc.k(i52, true)));
                                } else {
                                    pdVar.U = of6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(of6.M0(2131744484, null), new ds4(fragmentContextView));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, rtbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        rtb rtbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wd6 wd6Var = wd6.N;
                            if (wd6Var != null) {
                                long j2 = wd6Var.b;
                                int i7 = wd6Var.e;
                                if (i7 != xgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = yg7.s1(i7).O1().t(wd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            s87 s87Var = MediaController.y().v0;
                            if (eVar2 != null && s87Var != null) {
                                if (s87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, rtbVar3).show();
                                        return;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, rtbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (s87.B0(s87Var.k) == j3) {
                                    fragmentContextView.n.k(s87Var.e1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = s87.B0(s87Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s87Var.e1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = xgc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ih6.f(i9).J.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i9).J.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new spa(fragmentContextView.getContext(), new ds4(fragmentContextView), rtbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                dd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                arc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                xs5 xs5Var = new xs5(fragmentContextView.getContext(), null, bw1Var, rtbVar3);
                                xs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(xs5Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            k79 k79Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (k79Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                k79 k79Var2 = fragmentContextView.E;
                                if (z3) {
                                    k79Var2.I(0);
                                } else {
                                    k79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        b6 b6Var = new b6(getContext(), (byte) 14);
        this.s = b6Var;
        addView(b6Var, sye.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        rtb rtbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, eVar.getParentActivity());
                            String M0 = of6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = of6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i52 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i52 != null) {
                                    pdVar.U = ol.T2(of6.a0("StopLiveLocationAlertToUserText", null, 2131744477, lhc.k(i52, true)));
                                } else {
                                    pdVar.U = of6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(of6.M0(2131744484, null), new ds4(fragmentContextView));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, rtbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        rtb rtbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wd6 wd6Var = wd6.N;
                            if (wd6Var != null) {
                                long j2 = wd6Var.b;
                                int i7 = wd6Var.e;
                                if (i7 != xgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = yg7.s1(i7).O1().t(wd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            s87 s87Var = MediaController.y().v0;
                            if (eVar2 != null && s87Var != null) {
                                if (s87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, rtbVar3).show();
                                        return;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, rtbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (s87.B0(s87Var.k) == j3) {
                                    fragmentContextView.n.k(s87Var.e1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = s87.B0(s87Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s87Var.e1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = xgc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ih6.f(i9).J.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i9).J.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new spa(fragmentContextView.getContext(), new ds4(fragmentContextView), rtbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                dd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                arc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                xs5 xs5Var = new xs5(fragmentContextView.getContext(), null, bw1Var, rtbVar3);
                                xs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(xs5Var);
                                fragmentContextView.c(false);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
                                return;
                            }
                        }
                        return;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        return;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            k79 k79Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (k79Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                k79 k79Var2 = fragmentContextView.E;
                                if (z3) {
                                    k79Var2.I(0);
                                } else {
                                    k79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        setLeftMargin(this.T0);
    }

    public final void c(boolean z) {
        int i;
        l02 l02Var = this.n;
        if (l02Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                tca A = eVar.getSendMessagesHelper().A(l02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || l02Var.o() || ((visibleDialog instanceof xs5) && !((xs5) visibleDialog).I)) && A != null) {
                    A = null;
                }
                bo boVar = this.u0;
                if (A == null) {
                    if (this.T && ((z && this.U == -1) || this.U == 5)) {
                        this.T = false;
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
                        boVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(j63.f);
                        this.f.addListener(new hs4(this, (byte) 3));
                        this.f.start();
                        return;
                    }
                    int i2 = this.U;
                    if (i2 == -1 || i2 == 5) {
                        this.T = false;
                        setVisibility(8);
                    }
                } else if (this.U != 5 && this.f != null && !z) {
                    this.z0 = true;
                } else {
                    r(5);
                    if (z && this.S == 0.0f) {
                        setTopPadding(ol.N(getStyleHeight()));
                        os4 os4Var = this.p0;
                        if (os4Var != null) {
                            ((vka) os4Var).b(true);
                            ((vka) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            boVar.d();
                            this.f = new AnimatorSet();
                            os4 os4Var2 = this.p0;
                            if (os4Var2 != null) {
                                ((vka) os4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new hs4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(ol.T2(of6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof rl3;
        if (z2) {
            if (ih6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = ih6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        fw3 fw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            ol.r(fw3Var);
            if (!this.T && !z) {
                return;
            }
            this.T = false;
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
            this.f.addListener(new hs4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new cka(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(ol.N(getStyleHeight()));
        }
        if (!this.T) {
            if (!z) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                this.f = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new hs4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = of6.M0(2131748583, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(ih6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                hh6 hh6Var = (hh6) arrayList.get(0);
                long B0 = s87.B0(hh6Var.h.k);
                boolean D = uh3.D(B0);
                s87 s87Var = hh6Var.h;
                if (D) {
                    G = lhc.k(yg7.s1(s87Var.K1).X1(Long.valueOf(B0)), true);
                    M0 = of6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = yg7.s1(s87Var.K1).M0(Long.valueOf(-B0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = of6.M0(2131753949, null);
                }
            } else {
                G = of6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = of6.M0(2131753948, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                ks4 ks4Var = this.d;
                if (i3 == 0) {
                    nextTextView = ks4Var.getTextView();
                } else {
                    nextTextView = ks4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new ydc(ol.o(), wtb.v0(wtb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        fw3Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == ds7.G4) {
            d(false);
        } else if (i == ds7.F2) {
            e(false);
        } else {
            int i4 = ds7.I4;
            l02 l02Var = this.n;
            if (i == i4) {
                if (l02Var != null) {
                    if (l02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != ds7.h2 && i != ds7.g2 && i != ds7.f2 && i != ds7.C2) {
                int i5 = ds7.u2;
                if (i != i5 && i != ds7.v2 && i != ds7.E2) {
                    if (i == ds7.B2) {
                        b();
                        if (this.T && this.U == 4) {
                            le2 groupCall = l02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(of6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    ks4 ks4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743173;
                                        } else {
                                            i3 = 2131748357;
                                        }
                                        ks4Var.b(of6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        ks4Var.b(of6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == ds7.v1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == ds7.M4) {
                        q(true);
                        return;
                    } else {
                        int i8 = ds7.Q4;
                        cc1 cc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                wtb.E0().a(Math.max(this.M0, this.N0));
                                cc1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == ds7.R4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                wtb.E0().a(Math.max(this.M0, this.N0));
                                cc1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == ds7.e2 && this.U == 0) {
                            invalidate();
                            return;
                        } else {
                            return;
                        }
                    }
                }
                a(false);
                if (this.U == 3 && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null) {
                    if (i == i5) {
                        sharedInstance.registerStateListener(this);
                    }
                    int callState = sharedInstance.getCallState();
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, sharedInstance.getChat())) {
                        sharedInstance.setMicMute(true, false, false);
                        long uptimeMillis = SystemClock.uptimeMillis();
                        this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                    }
                }
            } else {
                int i9 = this.U;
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
        wd6 wd6Var = wd6.N;
        bo boVar = this.u0;
        int i = 0;
        if (wd6Var != null) {
            b();
            int i2 = this.U;
            if (6 != i2 && this.f != null && !z) {
                this.x0 = true;
                return;
            } else if (6 != i2 && this.T && !z) {
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                boVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(j63.f);
                this.f.addListener(new hs4(this, (byte) 6));
                this.f.start();
                return;
            } else {
                r(6);
                if (!this.T) {
                    if (!z) {
                        AnimatorSet animatorSet3 = this.f;
                        if (animatorSet3 != null) {
                            animatorSet3.cancel();
                            this.f = null;
                        }
                        this.f = new AnimatorSet();
                        this.v0.d();
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(j63.f);
                        this.f.addListener(new hs4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(ol.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(ol.N(getStyleHeight()));
                    setVisibility(0);
                }
            }
        } else {
            boolean z2 = this.T;
            if (z2 && ((z && this.U == -1) || this.U == 6)) {
                this.T = false;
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
                    boVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new hs4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        wd6 wd6Var2 = wd6.N;
        if (wd6Var2 != null && this.U == 6) {
            ks4 ks4Var = this.d;
            TLRPC.GroupCall groupCall = wd6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            ks4Var.setText(of6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        l02 l02Var = this.n;
        if (l02Var != null && this.d != null) {
            b();
            long a = l02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) ih6.f(currentAccount).c.f(a);
            if (!this.r0) {
                ih6 f = ih6.f(currentAccount);
                zl6 zl6Var = f.H;
                if (zl6Var.h(a) < 0) {
                    zl6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = xgc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long B1 = s87.B1(message.from_id);
                        if (user == null && B1 != e) {
                            user = yg7.s1(currentAccount).X1(Long.valueOf(B1));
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
            if (this.s0 != i2) {
                this.s0 = i2;
                String M0 = of6.M0(2131748583, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (ih6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = lhc.k(user, true);
                                String a0 = of6.a0("SharingYouAndOtherName", null, 2131745083, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = of6.M0(2131752141, null);
                                int i5 = i;
                                String G = of6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = of6.M0(2131752141, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = lhc.k(user, true);
                            String G2 = of6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = lhc.k(user, true);
                            Object[] objArr6 = new Object[2];
                            objArr6[i6] = M0;
                            objArr6[1] = k2;
                            format = String.format("%1$s - %2$s", objArr6);
                        }
                    }
                }
                if (!format.equals(this.V)) {
                    this.V = format;
                    int indexOf = format.indexOf(M0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
                    for (int i7 = 0; i7 < 2; i7++) {
                        ks4 ks4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = ks4Var.getTextView();
                        } else {
                            nextTextView = ks4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new ydc(ol.o(), wtb.v0(wtb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        l02 l02Var;
        SpannableStringBuilder spannableStringBuilder;
        TextView nextTextView;
        TextView nextTextView2;
        boolean z4 = true;
        if (this.T) {
            int i = this.U;
            if (i != 1 && i != 3) {
                if ((i == 4 || i == 5) && !j()) {
                    return;
                }
            } else {
                return;
            }
        }
        s87 s87Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        bo boVar = this.u0;
        if (s87Var != null && s87Var.e1() != 0 && !s87.K4(s87Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(ol.N(getStyleHeight()));
                os4 os4Var = this.p0;
                if (os4Var != null) {
                    ((vka) os4Var).b(true);
                    ((vka) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    boVar.d();
                    this.f = new AnimatorSet();
                    os4 os4Var2 = this.p0;
                    if (os4Var2 != null) {
                        ((vka) os4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new hs4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean F = MediaController.y().F();
            rk8 rk8Var = this.c;
            if (F) {
                rk8Var.a(false, !z2);
                this.b.setContentDescription(of6.M0(2131754925, null));
            } else {
                rk8Var.a(true, !z2);
                this.b.setContentDescription(of6.M0(2131754926, null));
            }
            if (this.R == s87Var && i2 == 0) {
                return;
            }
            this.R = s87Var;
            if (!s87.Q4(s87Var.k) && !this.R.g4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (s87Var.L0() > 600.0d ? 1 : (s87Var.L0() == 600.0d ? 0 : -1));
                    r7 r7Var = this.G;
                    if (i3 >= 0) {
                        r7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, ol.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        r7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(ig4.p(s87Var.w1(true), " - ", s87Var.y1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    ks4 ks4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = ks4Var.getTextView();
                    } else {
                        nextTextView2 = ks4Var.getNextTextView();
                    }
                    if (nextTextView2 != null) {
                        nextTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            } else {
                this.W = false;
                r7 r7Var2 = this.G;
                if (r7Var2 != null) {
                    r7Var2.setAlpha(1.0f);
                    this.G.setEnabled(true);
                }
                this.d.setPadding(0, 0, ol.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(ig4.p(s87Var.w1(true), " ", s87Var.y1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    ks4 ks4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = ks4Var2.getTextView();
                    } else {
                        nextTextView = ks4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new ydc(ol.o(), wtb.v0(wtb.t7, this.q0)), 0, s87Var.w1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !le5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (l02Var = this.n) != null && !le5.d()) {
            le2 groupCall = l02Var.getGroupCall();
            if (groupCall != null && groupCall.A()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            a(false);
        } else if (this.T) {
            r7 r7Var3 = this.G;
            if (r7Var3 != null && r7Var3.y()) {
                this.G.U(null, null);
            }
            this.T = false;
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
            boVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            os4 os4Var3 = this.p0;
            if (os4Var3 != null) {
                ((vka) os4Var3).b(true);
            }
            this.f.addListener(new hs4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public cc1 getCapsuleBlobDrawable() {
        return this.a;
    }

    public int getCurrentStyle() {
        return this.U;
    }

    public int getStyleHeight() {
        if (this.U == 4) {
            return 48;
        }
        return 36;
    }

    public float getTopPadding() {
        return this.S;
    }

    public final void h() {
        if (this.G != null) {
            return;
        }
        Context context = getContext();
        int i = wtb.j5;
        rtb rtbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, wtb.v0(i, rtbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            uub.s(this.G.getIconView(), i, rtbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(ol.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(of6.M0(2131754800, null));
        this.G.setDelegate(new ds4(this));
        r7 r7Var2 = this.G;
        qua quaVar = new qua();
        this.H = quaVar;
        r7Var2.setIcon(quaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), rtbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ba2(this, (byte) 29));
        p7 A = this.G.A(0, 2131232381, of6.M0(2131744909, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, 2131232380, of6.M0(2131744910, null));
        p7VarArr[2] = this.G.A(2, 2131232379, of6.M0(2131744911, null));
        p7VarArr[3] = this.G.A(3, 2131232378, of6.M0(2131744913, null));
        p7VarArr[4] = this.G.A(4, 2131232383, of6.M0(2131744907, null));
        p7VarArr[5] = this.G.A(5, 2131232382, of6.M0(2131744908, null));
        if (ol.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(ol.M(8.0f));
        addView(this.G, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new ig3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new lt(this, (byte) 4));
        q(false);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = this.U;
        if ((i == 3 || i == 1) && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(hh6 hh6Var) {
        if (hh6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(hh6Var.h.K1);
                ug6 ug6Var = new ug6(2);
                ug6Var.G0(hh6Var.h);
                ug6Var.M0 = new h12(hh6Var, s87.B0(hh6Var.h.k), (byte) 6);
                launchActivity.t0(ug6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        gea geaVar = this.L0;
        if (geaVar != null) {
            geaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            as7[] as7VarArr = this.K0;
            as7 as7Var = as7VarArr[i];
            if (as7Var != null) {
                as7Var.a();
                as7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        gf1 gf1Var = this.O;
        if (gf1Var != null && gf1Var.g >= 1.0f) {
            this.O0 = false;
            ol.e3(new gs4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        le2 le2Var;
        int i;
        TLRPC.User user;
        int h;
        int i2;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        fd0 fd0Var = this.b0.a;
        if (fd0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            l02 l02Var = this.n;
            if (i3 == 4) {
                if (l02Var != null) {
                    le2Var = l02Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    le2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                le2Var = VoIPService.getSharedInstance().groupCall;
                if (l02Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                le2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (le2Var != null) {
                ArrayList arrayList = le2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    gd0 gd0Var = this.b0;
                    if (i6 < size) {
                        gd0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        gd0Var.b(i6, i, null);
                    }
                }
            } else if (user != null) {
                this.b0.b(0, i, user);
                for (int i7 = 1; i7 < 3; i7++) {
                    this.b0.b(i7, i, null);
                }
            } else {
                for (int i8 = 0; i8 < 3; i8++) {
                    this.b0.b(i8, i, null);
                }
            }
            this.b0.a(z);
            if (this.U == 4 && le2Var != null) {
                if (!le2Var.b.rtmp_stream) {
                    i5 = Math.min(3, le2Var.e.size());
                }
                if (i5 == 0) {
                    h = 10;
                } else {
                    h = cq1.h(i5, 1, 24, 52);
                }
                int i9 = h + 3;
                ks4 ks4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) ks4Var.getLayoutParams()).leftMargin;
                    if (ol.M(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - ol.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        j63 j63Var = j63.f;
                        duration.setInterpolator(j63Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(j63Var);
                    }
                } else {
                    ks4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                ks4 ks4Var2 = this.d;
                float f2 = i9;
                int i11 = 36;
                if (le2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                ks4Var2.setLayoutParams(sye.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                ks4 ks4Var3 = this.e;
                if (le2Var.k()) {
                    i11 = 90;
                }
                ks4Var3.setLayoutParams(sye.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        fd0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            gea geaVar = new gea(ds7.e(), this);
            geaVar.b(ds7.G4);
            geaVar.b(ds7.I4);
            this.L0 = geaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                gea geaVar2 = new gea(ds7.f(i2), this);
                geaVar2.b(ds7.f2);
                geaVar2.b(ds7.g2);
                geaVar2.b(ds7.h2);
                geaVar2.b(ds7.v2);
                geaVar2.b(ds7.B2);
                geaVar2.b(ds7.v1);
                geaVar2.b(ds7.F2);
                geaVar2.b(ds7.e2);
                this.K0[i2] = geaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            gea geaVar3 = new gea(ds7.e(), this);
            geaVar3.b(ds7.M4);
            geaVar3.b(ds7.u2);
            geaVar3.b(ds7.C2);
            geaVar3.b(ds7.R4);
            geaVar3.b(ds7.Q4);
            geaVar3.b(ds7.E2);
            this.L0 = geaVar3;
            if (wd6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !le5.d()) {
                a(true);
            } else {
                l02 l02Var = this.n;
                if (l02Var != null && this.h.getSendMessagesHelper().A(l02Var.a()) != null && !j()) {
                    c(true);
                } else if (l02Var != null && l02Var.getGroupCall() != null && l02Var.getGroupCall().A() && !le5.d() && !j()) {
                    a(true);
                } else {
                    a(true);
                    g(true);
                    q(false);
                }
            }
        }
        int i3 = this.U;
        if (i3 != 3 && i3 != 1) {
            if (i3 == 4 && !this.l0) {
                this.l0 = true;
                this.m0.run();
            }
        } else {
            ArrayList arrayList = wtb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            cc1 cc1Var = this.a;
            if (!cc1Var.u) {
                cc1Var.u = true;
                cc1Var.t = SystemClock.elapsedRealtime();
                yi2.d().a(60, cc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                z = true;
            } else {
                z = false;
            }
            if (this.P != z && this.y != null) {
                this.P = z;
                k79 k79Var = this.E;
                if (!z) {
                    i = 29;
                }
                k79Var.L(i);
                k79 k79Var2 = this.E;
                k79Var2.J(k79Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(ol.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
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
        boolean z2 = this.P;
        cc1 cc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            k79 k79Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            k79Var.L(i);
            k79 k79Var2 = this.E;
            k79Var2.J(k79Var2.f - 1, false, true);
            this.y.invalidate();
            wtb.E0().c(this.T);
            cc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            wtb.E0().a(0.0f);
            cc1Var.f(0.0f);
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
        if (this.l0) {
            ol.r(this.m0);
            this.l0 = false;
        }
        this.T = false;
        this.u0.e();
        this.S = 0.0f;
        m();
        if (!this.o0) {
            for (int i = 0; i < 4; i++) {
                GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(0L, this);
            }
        }
        int i2 = this.U;
        if (i2 == 3 || i2 == 1) {
            q E0 = wtb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            cc1 cc1Var = this.a;
            if (cc1Var.u) {
                cc1Var.u = false;
                yi2.d().g(cc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, ol.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.h(new ns4(this.s, groupCallMessage), true);
                }
            }
        }
    }

    @Override
    public final void onPopGroupCallMessage() {
        int i = this.V0;
        if (i > 0) {
            int i2 = i - 1;
            this.V0 = i2;
            if (i2 == 0) {
                this.U0.h(null, true);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        le2 le2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(of6.M0(2131743030, null), false);
                } else if (sharedInstance.isConference() && (le2Var = sharedInstance.groupCall) != null) {
                    if (le2Var.e.size() <= 1) {
                        this.d.b(of6.M0(2131751780, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(uh3.r(sharedInstance.getAccount(), uh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(of6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    l02 l02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (l02Var != null && l02Var.f() != null && l02Var.f().id == sharedInstance.getChat().id) {
                            TLRPC.Chat f = l02Var.f();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(of6.M0(2131743086, null), false);
                                return;
                            }
                            boolean W = ne2.W(f);
                            ks4 ks4Var = this.d;
                            if (W) {
                                ks4Var.b(of6.M0(2131743086, null), false);
                            } else {
                                ks4Var.b(of6.M0(2131742945, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (l02Var != null && l02Var.i() != null && l02Var.i().id == user.id) {
                            this.d.setText(of6.M0(2131745760, null));
                        } else {
                            this.d.setText(ix2.m(0, user.first_name, user.last_name));
                        }
                    }
                }
            }
        }
    }

    public final void q(boolean z) {
        if (this.H == null) {
            return;
        }
        float z2 = MediaController.y().z(this.W);
        this.H.b(z, z2);
        updateColors();
        boolean z3 = this.A0;
        int i = 0;
        this.A0 = false;
        while (true) {
            p7[] p7VarArr = this.J;
            if (i < p7VarArr.length) {
                rtb rtbVar = this.q0;
                if (!z3 && Math.abs(z2 - W0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = wtb.Hi;
                    p7Var.a(wtb.v0(i2, rtbVar), wtb.v0(i2, rtbVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = wtb.E8;
                    p7Var2.a(wtb.v0(i3, rtbVar), wtb.v0(i3, rtbVar));
                }
                i++;
            } else {
                this.I.e(z, z2);
                return;
            }
        }
    }

    public final void r(int i) {
        boolean z;
        ks4 ks4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        ks4 ks4Var2;
        TextView nextTextView2;
        ks4 ks4Var3;
        int i5;
        TextView nextTextView3;
        ks4 ks4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            cc1 cc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = wtb.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (cc1Var.u) {
                    cc1Var.u = false;
                    yi2.d().g(cc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                gg9 gg9Var = this.U0;
                if (gg9Var != null) {
                    gg9Var.h(null, true);
                }
            }
            this.U = i;
            js4 js4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            js4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            gd0 gd0Var = this.b0;
            if (gd0Var != null) {
                gd0Var.setStyle(this.U);
                this.b0.setLayoutParams(sye.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(sye.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != ol.N(getStyleHeight())) {
                setTopPadding(ol.N(getStyleHeight()));
            }
            rtb rtbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.v0(wtb.el, rtbVar), wtb.v0(wtb.fl, rtbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(wtb.A7));
                while (true) {
                    ks4 ks4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = ks4Var5.getTextView();
                        } else {
                            nextTextView5 = ks4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            uub.X(nextTextView5, wtb.A7, rtbVar);
                            nextTextView5.setTypeface(ol.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        ks4Var5.setLayoutParams(sye.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(wtb.v7));
                int i8 = 0;
                while (true) {
                    ks4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = ks4Var4.getTextView();
                    } else {
                        nextTextView4 = ks4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        uub.X(nextTextView4, wtb.u7, rtbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                ks4Var4.setTag(Integer.valueOf(wtb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(of6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(wtb.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(wtb.v7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        ks4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = ks4Var3.getTextView();
                        } else {
                            nextTextView3 = ks4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            uub.X(nextTextView3, wtb.t7, rtbVar);
                            nextTextView3.setTypeface(ol.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    ks4Var3.setTag(Integer.valueOf(wtb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    l02 l02Var = this.n;
                    if (l02Var == null || l02Var.getGroupCall() == null || l02Var.getGroupCall().b == null || !l02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    gd0 gd0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    gd0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-ol.M(36.0f));
                        this.e.setTranslationX(-ol.M(36.0f));
                    }
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    r7 r7Var2 = this.G;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                        this.G.setTag(null);
                    }
                } else if (i == 1 || i == 3) {
                    this.w.setBackground(null);
                    p();
                    boolean hasRtmpStream = VoIPService.hasRtmpStream();
                    gd0 gd0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    gd0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    ms4 ms4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    ms4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    k79 k79Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    k79Var.L(i4);
                    k79 k79Var2 = this.E;
                    k79Var2.J(k79Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = wtb.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!cc1Var.u) {
                        cc1Var.u = true;
                        cc1Var.t = SystemClock.elapsedRealtime();
                        yi2.d().a(60, cc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        ks4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = ks4Var2.getTextView();
                        } else {
                            nextTextView2 = ks4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            uub.X(nextTextView2, wtb.A7, rtbVar);
                            nextTextView2.setTypeface(ol.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    ks4Var2.setTag(Integer.valueOf(wtb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(sye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(ol.M(88.0f), 0, ol.M(88.0f) + this.N, 0);
                    r7 r7Var3 = this.G;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(wtb.v7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(0);
                this.b.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                int i11 = 0;
                while (true) {
                    ks4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = ks4Var.getTextView();
                    } else {
                        nextTextView = ks4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        uub.X(nextTextView, wtb.u7, rtbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                ks4Var.setTag(Integer.valueOf(wtb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(sye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(sye.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.G;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(of6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(sye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(of6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(os4 os4Var) {
        this.p0 = os4Var;
    }

    public void setDrawOverlay(boolean z) {
        this.R0 = z;
    }

    public void setLeftMargin(float f) {
        if (this.r == null) {
            this.T0 = f;
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        n79 n79Var = this.x;
        if (n79Var != null) {
            n79Var.setTranslationX(f);
        }
        ks4 ks4Var = this.d;
        if (ks4Var != null) {
            ks4Var.setTranslationX(f);
        }
        ks4 ks4Var2 = this.e;
        if (ks4Var2 != null) {
            ks4Var2.setTranslationX(f);
        }
        gd0 gd0Var = this.b0;
        if (gd0Var != null) {
            gd0Var.setTranslationX(f);
        }
    }

    public void setSpeedHintViewParent(ViewGroup viewGroup) {
        this.C0 = viewGroup;
    }

    public void setSupportsCalls(boolean z) {
        this.a0 = z;
    }

    public void setTopPadding(float f) {
        this.S = f;
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        setTopPadding(this.S);
        if (i == 8) {
            this.P0 = false;
        }
    }

    @Override
    public final void updateColors() {
        int i;
        TextView nextTextView;
        ydc[] ydcVarArr;
        TextView nextTextView2;
        cc1 cc1Var = this.a;
        int i2 = cc1Var.A;
        if (i2 >= 0) {
            cc1Var.E = 1.0f;
            cc1Var.a(cc1.e(i2));
        }
        if (!i(MediaController.y().z(this.W), 1.0f)) {
            i = wtb.Hi;
        } else {
            i = wtb.x7;
        }
        rtb rtbVar = this.q0;
        int v0 = wtb.v0(i, rtbVar);
        qua quaVar = this.H;
        if (quaVar != null) {
            quaVar.a.u(v0);
            Paint paint = quaVar.b;
            if (paint != null) {
                paint.setColor(v0);
            }
        }
        r7 r7Var = this.G;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background != null && background == this.E0) {
                if (v0 != this.J0) {
                    this.J0 = v0;
                    wtb.F1(background, v0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.G;
                eg0 f0 = wtb.f0(436207615 & v0, 1, ol.M(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            }
        }
        if (this.b != null) {
            int v02 = wtb.v0(wtb.w7, rtbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = wtb.v0(wtb.x7, rtbVar);
            if (this.G0 == null || v03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = v03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                ks4 ks4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = ks4Var.getTextView();
                } else {
                    nextTextView2 = ks4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(wtb.v0(wtb.x7, rtbVar));
                }
            }
        }
        ks4 ks4Var2 = this.d;
        if (ks4Var2 != null) {
            Object tag = ks4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    ks4 ks4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = ks4Var3.getTextView();
                    } else {
                        nextTextView = ks4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(wtb.v0(intValue, rtbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (ydcVarArr = (ydc[]) ((Spanned) text).getSpans(0, text.length(), ydc.class)) != null) {
                            for (ydc ydcVar : ydcVarArr) {
                                ydcVar.b = wtb.v0(wtb.t7, rtbVar);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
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

    public FragmentContextView(Context context, rl3 rl3Var, boolean z) {
        this(context, rl3Var, null, z, null);
    }
}
