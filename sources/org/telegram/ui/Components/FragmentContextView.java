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
public class FragmentContextView extends FrameLayout implements tw7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, h0c {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public in5 B0;
    public ViewGroup C0;
    public long D0;
    public cd9 E;
    public tx9 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public t7 G;
    public PorterDuffColorFilter G0;
    public p0b H;
    public int H0;
    public x7 I;
    public int I0;
    public final r7[] J;
    public int J0;
    public FrameLayout K;
    public final uw7[] K0;
    public ImageView L;
    public xcd L0;
    public jy0 M;
    public float M0;
    public int N;
    public float N0;
    public qf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public fc7 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final ul9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final nc1 a;
    public boolean a0;
    public ImageView b;
    public sd0 b0;
    public zp8 c;
    public Paint c0;
    public qt4 d;
    public LinearGradient d0;
    public qt4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final io j0;
    public b61 k0;
    public boolean l0;
    public final ot4 m0;
    public final k02 n;
    public final int n0;
    public final boolean o0;
    public ut4 p0;
    public final k0c q0;
    public pt4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final gx3 t0;
    public final qo u0;
    public final qo v0;
    public View w;
    public boolean w0;
    public fd9 x;
    public boolean x0;
    public st4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, k0c k0cVar) {
        super(context);
        this.a = new nc1();
        this.J = new r7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new io(false, true, true);
        this.m0 = new ot4(this);
        this.n0 = znc.t0;
        this.s0 = -1;
        this.t0 = new gx3(this, (byte) 9);
        this.u0 = new qo((int[]) null);
        this.v0 = new qo(new int[]{xw7.C});
        this.K0 = new uw7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new ul9(new jt4(this), a73.h, 450L);
        this.V0 = 0;
        this.q0 = k0cVar;
        this.h = eVar;
        if (eVar instanceof k02) {
            this.n = (k02) eVar;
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
        k0c k0cVar = this.q0;
        if (i == 4) {
            return p0c.u0(p0c.n7, k0cVar);
        }
        if (i != 1 && i != 3) {
            return p0c.u0(p0c.o7, k0cVar);
        }
        return p0c.u0(p0c.u7, k0cVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7.b5(fc7Var.k)) {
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
        pt4 pt4Var = new pt4(this, context);
        this.r = pt4Var;
        this.k0 = new b61(pt4Var);
        int i = bm.q.x;
        io ioVar = this.j0;
        ioVar.N = i;
        ioVar.B = 0.4f;
        ioVar.setCallback(pt4Var);
        ioVar.u(-1);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.o());
        addView(this.r, n6f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, n6f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = p0c.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        k0c k0cVar = this.q0;
        r1c.s(imageView2, i2, k0cVar, mode);
        ImageView imageView3 = this.b;
        zp8 zp8Var = new zp8(16);
        this.c = zp8Var;
        imageView3.setImageDrawable(zp8Var);
        this.b.setBackground(p0c.d0(p0c.u0(i2, k0cVar) & 436207615, 1, bm.M(14.0f)));
        addView(this.b, n6f.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ze2 groupCall;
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
                        k02 k02Var = fragmentContextView.n;
                        k0c k0cVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, eVar.getParentActivity());
                            String M0 = wi6.M0(2131744316, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof om3) {
                                deVar.U = wi6.M0(2131744318, null);
                            } else {
                                TLRPC.Chat f = k02Var.f();
                                TLRPC.User i5 = k02Var.i();
                                if (f != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToGroupText", null, 2131744317, f.title));
                                } else if (i5 != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToUserText", null, 2131744315, moc.k(i5, true)));
                                } else {
                                    deVar.U = wi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(wi6.M0(2131744322, null), new jt4(fragmentContextView));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, k0cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        k02 k02Var2 = fragmentContextView.n;
                        k0c k0cVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            eh6 eh6Var = eh6.N;
                            if (eh6Var != null) {
                                long j2 = eh6Var.b;
                                int i7 = eh6Var.e;
                                if (i7 != znc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pk7.u1(i7).Q1().t(eh6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            fc7 fc7Var = MediaController.y().v0;
                            if (eVar2 != null && fc7Var != null) {
                                if (fc7Var.S3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, k0cVar3).show();
                                        return;
                                    } else if (bm.G1(LaunchActivity.L1)) {
                                        new p30(LaunchActivity.L1, k0cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (k02Var2 != null) {
                                    j3 = k02Var2.a();
                                }
                                if (fc7.E0(fc7Var.k) == j3) {
                                    fragmentContextView.n.k(fc7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                Bundle bundle = new Bundle();
                                if (qi3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (qi3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fc7Var.i1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = znc.t0;
                            if (k02Var2 != null) {
                                j = k02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (qk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!qk6.f(i9).J.isEmpty()) {
                                            pk6 pk6Var = (pk6) qk6.f(i9).J.get(0);
                                            j = pk6Var.a;
                                            i3 = pk6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(qk6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new hva(fragmentContextView.getContext(), new jt4(fragmentContextView), k0cVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jg5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = k02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                syc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                aw5 aw5Var = new aw5(fragmentContextView.getContext(), null, zv1Var, k0cVar3);
                                aw5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(aw5Var);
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
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            cd9 cd9Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (cd9Var.L(i4)) {
                                boolean z3 = fragmentContextView.P;
                                cd9 cd9Var2 = fragmentContextView.E;
                                if (z3) {
                                    cd9Var2.I(0);
                                } else {
                                    cd9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            p0c.E0().c(true);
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
        this.x.f(2131624067, 30, 30, null);
        r1c.B(this.x, p0c.I(bm.M(22.0f), p0c.u0(i2, k0cVar)), r1c.M(i2), k0cVar);
        addView(this.x, n6f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        qt4 qt4Var = new qt4(this, context, context, (byte) 0);
        this.d = qt4Var;
        addView(qt4Var, n6f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        qt4 qt4Var2 = new qt4(this, context, context, (byte) 1);
        this.e = qt4Var2;
        addView(qt4Var2, n6f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        qf1 qf1Var = new qf1();
        this.O = qf1Var;
        qf1Var.g = 1.0f;
        qf1Var.j = false;
        jy0 jy0Var = new jy0((byte) 3, context, this);
        this.M = jy0Var;
        jy0Var.setText(wi6.M0(2131742915, null));
        r1c.X(this.M, p0c.Bi, k0cVar);
        jy0 jy0Var2 = this.M;
        int M = bm.M(16.0f);
        int i3 = p0c.xi;
        int u0 = p0c.u0(i3, k0cVar);
        int i4 = p0c.zi;
        int u02 = p0c.u0(i4, k0cVar);
        r1c.R(jy0Var2, p0c.h0(M, M, M, M, u0, u02, u02), r1c.M(i3), r1c.M(i4), k0cVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(bm.o());
        this.M.setGravity(17);
        this.M.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(this.M, n6f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ze2 groupCall;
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
                        k02 k02Var = fragmentContextView.n;
                        k0c k0cVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, eVar.getParentActivity());
                            String M0 = wi6.M0(2131744316, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof om3) {
                                deVar.U = wi6.M0(2131744318, null);
                            } else {
                                TLRPC.Chat f = k02Var.f();
                                TLRPC.User i5 = k02Var.i();
                                if (f != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToGroupText", null, 2131744317, f.title));
                                } else if (i5 != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToUserText", null, 2131744315, moc.k(i5, true)));
                                } else {
                                    deVar.U = wi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(wi6.M0(2131744322, null), new jt4(fragmentContextView));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, k0cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        k02 k02Var2 = fragmentContextView.n;
                        k0c k0cVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            eh6 eh6Var = eh6.N;
                            if (eh6Var != null) {
                                long j2 = eh6Var.b;
                                int i7 = eh6Var.e;
                                if (i7 != znc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pk7.u1(i7).Q1().t(eh6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            fc7 fc7Var = MediaController.y().v0;
                            if (eVar2 != null && fc7Var != null) {
                                if (fc7Var.S3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, k0cVar3).show();
                                        return;
                                    } else if (bm.G1(LaunchActivity.L1)) {
                                        new p30(LaunchActivity.L1, k0cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (k02Var2 != null) {
                                    j3 = k02Var2.a();
                                }
                                if (fc7.E0(fc7Var.k) == j3) {
                                    fragmentContextView.n.k(fc7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                Bundle bundle = new Bundle();
                                if (qi3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (qi3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fc7Var.i1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = znc.t0;
                            if (k02Var2 != null) {
                                j = k02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (qk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!qk6.f(i9).J.isEmpty()) {
                                            pk6 pk6Var = (pk6) qk6.f(i9).J.get(0);
                                            j = pk6Var.a;
                                            i32 = pk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(qk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new hva(fragmentContextView.getContext(), new jt4(fragmentContextView), k0cVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jg5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = k02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                syc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                aw5 aw5Var = new aw5(fragmentContextView.getContext(), null, zv1Var, k0cVar3);
                                aw5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(aw5Var);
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
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            cd9 cd9Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (cd9Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                cd9 cd9Var2 = fragmentContextView.E;
                                if (z3) {
                                    cd9Var2.I(0);
                                } else {
                                    cd9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            p0c.E0().c(true);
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
        imageView5.setImageResource(2131232270);
        ImageView imageView6 = this.L;
        int i5 = p0c.r7;
        r1c.s(imageView6, i5, k0cVar, mode);
        this.K.addView(this.L, n6f.e(20, 20, 17));
        this.K.setBackground(p0c.d0(p0c.u0(i5, k0cVar) & 436207615, 1, bm.M(14.0f)));
        this.K.setContentDescription(wi6.M0(2131743326, null));
        this.K.setOnClickListener(new f20((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, n6f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        sd0 sd0Var = new sd0(context, false);
        this.b0 = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(21.0f));
        this.b0.setDelegate(new mt4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, n6f.e(108, 36, 51));
        this.E = new cd9(2131624332, bm.M(16.0f), bm.M(20.0f), true, null);
        st4 st4Var = new st4(this, context);
        this.y = st4Var;
        r1c.s(st4Var, p0c.u7, k0cVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(p0c.d0(p0c.u0(i5, k0cVar) & 436207615, 1, bm.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, n6f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ze2 groupCall;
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
                        k02 k02Var = fragmentContextView.n;
                        k0c k0cVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, eVar.getParentActivity());
                            String M0 = wi6.M0(2131744316, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof om3) {
                                deVar.U = wi6.M0(2131744318, null);
                            } else {
                                TLRPC.Chat f = k02Var.f();
                                TLRPC.User i52 = k02Var.i();
                                if (f != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToGroupText", null, 2131744317, f.title));
                                } else if (i52 != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToUserText", null, 2131744315, moc.k(i52, true)));
                                } else {
                                    deVar.U = wi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(wi6.M0(2131744322, null), new jt4(fragmentContextView));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, k0cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        k02 k02Var2 = fragmentContextView.n;
                        k0c k0cVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            eh6 eh6Var = eh6.N;
                            if (eh6Var != null) {
                                long j2 = eh6Var.b;
                                int i7 = eh6Var.e;
                                if (i7 != znc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pk7.u1(i7).Q1().t(eh6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            fc7 fc7Var = MediaController.y().v0;
                            if (eVar2 != null && fc7Var != null) {
                                if (fc7Var.S3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, k0cVar3).show();
                                        return;
                                    } else if (bm.G1(LaunchActivity.L1)) {
                                        new p30(LaunchActivity.L1, k0cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (k02Var2 != null) {
                                    j3 = k02Var2.a();
                                }
                                if (fc7.E0(fc7Var.k) == j3) {
                                    fragmentContextView.n.k(fc7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                Bundle bundle = new Bundle();
                                if (qi3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (qi3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fc7Var.i1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = znc.t0;
                            if (k02Var2 != null) {
                                j = k02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (qk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!qk6.f(i9).J.isEmpty()) {
                                            pk6 pk6Var = (pk6) qk6.f(i9).J.get(0);
                                            j = pk6Var.a;
                                            i32 = pk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(qk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new hva(fragmentContextView.getContext(), new jt4(fragmentContextView), k0cVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jg5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = k02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                syc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                aw5 aw5Var = new aw5(fragmentContextView.getContext(), null, zv1Var, k0cVar3);
                                aw5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(aw5Var);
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
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            cd9 cd9Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (cd9Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                cd9 cd9Var2 = fragmentContextView.E;
                                if (z3) {
                                    cd9Var2.I(0);
                                } else {
                                    cd9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            p0c.E0().c(true);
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
        imageView7.setImageResource(2131231996);
        r1c.s(this.F, i5, k0cVar, mode);
        this.F.setBackground(p0c.d0(p0c.u0(i5, k0cVar) & 436207615, 1, bm.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, n6f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ze2 groupCall;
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
                        k02 k02Var = fragmentContextView.n;
                        k0c k0cVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, eVar.getParentActivity());
                            String M0 = wi6.M0(2131744316, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof om3) {
                                deVar.U = wi6.M0(2131744318, null);
                            } else {
                                TLRPC.Chat f = k02Var.f();
                                TLRPC.User i52 = k02Var.i();
                                if (f != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToGroupText", null, 2131744317, f.title));
                                } else if (i52 != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToUserText", null, 2131744315, moc.k(i52, true)));
                                } else {
                                    deVar.U = wi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(wi6.M0(2131744322, null), new jt4(fragmentContextView));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, k0cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        k02 k02Var2 = fragmentContextView.n;
                        k0c k0cVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            eh6 eh6Var = eh6.N;
                            if (eh6Var != null) {
                                long j2 = eh6Var.b;
                                int i7 = eh6Var.e;
                                if (i7 != znc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pk7.u1(i7).Q1().t(eh6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            fc7 fc7Var = MediaController.y().v0;
                            if (eVar2 != null && fc7Var != null) {
                                if (fc7Var.S3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, k0cVar3).show();
                                        return;
                                    } else if (bm.G1(LaunchActivity.L1)) {
                                        new p30(LaunchActivity.L1, k0cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (k02Var2 != null) {
                                    j3 = k02Var2.a();
                                }
                                if (fc7.E0(fc7Var.k) == j3) {
                                    fragmentContextView.n.k(fc7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                Bundle bundle = new Bundle();
                                if (qi3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (qi3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fc7Var.i1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = znc.t0;
                            if (k02Var2 != null) {
                                j = k02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (qk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!qk6.f(i9).J.isEmpty()) {
                                            pk6 pk6Var = (pk6) qk6.f(i9).J.get(0);
                                            j = pk6Var.a;
                                            i32 = pk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(qk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new hva(fragmentContextView.getContext(), new jt4(fragmentContextView), k0cVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jg5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = k02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                syc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                aw5 aw5Var = new aw5(fragmentContextView.getContext(), null, zv1Var, k0cVar3);
                                aw5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(aw5Var);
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
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            cd9 cd9Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (cd9Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                cd9 cd9Var2 = fragmentContextView.E;
                                if (z3) {
                                    cd9Var2.I(0);
                                } else {
                                    cd9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            p0c.E0().c(true);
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
        addView(b6Var, n6f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ze2 groupCall;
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
                        k02 k02Var = fragmentContextView.n;
                        k0c k0cVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, eVar.getParentActivity());
                            String M0 = wi6.M0(2131744316, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof om3) {
                                deVar.U = wi6.M0(2131744318, null);
                            } else {
                                TLRPC.Chat f = k02Var.f();
                                TLRPC.User i52 = k02Var.i();
                                if (f != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToGroupText", null, 2131744317, f.title));
                                } else if (i52 != null) {
                                    deVar.U = bm.W2(wi6.a0("StopLiveLocationAlertToUserText", null, 2131744315, moc.k(i52, true)));
                                } else {
                                    deVar.U = wi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(wi6.M0(2131744322, null), new jt4(fragmentContextView));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, k0cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        k02 k02Var2 = fragmentContextView.n;
                        k0c k0cVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            eh6 eh6Var = eh6.N;
                            if (eh6Var != null) {
                                long j2 = eh6Var.b;
                                int i7 = eh6Var.e;
                                if (i7 != znc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pk7.u1(i7).Q1().t(eh6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i7).E(i7, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i6 == 0) {
                            fc7 fc7Var = MediaController.y().v0;
                            if (eVar2 != null && fc7Var != null) {
                                if (fc7Var.S3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, k0cVar3).show();
                                        return;
                                    } else if (bm.G1(LaunchActivity.L1)) {
                                        new p30(LaunchActivity.L1, k0cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (k02Var2 != null) {
                                    j3 = k02Var2.a();
                                }
                                if (fc7.E0(fc7Var.k) == j3) {
                                    fragmentContextView.n.k(fc7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fc7.E0(fc7Var.k);
                                Bundle bundle = new Bundle();
                                if (qi3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (qi3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fc7Var.i1());
                                eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = znc.t0;
                            if (k02Var2 != null) {
                                j = k02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (qk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!qk6.f(i9).J.isEmpty()) {
                                            pk6 pk6Var = (pk6) qk6.f(i9).J.get(0);
                                            j = pk6Var.a;
                                            i32 = pk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(qk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new hva(fragmentContextView.getContext(), new jt4(fragmentContextView), k0cVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                jg5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = k02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                syc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            zv1 zv1Var = (zv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                aw5 aw5Var = new aw5(fragmentContextView.getContext(), null, zv1Var, k0cVar3);
                                aw5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(aw5Var);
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
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            cd9 cd9Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (cd9Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                cd9 cd9Var2 = fragmentContextView.E;
                                if (z3) {
                                    cd9Var2.I(0);
                                } else {
                                    cd9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            p0c.E0().c(true);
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
        k02 k02Var = this.n;
        if (k02Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                gia A = eVar.getSendMessagesHelper().A(k02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || k02Var.o() || ((visibleDialog instanceof aw5) && !((aw5) visibleDialog).I)) && A != null) {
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
                        this.f.setInterpolator(a73.f);
                        this.f.addListener(new nt4(this, (byte) 3));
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
                        setTopPadding(bm.N(getStyleHeight()));
                        ut4 ut4Var = this.p0;
                        if (ut4Var != null) {
                            ((rqa) ut4Var).b(true);
                            ((rqa) this.p0).b(false);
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
                            ut4 ut4Var2 = this.p0;
                            if (ut4Var2 != null) {
                                ((rqa) ut4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new nt4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(bm.W2(wi6.a0("ImportUploading", null, 2131748894, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof om3;
        if (z2) {
            if (qk6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = qk6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        gx3 gx3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            bm.r(gx3Var);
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
            this.f.addListener(new nt4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new xpa(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(bm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new nt4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = wi6.M0(2131748509, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(qk6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                pk6 pk6Var = (pk6) arrayList.get(0);
                long E0 = fc7.E0(pk6Var.h.k);
                boolean D = qi3.D(E0);
                fc7 fc7Var = pk6Var.h;
                if (D) {
                    G = moc.k(pk7.u1(fc7Var.K1).Z1(Long.valueOf(E0)), true);
                    M0 = wi6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = pk7.u1(fc7Var.K1).M0(Long.valueOf(-E0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = wi6.M0(2131753949, null);
                }
            } else {
                G = wi6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = wi6.M0(2131753948, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                qt4 qt4Var = this.d;
                if (i3 == 0) {
                    nextTextView = qt4Var.getTextView();
                } else {
                    nextTextView = qt4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new vkc(bm.o(), p0c.u0(p0c.n7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        gx3Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == xw7.L4) {
            d(false);
        } else if (i == xw7.H2) {
            e(false);
        } else {
            int i4 = xw7.N4;
            k02 k02Var = this.n;
            if (i == i4) {
                if (k02Var != null) {
                    if (k02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != xw7.j2 && i != xw7.i2 && i != xw7.h2 && i != xw7.E2) {
                int i5 = xw7.w2;
                if (i != i5 && i != xw7.x2 && i != xw7.G2) {
                    if (i == xw7.D2) {
                        b();
                        if (this.T && this.U == 4) {
                            ze2 groupCall = k02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(wi6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    qt4 qt4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743009;
                                        } else {
                                            i3 = 2131748283;
                                        }
                                        qt4Var.b(wi6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        qt4Var.b(wi6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == xw7.x1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == xw7.R4) {
                        q(true);
                        return;
                    } else {
                        int i8 = xw7.V4;
                        nc1 nc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                p0c.E0().a(Math.max(this.M0, this.N0));
                                nc1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == xw7.W4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                p0c.E0().a(Math.max(this.M0, this.N0));
                                nc1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == xw7.g2 && this.U == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, sharedInstance.getChat())) {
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
        eh6 eh6Var = eh6.N;
        qo qoVar = this.u0;
        int i = 0;
        if (eh6Var != null) {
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
                this.f.setInterpolator(a73.f);
                this.f.addListener(new nt4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(a73.f);
                        this.f.addListener(new nt4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(bm.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(bm.N(getStyleHeight()));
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
                    this.f.setInterpolator(a73.f);
                    this.f.addListener(new nt4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        eh6 eh6Var2 = eh6.N;
        if (eh6Var2 != null && this.U == 6) {
            qt4 qt4Var = this.d;
            TLRPC.GroupCall groupCall = eh6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            qt4Var.setText(wi6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        k02 k02Var = this.n;
        if (k02Var != null && this.d != null) {
            b();
            long a = k02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) qk6.f(currentAccount).c.f(a);
            if (!this.r0) {
                qk6 f = qk6.f(currentAccount);
                kp6 kp6Var = f.H;
                if (kp6Var.h(a) < 0) {
                    kp6Var.k(a, Boolean.TRUE);
                    TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
                    tLMethod_messages_getRecentLocations.peer = f.getMessagesController().l1(a);
                    tLMethod_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new nx2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = znc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long F1 = fc7.F1(message.from_id);
                        if (user == null && F1 != e) {
                            user = pk7.u1(currentAccount).Z1(Long.valueOf(F1));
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
                String M0 = wi6.M0(2131748509, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (qk6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = moc.k(user, true);
                                String a0 = wi6.a0("SharingYouAndOtherName", null, 2131744952, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = wi6.M0(2131752140, null);
                                int i5 = i;
                                String G = wi6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = wi6.M0(2131752140, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = moc.k(user, true);
                            String G2 = wi6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = moc.k(user, true);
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
                        qt4 qt4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = qt4Var.getTextView();
                        } else {
                            nextTextView = qt4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new vkc(bm.o(), p0c.u0(p0c.n7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        k02 k02Var;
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
        fc7 fc7Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        qo qoVar = this.u0;
        if (fc7Var != null && fc7Var.i1() != 0 && !fc7.V4(fc7Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(bm.N(getStyleHeight()));
                ut4 ut4Var = this.p0;
                if (ut4Var != null) {
                    ((rqa) ut4Var).b(true);
                    ((rqa) this.p0).b(false);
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
                    ut4 ut4Var2 = this.p0;
                    if (ut4Var2 != null) {
                        ((rqa) ut4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new nt4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean G = MediaController.y().G();
            zp8 zp8Var = this.c;
            if (G) {
                zp8Var.a(false, !z2);
                this.b.setContentDescription(wi6.M0(2131754925, null));
            } else {
                zp8Var.a(true, !z2);
                this.b.setContentDescription(wi6.M0(2131754926, null));
            }
            if (this.R == fc7Var && i2 == 0) {
                return;
            }
            this.R = fc7Var;
            if (!fc7.b5(fc7Var.k) && !this.R.q4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (fc7Var.P0() > 600.0d ? 1 : (fc7Var.P0() == 600.0d ? 0 : -1));
                    t7 t7Var = this.G;
                    if (i3 >= 0) {
                        t7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, bm.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        t7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(ho4.p(fc7Var.A1(true), " - ", fc7Var.C1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    qt4 qt4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = qt4Var.getTextView();
                    } else {
                        nextTextView2 = qt4Var.getNextTextView();
                    }
                    if (nextTextView2 != null) {
                        nextTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            } else {
                this.W = false;
                t7 t7Var2 = this.G;
                if (t7Var2 != null) {
                    t7Var2.setAlpha(1.0f);
                    this.G.setEnabled(true);
                }
                this.d.setPadding(0, 0, bm.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(ho4.p(fc7Var.A1(true), " ", fc7Var.C1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    qt4 qt4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = qt4Var2.getTextView();
                    } else {
                        nextTextView = qt4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new vkc(bm.o(), p0c.u0(p0c.n7, this.q0)), 0, fc7Var.A1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !qh5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (k02Var = this.n) != null && !qh5.d()) {
            ze2 groupCall = k02Var.getGroupCall();
            if (groupCall != null && groupCall.A()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            a(false);
        } else if (this.T) {
            t7 t7Var3 = this.G;
            if (t7Var3 != null && t7Var3.y()) {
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
            ut4 ut4Var3 = this.p0;
            if (ut4Var3 != null) {
                ((rqa) ut4Var3).b(true);
            }
            this.f.addListener(new nt4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public nc1 getCapsuleBlobDrawable() {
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
        int i = p0c.d5;
        k0c k0cVar = this.q0;
        t7 t7Var = new t7(context, null, 0, p0c.u0(i, k0cVar), false, this.q0);
        this.G = t7Var;
        if (t7Var.getIconView() != null) {
            r1c.s(this.G.getIconView(), i, k0cVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(bm.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(wi6.M0(2131754800, null));
        this.G.setDelegate(new jt4(this));
        t7 t7Var2 = this.G;
        p0b p0bVar = new p0b();
        this.H = p0bVar;
        t7Var2.setIcon(p0bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), k0cVar);
        this.I = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ka2(this, (byte) 29));
        r7 A = this.G.A(0, 2131232387, wi6.M0(2131744747, null));
        r7[] r7VarArr = this.J;
        r7VarArr[0] = A;
        r7VarArr[1] = this.G.A(1, 2131232386, wi6.M0(2131744748, null));
        r7VarArr[2] = this.G.A(2, 2131232385, wi6.M0(2131744749, null));
        r7VarArr[3] = this.G.A(3, 2131232384, wi6.M0(2131744751, null));
        r7VarArr[4] = this.G.A(4, 2131232389, wi6.M0(2131744745, null));
        r7VarArr[5] = this.G.A(5, 2131232388, wi6.M0(2131744746, null));
        if (bm.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(bm.M(8.0f));
        addView(this.G, n6f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new bh3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new yt(this, (byte) 4));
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

    public final void k(pk6 pk6Var) {
        if (pk6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(pk6Var.h.K1);
                ck6 ck6Var = new ck6(2);
                ck6Var.H0(pk6Var.h);
                ck6Var.M0 = new f12(pk6Var, fc7.E0(pk6Var.h.k), (byte) 6);
                launchActivity.u0(ck6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        xcd xcdVar = this.L0;
        if (xcdVar != null) {
            xcdVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            uw7[] uw7VarArr = this.K0;
            uw7 uw7Var = uw7VarArr[i];
            if (uw7Var != null) {
                uw7Var.a();
                uw7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        qf1 qf1Var = this.O;
        if (qf1Var != null && qf1Var.g >= 1.0f) {
            this.O0 = false;
            bm.h3(new mt4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        ze2 ze2Var;
        int i;
        TLRPC.User user;
        int l;
        int i2;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        rd0 rd0Var = this.b0.a;
        if (rd0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            k02 k02Var = this.n;
            if (i3 == 4) {
                if (k02Var != null) {
                    ze2Var = k02Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    ze2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                ze2Var = VoIPService.getSharedInstance().groupCall;
                if (k02Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                ze2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (ze2Var != null) {
                ArrayList arrayList = ze2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    sd0 sd0Var = this.b0;
                    if (i6 < size) {
                        sd0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        sd0Var.b(i6, i, null);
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
            if (this.U == 4 && ze2Var != null) {
                if (!ze2Var.b.rtmp_stream) {
                    i5 = Math.min(3, ze2Var.e.size());
                }
                if (i5 == 0) {
                    l = 10;
                } else {
                    l = xr1.l(i5, 1, 24, 52);
                }
                int i9 = l + 3;
                qt4 qt4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) qt4Var.getLayoutParams()).leftMargin;
                    if (bm.M(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - bm.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        a73 a73Var = a73.f;
                        duration.setInterpolator(a73Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(a73Var);
                    }
                } else {
                    qt4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                qt4 qt4Var2 = this.d;
                float f2 = i9;
                int i11 = 36;
                if (ze2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                qt4Var2.setLayoutParams(n6f.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                qt4 qt4Var3 = this.e;
                if (ze2Var.k()) {
                    i11 = 90;
                }
                qt4Var3.setLayoutParams(n6f.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        rd0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            xcd xcdVar = new xcd(xw7.e(), this);
            xcdVar.b(xw7.L4);
            xcdVar.b(xw7.N4);
            this.L0 = xcdVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                xcd xcdVar2 = new xcd(xw7.f(i2), this);
                xcdVar2.b(xw7.h2);
                xcdVar2.b(xw7.i2);
                xcdVar2.b(xw7.j2);
                xcdVar2.b(xw7.x2);
                xcdVar2.b(xw7.D2);
                xcdVar2.b(xw7.x1);
                xcdVar2.b(xw7.H2);
                xcdVar2.b(xw7.g2);
                this.K0[i2] = xcdVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            xcd xcdVar3 = new xcd(xw7.e(), this);
            xcdVar3.b(xw7.R4);
            xcdVar3.b(xw7.w2);
            xcdVar3.b(xw7.E2);
            xcdVar3.b(xw7.W4);
            xcdVar3.b(xw7.V4);
            xcdVar3.b(xw7.G2);
            this.L0 = xcdVar3;
            if (eh6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !qh5.d()) {
                a(true);
            } else {
                k02 k02Var = this.n;
                if (k02Var != null && this.h.getSendMessagesHelper().A(k02Var.a()) != null && !j()) {
                    c(true);
                } else if (k02Var != null && k02Var.getGroupCall() != null && k02Var.getGroupCall().A() && !qh5.d() && !j()) {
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
            ArrayList arrayList = p0c.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            nc1 nc1Var = this.a;
            if (!nc1Var.u) {
                nc1Var.u = true;
                nc1Var.t = SystemClock.elapsedRealtime();
                tj2.e().a(60, nc1Var.F);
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
                cd9 cd9Var = this.E;
                if (!z) {
                    i = 29;
                }
                cd9Var.L(i);
                cd9 cd9Var2 = this.E;
                cd9Var2.J(cd9Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(bm.N(getStyleHeight()));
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
        nc1 nc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            cd9 cd9Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            cd9Var.L(i);
            cd9 cd9Var2 = this.E;
            cd9Var2.J(cd9Var2.f - 1, false, true);
            this.y.invalidate();
            p0c.E0().c(this.T);
            nc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            p0c.E0().a(0.0f);
            nc1Var.f(0.0f);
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
            bm.r(this.m0);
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
            q E0 = p0c.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            nc1 nc1Var = this.a;
            if (nc1Var.u) {
                nc1Var.u = false;
                tj2.e().h(nc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, bm.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.c(new tt4(this.s, groupCallMessage), true);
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
                this.U0.c(null, true);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        ze2 ze2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(wi6.M0(2131742865, null), false);
                } else if (sharedInstance.isConference() && (ze2Var = sharedInstance.groupCall) != null) {
                    if (ze2Var.e.size() <= 1) {
                        this.d.b(wi6.M0(2131751779, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(qi3.r(sharedInstance.getAccount(), qi3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(wi6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    k02 k02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (k02Var != null && k02Var.f() != null && k02Var.f().id == sharedInstance.getChat().id) {
                            TLRPC.Chat f = k02Var.f();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(wi6.M0(2131742921, null), false);
                                return;
                            }
                            boolean W = bf2.W(f);
                            qt4 qt4Var = this.d;
                            if (W) {
                                qt4Var.b(wi6.M0(2131742921, null), false);
                            } else {
                                qt4Var.b(wi6.M0(2131742780, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (k02Var != null && k02Var.i() != null && k02Var.i().id == user.id) {
                            this.d.setText(wi6.M0(2131745635, null));
                        } else {
                            this.d.setText(yx2.m(0, user.first_name, user.last_name));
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
            r7[] r7VarArr = this.J;
            if (i < r7VarArr.length) {
                k0c k0cVar = this.q0;
                if (!z3 && Math.abs(z2 - W0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = p0c.zi;
                    r7Var.a(p0c.u0(i2, k0cVar), p0c.u0(i2, k0cVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = p0c.y8;
                    r7Var2.a(p0c.u0(i3, k0cVar), p0c.u0(i3, k0cVar));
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
        qt4 qt4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        qt4 qt4Var2;
        TextView nextTextView2;
        qt4 qt4Var3;
        int i5;
        TextView nextTextView3;
        qt4 qt4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            nc1 nc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q E0 = p0c.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (nc1Var.u) {
                    nc1Var.u = false;
                    tj2.e().h(nc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                ul9 ul9Var = this.U0;
                if (ul9Var != null) {
                    ul9Var.c(null, true);
                }
            }
            this.U = i;
            pt4 pt4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            pt4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            sd0 sd0Var = this.b0;
            if (sd0Var != null) {
                sd0Var.setStyle(this.U);
                this.b0.setLayoutParams(n6f.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(n6f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != bm.N(getStyleHeight())) {
                setTopPadding(bm.N(getStyleHeight()));
            }
            k0c k0cVar = this.q0;
            if (i == 6) {
                this.w.setBackground(p0c.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.u0(p0c.Wk, k0cVar), p0c.u0(p0c.Xk, k0cVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(p0c.u7));
                while (true) {
                    qt4 qt4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = qt4Var5.getTextView();
                        } else {
                            nextTextView5 = qt4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            r1c.X(nextTextView5, p0c.u7, k0cVar);
                            nextTextView5.setTypeface(bm.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        qt4Var5.setLayoutParams(n6f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(p0c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(p0c.p7));
                int i8 = 0;
                while (true) {
                    qt4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = qt4Var4.getTextView();
                    } else {
                        nextTextView4 = qt4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        r1c.X(nextTextView4, p0c.o7, k0cVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                qt4Var4.setTag(Integer.valueOf(p0c.o7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(wi6.M0(2131754896, null));
                t7 t7Var = this.G;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(n6f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(p0c.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(p0c.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        qt4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = qt4Var3.getTextView();
                        } else {
                            nextTextView3 = qt4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            r1c.X(nextTextView3, p0c.n7, k0cVar);
                            nextTextView3.setTypeface(bm.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    qt4Var3.setTag(Integer.valueOf(p0c.n7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    k02 k02Var = this.n;
                    if (k02Var == null || k02Var.getGroupCall() == null || k02Var.getGroupCall().b == null || !k02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    sd0 sd0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    sd0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-bm.M(36.0f));
                        this.e.setTranslationX(-bm.M(36.0f));
                    }
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    t7 t7Var2 = this.G;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                        this.G.setTag(null);
                    }
                } else if (i == 1 || i == 3) {
                    this.w.setBackground(null);
                    p();
                    boolean hasRtmpStream = VoIPService.hasRtmpStream();
                    sd0 sd0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    sd0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    st4 st4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    st4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    cd9 cd9Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    cd9Var.L(i4);
                    cd9 cd9Var2 = this.E;
                    cd9Var2.J(cd9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = p0c.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!nc1Var.u) {
                        nc1Var.u = true;
                        nc1Var.t = SystemClock.elapsedRealtime();
                        tj2.e().a(60, nc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        qt4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = qt4Var2.getTextView();
                        } else {
                            nextTextView2 = qt4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            r1c.X(nextTextView2, p0c.u7, k0cVar);
                            nextTextView2.setTypeface(bm.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    qt4Var2.setTag(Integer.valueOf(p0c.u7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(n6f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(bm.M(88.0f), 0, bm.M(88.0f) + this.N, 0);
                    t7 t7Var3 = this.G;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(p0c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(p0c.p7));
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
                    qt4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = qt4Var.getTextView();
                    } else {
                        nextTextView = qt4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        r1c.X(nextTextView, p0c.o7, k0cVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                qt4Var.setTag(Integer.valueOf(p0c.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(n6f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(n6f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(n6f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(n6f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.G;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(wi6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(n6f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(n6f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(wi6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(ut4 ut4Var) {
        this.p0 = ut4Var;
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
        fd9 fd9Var = this.x;
        if (fd9Var != null) {
            fd9Var.setTranslationX(f);
        }
        qt4 qt4Var = this.d;
        if (qt4Var != null) {
            qt4Var.setTranslationX(f);
        }
        qt4 qt4Var2 = this.e;
        if (qt4Var2 != null) {
            qt4Var2.setTranslationX(f);
        }
        sd0 sd0Var = this.b0;
        if (sd0Var != null) {
            sd0Var.setTranslationX(f);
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
        vkc[] vkcVarArr;
        TextView nextTextView2;
        nc1 nc1Var = this.a;
        int i2 = nc1Var.A;
        if (i2 >= 0) {
            nc1Var.E = 1.0f;
            nc1Var.a(nc1.e(i2));
        }
        if (!i(MediaController.y().z(this.W), 1.0f)) {
            i = p0c.zi;
        } else {
            i = p0c.r7;
        }
        k0c k0cVar = this.q0;
        int u0 = p0c.u0(i, k0cVar);
        p0b p0bVar = this.H;
        if (p0bVar != null) {
            p0bVar.a.u(u0);
            Paint paint = p0bVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.G;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background != null && background == this.E0) {
                if (u0 != this.J0) {
                    this.J0 = u0;
                    p0c.F1(background, u0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.G;
                tx9 d0 = p0c.d0(436207615 & u0, 1, bm.M(14.0f));
                this.E0 = d0;
                t7Var2.setBackground(d0);
                this.J0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = p0c.u0(p0c.q7, k0cVar);
            if (this.F0 == null || u02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int u03 = p0c.u0(p0c.r7, k0cVar);
            if (this.G0 == null || u03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = u03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                qt4 qt4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = qt4Var.getTextView();
                } else {
                    nextTextView2 = qt4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(p0c.u0(p0c.r7, k0cVar));
                }
            }
        }
        qt4 qt4Var2 = this.d;
        if (qt4Var2 != null) {
            Object tag = qt4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    qt4 qt4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = qt4Var3.getTextView();
                    } else {
                        nextTextView = qt4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(p0c.u0(intValue, k0cVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (vkcVarArr = (vkc[]) ((Spanned) text).getSpans(0, text.length(), vkc.class)) != null) {
                            for (vkc vkcVar : vkcVarArr) {
                                vkcVar.b = p0c.u0(p0c.n7, k0cVar);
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

    public FragmentContextView(Context context, om3 om3Var, boolean z) {
        this(context, om3Var, null, z, null);
    }
}
