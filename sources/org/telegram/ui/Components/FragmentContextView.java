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
public class FragmentContextView extends FrameLayout implements ax7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, rle {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public an5 E0;
    public ViewGroup F0;
    public long G0;
    public ic9 H;
    public qw9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public r7 J;
    public PorterDuffColorFilter J0;
    public vya K;
    public int K0;
    public v7 L;
    public int L0;
    public final p7[] M;
    public int M0;
    public FrameLayout N;
    public final bx7[] N0;
    public ImageView O;
    public zia O0;
    public vy0 P;
    public float P0;
    public int Q;
    public float Q0;
    public vf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public dc7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final wk9 X0;
    public int Y0;
    public final tc1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public pp8 c;
    public boolean c0;
    public lu4 d;
    public boolean d0;
    public lu4 e;
    public ie0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final uo m0;
    public final p02 n;
    public m61 n0;
    public boolean o0;
    public final ku4 p0;
    public final int q0;
    public p8a r;
    public final boolean r0;
    public a6 s;
    public pu4 s0;
    public final ule t0;
    public boolean u0;
    public int v0;
    public View w;
    public final ku4 w0;
    public lc9 x;
    public final cp x0;
    public nu4 y;
    public final cp y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, ule uleVar) {
        super(context);
        this.a = new tc1();
        this.M = new p7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new uo(false, true, true);
        this.p0 = new ku4(this, (byte) 0);
        this.q0 = t9f.w0;
        this.v0 = -1;
        this.w0 = new ku4(this, (byte) 1);
        this.x0 = new cp((int[]) null);
        this.y0 = new cp(new int[]{ex7.C});
        this.N0 = new bx7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new wk9(new fu4(this), i63.h, 450L);
        this.Y0 = 0;
        this.t0 = uleVar;
        this.h = eVar;
        if (eVar instanceof p02) {
            this.n = (p02) eVar;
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
        ule uleVar = this.t0;
        if (i == 4) {
            return yle.u0(yle.n7, uleVar);
        }
        if (i != 1 && i != 3) {
            return yle.u0(yle.o7, uleVar);
        }
        return yle.u0(yle.u7, uleVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null && dc7.f5(dc7Var.k)) {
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
        p8a p8aVar = new p8a(this, context);
        this.r = p8aVar;
        this.n0 = new m61(p8aVar);
        int i = nm.q.x;
        uo uoVar = this.m0;
        uoVar.N = i;
        uoVar.B = 0.4f;
        uoVar.setCallback(p8aVar);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        addView(this.r, euh.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, euh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = yle.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ule uleVar = this.t0;
        ane.s(imageView2, i2, uleVar, mode);
        ImageView imageView3 = this.b;
        pp8 pp8Var = new pp8(16);
        this.c = pp8Var;
        imageView3.setImageDrawable(pp8Var);
        this.b.setBackground(yle.d0(yle.u0(i2, uleVar) & 436207615, 1, nm.M(14.0f)));
        addView(this.b, euh.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                oe2 groupCall;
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
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i5 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i5 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i5, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i7 = wg6Var.e;
                                if (i7 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i7).S1().t(wg6Var.c, j2)) != null) {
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
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (p02Var2 != null) {
                                    j3 = p02Var2.a();
                                }
                                if (dc7.E0(dc7Var.k) == j3) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                Bundle bundle = new Bundle();
                                if (gj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (gj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", dc7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!zk6.f(i9).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i9).M.get(0);
                                            j = yk6Var.a;
                                            i3 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(uv5Var);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            ic9 ic9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (ic9Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var2 = fragmentContextView.H;
                                if (z3) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        ane.B(this.x, yle.I(nm.M(22.0f), yle.u0(i2, uleVar)), ane.M(i2), uleVar);
        addView(this.x, euh.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        lu4 lu4Var = new lu4(this, context, context, (byte) 0);
        this.d = lu4Var;
        addView(lu4Var, euh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        lu4 lu4Var2 = new lu4(this, context, context, (byte) 1);
        this.e = lu4Var2;
        addView(lu4Var2, euh.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        vf1 vf1Var = new vf1();
        this.R = vf1Var;
        vf1Var.g = 1.0f;
        vf1Var.j = false;
        vy0 vy0Var = new vy0((byte) 3, context, this);
        this.P = vy0Var;
        vy0Var.setText(fj6.M0(2131742852, null));
        ane.X(this.P, yle.Bi, uleVar);
        vy0 vy0Var2 = this.P;
        int M = nm.M(16.0f);
        int i3 = yle.xi;
        int u0 = yle.u0(i3, uleVar);
        int i4 = yle.zi;
        int u02 = yle.u0(i4, uleVar);
        ane.R(vy0Var2, yle.h0(M, M, M, M, u0, u02, u02), ane.M(i3), ane.M(i4), uleVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(nm.o());
        this.P.setGravity(17);
        this.P.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(this.P, euh.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                oe2 groupCall;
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
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i5 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i5 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i5, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i7 = wg6Var.e;
                                if (i7 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i7).S1().t(wg6Var.c, j2)) != null) {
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
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (p02Var2 != null) {
                                    j3 = p02Var2.a();
                                }
                                if (dc7.E0(dc7Var.k) == j3) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                Bundle bundle = new Bundle();
                                if (gj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (gj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", dc7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!zk6.f(i9).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i9).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(uv5Var);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            ic9 ic9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (ic9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var2 = fragmentContextView.H;
                                if (z3) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        int i5 = yle.r7;
        ane.s(imageView6, i5, uleVar, mode);
        this.N.addView(this.O, euh.e(20, 20, 17));
        this.N.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.N.setContentDescription(fj6.M0(2131743264, null));
        this.N.setOnClickListener(new z20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        ie0 ie0Var = new ie0(context, false);
        this.e0 = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(21.0f));
        this.e0.setDelegate(new iu4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, euh.e(108, 36, 51));
        this.H = new ic9(2131624348, nm.M(16.0f), nm.M(20.0f), true, null);
        nu4 nu4Var = new nu4(this, context);
        this.y = nu4Var;
        ane.s(nu4Var, yle.u7, uleVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                oe2 groupCall;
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
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i52 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i52, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i7 = wg6Var.e;
                                if (i7 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i7).S1().t(wg6Var.c, j2)) != null) {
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
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (p02Var2 != null) {
                                    j3 = p02Var2.a();
                                }
                                if (dc7.E0(dc7Var.k) == j3) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                Bundle bundle = new Bundle();
                                if (gj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (gj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", dc7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!zk6.f(i9).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i9).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(uv5Var);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            ic9 ic9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (ic9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var2 = fragmentContextView.H;
                                if (z3) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        ane.s(this.I, i5, uleVar, mode);
        this.I.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                oe2 groupCall;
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
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i52 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i52, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i7 = wg6Var.e;
                                if (i7 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i7).S1().t(wg6Var.c, j2)) != null) {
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
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (p02Var2 != null) {
                                    j3 = p02Var2.a();
                                }
                                if (dc7.E0(dc7Var.k) == j3) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                Bundle bundle = new Bundle();
                                if (gj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (gj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", dc7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!zk6.f(i9).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i9).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(uv5Var);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            ic9 ic9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (ic9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var2 = fragmentContextView.H;
                                if (z3) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        a6 a6Var = new a6(getContext(), (byte) 16);
        this.s = a6Var;
        addView(a6Var, euh.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                oe2 groupCall;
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
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i52 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i52, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i7 = wg6Var.e;
                                if (i7 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i7).S1().t(wg6Var.c, j2)) != null) {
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
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (p02Var2 != null) {
                                    j3 = p02Var2.a();
                                }
                                if (dc7.E0(dc7Var.k) == j3) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                Bundle bundle = new Bundle();
                                if (gj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (gj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", dc7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!zk6.f(i9).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i9).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(uv5Var);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            ic9 ic9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (ic9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var2 = fragmentContextView.H;
                                if (z3) {
                                    ic9Var2.I(0);
                                } else {
                                    ic9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        p02 p02Var = this.n;
        if (p02Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                fha A = eVar.getSendMessagesHelper().A(p02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || p02Var.q() || ((visibleDialog instanceof uv5) && !((uv5) visibleDialog).L)) && A != null) {
                    A = null;
                }
                cp cpVar = this.x0;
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
                        cpVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(i63.f);
                        this.f.addListener(new ju4(this, (byte) 3));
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
                        setTopPadding(nm.N(getStyleHeight()));
                        pu4 pu4Var = this.s0;
                        if (pu4Var != null) {
                            ((kpa) pu4Var).b(true);
                            ((kpa) this.s0).b(false);
                        }
                    }
                    if (!this.W) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            cpVar.d();
                            this.f = new AnimatorSet();
                            pu4 pu4Var2 = this.s0;
                            if (pu4Var2 != null) {
                                ((kpa) pu4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new ju4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(nm.X2(fj6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof an3;
        if (z2) {
            if (zk6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = zk6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        ku4 ku4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            nm.r(ku4Var);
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
            this.f.addListener(new ju4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new roa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(nm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ju4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = fj6.M0(2131748476, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(zk6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                yk6 yk6Var = (yk6) arrayList.get(0);
                long E0 = dc7.E0(yk6Var.h.k);
                boolean D = gj3.D(E0);
                dc7 dc7Var = yk6Var.h;
                if (D) {
                    G = faf.k(mk7.w1(dc7Var.K1).b2(Long.valueOf(E0)), true);
                    M0 = fj6.M0(2131753918, null);
                } else {
                    bxb O0 = mk7.w1(dc7Var.K1).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = fj6.M0(2131753917, null);
                }
            } else {
                G = fj6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = fj6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                lu4 lu4Var = this.d;
                if (i3 == 0) {
                    nextTextView = lu4Var.getTextView();
                } else {
                    nextTextView = lu4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        ku4Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        u3c u3cVar;
        String str;
        int i3;
        if (i == ex7.M4) {
            d(false);
        } else if (i == ex7.H2) {
            e(false);
        } else {
            int i4 = ex7.O4;
            p02 p02Var = this.n;
            if (i == i4) {
                if (p02Var != null) {
                    if (p02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != ex7.j2 && i != ex7.i2 && i != ex7.h2 && i != ex7.E2) {
                int i5 = ex7.w2;
                if (i != i5 && i != ex7.x2 && i != ex7.G2) {
                    if (i == ex7.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            oe2 groupCall = p02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(fj6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    r3c r3cVar = groupCall.b;
                                    int i6 = r3cVar.participants_count;
                                    lu4 lu4Var = this.e;
                                    boolean z = r3cVar.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742946;
                                        } else {
                                            i3 = 2131748220;
                                        }
                                        lu4Var.b(fj6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        lu4Var.b(fj6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == ex7.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == ex7.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = ex7.W4;
                        tc1 tc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                yle.E0().a(Math.max(this.P0, this.Q0));
                                tc1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == ex7.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                yle.E0().a(Math.max(this.P0, this.Q0));
                                tc1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == ex7.g2 && this.a0 == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (u3cVar = (u3c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, sharedInstance.getChat())) {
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
        wg6 wg6Var = wg6.Q;
        cp cpVar = this.x0;
        int i = 0;
        if (wg6Var != null) {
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
                cpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(i63.f);
                this.f.addListener(new ju4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(i63.f);
                        this.f.addListener(new ju4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(nm.N(getStyleHeight()));
                        n();
                    }
                    this.W = true;
                    setVisibility(0);
                } else {
                    setTopPadding(nm.N(getStyleHeight()));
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
                    cpVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i63.f);
                    this.f.addListener(new ju4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        wg6 wg6Var2 = wg6.Q;
        if (wg6Var2 != null && this.a0 == 6) {
            lu4 lu4Var = this.d;
            r3c r3cVar = wg6Var2.s;
            if (r3cVar != null) {
                i = r3cVar.participants_count;
            }
            lu4Var.setText(fj6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        k2d k2dVar;
        int i2;
        String format;
        TextView nextTextView;
        p02 p02Var = this.n;
        if (p02Var != null && this.d != null) {
            b();
            long a = p02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) zk6.f(currentAccount).c.f(a);
            if (!this.u0) {
                zk6 f = zk6.f(currentAccount);
                sp6 sp6Var = f.K;
                if (sp6Var.h(a) < 0) {
                    sp6Var.k(a, Boolean.TRUE);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = f.getMessagesController().n1(a);
                    tLMethod.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod, new ww2(f, a, (byte) 3));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = t9f.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                k2dVar = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long G1 = dc7.G1(message.from_id);
                        if (k2dVar == null && G1 != e) {
                            k2dVar = mk7.w1(currentAccount).b2(Long.valueOf(G1));
                        }
                        i2++;
                    }
                }
                i = 0;
            } else {
                i = 0;
                k2dVar = null;
                i2 = 0;
            }
            if (this.v0 != i2) {
                this.v0 = i2;
                String M0 = fj6.M0(2131748476, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (zk6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && k2dVar != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = faf.k(k2dVar, true);
                                String a0 = fj6.a0("SharingYouAndOtherName", null, 2131744891, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = fj6.M0(2131752107, null);
                                int i5 = i;
                                String G = fj6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = fj6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = faf.k(k2dVar, true);
                            String G2 = fj6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = faf.k(k2dVar, true);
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
                        lu4 lu4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = lu4Var.getTextView();
                        } else {
                            nextTextView = lu4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        p02 p02Var;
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
        dc7 dc7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        cp cpVar = this.x0;
        if (dc7Var != null && dc7Var.j1() != 0 && !dc7.Z4(dc7Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(nm.N(getStyleHeight()));
                pu4 pu4Var = this.s0;
                if (pu4Var != null) {
                    ((kpa) pu4Var).b(true);
                    ((kpa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    cpVar.d();
                    this.f = new AnimatorSet();
                    pu4 pu4Var2 = this.s0;
                    if (pu4Var2 != null) {
                        ((kpa) pu4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ju4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            pp8 pp8Var = this.c;
            if (G) {
                pp8Var.a(false, !z2);
                this.b.setContentDescription(fj6.M0(2131754925, null));
            } else {
                pp8Var.a(true, !z2);
                this.b.setContentDescription(fj6.M0(2131754926, null));
            }
            if (this.U == dc7Var && i2 == 0) {
                return;
            }
            this.U = dc7Var;
            if (!dc7.f5(dc7Var.k) && !this.U.u4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (dc7Var.P0() > 600.0d ? 1 : (dc7Var.P0() == 600.0d ? 0 : -1));
                    r7 r7Var = this.J;
                    if (i3 >= 0) {
                        r7Var.setAlpha(1.0f);
                        this.J.setEnabled(true);
                        this.d.setPadding(0, 0, nm.M(44.0f) + this.Q, 0);
                        q(false);
                    } else {
                        r7Var.setAlpha(0.0f);
                        this.J.setEnabled(false);
                        this.d.setPadding(0, 0, this.Q, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.Q, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(sh4.r(dc7Var.B1(true), " - ", dc7Var.D1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    lu4 lu4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = lu4Var.getTextView();
                    } else {
                        nextTextView2 = lu4Var.getNextTextView();
                    }
                    if (nextTextView2 != null) {
                        nextTextView2.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            } else {
                this.c0 = false;
                r7 r7Var2 = this.J;
                if (r7Var2 != null) {
                    r7Var2.setAlpha(1.0f);
                    this.J.setEnabled(true);
                }
                this.d.setPadding(0, 0, nm.M(44.0f) + this.Q, 0);
                spannableStringBuilder = new SpannableStringBuilder(sh4.r(dc7Var.B1(true), " ", dc7Var.D1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    lu4 lu4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = lu4Var2.getTextView();
                    } else {
                        nextTextView = lu4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), 0, dc7Var.B1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !th5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (p02Var = this.n) != null && !th5.d()) {
            oe2 groupCall = p02Var.getGroupCall();
            if (groupCall != null && groupCall.A()) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            a(false);
        } else if (this.W) {
            r7 r7Var3 = this.J;
            if (r7Var3 != null && r7Var3.z()) {
                this.J.V(null, null);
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
            cpVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            pu4 pu4Var3 = this.s0;
            if (pu4Var3 != null) {
                ((kpa) pu4Var3).b(true);
            }
            this.f.addListener(new ju4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public tc1 getCapsuleBlobDrawable() {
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
        int i = yle.d5;
        ule uleVar = this.t0;
        r7 r7Var = new r7(context, null, 0, yle.u0(i, uleVar), false, this.t0);
        this.J = r7Var;
        if (r7Var.getIconView() != null) {
            ane.s(this.J.getIconView(), i, uleVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(nm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(fj6.M0(2131754800, null));
        this.J.setDelegate(new fu4(this));
        r7 r7Var2 = this.J;
        vya vyaVar = new vya();
        this.K = vyaVar;
        r7Var2.setIcon(vyaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), uleVar);
        this.L = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new ga2(this, (byte) 29));
        p7 B = this.J.B(0, 2131232388, fj6.M0(2131744686, null));
        p7[] p7VarArr = this.M;
        p7VarArr[0] = B;
        p7VarArr[1] = this.J.B(1, 2131232387, fj6.M0(2131744687, null));
        p7VarArr[2] = this.J.B(2, 2131232386, fj6.M0(2131744688, null));
        p7VarArr[3] = this.J.B(3, 2131232385, fj6.M0(2131744690, null));
        p7VarArr[4] = this.J.B(4, 2131232390, fj6.M0(2131744684, null));
        p7VarArr[5] = this.J.B(5, 2131232389, fj6.M0(2131744685, null));
        if (nm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(nm.M(8.0f));
        addView(this.J, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new vh3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new ku(this, (byte) 4));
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

    public final void k(yk6 yk6Var) {
        if (yk6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(yk6Var.h.K1);
                lk6 lk6Var = new lk6(2);
                lk6Var.O0(yk6Var.h);
                lk6Var.P0 = new k12(yk6Var, dc7.E0(yk6Var.h.k), (byte) 6);
                launchActivity.u0(lk6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        zia ziaVar = this.O0;
        if (ziaVar != null) {
            ziaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            bx7[] bx7VarArr = this.N0;
            bx7 bx7Var = bx7VarArr[i];
            if (bx7Var != null) {
                bx7Var.a();
                bx7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        vf1 vf1Var = this.R;
        if (vf1Var != null && vf1Var.g >= 1.0f) {
            this.R0 = false;
            nm.i3(new iu4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        oe2 oe2Var;
        int i;
        k2d k2dVar;
        int i2;
        int i3;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        he0 he0Var = this.e0.a;
        if (he0Var.f == null) {
            int i4 = this.a0;
            int i5 = this.q0;
            p02 p02Var = this.n;
            if (i4 == 4) {
                if (p02Var != null) {
                    oe2Var = p02Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    oe2Var = null;
                }
                i = i5;
                k2dVar = null;
            } else if (VoIPService.getSharedInstance() != null) {
                oe2Var = VoIPService.getSharedInstance().groupCall;
                if (p02Var != null) {
                    k2dVar = null;
                } else {
                    k2dVar = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                oe2Var = null;
                i = i5;
                k2dVar = null;
            }
            int i6 = 0;
            if (oe2Var != null) {
                ArrayList arrayList = oe2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    ie0 ie0Var = this.e0;
                    if (i7 < size) {
                        ie0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        ie0Var.b(i7, i, null);
                    }
                }
            } else if (k2dVar != null) {
                this.e0.b(0, i, k2dVar);
                for (int i8 = 1; i8 < 3; i8++) {
                    this.e0.b(i8, i, null);
                }
            } else {
                for (int i9 = 0; i9 < 3; i9++) {
                    this.e0.b(i9, i, null);
                }
            }
            this.e0.a(z);
            if (this.a0 == 4 && oe2Var != null) {
                if (!oe2Var.b.rtmp_stream) {
                    i6 = Math.min(3, oe2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = oq1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                lu4 lu4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) lu4Var.getLayoutParams()).leftMargin;
                    if (nm.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - nm.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        i63 i63Var = i63.f;
                        duration.setInterpolator(i63Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(i63Var);
                    }
                } else {
                    lu4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                lu4 lu4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (oe2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                lu4Var2.setLayoutParams(euh.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                lu4 lu4Var3 = this.e;
                if (oe2Var.k()) {
                    i12 = 90;
                }
                lu4Var3.setLayoutParams(euh.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
                return;
            }
            return;
        }
        he0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.r0) {
            zia ziaVar = new zia(ex7.e(), this);
            ziaVar.b(ex7.M4);
            ziaVar.b(ex7.O4);
            this.O0 = ziaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                zia ziaVar2 = new zia(ex7.f(i2), this);
                ziaVar2.b(ex7.h2);
                ziaVar2.b(ex7.i2);
                ziaVar2.b(ex7.j2);
                ziaVar2.b(ex7.x2);
                ziaVar2.b(ex7.D2);
                ziaVar2.b(ex7.x1);
                ziaVar2.b(ex7.H2);
                ziaVar2.b(ex7.g2);
                this.N0[i2] = ziaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            zia ziaVar3 = new zia(ex7.e(), this);
            ziaVar3.b(ex7.S4);
            ziaVar3.b(ex7.w2);
            ziaVar3.b(ex7.E2);
            ziaVar3.b(ex7.X4);
            ziaVar3.b(ex7.W4);
            ziaVar3.b(ex7.G2);
            this.O0 = ziaVar3;
            if (wg6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !th5.d()) {
                a(true);
            } else {
                p02 p02Var = this.n;
                if (p02Var != null && this.h.getSendMessagesHelper().A(p02Var.a()) != null && !j()) {
                    c(true);
                } else if (p02Var != null && p02Var.getGroupCall() != null && p02Var.getGroupCall().A() && !th5.d() && !j()) {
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
            ArrayList arrayList = yle.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            tc1 tc1Var = this.a;
            if (!tc1Var.u) {
                tc1Var.u = true;
                tc1Var.t = SystemClock.elapsedRealtime();
                ej2.e().a(60, tc1Var.F);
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
                ic9 ic9Var = this.H;
                if (!z) {
                    i = 29;
                }
                ic9Var.L(i);
                ic9 ic9Var2 = this.H;
                ic9Var2.J(ic9Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(nm.N(getStyleHeight()));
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
        tc1 tc1Var = this.a;
        if (z2 != z) {
            this.S = z;
            ic9 ic9Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            ic9Var.L(i);
            ic9 ic9Var2 = this.H;
            ic9Var2.J(ic9Var2.f - 1, false, true);
            this.y.invalidate();
            yle.E0().c(this.W);
            tc1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            yle.E0().a(0.0f);
            tc1Var.f(0.0f);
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
            nm.r(this.p0);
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
            r E0 = yle.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            tc1 tc1Var = this.a;
            if (tc1Var.u) {
                tc1Var.u = false;
                ej2.e().h(tc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, nm.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.a0;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.Y0++;
                if (!groupCallMessage.isOut()) {
                    this.X0.c(new ou4(this.s, groupCallMessage), true);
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
        oe2 oe2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(fj6.M0(2131742802, null), false);
                } else if (sharedInstance.isConference() && (oe2Var = sharedInstance.groupCall) != null) {
                    if (oe2Var.e.size() <= 1) {
                        this.d.b(fj6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(gj3.r(sharedInstance.getAccount(), gj3.n(((u3c) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(fj6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    bxb chat = sharedInstance.getChat();
                    p02 p02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (p02Var != null && p02Var.e() != null && p02Var.e().id == sharedInstance.getChat().id) {
                            bxb e = p02Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(fj6.M0(2131742858, null), false);
                                return;
                            }
                            boolean W = qe2.W(e);
                            lu4 lu4Var = this.d;
                            if (W) {
                                lu4Var.b(fj6.M0(2131742858, null), false);
                            } else {
                                lu4Var.b(fj6.M0(2131742717, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        k2d user = sharedInstance.getUser();
                        if (p02Var != null && p02Var.i() != null && p02Var.i().id == user.id) {
                            this.d.setText(fj6.M0(2131745574, null));
                        } else {
                            this.d.setText(jx2.m(0, user.first_name, user.last_name));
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
            p7[] p7VarArr = this.M;
            if (i < p7VarArr.length) {
                ule uleVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = yle.zi;
                    p7Var.a(yle.u0(i2, uleVar), yle.u0(i2, uleVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = yle.y8;
                    p7Var2.a(yle.u0(i3, uleVar), yle.u0(i3, uleVar));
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
        lu4 lu4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        lu4 lu4Var2;
        TextView nextTextView2;
        lu4 lu4Var3;
        int i5;
        TextView nextTextView3;
        lu4 lu4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            tc1 tc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = yle.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (tc1Var.u) {
                    tc1Var.u = false;
                    ej2.e().h(tc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                wk9 wk9Var = this.X0;
                if (wk9Var != null) {
                    wk9Var.c(null, true);
                }
            }
            this.a0 = i;
            p8a p8aVar = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            p8aVar.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            ie0 ie0Var = this.e0;
            if (ie0Var != null) {
                ie0Var.setStyle(this.a0);
                this.e0.setLayoutParams(euh.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(euh.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != nm.N(getStyleHeight())) {
                setTopPadding(nm.N(getStyleHeight()));
            }
            ule uleVar = this.t0;
            if (i == 6) {
                this.w.setBackground(yle.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.u0(yle.Wk, uleVar), yle.u0(yle.Xk, uleVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(yle.u7));
                while (true) {
                    lu4 lu4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = lu4Var5.getTextView();
                        } else {
                            nextTextView5 = lu4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            ane.X(nextTextView5, yle.u7, uleVar);
                            nextTextView5.setTypeface(nm.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        lu4Var5.setLayoutParams(euh.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(yle.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(yle.p7));
                int i8 = 0;
                while (true) {
                    lu4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = lu4Var4.getTextView();
                    } else {
                        nextTextView4 = lu4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        ane.X(nextTextView4, yle.o7, uleVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                lu4Var4.setTag(Integer.valueOf(yle.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(fj6.M0(2131754896, null));
                r7 r7Var = this.J;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(yle.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(yle.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        lu4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = lu4Var3.getTextView();
                        } else {
                            nextTextView3 = lu4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            ane.X(nextTextView3, yle.n7, uleVar);
                            nextTextView3.setTypeface(nm.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    lu4Var3.setTag(Integer.valueOf(yle.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    p02 p02Var = this.n;
                    if (p02Var == null || p02Var.getGroupCall() == null || p02Var.getGroupCall().b == null || !p02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    ie0 ie0Var2 = this.e0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    ie0Var2.setVisibility(i5);
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-nm.M(36.0f));
                        this.e.setTranslationX(-nm.M(36.0f));
                    }
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    r7 r7Var2 = this.J;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                        this.J.setTag(null);
                    }
                } else if (i == 1 || i == 3) {
                    this.w.setBackground(null);
                    p();
                    boolean hasRtmpStream = VoIPService.hasRtmpStream();
                    ie0 ie0Var3 = this.e0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    ie0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    nu4 nu4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    nu4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    ic9 ic9Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    ic9Var.L(i4);
                    ic9 ic9Var2 = this.H;
                    ic9Var2.J(ic9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = yle.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!tc1Var.u) {
                        tc1Var.u = true;
                        tc1Var.t = SystemClock.elapsedRealtime();
                        ej2.e().a(60, tc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        lu4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = lu4Var2.getTextView();
                        } else {
                            nextTextView2 = lu4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            ane.X(nextTextView2, yle.u7, uleVar);
                            nextTextView2.setTypeface(nm.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    lu4Var2.setTag(Integer.valueOf(yle.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(euh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(nm.M(88.0f), 0, nm.M(88.0f) + this.Q, 0);
                    r7 r7Var3 = this.J;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(yle.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(yle.p7));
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
                    lu4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = lu4Var.getTextView();
                    } else {
                        nextTextView = lu4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        ane.X(nextTextView, yle.o7, uleVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                lu4Var.setTag(Integer.valueOf(yle.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(euh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(euh.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.J;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(fj6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(euh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(fj6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(pu4 pu4Var) {
        this.s0 = pu4Var;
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
        lc9 lc9Var = this.x;
        if (lc9Var != null) {
            lc9Var.setTranslationX(f);
        }
        lu4 lu4Var = this.d;
        if (lu4Var != null) {
            lu4Var.setTranslationX(f);
        }
        lu4 lu4Var2 = this.e;
        if (lu4Var2 != null) {
            lu4Var2.setTranslationX(f);
        }
        ie0 ie0Var = this.e0;
        if (ie0Var != null) {
            ie0Var.setTranslationX(f);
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
        s6f[] s6fVarArr;
        TextView nextTextView2;
        tc1 tc1Var = this.a;
        int i2 = tc1Var.A;
        if (i2 >= 0) {
            tc1Var.E = 1.0f;
            tc1Var.a(tc1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = yle.zi;
        } else {
            i = yle.r7;
        }
        ule uleVar = this.t0;
        int u0 = yle.u0(i, uleVar);
        vya vyaVar = this.K;
        if (vyaVar != null) {
            vyaVar.a.u(u0);
            Paint paint = vyaVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        r7 r7Var = this.J;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background != null && background == this.H0) {
                if (u0 != this.M0) {
                    this.M0 = u0;
                    yle.G1(background, u0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.J;
                qw9 d0 = yle.d0(436207615 & u0, 1, nm.M(14.0f));
                this.H0 = d0;
                r7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = yle.u0(yle.q7, uleVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = yle.u0(yle.r7, uleVar);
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
                lu4 lu4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = lu4Var.getTextView();
                } else {
                    nextTextView2 = lu4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(yle.u0(yle.r7, uleVar));
                }
            }
        }
        lu4 lu4Var2 = this.d;
        if (lu4Var2 != null) {
            Object tag = lu4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    lu4 lu4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = lu4Var3.getTextView();
                    } else {
                        nextTextView = lu4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(yle.u0(intValue, uleVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (s6fVarArr = (s6f[]) ((Spanned) text).getSpans(0, text.length(), s6f.class)) != null) {
                            for (s6f s6fVar : s6fVarArr) {
                                s6fVar.b = yle.u0(yle.n7, uleVar);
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

    public FragmentContextView(Context context, an3 an3Var, boolean z) {
        this(context, an3Var, null, z, null);
    }
}
