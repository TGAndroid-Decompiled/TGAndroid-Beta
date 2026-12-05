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
public class FragmentContextView extends FrameLayout implements nt7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, evb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ok5 B0;
    public ViewGroup C0;
    public long D0;
    public u89 E;
    public fg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public s7 G;
    public PorterDuffColorFilter G0;
    public ewa H;
    public int H0;
    public w7 I;
    public int I0;
    public final q7[] J;
    public int J0;
    public FrameLayout K;
    public final ot7[] K0;
    public ImageView L;
    public ofa L0;
    public dy0 M;
    public float M0;
    public int N;
    public float N0;
    public gf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public e97 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final mh9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final dc1 a;
    public boolean a0;
    public ImageView b;
    public hd0 b0;
    public zl8 c;
    public Paint c0;
    public us4 d;
    public LinearGradient d0;
    public us4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final un j0;
    public u51 k0;
    public boolean l0;
    public final ss4 m0;
    public final l02 n;
    public final int n0;
    public final boolean o0;
    public ys4 p0;
    public final hvb q0;
    public ts4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final hw3 t0;
    public final co u0;
    public final co v0;
    public View w;
    public boolean w0;
    public x89 x;
    public boolean x0;
    public ws4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, hvb hvbVar) {
        super(context);
        this.a = new dc1();
        this.J = new q7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new un(false, true, true);
        this.m0 = new ss4(this);
        this.n0 = nic.t0;
        this.s0 = -1;
        this.t0 = new hw3(this, (byte) 9);
        this.u0 = new co((int[]) null);
        this.v0 = new co(new int[]{rt7.C});
        this.K0 = new ot7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new mh9(new ns4(this), j63.h, 450L);
        this.V0 = 0;
        this.q0 = hvbVar;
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
        hvb hvbVar = this.q0;
        if (i == 4) {
            return lvb.v0(lvb.t7, hvbVar);
        }
        if (i != 1 && i != 3) {
            return lvb.v0(lvb.u7, hvbVar);
        }
        return lvb.v0(lvb.A7, hvbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null && e97.R4(e97Var.k)) {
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
        ts4 ts4Var = new ts4(this, context);
        this.r = ts4Var;
        this.k0 = new u51(ts4Var);
        int i = pl.q.x;
        un unVar = this.j0;
        unVar.N = i;
        unVar.B = 0.4f;
        unVar.setCallback(ts4Var);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        addView(this.r, j0f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, j0f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = lvb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hvb hvbVar = this.q0;
        jwb.s(imageView2, i2, hvbVar, mode);
        ImageView imageView3 = this.b;
        zl8 zl8Var = new zl8(16);
        this.c = zl8Var;
        imageView3.setImageDrawable(zl8Var);
        this.b.setBackground(lvb.f0(lvb.v0(i2, hvbVar) & 436207615, 1, pl.M(14.0f)));
        addView(this.b, j0f.e(36, 36, 51));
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
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i6 = ie6Var.e;
                                if (i6 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i6).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i5 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        return;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (e97.B0(e97Var.k) == j3) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = e97.B0(e97Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", e97Var.f1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!uh6.f(i8).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i8).J.get(0);
                                            j = th6Var.a;
                                            i3 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(gt5Var);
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
                            u89 u89Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (u89Var.L(i4)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var2 = fragmentContextView.E;
                                if (z3) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        jwb.B(this.x, lvb.K(pl.M(22.0f), lvb.v0(i2, hvbVar)), jwb.M(i2), hvbVar);
        addView(this.x, j0f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        us4 us4Var = new us4(this, context, context, (byte) 0);
        this.d = us4Var;
        addView(us4Var, j0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        us4 us4Var2 = new us4(this, context, context, (byte) 1);
        this.e = us4Var2;
        addView(us4Var2, j0f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.O = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        dy0 dy0Var = new dy0((byte) 3, context, this);
        this.M = dy0Var;
        dy0Var.setText(ag6.M0(2131743035, null));
        jwb.X(this.M, lvb.Ji, hvbVar);
        dy0 dy0Var2 = this.M;
        int M = pl.M(16.0f);
        int i3 = lvb.Fi;
        int v0 = lvb.v0(i3, hvbVar);
        int i4 = lvb.Hi;
        int v02 = lvb.v0(i4, hvbVar);
        jwb.R(dy0Var2, lvb.i0(M, M, M, M, v0, v02, v02), jwb.M(i3), jwb.M(i4), hvbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(pl.o());
        this.M.setGravity(17);
        this.M.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(this.M, j0f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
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
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i6 = ie6Var.e;
                                if (i6 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i6).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i5 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        return;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (e97.B0(e97Var.k) == j3) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = e97.B0(e97Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", e97Var.f1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!uh6.f(i8).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i8).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(gt5Var);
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
                            u89 u89Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (u89Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var2 = fragmentContextView.E;
                                if (z3) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        int i5 = lvb.x7;
        jwb.s(imageView6, i5, hvbVar, mode);
        this.K.addView(this.L, j0f.e(20, 20, 17));
        this.K.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.K.setContentDescription(ag6.M0(2131743445, null));
        this.K.setOnClickListener(new w10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        hd0 hd0Var = new hd0(context, false);
        this.b0 = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(21.0f));
        this.b0.setDelegate(new qs4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, j0f.e(108, 36, 51));
        this.E = new u89(2131624330, pl.M(16.0f), pl.M(20.0f), true, null);
        ws4 ws4Var = new ws4(this, context);
        this.y = ws4Var;
        jwb.s(ws4Var, lvb.A7, hvbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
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
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i6 = ie6Var.e;
                                if (i6 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i6).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        return;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (e97.B0(e97Var.k) == j3) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = e97.B0(e97Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", e97Var.f1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!uh6.f(i8).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i8).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(gt5Var);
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
                            u89 u89Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (u89Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var2 = fragmentContextView.E;
                                if (z3) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        jwb.s(this.F, i5, hvbVar, mode);
        this.F.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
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
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i6 = ie6Var.e;
                                if (i6 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i6).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        return;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (e97.B0(e97Var.k) == j3) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = e97.B0(e97Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", e97Var.f1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!uh6.f(i8).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i8).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(gt5Var);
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
                            u89 u89Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (u89Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var2 = fragmentContextView.E;
                                if (z3) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        addView(b6Var, j0f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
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
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i6 = ie6Var.e;
                                if (i6 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i6).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        return;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (l02Var2 != null) {
                                    j3 = l02Var2.a();
                                }
                                if (e97.B0(e97Var.k) == j3) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = e97.B0(e97Var.k);
                                Bundle bundle = new Bundle();
                                if (uh3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (uh3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", e97Var.f1());
                                eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!uh6.f(i8).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i8).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            bw1 bw1Var = (bw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(gt5Var);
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
                            u89 u89Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (u89Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var2 = fragmentContextView.E;
                                if (z3) {
                                    u89Var2.I(0);
                                } else {
                                    u89Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
                bea A = eVar.getSendMessagesHelper().A(l02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || l02Var.o() || ((visibleDialog instanceof gt5) && !((gt5) visibleDialog).I)) && A != null) {
                    A = null;
                }
                co coVar = this.u0;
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
                        coVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(j63.f);
                        this.f.addListener(new rs4(this, (byte) 3));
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
                        setTopPadding(pl.N(getStyleHeight()));
                        ys4 ys4Var = this.p0;
                        if (ys4Var != null) {
                            ((dma) ys4Var).b(true);
                            ((dma) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            coVar.d();
                            this.f = new AnimatorSet();
                            ys4 ys4Var2 = this.p0;
                            if (ys4Var2 != null) {
                                ((dma) ys4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new rs4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(pl.U2(ag6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
            if (uh6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = uh6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        hw3 hw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            pl.r(hw3Var);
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
            this.f.addListener(new rs4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new jla(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(pl.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new rs4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = ag6.M0(2131748583, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(uh6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                th6 th6Var = (th6) arrayList.get(0);
                long B0 = e97.B0(th6Var.h.k);
                boolean D = uh3.D(B0);
                e97 e97Var = th6Var.h;
                if (D) {
                    G = bjc.k(kh7.s1(e97Var.K1).X1(Long.valueOf(B0)), true);
                    M0 = ag6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = kh7.s1(e97Var.K1).M0(Long.valueOf(-B0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = ag6.M0(2131753949, null);
                }
            } else {
                G = ag6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = ag6.M0(2131753948, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                us4 us4Var = this.d;
                if (i3 == 0) {
                    nextTextView = us4Var.getTextView();
                } else {
                    nextTextView = us4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        hw3Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == rt7.I4) {
            d(false);
        } else if (i == rt7.H2) {
            e(false);
        } else {
            int i4 = rt7.K4;
            l02 l02Var = this.n;
            if (i == i4) {
                if (l02Var != null) {
                    if (l02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != rt7.j2 && i != rt7.i2 && i != rt7.h2 && i != rt7.E2) {
                int i5 = rt7.w2;
                if (i != i5 && i != rt7.x2 && i != rt7.G2) {
                    if (i == rt7.D2) {
                        b();
                        if (this.T && this.U == 4) {
                            le2 groupCall = l02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(ag6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    us4 us4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743128;
                                        } else {
                                            i3 = 2131748357;
                                        }
                                        us4Var.b(ag6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        us4Var.b(ag6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == rt7.x1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == rt7.O4) {
                        q(true);
                        return;
                    } else {
                        int i8 = rt7.S4;
                        dc1 dc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                lvb.E0().a(Math.max(this.M0, this.N0));
                                dc1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == rt7.T4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                lvb.E0().a(Math.max(this.M0, this.N0));
                                dc1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == rt7.g2 && this.U == 0) {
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
        ie6 ie6Var = ie6.N;
        co coVar = this.u0;
        int i = 0;
        if (ie6Var != null) {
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
                coVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(j63.f);
                this.f.addListener(new rs4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(j63.f);
                        this.f.addListener(new rs4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(pl.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(pl.N(getStyleHeight()));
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
                    coVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new rs4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        ie6 ie6Var2 = ie6.N;
        if (ie6Var2 != null && this.U == 6) {
            us4 us4Var = this.d;
            TLRPC.GroupCall groupCall = ie6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            us4Var.setText(ag6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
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
            ArrayList arrayList = (ArrayList) uh6.f(currentAccount).c.f(a);
            if (!this.r0) {
                uh6 f = uh6.f(currentAccount);
                lm6 lm6Var = f.H;
                if (lm6Var.h(a) < 0) {
                    lm6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = nic.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long C1 = e97.C1(message.from_id);
                        if (user == null && C1 != e) {
                            user = kh7.s1(currentAccount).X1(Long.valueOf(C1));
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
                String M0 = ag6.M0(2131748583, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (uh6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = bjc.k(user, true);
                                String a0 = ag6.a0("SharingYouAndOtherName", null, 2131745040, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = ag6.M0(2131752141, null);
                                int i5 = i;
                                String G = ag6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = ag6.M0(2131752141, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = bjc.k(user, true);
                            String G2 = ag6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = bjc.k(user, true);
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
                        us4 us4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = us4Var.getTextView();
                        } else {
                            nextTextView = us4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        e97 e97Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        co coVar = this.u0;
        if (e97Var != null && e97Var.f1() != 0 && !e97.L4(e97Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(pl.N(getStyleHeight()));
                ys4 ys4Var = this.p0;
                if (ys4Var != null) {
                    ((dma) ys4Var).b(true);
                    ((dma) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    coVar.d();
                    this.f = new AnimatorSet();
                    ys4 ys4Var2 = this.p0;
                    if (ys4Var2 != null) {
                        ((dma) ys4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new rs4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean G = MediaController.z().G();
            zl8 zl8Var = this.c;
            if (G) {
                zl8Var.a(false, !z2);
                this.b.setContentDescription(ag6.M0(2131754925, null));
            } else {
                zl8Var.a(true, !z2);
                this.b.setContentDescription(ag6.M0(2131754926, null));
            }
            if (this.R == e97Var && i2 == 0) {
                return;
            }
            this.R = e97Var;
            if (!e97.R4(e97Var.k) && !this.R.h4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (e97Var.M0() > 600.0d ? 1 : (e97Var.M0() == 600.0d ? 0 : -1));
                    s7 s7Var = this.G;
                    if (i3 >= 0) {
                        s7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        s7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(tg4.q(e97Var.x1(true), " - ", e97Var.z1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    us4 us4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = us4Var.getTextView();
                    } else {
                        nextTextView2 = us4Var.getNextTextView();
                    }
                    if (nextTextView2 != null) {
                        nextTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            } else {
                this.W = false;
                s7 s7Var2 = this.G;
                if (s7Var2 != null) {
                    s7Var2.setAlpha(1.0f);
                    this.G.setEnabled(true);
                }
                this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(tg4.q(e97Var.x1(true), " ", e97Var.z1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    us4 us4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = us4Var2.getTextView();
                    } else {
                        nextTextView = us4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), 0, e97Var.x1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !ue5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (l02Var = this.n) != null && !ue5.d()) {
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
            s7 s7Var3 = this.G;
            if (s7Var3 != null && s7Var3.y()) {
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
            coVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            ys4 ys4Var3 = this.p0;
            if (ys4Var3 != null) {
                ((dma) ys4Var3).b(true);
            }
            this.f.addListener(new rs4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public dc1 getCapsuleBlobDrawable() {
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
        int i = lvb.j5;
        hvb hvbVar = this.q0;
        s7 s7Var = new s7(context, null, 0, lvb.v0(i, hvbVar), false, this.q0);
        this.G = s7Var;
        if (s7Var.getIconView() != null) {
            jwb.s(this.G.getIconView(), i, hvbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(pl.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(ag6.M0(2131754800, null));
        this.G.setDelegate(new ns4(this));
        s7 s7Var2 = this.G;
        ewa ewaVar = new ewa();
        this.H = ewaVar;
        s7Var2.setIcon(ewaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        w7 w7Var = new w7(getContext(), hvbVar);
        this.I = w7Var;
        w7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ba2(this, (byte) 29));
        q7 A = this.G.A(0, 2131232381, ag6.M0(2131744864, null));
        q7[] q7VarArr = this.J;
        q7VarArr[0] = A;
        q7VarArr[1] = this.G.A(1, 2131232380, ag6.M0(2131744865, null));
        q7VarArr[2] = this.G.A(2, 2131232379, ag6.M0(2131744866, null));
        q7VarArr[3] = this.G.A(3, 2131232378, ag6.M0(2131744868, null));
        q7VarArr[4] = this.G.A(4, 2131232383, ag6.M0(2131744862, null));
        q7VarArr[5] = this.G.A(5, 2131232382, ag6.M0(2131744863, null));
        if (pl.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(pl.M(8.0f));
        addView(this.G, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new ig3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new mt(this, (byte) 4));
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

    public final void k(th6 th6Var) {
        if (th6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(th6Var.h.K1);
                gh6 gh6Var = new gh6(2);
                gh6Var.G0(th6Var.h);
                gh6Var.M0 = new h12(th6Var, e97.B0(th6Var.h.k), (byte) 6);
                launchActivity.t0(gh6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        ofa ofaVar = this.L0;
        if (ofaVar != null) {
            ofaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ot7[] ot7VarArr = this.K0;
            ot7 ot7Var = ot7VarArr[i];
            if (ot7Var != null) {
                ot7Var.a();
                ot7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        gf1 gf1Var = this.O;
        if (gf1Var != null && gf1Var.g >= 1.0f) {
            this.O0 = false;
            pl.f3(new qs4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        le2 le2Var;
        int i;
        TLRPC.User user;
        int i2;
        int i3;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        gd0 gd0Var = this.b0.a;
        if (gd0Var.f == null) {
            int i4 = this.U;
            int i5 = this.n0;
            l02 l02Var = this.n;
            if (i4 == 4) {
                if (l02Var != null) {
                    le2Var = l02Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    le2Var = null;
                }
                i = i5;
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
                i = i5;
                user = null;
            }
            int i6 = 0;
            if (le2Var != null) {
                ArrayList arrayList = le2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    hd0 hd0Var = this.b0;
                    if (i7 < size) {
                        hd0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        hd0Var.b(i7, i, null);
                    }
                }
            } else if (user != null) {
                this.b0.b(0, i, user);
                for (int i8 = 1; i8 < 3; i8++) {
                    this.b0.b(i8, i, null);
                }
            } else {
                for (int i9 = 0; i9 < 3; i9++) {
                    this.b0.b(i9, i, null);
                }
            }
            this.b0.a(z);
            if (this.U == 4 && le2Var != null) {
                if (!le2Var.b.rtmp_stream) {
                    i6 = Math.min(3, le2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = cq1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                us4 us4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) us4Var.getLayoutParams()).leftMargin;
                    if (pl.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - pl.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        j63 j63Var = j63.f;
                        duration.setInterpolator(j63Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(j63Var);
                    }
                } else {
                    us4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                us4 us4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (le2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                us4Var2.setLayoutParams(j0f.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                us4 us4Var3 = this.e;
                if (le2Var.k()) {
                    i12 = 90;
                }
                us4Var3.setLayoutParams(j0f.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
                return;
            }
            return;
        }
        gd0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            ofa ofaVar = new ofa(rt7.e(), this);
            ofaVar.b(rt7.I4);
            ofaVar.b(rt7.K4);
            this.L0 = ofaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                ofa ofaVar2 = new ofa(rt7.f(i2), this);
                ofaVar2.b(rt7.h2);
                ofaVar2.b(rt7.i2);
                ofaVar2.b(rt7.j2);
                ofaVar2.b(rt7.x2);
                ofaVar2.b(rt7.D2);
                ofaVar2.b(rt7.x1);
                ofaVar2.b(rt7.H2);
                ofaVar2.b(rt7.g2);
                this.K0[i2] = ofaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            ofa ofaVar3 = new ofa(rt7.e(), this);
            ofaVar3.b(rt7.O4);
            ofaVar3.b(rt7.w2);
            ofaVar3.b(rt7.E2);
            ofaVar3.b(rt7.T4);
            ofaVar3.b(rt7.S4);
            ofaVar3.b(rt7.G2);
            this.L0 = ofaVar3;
            if (ie6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !ue5.d()) {
                a(true);
            } else {
                l02 l02Var = this.n;
                if (l02Var != null && this.h.getSendMessagesHelper().A(l02Var.a()) != null && !j()) {
                    c(true);
                } else if (l02Var != null && l02Var.getGroupCall() != null && l02Var.getGroupCall().A() && !ue5.d() && !j()) {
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
            ArrayList arrayList = lvb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            dc1 dc1Var = this.a;
            if (!dc1Var.u) {
                dc1Var.u = true;
                dc1Var.t = SystemClock.elapsedRealtime();
                yi2.d().a(60, dc1Var.F);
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
                u89 u89Var = this.E;
                if (!z) {
                    i = 29;
                }
                u89Var.L(i);
                u89 u89Var2 = this.E;
                u89Var2.J(u89Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(pl.N(getStyleHeight()));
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
        dc1 dc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            u89 u89Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            u89Var.L(i);
            u89 u89Var2 = this.E;
            u89Var2.J(u89Var2.f - 1, false, true);
            this.y.invalidate();
            lvb.E0().c(this.T);
            dc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            lvb.E0().a(0.0f);
            dc1Var.f(0.0f);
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
            pl.r(this.m0);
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
            q E0 = lvb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            dc1 dc1Var = this.a;
            if (dc1Var.u) {
                dc1Var.u = false;
                yi2.d().g(dc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, pl.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.h(new xs4(this.s, groupCallMessage), true);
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
                    this.d.b(ag6.M0(2131742985, null), false);
                } else if (sharedInstance.isConference() && (le2Var = sharedInstance.groupCall) != null) {
                    if (le2Var.e.size() <= 1) {
                        this.d.b(ag6.M0(2131751780, null), false);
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
                        sb.append(ag6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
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
                                this.d.b(ag6.M0(2131743041, null), false);
                                return;
                            }
                            boolean W = ne2.W(f);
                            us4 us4Var = this.d;
                            if (W) {
                                us4Var.b(ag6.M0(2131743041, null), false);
                            } else {
                                us4Var.b(ag6.M0(2131742900, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (l02Var != null && l02Var.h() != null && l02Var.h().id == user.id) {
                            this.d.setText(ag6.M0(2131745717, null));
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
        float A = MediaController.z().A(this.W);
        this.H.b(z, A);
        updateColors();
        boolean z2 = this.A0;
        int i = 0;
        this.A0 = false;
        while (true) {
            q7[] q7VarArr = this.J;
            if (i < q7VarArr.length) {
                hvb hvbVar = this.q0;
                if (!z2 && Math.abs(A - W0[i]) < 0.05f) {
                    q7 q7Var = q7VarArr[i];
                    int i2 = lvb.Hi;
                    q7Var.a(lvb.v0(i2, hvbVar), lvb.v0(i2, hvbVar));
                } else {
                    q7 q7Var2 = q7VarArr[i];
                    int i3 = lvb.E8;
                    q7Var2.a(lvb.v0(i3, hvbVar), lvb.v0(i3, hvbVar));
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
        us4 us4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        us4 us4Var2;
        TextView nextTextView2;
        us4 us4Var3;
        int i5;
        TextView nextTextView3;
        us4 us4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            dc1 dc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = lvb.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (dc1Var.u) {
                    dc1Var.u = false;
                    yi2.d().g(dc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                mh9 mh9Var = this.U0;
                if (mh9Var != null) {
                    mh9Var.h(null, true);
                }
            }
            this.U = i;
            ts4 ts4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            ts4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            hd0 hd0Var = this.b0;
            if (hd0Var != null) {
                hd0Var.setStyle(this.U);
                this.b0.setLayoutParams(j0f.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(j0f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != pl.N(getStyleHeight())) {
                setTopPadding(pl.N(getStyleHeight()));
            }
            hvb hvbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.v0(lvb.el, hvbVar), lvb.v0(lvb.fl, hvbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(lvb.A7));
                while (true) {
                    us4 us4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = us4Var5.getTextView();
                        } else {
                            nextTextView5 = us4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            jwb.X(nextTextView5, lvb.A7, hvbVar);
                            nextTextView5.setTypeface(pl.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        us4Var5.setLayoutParams(j0f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(lvb.v7));
                int i8 = 0;
                while (true) {
                    us4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = us4Var4.getTextView();
                    } else {
                        nextTextView4 = us4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        jwb.X(nextTextView4, lvb.u7, hvbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                us4Var4.setTag(Integer.valueOf(lvb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(ag6.M0(2131754896, null));
                s7 s7Var = this.G;
                if (s7Var != null) {
                    s7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(lvb.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(lvb.v7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        us4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = us4Var3.getTextView();
                        } else {
                            nextTextView3 = us4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            jwb.X(nextTextView3, lvb.t7, hvbVar);
                            nextTextView3.setTypeface(pl.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    us4Var3.setTag(Integer.valueOf(lvb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    l02 l02Var = this.n;
                    if (l02Var == null || l02Var.getGroupCall() == null || l02Var.getGroupCall().b == null || !l02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    hd0 hd0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    hd0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-pl.M(36.0f));
                        this.e.setTranslationX(-pl.M(36.0f));
                    }
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    s7 s7Var2 = this.G;
                    if (s7Var2 != null) {
                        s7Var2.setVisibility(8);
                        this.G.setTag(null);
                    }
                } else if (i == 1 || i == 3) {
                    this.w.setBackground(null);
                    p();
                    boolean hasRtmpStream = VoIPService.hasRtmpStream();
                    hd0 hd0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    hd0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    ws4 ws4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    ws4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    u89 u89Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    u89Var.L(i4);
                    u89 u89Var2 = this.E;
                    u89Var2.J(u89Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = lvb.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!dc1Var.u) {
                        dc1Var.u = true;
                        dc1Var.t = SystemClock.elapsedRealtime();
                        yi2.d().a(60, dc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        us4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = us4Var2.getTextView();
                        } else {
                            nextTextView2 = us4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            jwb.X(nextTextView2, lvb.A7, hvbVar);
                            nextTextView2.setTypeface(pl.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    us4Var2.setTag(Integer.valueOf(lvb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(j0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(pl.M(88.0f), 0, pl.M(88.0f) + this.N, 0);
                    s7 s7Var3 = this.G;
                    if (s7Var3 != null) {
                        s7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(lvb.v7));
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
                    us4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = us4Var.getTextView();
                    } else {
                        nextTextView = us4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        jwb.X(nextTextView, lvb.u7, hvbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                us4Var.setTag(Integer.valueOf(lvb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    s7 s7Var4 = this.G;
                    if (s7Var4 != null) {
                        s7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(ag6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(ag6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(ys4 ys4Var) {
        this.p0 = ys4Var;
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
        x89 x89Var = this.x;
        if (x89Var != null) {
            x89Var.setTranslationX(f);
        }
        us4 us4Var = this.d;
        if (us4Var != null) {
            us4Var.setTranslationX(f);
        }
        us4 us4Var2 = this.e;
        if (us4Var2 != null) {
            us4Var2.setTranslationX(f);
        }
        hd0 hd0Var = this.b0;
        if (hd0Var != null) {
            hd0Var.setTranslationX(f);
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
        ofc[] ofcVarArr;
        TextView nextTextView2;
        dc1 dc1Var = this.a;
        int i2 = dc1Var.A;
        if (i2 >= 0) {
            dc1Var.E = 1.0f;
            dc1Var.a(dc1.e(i2));
        }
        if (!i(MediaController.z().A(this.W), 1.0f)) {
            i = lvb.Hi;
        } else {
            i = lvb.x7;
        }
        hvb hvbVar = this.q0;
        int v0 = lvb.v0(i, hvbVar);
        ewa ewaVar = this.H;
        if (ewaVar != null) {
            ewaVar.a.u(v0);
            Paint paint = ewaVar.b;
            if (paint != null) {
                paint.setColor(v0);
            }
        }
        s7 s7Var = this.G;
        if (s7Var != null) {
            Drawable background = s7Var.getBackground();
            if (background != null && background == this.E0) {
                if (v0 != this.J0) {
                    this.J0 = v0;
                    lvb.F1(background, v0 & 436207615, true);
                }
            } else {
                s7 s7Var2 = this.G;
                fg0 f0 = lvb.f0(436207615 & v0, 1, pl.M(14.0f));
                this.E0 = f0;
                s7Var2.setBackground(f0);
                this.J0 = v0;
            }
        }
        if (this.b != null) {
            int v02 = lvb.v0(lvb.w7, hvbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = lvb.v0(lvb.x7, hvbVar);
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
                us4 us4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = us4Var.getTextView();
                } else {
                    nextTextView2 = us4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(lvb.v0(lvb.x7, hvbVar));
                }
            }
        }
        us4 us4Var2 = this.d;
        if (us4Var2 != null) {
            Object tag = us4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    us4 us4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = us4Var3.getTextView();
                    } else {
                        nextTextView = us4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(lvb.v0(intValue, hvbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (ofcVarArr = (ofc[]) ((Spanned) text).getSpans(0, text.length(), ofc.class)) != null) {
                            for (ofc ofcVar : ofcVarArr) {
                                ofcVar.b = lvb.v0(lvb.t7, hvbVar);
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
