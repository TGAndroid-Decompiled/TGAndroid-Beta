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
public class FragmentContextView extends FrameLayout implements kr7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, xsb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public kj5 B0;
    public ViewGroup C0;
    public long D0;
    public t69 E;
    public rf0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public yta H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final lr7[] K0;
    public ImageView L;
    public sda L0;
    public qx0 M;
    public float M0;
    public int N;
    public float N0;
    public te1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public z77 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final rf9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final qb1 a;
    public boolean a0;
    public ImageView b;
    public tc0 b0;
    public ck8 c;
    public Paint c0;
    public rr4 d;
    public LinearGradient d0;
    public rr4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final gn j0;
    public h51 k0;
    public boolean l0;
    public final pr4 m0;
    public final yz1 n;
    public final int n0;
    public final boolean o0;
    public vr4 p0;
    public final atb q0;
    public qr4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final lv3 t0;
    public final on u0;
    public final on v0;
    public View w;
    public boolean w0;
    public w69 x;
    public boolean x0;
    public tr4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, atb atbVar) {
        super(context);
        this.a = new qb1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new gn(false, true, true);
        this.m0 = new pr4(this);
        this.n0 = dgc.t0;
        this.s0 = -1;
        this.t0 = new lv3(this, (byte) 9);
        this.u0 = new on((int[]) null);
        this.v0 = new on(new int[]{or7.C});
        this.K0 = new lr7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new rf9(new kr4(this), q53.h, 450L);
        this.V0 = 0;
        this.q0 = atbVar;
        this.h = eVar;
        if (eVar instanceof yz1) {
            this.n = (yz1) eVar;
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
        atb atbVar = this.q0;
        if (i == 4) {
            return etb.v0(etb.t7, atbVar);
        }
        if (i != 1 && i != 3) {
            return etb.v0(etb.u7, atbVar);
        }
        return etb.v0(etb.A7, atbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && z77.Q4(z77Var.k)) {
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
        qr4 qr4Var = new qr4(this, context);
        this.r = qr4Var;
        this.k0 = new h51(qr4Var);
        int i = gl.q.x;
        gn gnVar = this.j0;
        gnVar.N = i;
        gnVar.B = 0.4f;
        gnVar.setCallback(qr4Var);
        gnVar.u(-1);
        gnVar.w(gl.M(14.0f));
        gnVar.x(gl.o());
        addView(this.r, vxe.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, vxe.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = etb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        atb atbVar = this.q0;
        cub.s(imageView2, i2, atbVar, mode);
        ImageView imageView3 = this.b;
        ck8 ck8Var = new ck8(16);
        this.c = ck8Var;
        imageView3.setImageDrawable(ck8Var);
        this.b.setBackground(etb.f0(etb.v0(i2, atbVar) & 436207615, 1, gl.M(14.0f)));
        addView(this.b, vxe.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                yd2 groupCall;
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
                        yz1 yz1Var = fragmentContextView.n;
                        atb atbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, eVar.getParentActivity());
                            String M0 = ue6.M0(2131744482, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (eVar instanceof yk3) {
                                hdVar.U = ue6.M0(2131744484, null);
                            } else {
                                TLRPC.Chat f = yz1Var.f();
                                TLRPC.User i5 = yz1Var.i();
                                if (f != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToGroupText", null, 2131744483, f.title));
                                } else if (i5 != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToUserText", null, 2131744481, rgc.k(i5, true)));
                                } else {
                                    hdVar.U = ue6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ue6.M0(2131744488, null), new kr4(fragmentContextView));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, atbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        yz1 yz1Var2 = fragmentContextView.n;
                        atb atbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            cd6 cd6Var = cd6.N;
                            if (cd6Var != null) {
                                long j2 = cd6Var.b;
                                int i7 = cd6Var.e;
                                if (i7 != dgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = fg7.s1(i7).O1().t(cd6Var.c, j2)) != null) {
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
                            z77 z77Var = MediaController.z().v0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.I3()) {
                                    Activity X = gl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new s20(X, atbVar3).show();
                                        return;
                                    } else if (gl.D1(LaunchActivity.H1)) {
                                        new s20(LaunchActivity.H1, atbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (yz1Var2 != null) {
                                    j3 = yz1Var2.a();
                                }
                                if (z77.B0(z77Var.k) == j3) {
                                    fragmentContextView.n.K(z77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = z77.B0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (bh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (bh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", z77Var.e1());
                                eVar2.presentFragment(new ov1(bundle), eVar2 instanceof ov1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = dgc.t0;
                            if (yz1Var2 != null) {
                                j = yz1Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (og6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!og6.f(i9).J.isEmpty()) {
                                            ng6 ng6Var = (ng6) og6.f(i9).J.get(0);
                                            j = ng6Var.a;
                                            i3 = ng6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(og6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new epa(fragmentContextView.getContext(), new kr4(fragmentContextView), atbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jc5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = yz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gqc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(ov1Var.a()) != null) {
                                ds5 ds5Var = new ds5(fragmentContextView.getContext(), null, ov1Var, atbVar3);
                                ds5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ds5Var);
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
                                yd2 yd2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            t69 t69Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (t69Var.K(i4)) {
                                boolean z3 = fragmentContextView.P;
                                t69 t69Var2 = fragmentContextView.E;
                                if (z3) {
                                    t69Var2.H(0);
                                } else {
                                    t69Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            etb.E0().c(true);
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
        cub.B(this.x, etb.K(gl.M(22.0f), etb.v0(i2, atbVar)), cub.M(i2), atbVar);
        addView(this.x, vxe.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        rr4 rr4Var = new rr4(this, context, context, (byte) 0);
        this.d = rr4Var;
        addView(rr4Var, vxe.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        rr4 rr4Var2 = new rr4(this, context, context, (byte) 1);
        this.e = rr4Var2;
        addView(rr4Var2, vxe.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        te1 te1Var = new te1();
        this.O = te1Var;
        te1Var.g = 1.0f;
        te1Var.j = false;
        qx0 qx0Var = new qx0((byte) 3, context, this);
        this.M = qx0Var;
        qx0Var.setText(ue6.M0(2131743084, null));
        cub.X(this.M, etb.Ji, atbVar);
        qx0 qx0Var2 = this.M;
        int M = gl.M(16.0f);
        int i3 = etb.Fi;
        int v0 = etb.v0(i3, atbVar);
        int i4 = etb.Hi;
        int v02 = etb.v0(i4, atbVar);
        cub.R(qx0Var2, etb.i0(M, M, M, M, v0, v02, v02), cub.M(i3), cub.M(i4), atbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(gl.o());
        this.M.setGravity(17);
        this.M.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(this.M, vxe.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                yd2 groupCall;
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
                        yz1 yz1Var = fragmentContextView.n;
                        atb atbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, eVar.getParentActivity());
                            String M0 = ue6.M0(2131744482, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (eVar instanceof yk3) {
                                hdVar.U = ue6.M0(2131744484, null);
                            } else {
                                TLRPC.Chat f = yz1Var.f();
                                TLRPC.User i5 = yz1Var.i();
                                if (f != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToGroupText", null, 2131744483, f.title));
                                } else if (i5 != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToUserText", null, 2131744481, rgc.k(i5, true)));
                                } else {
                                    hdVar.U = ue6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ue6.M0(2131744488, null), new kr4(fragmentContextView));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, atbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        yz1 yz1Var2 = fragmentContextView.n;
                        atb atbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            cd6 cd6Var = cd6.N;
                            if (cd6Var != null) {
                                long j2 = cd6Var.b;
                                int i7 = cd6Var.e;
                                if (i7 != dgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = fg7.s1(i7).O1().t(cd6Var.c, j2)) != null) {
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
                            z77 z77Var = MediaController.z().v0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.I3()) {
                                    Activity X = gl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new s20(X, atbVar3).show();
                                        return;
                                    } else if (gl.D1(LaunchActivity.H1)) {
                                        new s20(LaunchActivity.H1, atbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (yz1Var2 != null) {
                                    j3 = yz1Var2.a();
                                }
                                if (z77.B0(z77Var.k) == j3) {
                                    fragmentContextView.n.K(z77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = z77.B0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (bh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (bh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", z77Var.e1());
                                eVar2.presentFragment(new ov1(bundle), eVar2 instanceof ov1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = dgc.t0;
                            if (yz1Var2 != null) {
                                j = yz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (og6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!og6.f(i9).J.isEmpty()) {
                                            ng6 ng6Var = (ng6) og6.f(i9).J.get(0);
                                            j = ng6Var.a;
                                            i32 = ng6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(og6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new epa(fragmentContextView.getContext(), new kr4(fragmentContextView), atbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jc5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = yz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gqc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(ov1Var.a()) != null) {
                                ds5 ds5Var = new ds5(fragmentContextView.getContext(), null, ov1Var, atbVar3);
                                ds5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ds5Var);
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
                                yd2 yd2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            t69 t69Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (t69Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                t69 t69Var2 = fragmentContextView.E;
                                if (z3) {
                                    t69Var2.H(0);
                                } else {
                                    t69Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            etb.E0().c(true);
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
        int i5 = etb.x7;
        cub.s(imageView6, i5, atbVar, mode);
        this.K.addView(this.L, vxe.e(20, 20, 17));
        this.K.setBackground(etb.f0(etb.v0(i5, atbVar) & 436207615, 1, gl.M(14.0f)));
        this.K.setContentDescription(ue6.M0(2131743494, null));
        this.K.setOnClickListener(new i10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, vxe.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        tc0 tc0Var = new tc0(context, false);
        this.b0 = tc0Var;
        tc0Var.setAvatarsTextSize(gl.M(21.0f));
        this.b0.setDelegate(new nr4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, vxe.e(108, 36, 51));
        this.E = new t69(2131624330, gl.M(16.0f), gl.M(20.0f), true, null);
        tr4 tr4Var = new tr4(this, context);
        this.y = tr4Var;
        cub.s(tr4Var, etb.A7, atbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(etb.f0(etb.v0(i5, atbVar) & 436207615, 1, gl.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, vxe.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                yd2 groupCall;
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
                        yz1 yz1Var = fragmentContextView.n;
                        atb atbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, eVar.getParentActivity());
                            String M0 = ue6.M0(2131744482, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (eVar instanceof yk3) {
                                hdVar.U = ue6.M0(2131744484, null);
                            } else {
                                TLRPC.Chat f = yz1Var.f();
                                TLRPC.User i52 = yz1Var.i();
                                if (f != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToGroupText", null, 2131744483, f.title));
                                } else if (i52 != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToUserText", null, 2131744481, rgc.k(i52, true)));
                                } else {
                                    hdVar.U = ue6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ue6.M0(2131744488, null), new kr4(fragmentContextView));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, atbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        yz1 yz1Var2 = fragmentContextView.n;
                        atb atbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            cd6 cd6Var = cd6.N;
                            if (cd6Var != null) {
                                long j2 = cd6Var.b;
                                int i7 = cd6Var.e;
                                if (i7 != dgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = fg7.s1(i7).O1().t(cd6Var.c, j2)) != null) {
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
                            z77 z77Var = MediaController.z().v0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.I3()) {
                                    Activity X = gl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new s20(X, atbVar3).show();
                                        return;
                                    } else if (gl.D1(LaunchActivity.H1)) {
                                        new s20(LaunchActivity.H1, atbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (yz1Var2 != null) {
                                    j3 = yz1Var2.a();
                                }
                                if (z77.B0(z77Var.k) == j3) {
                                    fragmentContextView.n.K(z77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = z77.B0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (bh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (bh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", z77Var.e1());
                                eVar2.presentFragment(new ov1(bundle), eVar2 instanceof ov1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = dgc.t0;
                            if (yz1Var2 != null) {
                                j = yz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (og6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!og6.f(i9).J.isEmpty()) {
                                            ng6 ng6Var = (ng6) og6.f(i9).J.get(0);
                                            j = ng6Var.a;
                                            i32 = ng6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(og6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new epa(fragmentContextView.getContext(), new kr4(fragmentContextView), atbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jc5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = yz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gqc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(ov1Var.a()) != null) {
                                ds5 ds5Var = new ds5(fragmentContextView.getContext(), null, ov1Var, atbVar3);
                                ds5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ds5Var);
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
                                yd2 yd2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            t69 t69Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (t69Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                t69 t69Var2 = fragmentContextView.E;
                                if (z3) {
                                    t69Var2.H(0);
                                } else {
                                    t69Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            etb.E0().c(true);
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
        cub.s(this.F, i5, atbVar, mode);
        this.F.setBackground(etb.f0(etb.v0(i5, atbVar) & 436207615, 1, gl.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, vxe.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                yd2 groupCall;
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
                        yz1 yz1Var = fragmentContextView.n;
                        atb atbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, eVar.getParentActivity());
                            String M0 = ue6.M0(2131744482, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (eVar instanceof yk3) {
                                hdVar.U = ue6.M0(2131744484, null);
                            } else {
                                TLRPC.Chat f = yz1Var.f();
                                TLRPC.User i52 = yz1Var.i();
                                if (f != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToGroupText", null, 2131744483, f.title));
                                } else if (i52 != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToUserText", null, 2131744481, rgc.k(i52, true)));
                                } else {
                                    hdVar.U = ue6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ue6.M0(2131744488, null), new kr4(fragmentContextView));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, atbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        yz1 yz1Var2 = fragmentContextView.n;
                        atb atbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            cd6 cd6Var = cd6.N;
                            if (cd6Var != null) {
                                long j2 = cd6Var.b;
                                int i7 = cd6Var.e;
                                if (i7 != dgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = fg7.s1(i7).O1().t(cd6Var.c, j2)) != null) {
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
                            z77 z77Var = MediaController.z().v0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.I3()) {
                                    Activity X = gl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new s20(X, atbVar3).show();
                                        return;
                                    } else if (gl.D1(LaunchActivity.H1)) {
                                        new s20(LaunchActivity.H1, atbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (yz1Var2 != null) {
                                    j3 = yz1Var2.a();
                                }
                                if (z77.B0(z77Var.k) == j3) {
                                    fragmentContextView.n.K(z77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = z77.B0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (bh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (bh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", z77Var.e1());
                                eVar2.presentFragment(new ov1(bundle), eVar2 instanceof ov1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = dgc.t0;
                            if (yz1Var2 != null) {
                                j = yz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (og6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!og6.f(i9).J.isEmpty()) {
                                            ng6 ng6Var = (ng6) og6.f(i9).J.get(0);
                                            j = ng6Var.a;
                                            i32 = ng6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(og6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new epa(fragmentContextView.getContext(), new kr4(fragmentContextView), atbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jc5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = yz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gqc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(ov1Var.a()) != null) {
                                ds5 ds5Var = new ds5(fragmentContextView.getContext(), null, ov1Var, atbVar3);
                                ds5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ds5Var);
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
                                yd2 yd2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            t69 t69Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (t69Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                t69 t69Var2 = fragmentContextView.E;
                                if (z3) {
                                    t69Var2.H(0);
                                } else {
                                    t69Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            etb.E0().c(true);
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
        addView(b6Var, vxe.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                yd2 groupCall;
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
                        yz1 yz1Var = fragmentContextView.n;
                        atb atbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, eVar.getParentActivity());
                            String M0 = ue6.M0(2131744482, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (eVar instanceof yk3) {
                                hdVar.U = ue6.M0(2131744484, null);
                            } else {
                                TLRPC.Chat f = yz1Var.f();
                                TLRPC.User i52 = yz1Var.i();
                                if (f != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToGroupText", null, 2131744483, f.title));
                                } else if (i52 != null) {
                                    hdVar.U = gl.T2(ue6.a0("StopLiveLocationAlertToUserText", null, 2131744481, rgc.k(i52, true)));
                                } else {
                                    hdVar.U = ue6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ue6.M0(2131744488, null), new kr4(fragmentContextView));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, atbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        yz1 yz1Var2 = fragmentContextView.n;
                        atb atbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            cd6 cd6Var = cd6.N;
                            if (cd6Var != null) {
                                long j2 = cd6Var.b;
                                int i7 = cd6Var.e;
                                if (i7 != dgc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = fg7.s1(i7).O1().t(cd6Var.c, j2)) != null) {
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
                            z77 z77Var = MediaController.z().v0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.I3()) {
                                    Activity X = gl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new s20(X, atbVar3).show();
                                        return;
                                    } else if (gl.D1(LaunchActivity.H1)) {
                                        new s20(LaunchActivity.H1, atbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (yz1Var2 != null) {
                                    j3 = yz1Var2.a();
                                }
                                if (z77.B0(z77Var.k) == j3) {
                                    fragmentContextView.n.K(z77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = z77.B0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (bh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (bh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", z77Var.e1());
                                eVar2.presentFragment(new ov1(bundle), eVar2 instanceof ov1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = dgc.t0;
                            if (yz1Var2 != null) {
                                j = yz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (og6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!og6.f(i9).J.isEmpty()) {
                                            ng6 ng6Var = (ng6) og6.f(i9).J.get(0);
                                            j = ng6Var.a;
                                            i32 = ng6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(og6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new epa(fragmentContextView.getContext(), new kr4(fragmentContextView), atbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jc5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = yz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gqc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(ov1Var.a()) != null) {
                                ds5 ds5Var = new ds5(fragmentContextView.getContext(), null, ov1Var, atbVar3);
                                ds5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ds5Var);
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
                                yd2 yd2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            t69 t69Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (t69Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                t69 t69Var2 = fragmentContextView.E;
                                if (z3) {
                                    t69Var2.H(0);
                                } else {
                                    t69Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            etb.E0().c(true);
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
        yz1 yz1Var = this.n;
        if (yz1Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                fca A = eVar.getSendMessagesHelper().A(yz1Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || yz1Var.n() || ((visibleDialog instanceof ds5) && !((ds5) visibleDialog).I)) && A != null) {
                    A = null;
                }
                on onVar = this.u0;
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
                        onVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(q53.f);
                        this.f.addListener(new or4(this, (byte) 3));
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
                        setTopPadding(gl.N(getStyleHeight()));
                        vr4 vr4Var = this.p0;
                        if (vr4Var != null) {
                            ((gka) vr4Var).b(true);
                            ((gka) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            onVar.d();
                            this.f = new AnimatorSet();
                            vr4 vr4Var2 = this.p0;
                            if (vr4Var2 != null) {
                                ((gka) vr4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", gl.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new or4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(gl.T2(ue6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof yk3;
        if (z2) {
            if (og6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = og6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        lv3 lv3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            gl.r(lv3Var);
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
            this.f.addListener(new or4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new nja(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(gl.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", gl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new or4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = ue6.M0(2131748586, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(og6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                ng6 ng6Var = (ng6) arrayList.get(0);
                long B0 = z77.B0(ng6Var.h.k);
                boolean D = bh3.D(B0);
                z77 z77Var = ng6Var.h;
                if (D) {
                    G = rgc.k(fg7.s1(z77Var.K1).X1(Long.valueOf(B0)), true);
                    M0 = ue6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = fg7.s1(z77Var.K1).M0(Long.valueOf(-B0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = ue6.M0(2131753949, null);
                }
            } else {
                G = ue6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = ue6.M0(2131753948, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                rr4 rr4Var = this.d;
                if (i3 == 0) {
                    nextTextView = rr4Var.getTextView();
                } else {
                    nextTextView = rr4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new edc(gl.o(), etb.v0(etb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        lv3Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == or7.G4) {
            d(false);
        } else if (i == or7.F2) {
            e(false);
        } else {
            int i4 = or7.I4;
            yz1 yz1Var = this.n;
            if (i == i4) {
                if (yz1Var != null) {
                    if (yz1Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != or7.h2 && i != or7.g2 && i != or7.f2 && i != or7.C2) {
                int i5 = or7.u2;
                if (i != i5 && i != or7.v2 && i != or7.E2) {
                    if (i == or7.B2) {
                        b();
                        if (this.T && this.U == 4) {
                            yd2 groupCall = yz1Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(ue6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    rr4 rr4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743177;
                                        } else {
                                            i3 = 2131748360;
                                        }
                                        rr4Var.b(ue6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        rr4Var.b(ue6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == or7.v1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == or7.M4) {
                        q(true);
                        return;
                    } else {
                        int i8 = or7.Q4;
                        qb1 qb1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                etb.E0().a(Math.max(this.M0, this.N0));
                                qb1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == or7.R4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                etb.E0().a(Math.max(this.M0, this.N0));
                                qb1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == or7.e2 && this.U == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ae2.w(14, sharedInstance.getChat())) {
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
        cd6 cd6Var = cd6.N;
        on onVar = this.u0;
        int i = 0;
        if (cd6Var != null) {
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
                onVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(q53.f);
                this.f.addListener(new or4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", gl.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(q53.f);
                        this.f.addListener(new or4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(gl.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(gl.N(getStyleHeight()));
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
                    onVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(q53.f);
                    this.f.addListener(new or4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        cd6 cd6Var2 = cd6.N;
        if (cd6Var2 != null && this.U == 6) {
            rr4 rr4Var = this.d;
            TLRPC.GroupCall groupCall = cd6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            rr4Var.setText(ue6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        yz1 yz1Var = this.n;
        if (yz1Var != null && this.d != null) {
            b();
            long a = yz1Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) og6.f(currentAccount).c.f(a);
            if (!this.r0) {
                og6 f = og6.f(currentAccount);
                fl6 fl6Var = f.H;
                if (fl6Var.h(a) < 0) {
                    fl6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new cw2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = dgc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long B1 = z77.B1(message.from_id);
                        if (user == null && B1 != e) {
                            user = fg7.s1(currentAccount).X1(Long.valueOf(B1));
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
                String M0 = ue6.M0(2131748586, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (og6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = rgc.k(user, true);
                                String a0 = ue6.a0("SharingYouAndOtherName", null, 2131745086, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = ue6.M0(2131752141, null);
                                int i5 = i;
                                String G = ue6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = ue6.M0(2131752141, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = rgc.k(user, true);
                            String G2 = ue6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = rgc.k(user, true);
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
                        rr4 rr4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = rr4Var.getTextView();
                        } else {
                            nextTextView = rr4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new edc(gl.o(), etb.v0(etb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        yz1 yz1Var;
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
        z77 z77Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        on onVar = this.u0;
        if (z77Var != null && z77Var.e1() != 0 && !z77.K4(z77Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(gl.N(getStyleHeight()));
                vr4 vr4Var = this.p0;
                if (vr4Var != null) {
                    ((gka) vr4Var).b(true);
                    ((gka) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    onVar.d();
                    this.f = new AnimatorSet();
                    vr4 vr4Var2 = this.p0;
                    if (vr4Var2 != null) {
                        ((gka) vr4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", gl.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new or4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean G = MediaController.z().G();
            ck8 ck8Var = this.c;
            if (G) {
                ck8Var.a(false, !z2);
                this.b.setContentDescription(ue6.M0(2131754925, null));
            } else {
                ck8Var.a(true, !z2);
                this.b.setContentDescription(ue6.M0(2131754926, null));
            }
            if (this.R == z77Var && i2 == 0) {
                return;
            }
            this.R = z77Var;
            if (!z77.Q4(z77Var.k) && !this.R.g4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (z77Var.L0() > 600.0d ? 1 : (z77Var.L0() == 600.0d ? 0 : -1));
                    r7 r7Var = this.G;
                    if (i3 >= 0) {
                        r7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, gl.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        r7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(nf4.q(z77Var.w1(true), " - ", z77Var.y1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    rr4 rr4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = rr4Var.getTextView();
                    } else {
                        nextTextView2 = rr4Var.getNextTextView();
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
                this.d.setPadding(0, 0, gl.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(nf4.q(z77Var.w1(true), " ", z77Var.y1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    rr4 rr4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = rr4Var2.getTextView();
                    } else {
                        nextTextView = rr4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new edc(gl.o(), etb.v0(etb.t7, this.q0)), 0, z77Var.w1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !rd5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (yz1Var = this.n) != null && !rd5.d()) {
            yd2 groupCall = yz1Var.getGroupCall();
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
            onVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            vr4 vr4Var3 = this.p0;
            if (vr4Var3 != null) {
                ((gka) vr4Var3).b(true);
            }
            this.f.addListener(new or4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public qb1 getCapsuleBlobDrawable() {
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
        int i = etb.j5;
        atb atbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, etb.v0(i, atbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            cub.s(this.G.getIconView(), i, atbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(gl.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(ue6.M0(2131754800, null));
        this.G.setDelegate(new kr4(this));
        r7 r7Var2 = this.G;
        yta ytaVar = new yta();
        this.H = ytaVar;
        r7Var2.setIcon(ytaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), atbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new o92(this, (byte) 29));
        p7 A = this.G.A(0, 2131232381, ue6.M0(2131744913, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, 2131232380, ue6.M0(2131744914, null));
        p7VarArr[2] = this.G.A(2, 2131232379, ue6.M0(2131744915, null));
        p7VarArr[3] = this.G.A(3, 2131232378, ue6.M0(2131744917, null));
        p7VarArr[4] = this.G.A(4, 2131232383, ue6.M0(2131744911, null));
        p7VarArr[5] = this.G.A(5, 2131232382, ue6.M0(2131744912, null));
        if (gl.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(gl.M(8.0f));
        addView(this.G, vxe.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new pf3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new xs(this, (byte) 4));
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

    public final void k(ng6 ng6Var) {
        if (ng6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(ng6Var.h.K1);
                ag6 ag6Var = new ag6(2);
                ag6Var.G0(ng6Var.h);
                ag6Var.M0 = new u02(ng6Var, z77.B0(ng6Var.h.k), (byte) 6);
                launchActivity.t0(ag6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        sda sdaVar = this.L0;
        if (sdaVar != null) {
            sdaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            lr7[] lr7VarArr = this.K0;
            lr7 lr7Var = lr7VarArr[i];
            if (lr7Var != null) {
                lr7Var.a();
                lr7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        te1 te1Var = this.O;
        if (te1Var != null && te1Var.g >= 1.0f) {
            this.O0 = false;
            gl.e3(new nr4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        yd2 yd2Var;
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
        sc0 sc0Var = this.b0.a;
        if (sc0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            yz1 yz1Var = this.n;
            if (i3 == 4) {
                if (yz1Var != null) {
                    yd2Var = yz1Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    yd2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                yd2Var = VoIPService.getSharedInstance().groupCall;
                if (yz1Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                yd2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (yd2Var != null) {
                ArrayList arrayList = yd2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    tc0 tc0Var = this.b0;
                    if (i6 < size) {
                        tc0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        tc0Var.b(i6, i, null);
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
            if (this.U == 4 && yd2Var != null) {
                if (!yd2Var.b.rtmp_stream) {
                    i5 = Math.min(3, yd2Var.e.size());
                }
                if (i5 == 0) {
                    h = 10;
                } else {
                    h = pp1.h(i5, 1, 24, 52);
                }
                int i9 = h + 3;
                rr4 rr4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) rr4Var.getLayoutParams()).leftMargin;
                    if (gl.M(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - gl.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        q53 q53Var = q53.f;
                        duration.setInterpolator(q53Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(q53Var);
                    }
                } else {
                    rr4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                rr4 rr4Var2 = this.d;
                float f2 = i9;
                int i11 = 36;
                if (yd2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                rr4Var2.setLayoutParams(vxe.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                rr4 rr4Var3 = this.e;
                if (yd2Var.k()) {
                    i11 = 90;
                }
                rr4Var3.setLayoutParams(vxe.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        sc0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            sda sdaVar = new sda(or7.e(), this);
            sdaVar.b(or7.G4);
            sdaVar.b(or7.I4);
            this.L0 = sdaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                sda sdaVar2 = new sda(or7.f(i2), this);
                sdaVar2.b(or7.f2);
                sdaVar2.b(or7.g2);
                sdaVar2.b(or7.h2);
                sdaVar2.b(or7.v2);
                sdaVar2.b(or7.B2);
                sdaVar2.b(or7.v1);
                sdaVar2.b(or7.F2);
                sdaVar2.b(or7.e2);
                this.K0[i2] = sdaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            sda sdaVar3 = new sda(or7.e(), this);
            sdaVar3.b(or7.M4);
            sdaVar3.b(or7.u2);
            sdaVar3.b(or7.C2);
            sdaVar3.b(or7.R4);
            sdaVar3.b(or7.Q4);
            sdaVar3.b(or7.E2);
            this.L0 = sdaVar3;
            if (cd6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !rd5.d()) {
                a(true);
            } else {
                yz1 yz1Var = this.n;
                if (yz1Var != null && this.h.getSendMessagesHelper().A(yz1Var.a()) != null && !j()) {
                    c(true);
                } else if (yz1Var != null && yz1Var.getGroupCall() != null && yz1Var.getGroupCall().A() && !rd5.d() && !j()) {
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
            ArrayList arrayList = etb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            qb1 qb1Var = this.a;
            if (!qb1Var.u) {
                qb1Var.u = true;
                qb1Var.t = SystemClock.elapsedRealtime();
                li2.d().a(60, qb1Var.F);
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
                t69 t69Var = this.E;
                if (!z) {
                    i = 29;
                }
                t69Var.K(i);
                t69 t69Var2 = this.E;
                t69Var2.I(t69Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(gl.N(getStyleHeight()));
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
        qb1 qb1Var = this.a;
        if (z2 != z) {
            this.P = z;
            t69 t69Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            t69Var.K(i);
            t69 t69Var2 = this.E;
            t69Var2.I(t69Var2.f - 1, false, true);
            this.y.invalidate();
            etb.E0().c(this.T);
            qb1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            etb.E0().a(0.0f);
            qb1Var.f(0.0f);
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
            gl.r(this.m0);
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
            q E0 = etb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            qb1 qb1Var = this.a;
            if (qb1Var.u) {
                qb1Var.u = false;
                li2.d().g(qb1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, gl.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.h(new ur4(this.s, groupCallMessage), true);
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
        yd2 yd2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(ue6.M0(2131743034, null), false);
                } else if (sharedInstance.isConference() && (yd2Var = sharedInstance.groupCall) != null) {
                    if (yd2Var.e.size() <= 1) {
                        this.d.b(ue6.M0(2131751780, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(bh3.r(sharedInstance.getAccount(), bh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(ue6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    yz1 yz1Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (yz1Var != null && yz1Var.f() != null && yz1Var.f().id == sharedInstance.getChat().id) {
                            TLRPC.Chat f = yz1Var.f();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(ue6.M0(2131743090, null), false);
                                return;
                            }
                            boolean W = ae2.W(f);
                            rr4 rr4Var = this.d;
                            if (W) {
                                rr4Var.b(ue6.M0(2131743090, null), false);
                            } else {
                                rr4Var.b(ue6.M0(2131742949, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (yz1Var != null && yz1Var.i() != null && yz1Var.i().id == user.id) {
                            this.d.setText(ue6.M0(2131745763, null));
                        } else {
                            this.d.setText(pw2.m(0, user.first_name, user.last_name));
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
                atb atbVar = this.q0;
                if (!z2 && Math.abs(A - W0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = etb.Hi;
                    p7Var.a(etb.v0(i2, atbVar), etb.v0(i2, atbVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = etb.E8;
                    p7Var2.a(etb.v0(i3, atbVar), etb.v0(i3, atbVar));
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
        rr4 rr4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        rr4 rr4Var2;
        TextView nextTextView2;
        rr4 rr4Var3;
        int i5;
        TextView nextTextView3;
        rr4 rr4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            qb1 qb1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = etb.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (qb1Var.u) {
                    qb1Var.u = false;
                    li2.d().g(qb1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                rf9 rf9Var = this.U0;
                if (rf9Var != null) {
                    rf9Var.h(null, true);
                }
            }
            this.U = i;
            qr4 qr4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            qr4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            tc0 tc0Var = this.b0;
            if (tc0Var != null) {
                tc0Var.setStyle(this.U);
                this.b0.setLayoutParams(vxe.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(vxe.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != gl.N(getStyleHeight())) {
                setTopPadding(gl.N(getStyleHeight()));
            }
            atb atbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(etb.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.v0(etb.el, atbVar), etb.v0(etb.fl, atbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(etb.A7));
                while (true) {
                    rr4 rr4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = rr4Var5.getTextView();
                        } else {
                            nextTextView5 = rr4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            cub.X(nextTextView5, etb.A7, atbVar);
                            nextTextView5.setTypeface(gl.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        rr4Var5.setLayoutParams(vxe.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(etb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(etb.v7));
                int i8 = 0;
                while (true) {
                    rr4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = rr4Var4.getTextView();
                    } else {
                        nextTextView4 = rr4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        cub.X(nextTextView4, etb.u7, atbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                rr4Var4.setTag(Integer.valueOf(etb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(ue6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(vxe.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(etb.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(etb.v7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        rr4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = rr4Var3.getTextView();
                        } else {
                            nextTextView3 = rr4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            cub.X(nextTextView3, etb.t7, atbVar);
                            nextTextView3.setTypeface(gl.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    rr4Var3.setTag(Integer.valueOf(etb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    yz1 yz1Var = this.n;
                    if (yz1Var == null || yz1Var.getGroupCall() == null || yz1Var.getGroupCall().b == null || !yz1Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    tc0 tc0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    tc0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-gl.M(36.0f));
                        this.e.setTranslationX(-gl.M(36.0f));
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
                    tc0 tc0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    tc0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    tr4 tr4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    tr4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    t69 t69Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    t69Var.K(i4);
                    t69 t69Var2 = this.E;
                    t69Var2.I(t69Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = etb.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!qb1Var.u) {
                        qb1Var.u = true;
                        qb1Var.t = SystemClock.elapsedRealtime();
                        li2.d().a(60, qb1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        rr4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = rr4Var2.getTextView();
                        } else {
                            nextTextView2 = rr4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            cub.X(nextTextView2, etb.A7, atbVar);
                            nextTextView2.setTypeface(gl.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    rr4Var2.setTag(Integer.valueOf(etb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(vxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(gl.M(88.0f), 0, gl.M(88.0f) + this.N, 0);
                    r7 r7Var3 = this.G;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(etb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(etb.v7));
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
                    rr4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = rr4Var.getTextView();
                    } else {
                        nextTextView = rr4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        cub.X(nextTextView, etb.u7, atbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                rr4Var.setTag(Integer.valueOf(etb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(vxe.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(vxe.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(vxe.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(vxe.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.G;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(ue6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(vxe.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(vxe.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(ue6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(vr4 vr4Var) {
        this.p0 = vr4Var;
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
        w69 w69Var = this.x;
        if (w69Var != null) {
            w69Var.setTranslationX(f);
        }
        rr4 rr4Var = this.d;
        if (rr4Var != null) {
            rr4Var.setTranslationX(f);
        }
        rr4 rr4Var2 = this.e;
        if (rr4Var2 != null) {
            rr4Var2.setTranslationX(f);
        }
        tc0 tc0Var = this.b0;
        if (tc0Var != null) {
            tc0Var.setTranslationX(f);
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
        edc[] edcVarArr;
        TextView nextTextView2;
        qb1 qb1Var = this.a;
        int i2 = qb1Var.A;
        if (i2 >= 0) {
            qb1Var.E = 1.0f;
            qb1Var.a(qb1.e(i2));
        }
        if (!i(MediaController.z().A(this.W), 1.0f)) {
            i = etb.Hi;
        } else {
            i = etb.x7;
        }
        atb atbVar = this.q0;
        int v0 = etb.v0(i, atbVar);
        yta ytaVar = this.H;
        if (ytaVar != null) {
            ytaVar.a.u(v0);
            Paint paint = ytaVar.b;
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
                    etb.F1(background, v0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.G;
                rf0 f0 = etb.f0(436207615 & v0, 1, gl.M(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            }
        }
        if (this.b != null) {
            int v02 = etb.v0(etb.w7, atbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = etb.v0(etb.x7, atbVar);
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
                rr4 rr4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = rr4Var.getTextView();
                } else {
                    nextTextView2 = rr4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(etb.v0(etb.x7, atbVar));
                }
            }
        }
        rr4 rr4Var2 = this.d;
        if (rr4Var2 != null) {
            Object tag = rr4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    rr4 rr4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = rr4Var3.getTextView();
                    } else {
                        nextTextView = rr4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(etb.v0(intValue, atbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (edcVarArr = (edc[]) ((Spanned) text).getSpans(0, text.length(), edc.class)) != null) {
                            for (edc edcVar : edcVarArr) {
                                edcVar.b = etb.v0(etb.t7, atbVar);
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

    public FragmentContextView(Context context, yk3 yk3Var, boolean z) {
        this(context, yk3Var, null, z, null);
    }
}
