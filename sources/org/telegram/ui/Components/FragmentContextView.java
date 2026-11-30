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
public class FragmentContextView extends FrameLayout implements hq7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, qrb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ni5 B0;
    public ViewGroup C0;
    public long D0;
    public p59 E;
    public hf0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public tsa H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final iq7[] K0;
    public ImageView L;
    public nca L0;
    public fx0 M;
    public float M0;
    public int N;
    public float N0;
    public he1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public a77 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final me9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final eb1 a;
    public boolean a0;
    public ImageView b;
    public jc0 b0;
    public wi8 c;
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
    public final hn j0;
    public w41 k0;
    public boolean l0;
    public final tq4 m0;
    public final nz1 n;
    public final int n0;
    public final boolean o0;
    public zq4 p0;
    public final trb q0;
    public uq4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final l04 t0;
    public final pn u0;
    public final pn v0;
    public View w;
    public boolean w0;
    public s59 x;
    public boolean x0;
    public xq4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, trb trbVar) {
        super(context);
        this.a = new eb1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new hn(false, true, true);
        this.m0 = new tq4(this);
        this.n0 = wec.t0;
        this.s0 = -1;
        this.t0 = new l04(this, (byte) 7);
        this.u0 = new pn((int[]) null);
        this.v0 = new pn(new int[]{lq7.C});
        this.K0 = new iq7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new me9(new oq4(this), v43.h, 450L);
        this.V0 = 0;
        this.q0 = trbVar;
        this.h = eVar;
        if (eVar instanceof nz1) {
            this.n = (nz1) eVar;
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
        trb trbVar = this.q0;
        if (i == 4) {
            return xrb.v0(xrb.t7, trbVar);
        }
        if (i != 1 && i != 3) {
            return xrb.v0(xrb.u7, trbVar);
        }
        return xrb.v0(xrb.A7, trbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && a77.Q4(a77Var.k)) {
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
        this.k0 = new w41(uq4Var);
        int i = hl.q.x;
        hn hnVar = this.j0;
        hnVar.N = i;
        hnVar.B = 0.4f;
        hnVar.setCallback(uq4Var);
        hnVar.u(-1);
        hnVar.w(hl.M(14.0f));
        hnVar.x(hl.o());
        addView(this.r, rwe.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, rwe.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = xrb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        trb trbVar = this.q0;
        vsb.s(imageView2, i2, trbVar, mode);
        ImageView imageView3 = this.b;
        wi8 wi8Var = new wi8(16);
        this.c = wi8Var;
        imageView3.setImageDrawable(wi8Var);
        this.b.setBackground(xrb.f0(xrb.v0(i2, trbVar) & 436207615, 1, hl.M(14.0f)));
        addView(this.b, rwe.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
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
                        nz1 nz1Var = fragmentContextView.n;
                        trb trbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, eVar.getParentActivity());
                            String M0 = xd6.M0(2131744484, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (eVar instanceof gk3) {
                                idVar.U = xd6.M0(2131744486, null);
                            } else {
                                TLRPC.Chat e = nz1Var.e();
                                TLRPC.User i5 = nz1Var.i();
                                if (e != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToGroupText", null, 2131744485, e.title));
                                } else if (i5 != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToUserText", null, 2131744483, jfc.k(i5, true)));
                                } else {
                                    idVar.U = xd6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(xd6.M0(2131744490, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, trbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        nz1 nz1Var2 = fragmentContextView.n;
                        trb trbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            fc6 fc6Var = fc6.N;
                            if (fc6Var != null) {
                                long j2 = fc6Var.b;
                                int i7 = fc6Var.e;
                                if (i7 != wec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ef7.s1(i7).O1().t(fc6Var.c, j2)) != null) {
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
                            a77 a77Var = MediaController.z().v0;
                            if (eVar2 != null && a77Var != null) {
                                if (a77Var.I3()) {
                                    Activity X = hl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new i20(X, trbVar3).show();
                                        return;
                                    } else if (hl.D1(LaunchActivity.H1)) {
                                        new i20(LaunchActivity.H1, trbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (nz1Var2 != null) {
                                    j3 = nz1Var2.a();
                                }
                                if (a77.B0(a77Var.k) == j3) {
                                    fragmentContextView.n.I(a77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = a77.B0(a77Var.k);
                                Bundle bundle = new Bundle();
                                if (ig3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (ig3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", a77Var.e1());
                                eVar2.presentFragment(new cv1(bundle), eVar2 instanceof cv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = wec.t0;
                            if (nz1Var2 != null) {
                                j = nz1Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (rf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!rf6.f(i9).J.isEmpty()) {
                                            qf6 qf6Var = (qf6) rf6.f(i9).J.get(0);
                                            j = qf6Var.a;
                                            i3 = qf6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(rf6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new wna(fragmentContextView.getContext(), new oq4(fragmentContextView), trbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                lb5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = nz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                yoc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(cv1Var.a()) != null) {
                                hr5 hr5Var = new hr5(fragmentContextView.getContext(), null, cv1Var, trbVar3);
                                hr5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(hr5Var);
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
                                ed2 ed2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            p59 p59Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (p59Var.K(i4)) {
                                boolean z3 = fragmentContextView.P;
                                p59 p59Var2 = fragmentContextView.E;
                                if (z3) {
                                    p59Var2.H(0);
                                } else {
                                    p59Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xrb.E0().c(true);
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
        vsb.B(this.x, xrb.K(hl.M(22.0f), xrb.v0(i2, trbVar)), vsb.M(i2), trbVar);
        addView(this.x, rwe.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        vq4 vq4Var = new vq4(this, context, context, (byte) 0);
        this.d = vq4Var;
        addView(vq4Var, rwe.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        vq4 vq4Var2 = new vq4(this, context, context, (byte) 1);
        this.e = vq4Var2;
        addView(vq4Var2, rwe.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        he1 he1Var = new he1();
        this.O = he1Var;
        he1Var.g = 1.0f;
        he1Var.j = false;
        fx0 fx0Var = new fx0((byte) 2, context, this);
        this.M = fx0Var;
        fx0Var.setText(xd6.M0(2131743086, null));
        vsb.X(this.M, xrb.Ji, trbVar);
        fx0 fx0Var2 = this.M;
        int M = hl.M(16.0f);
        int i3 = xrb.Fi;
        int v0 = xrb.v0(i3, trbVar);
        int i4 = xrb.Hi;
        int v02 = xrb.v0(i4, trbVar);
        vsb.R(fx0Var2, xrb.i0(M, M, M, M, v0, v02, v02), vsb.M(i3), vsb.M(i4), trbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(hl.o());
        this.M.setGravity(17);
        this.M.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        addView(this.M, rwe.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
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
                        nz1 nz1Var = fragmentContextView.n;
                        trb trbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, eVar.getParentActivity());
                            String M0 = xd6.M0(2131744484, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (eVar instanceof gk3) {
                                idVar.U = xd6.M0(2131744486, null);
                            } else {
                                TLRPC.Chat e = nz1Var.e();
                                TLRPC.User i5 = nz1Var.i();
                                if (e != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToGroupText", null, 2131744485, e.title));
                                } else if (i5 != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToUserText", null, 2131744483, jfc.k(i5, true)));
                                } else {
                                    idVar.U = xd6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(xd6.M0(2131744490, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, trbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        nz1 nz1Var2 = fragmentContextView.n;
                        trb trbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            fc6 fc6Var = fc6.N;
                            if (fc6Var != null) {
                                long j2 = fc6Var.b;
                                int i7 = fc6Var.e;
                                if (i7 != wec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ef7.s1(i7).O1().t(fc6Var.c, j2)) != null) {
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
                            a77 a77Var = MediaController.z().v0;
                            if (eVar2 != null && a77Var != null) {
                                if (a77Var.I3()) {
                                    Activity X = hl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new i20(X, trbVar3).show();
                                        return;
                                    } else if (hl.D1(LaunchActivity.H1)) {
                                        new i20(LaunchActivity.H1, trbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (nz1Var2 != null) {
                                    j3 = nz1Var2.a();
                                }
                                if (a77.B0(a77Var.k) == j3) {
                                    fragmentContextView.n.I(a77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = a77.B0(a77Var.k);
                                Bundle bundle = new Bundle();
                                if (ig3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (ig3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", a77Var.e1());
                                eVar2.presentFragment(new cv1(bundle), eVar2 instanceof cv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = wec.t0;
                            if (nz1Var2 != null) {
                                j = nz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (rf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!rf6.f(i9).J.isEmpty()) {
                                            qf6 qf6Var = (qf6) rf6.f(i9).J.get(0);
                                            j = qf6Var.a;
                                            i32 = qf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(rf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new wna(fragmentContextView.getContext(), new oq4(fragmentContextView), trbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                lb5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = nz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                yoc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(cv1Var.a()) != null) {
                                hr5 hr5Var = new hr5(fragmentContextView.getContext(), null, cv1Var, trbVar3);
                                hr5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(hr5Var);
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
                                ed2 ed2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            p59 p59Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (p59Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                p59 p59Var2 = fragmentContextView.E;
                                if (z3) {
                                    p59Var2.H(0);
                                } else {
                                    p59Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xrb.E0().c(true);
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
        int i5 = xrb.x7;
        vsb.s(imageView6, i5, trbVar, mode);
        this.K.addView(this.L, rwe.e(20, 20, 17));
        this.K.setBackground(xrb.f0(xrb.v0(i5, trbVar) & 436207615, 1, hl.M(14.0f)));
        this.K.setContentDescription(xd6.M0(2131743496, null));
        this.K.setOnClickListener(new x00((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, rwe.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        jc0 jc0Var = new jc0(context, false);
        this.b0 = jc0Var;
        jc0Var.setAvatarsTextSize(hl.M(21.0f));
        this.b0.setDelegate(new rq4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, rwe.e(108, 36, 51));
        this.E = new p59(2131624330, hl.M(16.0f), hl.M(20.0f), true, null);
        xq4 xq4Var = new xq4(this, context);
        this.y = xq4Var;
        vsb.s(xq4Var, xrb.A7, trbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(xrb.f0(xrb.v0(i5, trbVar) & 436207615, 1, hl.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, rwe.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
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
                        nz1 nz1Var = fragmentContextView.n;
                        trb trbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, eVar.getParentActivity());
                            String M0 = xd6.M0(2131744484, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (eVar instanceof gk3) {
                                idVar.U = xd6.M0(2131744486, null);
                            } else {
                                TLRPC.Chat e = nz1Var.e();
                                TLRPC.User i52 = nz1Var.i();
                                if (e != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToGroupText", null, 2131744485, e.title));
                                } else if (i52 != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToUserText", null, 2131744483, jfc.k(i52, true)));
                                } else {
                                    idVar.U = xd6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(xd6.M0(2131744490, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, trbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        nz1 nz1Var2 = fragmentContextView.n;
                        trb trbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            fc6 fc6Var = fc6.N;
                            if (fc6Var != null) {
                                long j2 = fc6Var.b;
                                int i7 = fc6Var.e;
                                if (i7 != wec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ef7.s1(i7).O1().t(fc6Var.c, j2)) != null) {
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
                            a77 a77Var = MediaController.z().v0;
                            if (eVar2 != null && a77Var != null) {
                                if (a77Var.I3()) {
                                    Activity X = hl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new i20(X, trbVar3).show();
                                        return;
                                    } else if (hl.D1(LaunchActivity.H1)) {
                                        new i20(LaunchActivity.H1, trbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (nz1Var2 != null) {
                                    j3 = nz1Var2.a();
                                }
                                if (a77.B0(a77Var.k) == j3) {
                                    fragmentContextView.n.I(a77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = a77.B0(a77Var.k);
                                Bundle bundle = new Bundle();
                                if (ig3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (ig3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", a77Var.e1());
                                eVar2.presentFragment(new cv1(bundle), eVar2 instanceof cv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = wec.t0;
                            if (nz1Var2 != null) {
                                j = nz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (rf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!rf6.f(i9).J.isEmpty()) {
                                            qf6 qf6Var = (qf6) rf6.f(i9).J.get(0);
                                            j = qf6Var.a;
                                            i32 = qf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(rf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new wna(fragmentContextView.getContext(), new oq4(fragmentContextView), trbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                lb5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = nz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                yoc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(cv1Var.a()) != null) {
                                hr5 hr5Var = new hr5(fragmentContextView.getContext(), null, cv1Var, trbVar3);
                                hr5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(hr5Var);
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
                                ed2 ed2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            p59 p59Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (p59Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                p59 p59Var2 = fragmentContextView.E;
                                if (z3) {
                                    p59Var2.H(0);
                                } else {
                                    p59Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xrb.E0().c(true);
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
        vsb.s(this.F, i5, trbVar, mode);
        this.F.setBackground(xrb.f0(xrb.v0(i5, trbVar) & 436207615, 1, hl.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, rwe.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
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
                        nz1 nz1Var = fragmentContextView.n;
                        trb trbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, eVar.getParentActivity());
                            String M0 = xd6.M0(2131744484, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (eVar instanceof gk3) {
                                idVar.U = xd6.M0(2131744486, null);
                            } else {
                                TLRPC.Chat e = nz1Var.e();
                                TLRPC.User i52 = nz1Var.i();
                                if (e != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToGroupText", null, 2131744485, e.title));
                                } else if (i52 != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToUserText", null, 2131744483, jfc.k(i52, true)));
                                } else {
                                    idVar.U = xd6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(xd6.M0(2131744490, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, trbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        nz1 nz1Var2 = fragmentContextView.n;
                        trb trbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            fc6 fc6Var = fc6.N;
                            if (fc6Var != null) {
                                long j2 = fc6Var.b;
                                int i7 = fc6Var.e;
                                if (i7 != wec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ef7.s1(i7).O1().t(fc6Var.c, j2)) != null) {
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
                            a77 a77Var = MediaController.z().v0;
                            if (eVar2 != null && a77Var != null) {
                                if (a77Var.I3()) {
                                    Activity X = hl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new i20(X, trbVar3).show();
                                        return;
                                    } else if (hl.D1(LaunchActivity.H1)) {
                                        new i20(LaunchActivity.H1, trbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (nz1Var2 != null) {
                                    j3 = nz1Var2.a();
                                }
                                if (a77.B0(a77Var.k) == j3) {
                                    fragmentContextView.n.I(a77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = a77.B0(a77Var.k);
                                Bundle bundle = new Bundle();
                                if (ig3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (ig3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", a77Var.e1());
                                eVar2.presentFragment(new cv1(bundle), eVar2 instanceof cv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = wec.t0;
                            if (nz1Var2 != null) {
                                j = nz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (rf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!rf6.f(i9).J.isEmpty()) {
                                            qf6 qf6Var = (qf6) rf6.f(i9).J.get(0);
                                            j = qf6Var.a;
                                            i32 = qf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(rf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new wna(fragmentContextView.getContext(), new oq4(fragmentContextView), trbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                lb5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = nz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                yoc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(cv1Var.a()) != null) {
                                hr5 hr5Var = new hr5(fragmentContextView.getContext(), null, cv1Var, trbVar3);
                                hr5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(hr5Var);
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
                                ed2 ed2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            p59 p59Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (p59Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                p59 p59Var2 = fragmentContextView.E;
                                if (z3) {
                                    p59Var2.H(0);
                                } else {
                                    p59Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xrb.E0().c(true);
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
        addView(b6Var, rwe.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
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
                        nz1 nz1Var = fragmentContextView.n;
                        trb trbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, eVar.getParentActivity());
                            String M0 = xd6.M0(2131744484, null);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = M0;
                            if (eVar instanceof gk3) {
                                idVar.U = xd6.M0(2131744486, null);
                            } else {
                                TLRPC.Chat e = nz1Var.e();
                                TLRPC.User i52 = nz1Var.i();
                                if (e != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToGroupText", null, 2131744485, e.title));
                                } else if (i52 != null) {
                                    idVar.U = hl.T2(xd6.a0("StopLiveLocationAlertToUserText", null, 2131744483, jfc.k(i52, true)));
                                } else {
                                    idVar.U = xd6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(xd6.M0(2131744490, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, trbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        nz1 nz1Var2 = fragmentContextView.n;
                        trb trbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            fc6 fc6Var = fc6.N;
                            if (fc6Var != null) {
                                long j2 = fc6Var.b;
                                int i7 = fc6Var.e;
                                if (i7 != wec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ef7.s1(i7).O1().t(fc6Var.c, j2)) != null) {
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
                            a77 a77Var = MediaController.z().v0;
                            if (eVar2 != null && a77Var != null) {
                                if (a77Var.I3()) {
                                    Activity X = hl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new i20(X, trbVar3).show();
                                        return;
                                    } else if (hl.D1(LaunchActivity.H1)) {
                                        new i20(LaunchActivity.H1, trbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (nz1Var2 != null) {
                                    j3 = nz1Var2.a();
                                }
                                if (a77.B0(a77Var.k) == j3) {
                                    fragmentContextView.n.I(a77Var.e1(), 0, 0, 0, false, true);
                                    return;
                                }
                                long B0 = a77.B0(a77Var.k);
                                Bundle bundle = new Bundle();
                                if (ig3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (ig3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", a77Var.e1());
                                eVar2.presentFragment(new cv1(bundle), eVar2 instanceof cv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = wec.t0;
                            if (nz1Var2 != null) {
                                j = nz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (rf6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!rf6.f(i9).J.isEmpty()) {
                                            qf6 qf6Var = (qf6) rf6.f(i9).J.get(0);
                                            j = qf6Var.a;
                                            i32 = qf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(rf6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new wna(fragmentContextView.getContext(), new oq4(fragmentContextView), trbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                lb5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = nz1Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                yoc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            cv1 cv1Var = (cv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(cv1Var.a()) != null) {
                                hr5 hr5Var = new hr5(fragmentContextView.getContext(), null, cv1Var, trbVar3);
                                hr5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                eVar2.showDialog(hr5Var);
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
                                ed2 ed2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            p59 p59Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (p59Var.K(i42)) {
                                boolean z3 = fragmentContextView.P;
                                p59 p59Var2 = fragmentContextView.E;
                                if (z3) {
                                    p59Var2.H(0);
                                } else {
                                    p59Var2.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xrb.E0().c(true);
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
        nz1 nz1Var = this.n;
        if (nz1Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                bba A = eVar.getSendMessagesHelper().A(nz1Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || nz1Var.n() || ((visibleDialog instanceof hr5) && !((hr5) visibleDialog).J)) && A != null) {
                    A = null;
                }
                pn pnVar = this.u0;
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
                        pnVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(v43.f);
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
                        setTopPadding(hl.N(getStyleHeight()));
                        zq4 zq4Var = this.p0;
                        if (zq4Var != null) {
                            ((zia) zq4Var).b(true);
                            ((zia) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            pnVar.d();
                            this.f = new AnimatorSet();
                            zq4 zq4Var2 = this.p0;
                            if (zq4Var2 != null) {
                                ((zia) zq4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hl.N(getStyleHeight())));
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
                        this.d.b(hl.T2(xd6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof gk3;
        if (z2) {
            if (rf6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = rf6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        l04 l04Var = this.t0;
        if (!i) {
            this.s0 = -1;
            hl.r(l04Var);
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
        this.b.setImageDrawable(new hia(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(hl.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new sq4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = xd6.M0(2131748586, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(rf6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                qf6 qf6Var = (qf6) arrayList.get(0);
                long B0 = a77.B0(qf6Var.h.k);
                boolean D = ig3.D(B0);
                a77 a77Var = qf6Var.h;
                if (D) {
                    G = jfc.k(ef7.s1(a77Var.K1).X1(Long.valueOf(B0)), true);
                    M0 = xd6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = ef7.s1(a77Var.K1).M0(Long.valueOf(-B0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = xd6.M0(2131753949, null);
                }
            } else {
                G = xd6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = xd6.M0(2131753948, null);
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
            spannableStringBuilder.setSpan(new xbc(hl.o(), xrb.v0(xrb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        l04Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == lq7.G4) {
            d(false);
        } else if (i == lq7.F2) {
            e(false);
        } else {
            int i4 = lq7.I4;
            nz1 nz1Var = this.n;
            if (i == i4) {
                if (nz1Var != null) {
                    if (nz1Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != lq7.h2 && i != lq7.g2 && i != lq7.f2 && i != lq7.C2) {
                int i5 = lq7.u2;
                if (i != i5 && i != lq7.v2 && i != lq7.E2) {
                    if (i == lq7.B2) {
                        b();
                        if (this.T && this.U == 4) {
                            ed2 groupCall = nz1Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(xd6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    vq4 vq4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743179;
                                        } else {
                                            i3 = 2131748360;
                                        }
                                        vq4Var.b(xd6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        vq4Var.b(xd6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == lq7.v1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == lq7.M4) {
                        q(true);
                        return;
                    } else {
                        int i8 = lq7.Q4;
                        eb1 eb1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                xrb.E0().a(Math.max(this.M0, this.N0));
                                eb1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == lq7.R4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                xrb.E0().a(Math.max(this.M0, this.N0));
                                eb1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == lq7.e2 && this.U == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !gd2.w(14, sharedInstance.getChat())) {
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
        fc6 fc6Var = fc6.N;
        pn pnVar = this.u0;
        int i = 0;
        if (fc6Var != null) {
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
                pnVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(v43.f);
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hl.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(v43.f);
                        this.f.addListener(new sq4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(hl.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(hl.N(getStyleHeight()));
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
                    pnVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(v43.f);
                    this.f.addListener(new sq4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        fc6 fc6Var2 = fc6.N;
        if (fc6Var2 != null && this.U == 6) {
            vq4 vq4Var = this.d;
            TLRPC.GroupCall groupCall = fc6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            vq4Var.setText(xd6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        nz1 nz1Var = this.n;
        if (nz1Var != null && this.d != null) {
            b();
            long a = nz1Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) rf6.f(currentAccount).c.f(a);
            if (!this.r0) {
                rf6 f = rf6.f(currentAccount);
                ik6 ik6Var = f.H;
                if (ik6Var.h(a) < 0) {
                    ik6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new jv2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = wec.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long B1 = a77.B1(message.from_id);
                        if (user == null && B1 != e) {
                            user = ef7.s1(currentAccount).X1(Long.valueOf(B1));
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
                String M0 = xd6.M0(2131748586, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (rf6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = jfc.k(user, true);
                                String a0 = xd6.a0("SharingYouAndOtherName", null, 2131745088, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = xd6.M0(2131752141, null);
                                int i5 = i;
                                String G = xd6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = xd6.M0(2131752141, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = jfc.k(user, true);
                            String G2 = xd6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = jfc.k(user, true);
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
                        spannableStringBuilder.setSpan(new xbc(hl.o(), xrb.v0(xrb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        nz1 nz1Var;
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
        a77 a77Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        pn pnVar = this.u0;
        if (a77Var != null && a77Var.e1() != 0 && !a77.K4(a77Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(hl.N(getStyleHeight()));
                zq4 zq4Var = this.p0;
                if (zq4Var != null) {
                    ((zia) zq4Var).b(true);
                    ((zia) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    pnVar.d();
                    this.f = new AnimatorSet();
                    zq4 zq4Var2 = this.p0;
                    if (zq4Var2 != null) {
                        ((zia) zq4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hl.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new sq4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean G = MediaController.z().G();
            wi8 wi8Var = this.c;
            if (G) {
                wi8Var.a(false, !z2);
                this.b.setContentDescription(xd6.M0(2131754925, null));
            } else {
                wi8Var.a(true, !z2);
                this.b.setContentDescription(xd6.M0(2131754926, null));
            }
            if (this.R == a77Var && i2 == 0) {
                return;
            }
            this.R = a77Var;
            if (!a77.Q4(a77Var.k) && !this.R.g4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (a77Var.L0() > 600.0d ? 1 : (a77Var.L0() == 600.0d ? 0 : -1));
                    r7 r7Var = this.G;
                    if (i3 >= 0) {
                        r7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, hl.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        r7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(se4.q(a77Var.w1(true), " - ", a77Var.y1(true)));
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
                this.d.setPadding(0, 0, hl.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(se4.q(a77Var.w1(true), " ", a77Var.y1(true)));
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
            spannableStringBuilder.setSpan(new xbc(hl.o(), xrb.v0(xrb.t7, this.q0)), 0, a77Var.w1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !tc5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (nz1Var = this.n) != null && !tc5.d()) {
            ed2 groupCall = nz1Var.getGroupCall();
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
            pnVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            zq4 zq4Var3 = this.p0;
            if (zq4Var3 != null) {
                ((zia) zq4Var3).b(true);
            }
            this.f.addListener(new sq4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public eb1 getCapsuleBlobDrawable() {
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
        int i = xrb.j5;
        trb trbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, xrb.v0(i, trbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            vsb.s(this.G.getIconView(), i, trbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(hl.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(xd6.M0(2131754800, null));
        this.G.setDelegate(new oq4(this));
        r7 r7Var2 = this.G;
        tsa tsaVar = new tsa();
        this.H = tsaVar;
        r7Var2.setIcon(tsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), trbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new u82(this, (byte) 29));
        p7 A = this.G.A(0, 2131232381, xd6.M0(2131744915, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, 2131232380, xd6.M0(2131744916, null));
        p7VarArr[2] = this.G.A(2, 2131232379, xd6.M0(2131744917, null));
        p7VarArr[3] = this.G.A(3, 2131232378, xd6.M0(2131744919, null));
        p7VarArr[4] = this.G.A(4, 2131232383, xd6.M0(2131744913, null));
        p7VarArr[5] = this.G.A(5, 2131232382, xd6.M0(2131744914, null));
        if (hl.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(hl.M(8.0f));
        addView(this.G, rwe.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new ve3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new ys(this, (byte) 4));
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

    public final void k(qf6 qf6Var) {
        if (qf6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(qf6Var.h.K1);
                df6 df6Var = new df6(2);
                df6Var.F0(qf6Var.h);
                df6Var.M0 = new l02(qf6Var, a77.B0(qf6Var.h.k), (byte) 6);
                launchActivity.t0(df6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        nca ncaVar = this.L0;
        if (ncaVar != null) {
            ncaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            iq7[] iq7VarArr = this.K0;
            iq7 iq7Var = iq7VarArr[i];
            if (iq7Var != null) {
                iq7Var.a();
                iq7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        he1 he1Var = this.O;
        if (he1Var != null && he1Var.g >= 1.0f) {
            this.O0 = false;
            hl.e3(new rq4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        ed2 ed2Var;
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
        ic0 ic0Var = this.b0.a;
        if (ic0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            nz1 nz1Var = this.n;
            if (i3 == 4) {
                if (nz1Var != null) {
                    ed2Var = nz1Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    ed2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                ed2Var = VoIPService.getSharedInstance().groupCall;
                if (nz1Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                ed2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (ed2Var != null) {
                ArrayList arrayList = ed2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    jc0 jc0Var = this.b0;
                    if (i6 < size) {
                        jc0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        jc0Var.b(i6, i, null);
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
            if (this.U == 4 && ed2Var != null) {
                if (!ed2Var.b.rtmp_stream) {
                    i5 = Math.min(3, ed2Var.e.size());
                }
                if (i5 == 0) {
                    h = 10;
                } else {
                    h = dp1.h(i5, 1, 24, 52);
                }
                int i9 = h + 3;
                vq4 vq4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) vq4Var.getLayoutParams()).leftMargin;
                    if (hl.M(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - hl.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        v43 v43Var = v43.f;
                        duration.setInterpolator(v43Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(v43Var);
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
                if (ed2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                vq4Var2.setLayoutParams(rwe.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                vq4 vq4Var3 = this.e;
                if (ed2Var.k()) {
                    i11 = 90;
                }
                vq4Var3.setLayoutParams(rwe.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        ic0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            nca ncaVar = new nca(lq7.e(), this);
            ncaVar.b(lq7.G4);
            ncaVar.b(lq7.I4);
            this.L0 = ncaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                nca ncaVar2 = new nca(lq7.f(i2), this);
                ncaVar2.b(lq7.f2);
                ncaVar2.b(lq7.g2);
                ncaVar2.b(lq7.h2);
                ncaVar2.b(lq7.v2);
                ncaVar2.b(lq7.B2);
                ncaVar2.b(lq7.v1);
                ncaVar2.b(lq7.F2);
                ncaVar2.b(lq7.e2);
                this.K0[i2] = ncaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            nca ncaVar3 = new nca(lq7.e(), this);
            ncaVar3.b(lq7.M4);
            ncaVar3.b(lq7.u2);
            ncaVar3.b(lq7.C2);
            ncaVar3.b(lq7.R4);
            ncaVar3.b(lq7.Q4);
            ncaVar3.b(lq7.E2);
            this.L0 = ncaVar3;
            if (fc6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !tc5.d()) {
                a(true);
            } else {
                nz1 nz1Var = this.n;
                if (nz1Var != null && this.h.getSendMessagesHelper().A(nz1Var.a()) != null && !j()) {
                    c(true);
                } else if (nz1Var != null && nz1Var.getGroupCall() != null && nz1Var.getGroupCall().A() && !tc5.d() && !j()) {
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
            ArrayList arrayList = xrb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            eb1 eb1Var = this.a;
            if (!eb1Var.u) {
                eb1Var.u = true;
                eb1Var.t = SystemClock.elapsedRealtime();
                sh2.d().a(60, eb1Var.F);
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
                p59 p59Var = this.E;
                if (!z) {
                    i = 29;
                }
                p59Var.K(i);
                p59 p59Var2 = this.E;
                p59Var2.I(p59Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(hl.N(getStyleHeight()));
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
        eb1 eb1Var = this.a;
        if (z2 != z) {
            this.P = z;
            p59 p59Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            p59Var.K(i);
            p59 p59Var2 = this.E;
            p59Var2.I(p59Var2.f - 1, false, true);
            this.y.invalidate();
            xrb.E0().c(this.T);
            eb1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            xrb.E0().a(0.0f);
            eb1Var.f(0.0f);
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
            hl.r(this.m0);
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
            q E0 = xrb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            eb1 eb1Var = this.a;
            if (eb1Var.u) {
                eb1Var.u = false;
                sh2.d().g(eb1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, hl.N(getStyleHeight()));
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
        ed2 ed2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(xd6.M0(2131743036, null), false);
                } else if (sharedInstance.isConference() && (ed2Var = sharedInstance.groupCall) != null) {
                    if (ed2Var.e.size() <= 1) {
                        this.d.b(xd6.M0(2131751780, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(ig3.r(sharedInstance.getAccount(), ig3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(xd6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    nz1 nz1Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (nz1Var != null && nz1Var.e() != null && nz1Var.e().id == sharedInstance.getChat().id) {
                            TLRPC.Chat e = nz1Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(xd6.M0(2131743092, null), false);
                                return;
                            }
                            boolean W = gd2.W(e);
                            vq4 vq4Var = this.d;
                            if (W) {
                                vq4Var.b(xd6.M0(2131743092, null), false);
                            } else {
                                vq4Var.b(xd6.M0(2131742951, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (nz1Var != null && nz1Var.i() != null && nz1Var.i().id == user.id) {
                            this.d.setText(xd6.M0(2131745765, null));
                        } else {
                            this.d.setText(wv2.m(0, user.first_name, user.last_name));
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
                trb trbVar = this.q0;
                if (!z2 && Math.abs(A - W0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = xrb.Hi;
                    p7Var.a(xrb.v0(i2, trbVar), xrb.v0(i2, trbVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = xrb.E8;
                    p7Var2.a(xrb.v0(i3, trbVar), xrb.v0(i3, trbVar));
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
            eb1 eb1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = xrb.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (eb1Var.u) {
                    eb1Var.u = false;
                    sh2.d().g(eb1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                me9 me9Var = this.U0;
                if (me9Var != null) {
                    me9Var.h(null, true);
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
            jc0 jc0Var = this.b0;
            if (jc0Var != null) {
                jc0Var.setStyle(this.U);
                this.b0.setLayoutParams(rwe.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(rwe.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != hl.N(getStyleHeight())) {
                setTopPadding(hl.N(getStyleHeight()));
            }
            trb trbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(xrb.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.v0(xrb.el, trbVar), xrb.v0(xrb.fl, trbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(xrb.A7));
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
                            vsb.X(nextTextView5, xrb.A7, trbVar);
                            nextTextView5.setTypeface(hl.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        vq4Var5.setLayoutParams(rwe.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(xrb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(xrb.v7));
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
                        vsb.X(nextTextView4, xrb.u7, trbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                vq4Var4.setTag(Integer.valueOf(xrb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(xd6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(rwe.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(xrb.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(xrb.v7));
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
                            vsb.X(nextTextView3, xrb.t7, trbVar);
                            nextTextView3.setTypeface(hl.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    vq4Var3.setTag(Integer.valueOf(xrb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    nz1 nz1Var = this.n;
                    if (nz1Var == null || nz1Var.getGroupCall() == null || nz1Var.getGroupCall().b == null || !nz1Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    jc0 jc0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    jc0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-hl.M(36.0f));
                        this.e.setTranslationX(-hl.M(36.0f));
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
                    jc0 jc0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    jc0Var3.setVisibility(i2);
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
                    p59 p59Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    p59Var.K(i4);
                    p59 p59Var2 = this.E;
                    p59Var2.I(p59Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = xrb.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!eb1Var.u) {
                        eb1Var.u = true;
                        eb1Var.t = SystemClock.elapsedRealtime();
                        sh2.d().a(60, eb1Var.F);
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
                            vsb.X(nextTextView2, xrb.A7, trbVar);
                            nextTextView2.setTypeface(hl.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    vq4Var2.setTag(Integer.valueOf(xrb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(rwe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(hl.M(88.0f), 0, hl.M(88.0f) + this.N, 0);
                    r7 r7Var3 = this.G;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(xrb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(xrb.v7));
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
                        vsb.X(nextTextView, xrb.u7, trbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                vq4Var.setTag(Integer.valueOf(xrb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(rwe.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(rwe.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(rwe.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(rwe.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.G;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(xd6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(rwe.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(rwe.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(xd6.M0(2131754750, null));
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
        s59 s59Var = this.x;
        if (s59Var != null) {
            s59Var.setTranslationX(f);
        }
        vq4 vq4Var = this.d;
        if (vq4Var != null) {
            vq4Var.setTranslationX(f);
        }
        vq4 vq4Var2 = this.e;
        if (vq4Var2 != null) {
            vq4Var2.setTranslationX(f);
        }
        jc0 jc0Var = this.b0;
        if (jc0Var != null) {
            jc0Var.setTranslationX(f);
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
        xbc[] xbcVarArr;
        TextView nextTextView2;
        eb1 eb1Var = this.a;
        int i2 = eb1Var.A;
        if (i2 >= 0) {
            eb1Var.E = 1.0f;
            eb1Var.a(eb1.e(i2));
        }
        if (!i(MediaController.z().A(this.W), 1.0f)) {
            i = xrb.Hi;
        } else {
            i = xrb.x7;
        }
        trb trbVar = this.q0;
        int v0 = xrb.v0(i, trbVar);
        tsa tsaVar = this.H;
        if (tsaVar != null) {
            tsaVar.a.u(v0);
            Paint paint = tsaVar.b;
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
                    xrb.F1(background, v0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.G;
                hf0 f0 = xrb.f0(436207615 & v0, 1, hl.M(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            }
        }
        if (this.b != null) {
            int v02 = xrb.v0(xrb.w7, trbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = xrb.v0(xrb.x7, trbVar);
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
                    nextTextView2.setTextColor(xrb.v0(xrb.x7, trbVar));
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
                        nextTextView.setTextColor(xrb.v0(intValue, trbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (xbcVarArr = (xbc[]) ((Spanned) text).getSpans(0, text.length(), xbc.class)) != null) {
                            for (xbc xbcVar : xbcVarArr) {
                                xbcVar.b = xrb.v0(xrb.t7, trbVar);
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

    public FragmentContextView(Context context, gk3 gk3Var, boolean z) {
        this(context, gk3Var, null, z, null);
    }
}
