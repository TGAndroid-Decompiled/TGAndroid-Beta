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
import org.telegram.tlgen.TLMethod_messages_getRecentLocations;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public class FragmentContextView extends FrameLayout implements r28, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, w6c {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ss5 E0;
    public ViewGroup F0;
    public long G0;
    public vi9 H;
    public k3a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public k7b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final s28[] N0;
    public ImageView O;
    public qqa O0;
    public zz0 P;
    public float P0;
    public int Q;
    public float Q0;
    public hh1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public qh7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final or9 X0;
    public int Y0;
    public final ee1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public mv8 c;
    public boolean c0;
    public oy4 d;
    public boolean d0;
    public oy4 e;
    public df0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final jp m0;
    public final o22 n;
    public t71 n0;
    public boolean o0;
    public final my4 p0;
    public final int q0;
    public ny4 r;
    public final boolean r0;
    public b6 s;
    public sy4 s0;
    public final z6c t0;
    public boolean u0;
    public int v0;
    public View w;
    public final x04 w0;
    public yi9 x;
    public final rp x0;
    public qy4 y;
    public final rp y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, z6c z6cVar) {
        super(context);
        this.a = new ee1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new jp(false, true, true);
        this.p0 = new my4(this);
        this.q0 = yuc.w0;
        this.v0 = -1;
        this.w0 = new x04(this, (byte) 9);
        this.x0 = new rp((int[]) null);
        this.y0 = new rp(new int[]{v28.C});
        this.N0 = new s28[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new or9(new hy4(this), k93.h, 450L);
        this.Y0 = 0;
        this.t0 = z6cVar;
        this.h = eVar;
        if (eVar instanceof o22) {
            this.n = (o22) eVar;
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
        z6c z6cVar = this.t0;
        if (i == 4) {
            return d7c.u0(d7c.n7, z6cVar);
        }
        if (i != 1 && i != 3) {
            return d7c.u0(d7c.o7, z6cVar);
        }
        return d7c.u0(d7c.u7, z6cVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7.d5(qh7Var.k)) {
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
        ny4 ny4Var = new ny4(this, context);
        this.r = ny4Var;
        this.n0 = new t71(ny4Var);
        int i = cn.q.x;
        jp jpVar = this.m0;
        jpVar.N = i;
        jpVar.B = 0.4f;
        jpVar.setCallback(ny4Var);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        addView(this.r, eff.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, eff.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = d7c.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        z6c z6cVar = this.t0;
        f8c.s(imageView2, i2, z6cVar, mode);
        ImageView imageView3 = this.b;
        mv8 mv8Var = new mv8(16);
        this.c = mv8Var;
        imageView3.setImageDrawable(mv8Var);
        this.b.setBackground(d7c.d0(d7c.u0(i2, z6cVar) & 436207615, 1, cn.M(14.0f)));
        addView(this.b, eff.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                dh2 groupCall;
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
                        o22 o22Var = fragmentContextView.n;
                        z6c z6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, eVar.getParentActivity());
                            String M0 = uo6.M0(2131744288, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof eq3) {
                                efVar.X = uo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = o22Var.e();
                                TLRPC.User j2 = o22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, lvc.k(j2, true)));
                                } else {
                                    efVar.X = uo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(uo6.M0(2131744294, null), new hy4(fragmentContextView));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, z6cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o22 o22Var2 = fragmentContextView.n;
                        z6c z6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            cn6 cn6Var = cn6.Q;
                            if (cn6Var != null) {
                                long j3 = cn6Var.b;
                                int i6 = cn6Var.e;
                                if (i6 != yuc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = cq7.w1(i6).S1().t(cn6Var.c, j3)) != null) {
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
                            qh7 qh7Var = MediaController.x().y0;
                            if (eVar2 != null && qh7Var != null) {
                                if (qh7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, z6cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.N1)) {
                                        new a50(LaunchActivity.N1, z6cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o22Var2 != null) {
                                    j4 = o22Var2.a();
                                }
                                if (qh7.E0(qh7Var.k) == j4) {
                                    fragmentContextView.n.l(qh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                Bundle bundle = new Bundle();
                                if (im3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (im3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", qh7Var.i1());
                                eVar2.presentFragment(new wx1(bundle), eVar2 instanceof wx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = yuc.w0;
                            if (o22Var2 != null) {
                                j = o22Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (pq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!pq6.f(i8).M.isEmpty()) {
                                            oq6 oq6Var = (oq6) pq6.f(i8).M.get(0);
                                            j = oq6Var.a;
                                            i3 = oq6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(pq6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x1b(fragmentContextView.getContext(), new hy4(fragmentContextView), z6cVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                ul5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                t6d.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wx1Var.a()) != null) {
                                m16 m16Var = new m16(fragmentContextView.getContext(), null, wx1Var, z6cVar3);
                                m16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(m16Var);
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
                                dh2 dh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vi9 vi9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (vi9Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                vi9 vi9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vi9Var2.I(0);
                                } else {
                                    vi9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            d7c.E0().c(true);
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
        f8c.B(this.x, d7c.I(cn.M(22.0f), d7c.u0(i2, z6cVar)), f8c.M(i2), z6cVar);
        addView(this.x, eff.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        oy4 oy4Var = new oy4(this, context, context, (byte) 0);
        this.d = oy4Var;
        addView(oy4Var, eff.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        oy4 oy4Var2 = new oy4(this, context, context, (byte) 1);
        this.e = oy4Var2;
        addView(oy4Var2, eff.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        hh1 hh1Var = new hh1();
        this.R = hh1Var;
        hh1Var.g = 1.0f;
        hh1Var.j = false;
        zz0 zz0Var = new zz0((byte) 3, context, this);
        this.P = zz0Var;
        zz0Var.setText(uo6.M0(2131742887, null));
        f8c.X(this.P, d7c.Bi, z6cVar);
        zz0 zz0Var2 = this.P;
        int M = cn.M(16.0f);
        int i3 = d7c.xi;
        int u0 = d7c.u0(i3, z6cVar);
        int i4 = d7c.zi;
        int u02 = d7c.u0(i4, z6cVar);
        f8c.R(zz0Var2, d7c.h0(M, M, M, M, u0, u02, u02), f8c.M(i3), f8c.M(i4), z6cVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(cn.o());
        this.P.setGravity(17);
        this.P.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(this.P, eff.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                dh2 groupCall;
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
                        o22 o22Var = fragmentContextView.n;
                        z6c z6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, eVar.getParentActivity());
                            String M0 = uo6.M0(2131744288, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof eq3) {
                                efVar.X = uo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = o22Var.e();
                                TLRPC.User j2 = o22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, lvc.k(j2, true)));
                                } else {
                                    efVar.X = uo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(uo6.M0(2131744294, null), new hy4(fragmentContextView));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, z6cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o22 o22Var2 = fragmentContextView.n;
                        z6c z6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            cn6 cn6Var = cn6.Q;
                            if (cn6Var != null) {
                                long j3 = cn6Var.b;
                                int i6 = cn6Var.e;
                                if (i6 != yuc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = cq7.w1(i6).S1().t(cn6Var.c, j3)) != null) {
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
                            qh7 qh7Var = MediaController.x().y0;
                            if (eVar2 != null && qh7Var != null) {
                                if (qh7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, z6cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.N1)) {
                                        new a50(LaunchActivity.N1, z6cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o22Var2 != null) {
                                    j4 = o22Var2.a();
                                }
                                if (qh7.E0(qh7Var.k) == j4) {
                                    fragmentContextView.n.l(qh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                Bundle bundle = new Bundle();
                                if (im3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (im3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", qh7Var.i1());
                                eVar2.presentFragment(new wx1(bundle), eVar2 instanceof wx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = yuc.w0;
                            if (o22Var2 != null) {
                                j = o22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (pq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!pq6.f(i8).M.isEmpty()) {
                                            oq6 oq6Var = (oq6) pq6.f(i8).M.get(0);
                                            j = oq6Var.a;
                                            i32 = oq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(pq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x1b(fragmentContextView.getContext(), new hy4(fragmentContextView), z6cVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                ul5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                t6d.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wx1Var.a()) != null) {
                                m16 m16Var = new m16(fragmentContextView.getContext(), null, wx1Var, z6cVar3);
                                m16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(m16Var);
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
                                dh2 dh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vi9 vi9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vi9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vi9 vi9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vi9Var2.I(0);
                                } else {
                                    vi9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            d7c.E0().c(true);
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
        int i5 = d7c.r7;
        f8c.s(imageView6, i5, z6cVar, mode);
        this.N.addView(this.O, eff.e(20, 20, 17));
        this.N.setBackground(d7c.d0(d7c.u0(i5, z6cVar) & 436207615, 1, cn.M(14.0f)));
        this.N.setContentDescription(uo6.M0(2131743298, null));
        this.N.setOnClickListener(new q30((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, eff.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        df0 df0Var = new df0(context, false);
        this.e0 = df0Var;
        df0Var.setAvatarsTextSize(cn.M(21.0f));
        this.e0.setDelegate(new ky4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, eff.e(108, 36, 51));
        this.H = new vi9(2131624348, cn.M(16.0f), cn.M(20.0f), true, null);
        qy4 qy4Var = new qy4(this, context);
        this.y = qy4Var;
        f8c.s(qy4Var, d7c.u7, z6cVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(d7c.d0(d7c.u0(i5, z6cVar) & 436207615, 1, cn.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, eff.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                dh2 groupCall;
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
                        o22 o22Var = fragmentContextView.n;
                        z6c z6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, eVar.getParentActivity());
                            String M0 = uo6.M0(2131744288, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof eq3) {
                                efVar.X = uo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = o22Var.e();
                                TLRPC.User j2 = o22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, lvc.k(j2, true)));
                                } else {
                                    efVar.X = uo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(uo6.M0(2131744294, null), new hy4(fragmentContextView));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, z6cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o22 o22Var2 = fragmentContextView.n;
                        z6c z6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            cn6 cn6Var = cn6.Q;
                            if (cn6Var != null) {
                                long j3 = cn6Var.b;
                                int i6 = cn6Var.e;
                                if (i6 != yuc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = cq7.w1(i6).S1().t(cn6Var.c, j3)) != null) {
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
                            qh7 qh7Var = MediaController.x().y0;
                            if (eVar2 != null && qh7Var != null) {
                                if (qh7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, z6cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.N1)) {
                                        new a50(LaunchActivity.N1, z6cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o22Var2 != null) {
                                    j4 = o22Var2.a();
                                }
                                if (qh7.E0(qh7Var.k) == j4) {
                                    fragmentContextView.n.l(qh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                Bundle bundle = new Bundle();
                                if (im3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (im3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", qh7Var.i1());
                                eVar2.presentFragment(new wx1(bundle), eVar2 instanceof wx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = yuc.w0;
                            if (o22Var2 != null) {
                                j = o22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (pq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!pq6.f(i8).M.isEmpty()) {
                                            oq6 oq6Var = (oq6) pq6.f(i8).M.get(0);
                                            j = oq6Var.a;
                                            i32 = oq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(pq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x1b(fragmentContextView.getContext(), new hy4(fragmentContextView), z6cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                ul5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                t6d.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wx1Var.a()) != null) {
                                m16 m16Var = new m16(fragmentContextView.getContext(), null, wx1Var, z6cVar3);
                                m16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(m16Var);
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
                                dh2 dh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vi9 vi9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vi9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vi9 vi9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vi9Var2.I(0);
                                } else {
                                    vi9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            d7c.E0().c(true);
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
        f8c.s(this.I, i5, z6cVar, mode);
        this.I.setBackground(d7c.d0(d7c.u0(i5, z6cVar) & 436207615, 1, cn.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, eff.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                dh2 groupCall;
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
                        o22 o22Var = fragmentContextView.n;
                        z6c z6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, eVar.getParentActivity());
                            String M0 = uo6.M0(2131744288, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof eq3) {
                                efVar.X = uo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = o22Var.e();
                                TLRPC.User j2 = o22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, lvc.k(j2, true)));
                                } else {
                                    efVar.X = uo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(uo6.M0(2131744294, null), new hy4(fragmentContextView));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, z6cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o22 o22Var2 = fragmentContextView.n;
                        z6c z6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            cn6 cn6Var = cn6.Q;
                            if (cn6Var != null) {
                                long j3 = cn6Var.b;
                                int i6 = cn6Var.e;
                                if (i6 != yuc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = cq7.w1(i6).S1().t(cn6Var.c, j3)) != null) {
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
                            qh7 qh7Var = MediaController.x().y0;
                            if (eVar2 != null && qh7Var != null) {
                                if (qh7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, z6cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.N1)) {
                                        new a50(LaunchActivity.N1, z6cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o22Var2 != null) {
                                    j4 = o22Var2.a();
                                }
                                if (qh7.E0(qh7Var.k) == j4) {
                                    fragmentContextView.n.l(qh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                Bundle bundle = new Bundle();
                                if (im3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (im3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", qh7Var.i1());
                                eVar2.presentFragment(new wx1(bundle), eVar2 instanceof wx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = yuc.w0;
                            if (o22Var2 != null) {
                                j = o22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (pq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!pq6.f(i8).M.isEmpty()) {
                                            oq6 oq6Var = (oq6) pq6.f(i8).M.get(0);
                                            j = oq6Var.a;
                                            i32 = oq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(pq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x1b(fragmentContextView.getContext(), new hy4(fragmentContextView), z6cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                ul5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                t6d.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wx1Var.a()) != null) {
                                m16 m16Var = new m16(fragmentContextView.getContext(), null, wx1Var, z6cVar3);
                                m16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(m16Var);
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
                                dh2 dh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vi9 vi9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vi9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vi9 vi9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vi9Var2.I(0);
                                } else {
                                    vi9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            d7c.E0().c(true);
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
        addView(b6Var, eff.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                dh2 groupCall;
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
                        o22 o22Var = fragmentContextView.n;
                        z6c z6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, eVar.getParentActivity());
                            String M0 = uo6.M0(2131744288, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof eq3) {
                                efVar.X = uo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = o22Var.e();
                                TLRPC.User j2 = o22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(uo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, lvc.k(j2, true)));
                                } else {
                                    efVar.X = uo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(uo6.M0(2131744294, null), new hy4(fragmentContextView));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, z6cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o22 o22Var2 = fragmentContextView.n;
                        z6c z6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            cn6 cn6Var = cn6.Q;
                            if (cn6Var != null) {
                                long j3 = cn6Var.b;
                                int i6 = cn6Var.e;
                                if (i6 != yuc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = cq7.w1(i6).S1().t(cn6Var.c, j3)) != null) {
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
                            qh7 qh7Var = MediaController.x().y0;
                            if (eVar2 != null && qh7Var != null) {
                                if (qh7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, z6cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.N1)) {
                                        new a50(LaunchActivity.N1, z6cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o22Var2 != null) {
                                    j4 = o22Var2.a();
                                }
                                if (qh7.E0(qh7Var.k) == j4) {
                                    fragmentContextView.n.l(qh7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = qh7.E0(qh7Var.k);
                                Bundle bundle = new Bundle();
                                if (im3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (im3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", qh7Var.i1());
                                eVar2.presentFragment(new wx1(bundle), eVar2 instanceof wx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = yuc.w0;
                            if (o22Var2 != null) {
                                j = o22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (pq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!pq6.f(i8).M.isEmpty()) {
                                            oq6 oq6Var = (oq6) pq6.f(i8).M.get(0);
                                            j = oq6Var.a;
                                            i32 = oq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(pq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x1b(fragmentContextView.getContext(), new hy4(fragmentContextView), z6cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                ul5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                t6d.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wx1Var.a()) != null) {
                                m16 m16Var = new m16(fragmentContextView.getContext(), null, wx1Var, z6cVar3);
                                m16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(m16Var);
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
                                dh2 dh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vi9 vi9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vi9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vi9 vi9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vi9Var2.I(0);
                                } else {
                                    vi9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            d7c.E0().c(true);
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
        o22 o22Var = this.n;
        if (o22Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                voa A = eVar.getSendMessagesHelper().A(o22Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || o22Var.p() || ((visibleDialog instanceof m16) && !((m16) visibleDialog).L)) && A != null) {
                    A = null;
                }
                rp rpVar = this.x0;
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
                        rpVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(k93.f);
                        this.f.addListener(new ly4(this, (byte) 3));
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
                        setTopPadding(cn.N(getStyleHeight()));
                        sy4 sy4Var = this.s0;
                        if (sy4Var != null) {
                            ((hxa) sy4Var).b(true);
                            ((hxa) this.s0).b(false);
                        }
                    }
                    if (!this.W) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            rpVar.d();
                            this.f = new AnimatorSet();
                            sy4 sy4Var2 = this.s0;
                            if (sy4Var2 != null) {
                                ((hxa) sy4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new ly4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(cn.W2(uo6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof eq3;
        if (z2) {
            if (pq6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = pq6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        x04 x04Var = this.w0;
        if (!i) {
            this.v0 = -1;
            cn.r(x04Var);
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
            this.f.addListener(new ly4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new nwa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(cn.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ly4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = uo6.M0(2131748479, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(pq6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                oq6 oq6Var = (oq6) arrayList.get(0);
                long E0 = qh7.E0(oq6Var.h.k);
                boolean D = im3.D(E0);
                qh7 qh7Var = oq6Var.h;
                if (D) {
                    G = lvc.k(cq7.w1(qh7Var.K1).b2(Long.valueOf(E0)), true);
                    M0 = uo6.M0(2131753918, null);
                } else {
                    TLRPC.Chat O0 = cq7.w1(qh7Var.K1).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = uo6.M0(2131753917, null);
                }
            } else {
                G = uo6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = uo6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                oy4 oy4Var = this.d;
                if (i3 == 0) {
                    nextTextView = oy4Var.getTextView();
                } else {
                    nextTextView = oy4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new vrc(cn.o(), d7c.u0(d7c.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        x04Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == v28.M4) {
            d(false);
        } else if (i == v28.H2) {
            e(false);
        } else {
            int i4 = v28.O4;
            o22 o22Var = this.n;
            if (i == i4) {
                if (o22Var != null) {
                    if (o22Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != v28.j2 && i != v28.i2 && i != v28.h2 && i != v28.E2) {
                int i5 = v28.w2;
                if (i != i5 && i != v28.x2 && i != v28.G2) {
                    if (i == v28.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            dh2 groupCall = o22Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(uo6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    oy4 oy4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742981;
                                        } else {
                                            i3 = 2131748253;
                                        }
                                        oy4Var.b(uo6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        oy4Var.b(uo6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == v28.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == v28.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = v28.W4;
                        ee1 ee1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                d7c.E0().a(Math.max(this.P0, this.Q0));
                                ee1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == v28.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                d7c.E0().a(Math.max(this.P0, this.Q0));
                                ee1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == v28.g2 && this.a0 == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !fh2.w(14, sharedInstance.getChat())) {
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
        cn6 cn6Var = cn6.Q;
        rp rpVar = this.x0;
        int i = 0;
        if (cn6Var != null) {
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
                rpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(k93.f);
                this.f.addListener(new ly4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(k93.f);
                        this.f.addListener(new ly4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(cn.N(getStyleHeight()));
                        n();
                    }
                    this.W = true;
                    setVisibility(0);
                } else {
                    setTopPadding(cn.N(getStyleHeight()));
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
                    rpVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(k93.f);
                    this.f.addListener(new ly4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        cn6 cn6Var2 = cn6.Q;
        if (cn6Var2 != null && this.a0 == 6) {
            oy4 oy4Var = this.d;
            TLRPC.GroupCall groupCall = cn6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            oy4Var.setText(uo6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        o22 o22Var = this.n;
        if (o22Var != null && this.d != null) {
            b();
            long a = o22Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) pq6.f(currentAccount).c.f(a);
            if (!this.u0) {
                pq6 f = pq6.f(currentAccount);
                jv6 jv6Var = f.K;
                if (jv6Var.h(a) < 0) {
                    jv6Var.k(a, Boolean.TRUE);
                    TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
                    tLMethod_messages_getRecentLocations.peer = f.getMessagesController().n1(a);
                    tLMethod_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new vz2(f, a, (byte) 2));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = yuc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long F1 = qh7.F1(message.from_id);
                        if (user == null && F1 != e) {
                            user = cq7.w1(currentAccount).b2(Long.valueOf(F1));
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
                String M0 = uo6.M0(2131748479, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (pq6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = lvc.k(user, true);
                                String a0 = uo6.a0("SharingYouAndOtherName", null, 2131744924, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = uo6.M0(2131752107, null);
                                int i5 = i;
                                String G = uo6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = uo6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = lvc.k(user, true);
                            String G2 = uo6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = lvc.k(user, true);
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
                        oy4 oy4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = oy4Var.getTextView();
                        } else {
                            nextTextView = oy4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new vrc(cn.o(), d7c.u0(d7c.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        o22 o22Var;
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
        qh7 qh7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        rp rpVar = this.x0;
        if (qh7Var != null && qh7Var.i1() != 0 && !qh7.X4(qh7Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(cn.N(getStyleHeight()));
                sy4 sy4Var = this.s0;
                if (sy4Var != null) {
                    ((hxa) sy4Var).b(true);
                    ((hxa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    rpVar.d();
                    this.f = new AnimatorSet();
                    sy4 sy4Var2 = this.s0;
                    if (sy4Var2 != null) {
                        ((hxa) sy4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ly4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            mv8 mv8Var = this.c;
            if (G) {
                mv8Var.a(false, !z2);
                this.b.setContentDescription(uo6.M0(2131754925, null));
            } else {
                mv8Var.a(true, !z2);
                this.b.setContentDescription(uo6.M0(2131754926, null));
            }
            if (this.U == qh7Var && i2 == 0) {
                return;
            }
            this.U = qh7Var;
            if (!qh7.d5(qh7Var.k) && !this.U.s4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (qh7Var.P0() > 600.0d ? 1 : (qh7Var.P0() == 600.0d ? 0 : -1));
                    t7 t7Var = this.J;
                    if (i3 >= 0) {
                        t7Var.setAlpha(1.0f);
                        this.J.setEnabled(true);
                        this.d.setPadding(0, 0, cn.M(44.0f) + this.Q, 0);
                        q(false);
                    } else {
                        t7Var.setAlpha(0.0f);
                        this.J.setEnabled(false);
                        this.d.setPadding(0, 0, this.Q, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.Q, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(pl4.r(qh7Var.A1(true), " - ", qh7Var.C1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    oy4 oy4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = oy4Var.getTextView();
                    } else {
                        nextTextView2 = oy4Var.getNextTextView();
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
                this.d.setPadding(0, 0, cn.M(44.0f) + this.Q, 0);
                spannableStringBuilder = new SpannableStringBuilder(pl4.r(qh7Var.A1(true), " ", qh7Var.C1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    oy4 oy4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = oy4Var2.getTextView();
                    } else {
                        nextTextView = oy4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new vrc(cn.o(), d7c.u0(d7c.n7, this.t0)), 0, qh7Var.A1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !bn5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (o22Var = this.n) != null && !bn5.d()) {
            dh2 groupCall = o22Var.getGroupCall();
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
            rpVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            sy4 sy4Var3 = this.s0;
            if (sy4Var3 != null) {
                ((hxa) sy4Var3).b(true);
            }
            this.f.addListener(new ly4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public ee1 getCapsuleBlobDrawable() {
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
        int i = d7c.d5;
        z6c z6cVar = this.t0;
        t7 t7Var = new t7(context, null, 0, d7c.u0(i, z6cVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            f8c.s(this.J.getIconView(), i, z6cVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(cn.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(uo6.M0(2131754800, null));
        this.J.setDelegate(new hy4(this));
        t7 t7Var2 = this.J;
        k7b k7bVar = new k7b();
        this.K = k7bVar;
        t7Var2.setIcon(k7bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), z6cVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new nc2(this, (byte) 29));
        r7 A = this.J.A(0, 2131232388, uo6.M0(2131744719, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, 2131232387, uo6.M0(2131744720, null));
        r7VarArr[2] = this.J.A(2, 2131232386, uo6.M0(2131744721, null));
        r7VarArr[3] = this.J.A(3, 2131232385, uo6.M0(2131744723, null));
        r7VarArr[4] = this.J.A(4, 2131232390, uo6.M0(2131744717, null));
        r7VarArr[5] = this.J.A(5, 2131232389, uo6.M0(2131744718, null));
        if (cn.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(cn.M(8.0f));
        addView(this.J, eff.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new wk3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new av(this, (byte) 4));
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

    public final void k(oq6 oq6Var) {
        if (oq6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(oq6Var.h.K1);
                bq6 bq6Var = new bq6(2);
                bq6Var.O0(oq6Var.h);
                bq6Var.P0 = new j32(oq6Var, qh7.E0(oq6Var.h.k), (byte) 6);
                launchActivity.u0(bq6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        qqa qqaVar = this.O0;
        if (qqaVar != null) {
            qqaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            s28[] s28VarArr = this.N0;
            s28 s28Var = s28VarArr[i];
            if (s28Var != null) {
                s28Var.a();
                s28VarArr[i] = null;
            }
        }
    }

    public final void n() {
        hh1 hh1Var = this.R;
        if (hh1Var != null && hh1Var.g >= 1.0f) {
            this.R0 = false;
            cn.h3(new ky4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        dh2 dh2Var;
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
        cf0 cf0Var = this.e0.a;
        if (cf0Var.f == null) {
            int i4 = this.a0;
            int i5 = this.q0;
            o22 o22Var = this.n;
            if (i4 == 4) {
                if (o22Var != null) {
                    dh2Var = o22Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    dh2Var = null;
                }
                i = i5;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                dh2Var = VoIPService.getSharedInstance().groupCall;
                if (o22Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                dh2Var = null;
                i = i5;
                user = null;
            }
            int i6 = 0;
            if (dh2Var != null) {
                ArrayList arrayList = dh2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    df0 df0Var = this.e0;
                    if (i7 < size) {
                        df0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        df0Var.b(i7, i, null);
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
            if (this.a0 == 4 && dh2Var != null) {
                if (!dh2Var.b.rtmp_stream) {
                    i6 = Math.min(3, dh2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = bs1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                oy4 oy4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) oy4Var.getLayoutParams()).leftMargin;
                    if (cn.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - cn.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        k93 k93Var = k93.f;
                        duration.setInterpolator(k93Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(k93Var);
                    }
                } else {
                    oy4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                oy4 oy4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (dh2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                oy4Var2.setLayoutParams(eff.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                oy4 oy4Var3 = this.e;
                if (dh2Var.k()) {
                    i12 = 90;
                }
                oy4Var3.setLayoutParams(eff.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
                return;
            }
            return;
        }
        cf0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.r0) {
            qqa qqaVar = new qqa(v28.e(), this);
            qqaVar.b(v28.M4);
            qqaVar.b(v28.O4);
            this.O0 = qqaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                qqa qqaVar2 = new qqa(v28.f(i2), this);
                qqaVar2.b(v28.h2);
                qqaVar2.b(v28.i2);
                qqaVar2.b(v28.j2);
                qqaVar2.b(v28.x2);
                qqaVar2.b(v28.D2);
                qqaVar2.b(v28.x1);
                qqaVar2.b(v28.H2);
                qqaVar2.b(v28.g2);
                this.N0[i2] = qqaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            qqa qqaVar3 = new qqa(v28.e(), this);
            qqaVar3.b(v28.S4);
            qqaVar3.b(v28.w2);
            qqaVar3.b(v28.E2);
            qqaVar3.b(v28.X4);
            qqaVar3.b(v28.W4);
            qqaVar3.b(v28.G2);
            this.O0 = qqaVar3;
            if (cn6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !bn5.d()) {
                a(true);
            } else {
                o22 o22Var = this.n;
                if (o22Var != null && this.h.getSendMessagesHelper().A(o22Var.a()) != null && !j()) {
                    c(true);
                } else if (o22Var != null && o22Var.getGroupCall() != null && o22Var.getGroupCall().A() && !bn5.d() && !j()) {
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
            ArrayList arrayList = d7c.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ee1 ee1Var = this.a;
            if (!ee1Var.u) {
                ee1Var.u = true;
                ee1Var.t = SystemClock.elapsedRealtime();
                xl2.e().a(60, ee1Var.F);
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
                vi9 vi9Var = this.H;
                if (!z) {
                    i = 29;
                }
                vi9Var.L(i);
                vi9 vi9Var2 = this.H;
                vi9Var2.J(vi9Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(cn.N(getStyleHeight()));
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
        ee1 ee1Var = this.a;
        if (z2 != z) {
            this.S = z;
            vi9 vi9Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            vi9Var.L(i);
            vi9 vi9Var2 = this.H;
            vi9Var2.J(vi9Var2.f - 1, false, true);
            this.y.invalidate();
            d7c.E0().c(this.W);
            ee1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            d7c.E0().a(0.0f);
            ee1Var.f(0.0f);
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
            cn.r(this.p0);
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
            r E0 = d7c.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ee1 ee1Var = this.a;
            if (ee1Var.u) {
                ee1Var.u = false;
                xl2.e().h(ee1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, cn.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.a0;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.Y0++;
                if (!groupCallMessage.isOut()) {
                    this.X0.c(new ry4(this.s, groupCallMessage), true);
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
        dh2 dh2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(uo6.M0(2131742837, null), false);
                } else if (sharedInstance.isConference() && (dh2Var = sharedInstance.groupCall) != null) {
                    if (dh2Var.e.size() <= 1) {
                        this.d.b(uo6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(im3.r(sharedInstance.getAccount(), im3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(uo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    o22 o22Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (o22Var != null && o22Var.e() != null && o22Var.e().id == sharedInstance.getChat().id) {
                            TLRPC.Chat e = o22Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(uo6.M0(2131742893, null), false);
                                return;
                            }
                            boolean W = fh2.W(e);
                            oy4 oy4Var = this.d;
                            if (W) {
                                oy4Var.b(uo6.M0(2131742893, null), false);
                            } else {
                                oy4Var.b(uo6.M0(2131742752, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (o22Var != null && o22Var.j() != null && o22Var.j().id == user.id) {
                            this.d.setText(uo6.M0(2131745607, null));
                        } else {
                            this.d.setText(h03.m(0, user.first_name, user.last_name));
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
                z6c z6cVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = d7c.zi;
                    r7Var.a(d7c.u0(i2, z6cVar), d7c.u0(i2, z6cVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = d7c.y8;
                    r7Var2.a(d7c.u0(i3, z6cVar), d7c.u0(i3, z6cVar));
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
        oy4 oy4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        oy4 oy4Var2;
        TextView nextTextView2;
        oy4 oy4Var3;
        int i5;
        TextView nextTextView3;
        oy4 oy4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            ee1 ee1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = d7c.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (ee1Var.u) {
                    ee1Var.u = false;
                    xl2.e().h(ee1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                or9 or9Var = this.X0;
                if (or9Var != null) {
                    or9Var.c(null, true);
                }
            }
            this.a0 = i;
            ny4 ny4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            ny4Var.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            df0 df0Var = this.e0;
            if (df0Var != null) {
                df0Var.setStyle(this.a0);
                this.e0.setLayoutParams(eff.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(eff.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != cn.N(getStyleHeight())) {
                setTopPadding(cn.N(getStyleHeight()));
            }
            z6c z6cVar = this.t0;
            if (i == 6) {
                this.w.setBackground(d7c.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.u0(d7c.Wk, z6cVar), d7c.u0(d7c.Xk, z6cVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(d7c.u7));
                while (true) {
                    oy4 oy4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = oy4Var5.getTextView();
                        } else {
                            nextTextView5 = oy4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            f8c.X(nextTextView5, d7c.u7, z6cVar);
                            nextTextView5.setTypeface(cn.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        oy4Var5.setLayoutParams(eff.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(d7c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(d7c.p7));
                int i8 = 0;
                while (true) {
                    oy4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = oy4Var4.getTextView();
                    } else {
                        nextTextView4 = oy4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        f8c.X(nextTextView4, d7c.o7, z6cVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                oy4Var4.setTag(Integer.valueOf(d7c.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(uo6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(eff.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(d7c.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(d7c.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        oy4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = oy4Var3.getTextView();
                        } else {
                            nextTextView3 = oy4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            f8c.X(nextTextView3, d7c.n7, z6cVar);
                            nextTextView3.setTypeface(cn.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    oy4Var3.setTag(Integer.valueOf(d7c.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    o22 o22Var = this.n;
                    if (o22Var == null || o22Var.getGroupCall() == null || o22Var.getGroupCall().b == null || !o22Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    df0 df0Var2 = this.e0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    df0Var2.setVisibility(i5);
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-cn.M(36.0f));
                        this.e.setTranslationX(-cn.M(36.0f));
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
                    df0 df0Var3 = this.e0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    df0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    qy4 qy4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    qy4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    vi9 vi9Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    vi9Var.L(i4);
                    vi9 vi9Var2 = this.H;
                    vi9Var2.J(vi9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = d7c.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!ee1Var.u) {
                        ee1Var.u = true;
                        ee1Var.t = SystemClock.elapsedRealtime();
                        xl2.e().a(60, ee1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        oy4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = oy4Var2.getTextView();
                        } else {
                            nextTextView2 = oy4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            f8c.X(nextTextView2, d7c.u7, z6cVar);
                            nextTextView2.setTypeface(cn.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    oy4Var2.setTag(Integer.valueOf(d7c.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(eff.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(cn.M(88.0f), 0, cn.M(88.0f) + this.Q, 0);
                    t7 t7Var3 = this.J;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(d7c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(d7c.p7));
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
                    oy4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = oy4Var.getTextView();
                    } else {
                        nextTextView = oy4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        f8c.X(nextTextView, d7c.o7, z6cVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                oy4Var.setTag(Integer.valueOf(d7c.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(eff.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(eff.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(eff.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(eff.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.J;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(uo6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(eff.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(eff.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(uo6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(sy4 sy4Var) {
        this.s0 = sy4Var;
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
        yi9 yi9Var = this.x;
        if (yi9Var != null) {
            yi9Var.setTranslationX(f);
        }
        oy4 oy4Var = this.d;
        if (oy4Var != null) {
            oy4Var.setTranslationX(f);
        }
        oy4 oy4Var2 = this.e;
        if (oy4Var2 != null) {
            oy4Var2.setTranslationX(f);
        }
        df0 df0Var = this.e0;
        if (df0Var != null) {
            df0Var.setTranslationX(f);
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
        vrc[] vrcVarArr;
        TextView nextTextView2;
        ee1 ee1Var = this.a;
        int i2 = ee1Var.A;
        if (i2 >= 0) {
            ee1Var.E = 1.0f;
            ee1Var.a(ee1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = d7c.zi;
        } else {
            i = d7c.r7;
        }
        z6c z6cVar = this.t0;
        int u0 = d7c.u0(i, z6cVar);
        k7b k7bVar = this.K;
        if (k7bVar != null) {
            k7bVar.a.u(u0);
            Paint paint = k7bVar.b;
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
                    d7c.G1(background, u0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.J;
                k3a d0 = d7c.d0(436207615 & u0, 1, cn.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = d7c.u0(d7c.q7, z6cVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = d7c.u0(d7c.r7, z6cVar);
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
                oy4 oy4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = oy4Var.getTextView();
                } else {
                    nextTextView2 = oy4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(d7c.u0(d7c.r7, z6cVar));
                }
            }
        }
        oy4 oy4Var2 = this.d;
        if (oy4Var2 != null) {
            Object tag = oy4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    oy4 oy4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = oy4Var3.getTextView();
                    } else {
                        nextTextView = oy4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(d7c.u0(intValue, z6cVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (vrcVarArr = (vrc[]) ((Spanned) text).getSpans(0, text.length(), vrc.class)) != null) {
                            for (vrc vrcVar : vrcVarArr) {
                                vrcVar.b = d7c.u0(d7c.n7, z6cVar);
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

    public FragmentContextView(Context context, eq3 eq3Var, boolean z) {
        this(context, eq3Var, null, z, null);
    }
}
