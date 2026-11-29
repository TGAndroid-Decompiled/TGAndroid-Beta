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
public class FragmentContextView extends FrameLayout implements kp7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tqb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ei5 B0;
    public ViewGroup C0;
    public long D0;
    public q49 E;
    public hg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public ura H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final lp7[] K0;
    public ImageView L;
    public nba L0;
    public ey0 M;
    public float M0;
    public int N;
    public float N0;
    public ff1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public s67 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final pd9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final ec1 a;
    public boolean a0;
    public ImageView b;
    public jd0 b0;
    public xh8 c;
    public Paint c0;
    public vq4 d;
    public LinearGradient d0;
    public vq4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final io j0;
    public v51 k0;
    public boolean l0;
    public final tq4 m0;
    public final j02 n;
    public final int n0;
    public final boolean o0;
    public zq4 p0;
    public final wqb q0;
    public uq4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final e14 t0;
    public final qo u0;
    public final qo v0;
    public View w;
    public boolean w0;
    public t49 x;
    public boolean x0;
    public xq4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wqb wqbVar) {
        super(context);
        this.a = new ec1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new io(false, true, true);
        this.m0 = new tq4(this);
        this.n0 = aec.t0;
        this.s0 = -1;
        this.t0 = new e14(this, (byte) 7);
        this.u0 = new qo((int[]) null);
        this.v0 = new qo(new int[]{op7.C});
        this.K0 = new lp7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new pd9(new oq4(this), r53.h, 450L);
        this.V0 = 0;
        this.q0 = wqbVar;
        this.h = eVar;
        if (eVar instanceof j02) {
            this.n = (j02) eVar;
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
        wqb wqbVar = this.q0;
        if (i == 4) {
            return brb.v0(brb.t7, wqbVar);
        }
        if (i != 1 && i != 3) {
            return brb.v0(brb.u7, wqbVar);
        }
        return brb.v0(brb.A7, wqbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67.Q4(s67Var.k)) {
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
        uq4 uq4Var = new uq4(this, context);
        this.r = uq4Var;
        this.k0 = new v51(uq4Var);
        int i = hm.q.x;
        io ioVar = this.j0;
        ioVar.N = i;
        ioVar.B = 0.4f;
        ioVar.setCallback(uq4Var);
        ioVar.u(-1);
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.o());
        addView(this.r, dve.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, dve.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = brb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wqb wqbVar = this.q0;
        asb.s(imageView2, i2, wqbVar, mode);
        ImageView imageView3 = this.b;
        xh8 xh8Var = new xh8(16);
        this.c = xh8Var;
        imageView3.setImageDrawable(xh8Var);
        this.b.setBackground(brb.f0(brb.v0(i2, wqbVar) & 436207615, 1, hm.L(14.0f)));
        addView(this.b, dve.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                be2 groupCall;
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
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i5 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i5 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i5, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i7 = wb6Var.e;
                                if (i7 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i7).P1().t(wb6Var.c, j2)) != null) {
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
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        return;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j02Var2 != null) {
                                    j3 = j02Var2.a();
                                }
                                if (s67.B0(s67Var.k) == j3) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = s67.B0(s67Var.k);
                                Bundle bundle = new Bundle();
                                if (fh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s67Var.e1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!hf6.f(i9).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i9).J.get(0);
                                            j = gf6Var.a;
                                            i3 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(zq5Var);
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
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                return;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            q49 q49Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (q49Var.K(i4)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var2 = fragmentContextView.E;
                                if (z3) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        asb.B(this.x, brb.K(hm.L(22.0f), brb.v0(i2, wqbVar)), asb.M(i2), wqbVar);
        addView(this.x, dve.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        vq4 vq4Var = new vq4(this, context, context, (byte) 0);
        this.d = vq4Var;
        addView(vq4Var, dve.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        vq4 vq4Var2 = new vq4(this, context, context, (byte) 1);
        this.e = vq4Var2;
        addView(vq4Var2, dve.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        ff1 ff1Var = new ff1();
        this.O = ff1Var;
        ff1Var.g = 1.0f;
        ff1Var.j = false;
        ey0 ey0Var = new ey0((byte) 2, context, this);
        this.M = ey0Var;
        ey0Var.setText(nd6.M0(2131743062, null));
        asb.X(this.M, brb.Ji, wqbVar);
        ey0 ey0Var2 = this.M;
        int L = hm.L(16.0f);
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, wqbVar);
        int i4 = brb.Hi;
        int v02 = brb.v0(i4, wqbVar);
        asb.R(ey0Var2, brb.i0(L, L, L, L, v0, v02, v02), asb.M(i3), asb.M(i4), wqbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(hm.o());
        this.M.setGravity(17);
        this.M.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        addView(this.M, dve.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                be2 groupCall;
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
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i5 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i5 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i5, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i7 = wb6Var.e;
                                if (i7 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i7).P1().t(wb6Var.c, j2)) != null) {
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
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        return;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j02Var2 != null) {
                                    j3 = j02Var2.a();
                                }
                                if (s67.B0(s67Var.k) == j3) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = s67.B0(s67Var.k);
                                Bundle bundle = new Bundle();
                                if (fh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s67Var.e1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!hf6.f(i9).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i9).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(zq5Var);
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
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                return;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            q49 q49Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (q49Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var2 = fragmentContextView.E;
                                if (z3) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        imageView5.setImageResource(2131232262);
        ImageView imageView6 = this.L;
        int i5 = brb.x7;
        asb.s(imageView6, i5, wqbVar, mode);
        this.K.addView(this.L, dve.e(20, 20, 17));
        this.K.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.K.setContentDescription(nd6.M0(2131743472, null));
        this.K.setOnClickListener(new x10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        jd0 jd0Var = new jd0(context, false);
        this.b0 = jd0Var;
        jd0Var.setAvatarsTextSize(hm.L(21.0f));
        this.b0.setDelegate(new rq4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, dve.e(108, 36, 51));
        this.E = new q49(2131624328, hm.L(16.0f), hm.L(20.0f), true, null);
        xq4 xq4Var = new xq4(this, context);
        this.y = xq4Var;
        asb.s(xq4Var, brb.A7, wqbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                be2 groupCall;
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
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i52 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i52 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i52, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i7 = wb6Var.e;
                                if (i7 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i7).P1().t(wb6Var.c, j2)) != null) {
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
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        return;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j02Var2 != null) {
                                    j3 = j02Var2.a();
                                }
                                if (s67.B0(s67Var.k) == j3) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = s67.B0(s67Var.k);
                                Bundle bundle = new Bundle();
                                if (fh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s67Var.e1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!hf6.f(i9).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i9).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(zq5Var);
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
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                return;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            q49 q49Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (q49Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var2 = fragmentContextView.E;
                                if (z3) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        imageView7.setImageResource(2131231988);
        asb.s(this.F, i5, wqbVar, mode);
        this.F.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                be2 groupCall;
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
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i52 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i52 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i52, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i7 = wb6Var.e;
                                if (i7 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i7).P1().t(wb6Var.c, j2)) != null) {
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
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        return;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j02Var2 != null) {
                                    j3 = j02Var2.a();
                                }
                                if (s67.B0(s67Var.k) == j3) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = s67.B0(s67Var.k);
                                Bundle bundle = new Bundle();
                                if (fh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s67Var.e1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!hf6.f(i9).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i9).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(zq5Var);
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
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                return;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            q49 q49Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (q49Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var2 = fragmentContextView.E;
                                if (z3) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        addView(b6Var, dve.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                be2 groupCall;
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
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i52 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i52 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i52, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i7 = wb6Var.e;
                                if (i7 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i7).P1().t(wb6Var.c, j2)) != null) {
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
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        return;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (j02Var2 != null) {
                                    j3 = j02Var2.a();
                                }
                                if (s67.B0(s67Var.k) == j3) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = s67.B0(s67Var.k);
                                Bundle bundle = new Bundle();
                                if (fh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", s67Var.e1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!hf6.f(i9).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i9).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(zq5Var);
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
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                return;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            q49 q49Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (q49Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var2 = fragmentContextView.E;
                                if (z3) {
                                    q49Var2.H(0);
                                } else {
                                    q49Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        j02 j02Var = this.n;
        if (j02Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                aaa A = eVar.getSendMessagesHelper().A(j02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || j02Var.n() || ((visibleDialog instanceof zq5) && !((zq5) visibleDialog).J)) && A != null) {
                    A = null;
                }
                qo qoVar = this.u0;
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
                        qoVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(r53.f);
                        this.f.addListener(new sq4(this, (byte) 3));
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
                        setTopPadding(hm.M(getStyleHeight()));
                        zq4 zq4Var = this.p0;
                        if (zq4Var != null) {
                            ((bia) zq4Var).b(true);
                            ((bia) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            qoVar.d();
                            this.f = new AnimatorSet();
                            zq4 zq4Var2 = this.p0;
                            if (zq4Var2 != null) {
                                ((bia) zq4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new sq4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(hm.S2(nd6.a0("ImportUploading", null, 2131748944, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof bl3;
        if (z2) {
            if (hf6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = hf6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        e14 e14Var = this.t0;
        if (!i) {
            this.s0 = -1;
            hm.r(e14Var);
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
            this.f.addListener(new sq4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new iha(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(hm.M(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new sq4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = nd6.M0(2131748562, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(hf6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                gf6 gf6Var = (gf6) arrayList.get(0);
                long B0 = s67.B0(gf6Var.h.k);
                boolean D = fh3.D(B0);
                s67 s67Var = gf6Var.h;
                if (D) {
                    G = nec.k(ye7.t1(s67Var.K1).Y1(Long.valueOf(B0)), true);
                    M0 = nd6.M0(2131753926, null);
                } else {
                    TLRPC.Chat N0 = ye7.t1(s67Var.K1).N0(Long.valueOf(-B0));
                    if (N0 != null) {
                        G = N0.title;
                    } else {
                        G = "";
                    }
                    M0 = nd6.M0(2131753925, null);
                }
            } else {
                G = nd6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = nd6.M0(2131753924, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                vq4 vq4Var = this.d;
                if (i3 == 0) {
                    nextTextView = vq4Var.getTextView();
                } else {
                    nextTextView = vq4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        e14Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == op7.G4) {
            d(false);
        } else if (i == op7.F2) {
            e(false);
        } else {
            int i4 = op7.I4;
            j02 j02Var = this.n;
            if (i == i4) {
                if (j02Var != null) {
                    if (j02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != op7.h2 && i != op7.g2 && i != op7.f2 && i != op7.C2) {
                int i5 = op7.u2;
                if (i != i5 && i != op7.v2 && i != op7.E2) {
                    if (i == op7.B2) {
                        b();
                        if (this.T && this.U == 4) {
                            be2 groupCall = j02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(nd6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    vq4 vq4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743155;
                                        } else {
                                            i3 = 2131748336;
                                        }
                                        vq4Var.b(nd6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        vq4Var.b(nd6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == op7.v1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == op7.M4) {
                        q(true);
                        return;
                    } else {
                        int i8 = op7.Q4;
                        ec1 ec1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                brb.E0().a(Math.max(this.M0, this.N0));
                                ec1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == op7.R4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                brb.E0().a(Math.max(this.M0, this.N0));
                                ec1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == op7.e2 && this.U == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, sharedInstance.getChat())) {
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
        wb6 wb6Var = wb6.N;
        qo qoVar = this.u0;
        int i = 0;
        if (wb6Var != null) {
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
                qoVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r53.f);
                this.f.addListener(new sq4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(r53.f);
                        this.f.addListener(new sq4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(hm.M(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(hm.M(getStyleHeight()));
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
                    qoVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r53.f);
                    this.f.addListener(new sq4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        wb6 wb6Var2 = wb6.N;
        if (wb6Var2 != null && this.U == 6) {
            vq4 vq4Var = this.d;
            TLRPC.GroupCall groupCall = wb6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            vq4Var.setText(nd6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        j02 j02Var = this.n;
        if (j02Var != null && this.d != null) {
            b();
            long a = j02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) hf6.f(currentAccount).c.f(a);
            if (!this.r0) {
                hf6 f = hf6.f(currentAccount);
                zj6 zj6Var = f.H;
                if (zj6Var.h(a) < 0) {
                    zj6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().k1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ew2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = aec.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long B1 = s67.B1(message.from_id);
                        if (user == null && B1 != e) {
                            user = ye7.t1(currentAccount).Y1(Long.valueOf(B1));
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
                String M0 = nd6.M0(2131748562, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (hf6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = nec.k(user, true);
                                String a0 = nd6.a0("SharingYouAndOtherName", null, 2131745064, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = nd6.M0(2131752117, null);
                                int i5 = i;
                                String G = nd6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = nd6.M0(2131752117, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = nec.k(user, true);
                            String G2 = nd6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = nec.k(user, true);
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
                        vq4 vq4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = vq4Var.getTextView();
                        } else {
                            nextTextView = vq4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        j02 j02Var;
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
        s67 s67Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        qo qoVar = this.u0;
        if (s67Var != null && s67Var.e1() != 0 && !s67.K4(s67Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(hm.M(getStyleHeight()));
                zq4 zq4Var = this.p0;
                if (zq4Var != null) {
                    ((bia) zq4Var).b(true);
                    ((bia) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    qoVar.d();
                    this.f = new AnimatorSet();
                    zq4 zq4Var2 = this.p0;
                    if (zq4Var2 != null) {
                        ((bia) zq4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new sq4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean G = MediaController.z().G();
            xh8 xh8Var = this.c;
            if (G) {
                xh8Var.a(false, !z2);
                this.b.setContentDescription(nd6.M0(2131754925, null));
            } else {
                xh8Var.a(true, !z2);
                this.b.setContentDescription(nd6.M0(2131754926, null));
            }
            if (this.R == s67Var && i2 == 0) {
                return;
            }
            this.R = s67Var;
            if (!s67.Q4(s67Var.k) && !this.R.g4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (s67Var.L0() > 600.0d ? 1 : (s67Var.L0() == 600.0d ? 0 : -1));
                    r7 r7Var = this.G;
                    if (i3 >= 0) {
                        r7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, hm.L(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        r7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(te4.p(s67Var.w1(true), " - ", s67Var.y1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    vq4 vq4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = vq4Var.getTextView();
                    } else {
                        nextTextView2 = vq4Var.getNextTextView();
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
                this.d.setPadding(0, 0, hm.L(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(te4.p(s67Var.w1(true), " ", s67Var.y1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    vq4 vq4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = vq4Var2.getTextView();
                    } else {
                        nextTextView = vq4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), 0, s67Var.w1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !mc5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (j02Var = this.n) != null && !mc5.d()) {
            be2 groupCall = j02Var.getGroupCall();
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
            qoVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            zq4 zq4Var3 = this.p0;
            if (zq4Var3 != null) {
                ((bia) zq4Var3).b(true);
            }
            this.f.addListener(new sq4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public ec1 getCapsuleBlobDrawable() {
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
        int i = brb.j5;
        wqb wqbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, brb.v0(i, wqbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            asb.s(this.G.getIconView(), i, wqbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(hm.L(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(nd6.M0(2131754800, null));
        this.G.setDelegate(new oq4(this));
        r7 r7Var2 = this.G;
        ura uraVar = new ura();
        this.H = uraVar;
        r7Var2.setIcon(uraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wqbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new q92(this, (byte) 29));
        p7 A = this.G.A(0, 2131232379, nd6.M0(2131744891, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, 2131232378, nd6.M0(2131744892, null));
        p7VarArr[2] = this.G.A(2, 2131232377, nd6.M0(2131744893, null));
        p7VarArr[3] = this.G.A(3, 2131232376, nd6.M0(2131744895, null));
        p7VarArr[4] = this.G.A(4, 2131232381, nd6.M0(2131744889, null));
        p7VarArr[5] = this.G.A(5, 2131232380, nd6.M0(2131744890, null));
        if (hm.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(hm.L(8.0f));
        addView(this.G, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new sf3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new zt(this, (byte) 4));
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

    public final void k(gf6 gf6Var) {
        if (gf6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(gf6Var.h.K1);
                te6 te6Var = new te6(2);
                te6Var.G0(gf6Var.h);
                te6Var.M0 = new h12(gf6Var, s67.B0(gf6Var.h.k), (byte) 6);
                launchActivity.t0(te6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        nba nbaVar = this.L0;
        if (nbaVar != null) {
            nbaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            lp7[] lp7VarArr = this.K0;
            lp7 lp7Var = lp7VarArr[i];
            if (lp7Var != null) {
                lp7Var.a();
                lp7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        ff1 ff1Var = this.O;
        if (ff1Var != null && ff1Var.g >= 1.0f) {
            this.O0 = false;
            hm.d3(new rq4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        be2 be2Var;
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
        id0 id0Var = this.b0.a;
        if (id0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            j02 j02Var = this.n;
            if (i3 == 4) {
                if (j02Var != null) {
                    be2Var = j02Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    be2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                be2Var = VoIPService.getSharedInstance().groupCall;
                if (j02Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                be2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (be2Var != null) {
                ArrayList arrayList = be2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    jd0 jd0Var = this.b0;
                    if (i6 < size) {
                        jd0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        jd0Var.b(i6, i, null);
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
            if (this.U == 4 && be2Var != null) {
                if (!be2Var.b.rtmp_stream) {
                    i5 = Math.min(3, be2Var.e.size());
                }
                if (i5 == 0) {
                    h = 10;
                } else {
                    h = bq1.h(i5, 1, 24, 52);
                }
                int i9 = h + 3;
                vq4 vq4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) vq4Var.getLayoutParams()).leftMargin;
                    if (hm.L(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - hm.L(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        r53 r53Var = r53.f;
                        duration.setInterpolator(r53Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(r53Var);
                    }
                } else {
                    vq4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                vq4 vq4Var2 = this.d;
                float f2 = i9;
                int i11 = 36;
                if (be2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                vq4Var2.setLayoutParams(dve.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                vq4 vq4Var3 = this.e;
                if (be2Var.k()) {
                    i11 = 90;
                }
                vq4Var3.setLayoutParams(dve.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        id0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            nba nbaVar = new nba(op7.e(), this);
            nbaVar.b(op7.G4);
            nbaVar.b(op7.I4);
            this.L0 = nbaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                nba nbaVar2 = new nba(op7.f(i2), this);
                nbaVar2.b(op7.f2);
                nbaVar2.b(op7.g2);
                nbaVar2.b(op7.h2);
                nbaVar2.b(op7.v2);
                nbaVar2.b(op7.B2);
                nbaVar2.b(op7.v1);
                nbaVar2.b(op7.F2);
                nbaVar2.b(op7.e2);
                this.K0[i2] = nbaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            nba nbaVar3 = new nba(op7.e(), this);
            nbaVar3.b(op7.M4);
            nbaVar3.b(op7.u2);
            nbaVar3.b(op7.C2);
            nbaVar3.b(op7.R4);
            nbaVar3.b(op7.Q4);
            nbaVar3.b(op7.E2);
            this.L0 = nbaVar3;
            if (wb6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !mc5.d()) {
                a(true);
            } else {
                j02 j02Var = this.n;
                if (j02Var != null && this.h.getSendMessagesHelper().A(j02Var.a()) != null && !j()) {
                    c(true);
                } else if (j02Var != null && j02Var.getGroupCall() != null && j02Var.getGroupCall().A() && !mc5.d() && !j()) {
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
            ArrayList arrayList = brb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ec1 ec1Var = this.a;
            if (!ec1Var.u) {
                ec1Var.u = true;
                ec1Var.t = SystemClock.elapsedRealtime();
                qi2.d().a(60, ec1Var.F);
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
                q49 q49Var = this.E;
                if (!z) {
                    i = 29;
                }
                q49Var.K(i);
                q49 q49Var2 = this.E;
                q49Var2.I(q49Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(hm.M(getStyleHeight()));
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
        ec1 ec1Var = this.a;
        if (z2 != z) {
            this.P = z;
            q49 q49Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            q49Var.K(i);
            q49 q49Var2 = this.E;
            q49Var2.I(q49Var2.f - 1, false, true);
            this.y.invalidate();
            brb.E0().c(this.T);
            ec1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            brb.E0().a(0.0f);
            ec1Var.f(0.0f);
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
            hm.r(this.m0);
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
            q E0 = brb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ec1 ec1Var = this.a;
            if (ec1Var.u) {
                ec1Var.u = false;
                qi2.d().g(ec1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, hm.M(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.h(new yq4(this.s, groupCallMessage), true);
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
        be2 be2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(nd6.M0(2131743012, null), false);
                } else if (sharedInstance.isConference() && (be2Var = sharedInstance.groupCall) != null) {
                    if (be2Var.e.size() <= 1) {
                        this.d.b(nd6.M0(2131751756, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fh3.r(sharedInstance.getAccount(), fh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(nd6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    j02 j02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (j02Var != null && j02Var.e() != null && j02Var.e().id == sharedInstance.getChat().id) {
                            TLRPC.Chat e = j02Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(nd6.M0(2131743068, null), false);
                                return;
                            }
                            boolean W = de2.W(e);
                            vq4 vq4Var = this.d;
                            if (W) {
                                vq4Var.b(nd6.M0(2131743068, null), false);
                            } else {
                                vq4Var.b(nd6.M0(2131742927, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (j02Var != null && j02Var.i() != null && j02Var.i().id == user.id) {
                            this.d.setText(nd6.M0(2131745741, null));
                        } else {
                            this.d.setText(rw2.m(0, user.first_name, user.last_name));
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
        float A = MediaController.z().A(this.W);
        this.H.b(z, A);
        updateColors();
        boolean z2 = this.A0;
        int i = 0;
        this.A0 = false;
        while (true) {
            p7[] p7VarArr = this.J;
            if (i < p7VarArr.length) {
                wqb wqbVar = this.q0;
                if (!z2 && Math.abs(A - W0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = brb.Hi;
                    p7Var.a(brb.v0(i2, wqbVar), brb.v0(i2, wqbVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = brb.E8;
                    p7Var2.a(brb.v0(i3, wqbVar), brb.v0(i3, wqbVar));
                }
                i++;
            } else {
                this.I.e(z, A);
                return;
            }
        }
    }

    public final void r(int i) {
        boolean z;
        vq4 vq4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        vq4 vq4Var2;
        TextView nextTextView2;
        vq4 vq4Var3;
        int i5;
        TextView nextTextView3;
        vq4 vq4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            ec1 ec1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = brb.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (ec1Var.u) {
                    ec1Var.u = false;
                    qi2.d().g(ec1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                pd9 pd9Var = this.U0;
                if (pd9Var != null) {
                    pd9Var.h(null, true);
                }
            }
            this.U = i;
            uq4 uq4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            uq4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            jd0 jd0Var = this.b0;
            if (jd0Var != null) {
                jd0Var.setStyle(this.U);
                this.b0.setLayoutParams(dve.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(dve.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != hm.M(getStyleHeight())) {
                setTopPadding(hm.M(getStyleHeight()));
            }
            wqb wqbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(brb.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.v0(brb.el, wqbVar), brb.v0(brb.fl, wqbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(brb.A7));
                while (true) {
                    vq4 vq4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = vq4Var5.getTextView();
                        } else {
                            nextTextView5 = vq4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            asb.X(nextTextView5, brb.A7, wqbVar);
                            nextTextView5.setTypeface(hm.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        vq4Var5.setLayoutParams(dve.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(brb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(brb.v7));
                int i8 = 0;
                while (true) {
                    vq4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = vq4Var4.getTextView();
                    } else {
                        nextTextView4 = vq4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        asb.X(nextTextView4, brb.u7, wqbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                vq4Var4.setTag(Integer.valueOf(brb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(nd6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(brb.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(brb.v7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        vq4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = vq4Var3.getTextView();
                        } else {
                            nextTextView3 = vq4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            asb.X(nextTextView3, brb.t7, wqbVar);
                            nextTextView3.setTypeface(hm.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    vq4Var3.setTag(Integer.valueOf(brb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    j02 j02Var = this.n;
                    if (j02Var == null || j02Var.getGroupCall() == null || j02Var.getGroupCall().b == null || !j02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    jd0 jd0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    jd0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-hm.L(36.0f));
                        this.e.setTranslationX(-hm.L(36.0f));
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
                    jd0 jd0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    jd0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    xq4 xq4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    xq4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    q49 q49Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    q49Var.K(i4);
                    q49 q49Var2 = this.E;
                    q49Var2.I(q49Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = brb.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!ec1Var.u) {
                        ec1Var.u = true;
                        ec1Var.t = SystemClock.elapsedRealtime();
                        qi2.d().a(60, ec1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        vq4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = vq4Var2.getTextView();
                        } else {
                            nextTextView2 = vq4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            asb.X(nextTextView2, brb.A7, wqbVar);
                            nextTextView2.setTypeface(hm.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    vq4Var2.setTag(Integer.valueOf(brb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(dve.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(hm.L(88.0f), 0, hm.L(88.0f) + this.N, 0);
                    r7 r7Var3 = this.G;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(brb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(brb.v7));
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
                    vq4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = vq4Var.getTextView();
                    } else {
                        nextTextView = vq4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        asb.X(nextTextView, brb.u7, wqbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                vq4Var.setTag(Integer.valueOf(brb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(dve.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(dve.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.G;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(nd6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(dve.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(nd6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(zq4 zq4Var) {
        this.p0 = zq4Var;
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
        t49 t49Var = this.x;
        if (t49Var != null) {
            t49Var.setTranslationX(f);
        }
        vq4 vq4Var = this.d;
        if (vq4Var != null) {
            vq4Var.setTranslationX(f);
        }
        vq4 vq4Var2 = this.e;
        if (vq4Var2 != null) {
            vq4Var2.setTranslationX(f);
        }
        jd0 jd0Var = this.b0;
        if (jd0Var != null) {
            jd0Var.setTranslationX(f);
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
        bbc[] bbcVarArr;
        TextView nextTextView2;
        ec1 ec1Var = this.a;
        int i2 = ec1Var.A;
        if (i2 >= 0) {
            ec1Var.E = 1.0f;
            ec1Var.a(ec1.e(i2));
        }
        if (!i(MediaController.z().A(this.W), 1.0f)) {
            i = brb.Hi;
        } else {
            i = brb.x7;
        }
        wqb wqbVar = this.q0;
        int v0 = brb.v0(i, wqbVar);
        ura uraVar = this.H;
        if (uraVar != null) {
            uraVar.a.u(v0);
            Paint paint = uraVar.b;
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
                    brb.F1(background, v0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.G;
                hg0 f0 = brb.f0(436207615 & v0, 1, hm.L(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            }
        }
        if (this.b != null) {
            int v02 = brb.v0(brb.w7, wqbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = brb.v0(brb.x7, wqbVar);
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
                vq4 vq4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = vq4Var.getTextView();
                } else {
                    nextTextView2 = vq4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(brb.v0(brb.x7, wqbVar));
                }
            }
        }
        vq4 vq4Var2 = this.d;
        if (vq4Var2 != null) {
            Object tag = vq4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    vq4 vq4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = vq4Var3.getTextView();
                    } else {
                        nextTextView = vq4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(brb.v0(intValue, wqbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (bbcVarArr = (bbc[]) ((Spanned) text).getSpans(0, text.length(), bbc.class)) != null) {
                            for (bbc bbcVar : bbcVarArr) {
                                bbcVar.b = brb.v0(brb.t7, wqbVar);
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

    public FragmentContextView(Context context, bl3 bl3Var, boolean z) {
        this(context, bl3Var, null, z, null);
    }
}
