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
public class FragmentContextView extends FrameLayout implements uv7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tie {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ym5 E0;
    public ViewGroup F0;
    public long G0;
    public pa9 H;
    public wu9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public r7 J;
    public PorterDuffColorFilter J0;
    public axa K;
    public int K0;
    public v7 L;
    public int L0;
    public final p7[] M;
    public int M0;
    public FrameLayout N;
    public final vv7[] N0;
    public ImageView O;
    public fha O0;
    public vy0 P;
    public float P0;
    public int Q;
    public float Q0;
    public uf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public xa7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final ej9 X0;
    public int Y0;
    public final sc1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public xn8 c;
    public boolean c0;
    public ku4 d;
    public boolean d0;
    public ku4 e;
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
    public final o02 n;
    public l61 n0;
    public boolean o0;
    public final ju4 p0;
    public final int q0;
    public u6a r;
    public final boolean r0;
    public a6 s;
    public ou4 s0;
    public final wie t0;
    public boolean u0;
    public int v0;
    public View w;
    public final ju4 w0;
    public sa9 x;
    public final cp x0;
    public mu4 y;
    public final cp y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wie wieVar) {
        super(context);
        this.a = new sc1();
        this.M = new p7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new uo(false, true, true);
        this.p0 = new ju4(this, (byte) 0);
        this.q0 = b6f.w0;
        this.v0 = -1;
        this.w0 = new ju4(this, (byte) 1);
        this.x0 = new cp((int[]) null);
        this.y0 = new cp(new int[]{yv7.C});
        this.N0 = new vv7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new ej9(new eu4(this), h63.h, 450L);
        this.Y0 = 0;
        this.t0 = wieVar;
        this.h = eVar;
        if (eVar instanceof o02) {
            this.n = (o02) eVar;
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
        wie wieVar = this.t0;
        if (i == 4) {
            return aje.u0(aje.n7, wieVar);
        }
        if (i != 1 && i != 3) {
            return aje.u0(aje.o7, wieVar);
        }
        return aje.u0(aje.u7, wieVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7.e5(xa7Var.k)) {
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
        u6a u6aVar = new u6a(this, context);
        this.r = u6aVar;
        this.n0 = new l61(u6aVar);
        int i = nm.q.x;
        uo uoVar = this.m0;
        uoVar.N = i;
        uoVar.B = 0.4f;
        uoVar.setCallback(u6aVar);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        addView(this.r, nqh.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, nqh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = aje.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wie wieVar = this.t0;
        cke.s(imageView2, i2, wieVar, mode);
        ImageView imageView3 = this.b;
        xn8 xn8Var = new xn8(16);
        this.c = xn8Var;
        imageView3.setImageDrawable(xn8Var);
        this.b.setBackground(aje.d0(aje.u0(i2, wieVar) & 436207615, 1, nm.M(14.0f)));
        addView(this.b, nqh.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ne2 groupCall;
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
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i5 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i5 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i5, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i7 = sg6Var.e;
                                if (i7 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i7).S1().t(sg6Var.c, j2)) != null) {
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
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o02Var2 != null) {
                                    j3 = o02Var2.a();
                                }
                                if (xa7.E0(xa7Var.k) == j3) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                Bundle bundle = new Bundle();
                                if (fj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (fj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", xa7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ek6.f(i9).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i9).M.get(0);
                                            j = dk6Var.a;
                                            i3 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(sv5Var);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            pa9 pa9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (pa9Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var2 = fragmentContextView.H;
                                if (z3) {
                                    pa9Var2.I(0);
                                } else {
                                    pa9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        cke.B(this.x, aje.I(nm.M(22.0f), aje.u0(i2, wieVar)), cke.M(i2), wieVar);
        addView(this.x, nqh.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        ku4 ku4Var = new ku4(this, context, context, (byte) 0);
        this.d = ku4Var;
        addView(ku4Var, nqh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ku4 ku4Var2 = new ku4(this, context, context, (byte) 1);
        this.e = ku4Var2;
        addView(ku4Var2, nqh.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        uf1 uf1Var = new uf1();
        this.R = uf1Var;
        uf1Var.g = 1.0f;
        uf1Var.j = false;
        vy0 vy0Var = new vy0((byte) 3, context, this);
        this.P = vy0Var;
        vy0Var.setText(ki6.M0(2131742887, null));
        cke.X(this.P, aje.Bi, wieVar);
        vy0 vy0Var2 = this.P;
        int M = nm.M(16.0f);
        int i3 = aje.xi;
        int u0 = aje.u0(i3, wieVar);
        int i4 = aje.zi;
        int u02 = aje.u0(i4, wieVar);
        cke.R(vy0Var2, aje.h0(M, M, M, M, u0, u02, u02), cke.M(i3), cke.M(i4), wieVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(nm.o());
        this.P.setGravity(17);
        this.P.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(this.P, nqh.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ne2 groupCall;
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
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i5 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i5 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i5, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i7 = sg6Var.e;
                                if (i7 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i7).S1().t(sg6Var.c, j2)) != null) {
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
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o02Var2 != null) {
                                    j3 = o02Var2.a();
                                }
                                if (xa7.E0(xa7Var.k) == j3) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                Bundle bundle = new Bundle();
                                if (fj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (fj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", xa7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ek6.f(i9).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i9).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(sv5Var);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            pa9 pa9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (pa9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var2 = fragmentContextView.H;
                                if (z3) {
                                    pa9Var2.I(0);
                                } else {
                                    pa9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        int i5 = aje.r7;
        cke.s(imageView6, i5, wieVar, mode);
        this.N.addView(this.O, nqh.e(20, 20, 17));
        this.N.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.N.setContentDescription(ki6.M0(2131743298, null));
        this.N.setOnClickListener(new z20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        ie0 ie0Var = new ie0(context, false);
        this.e0 = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(21.0f));
        this.e0.setDelegate(new hu4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, nqh.e(108, 36, 51));
        this.H = new pa9(2131624348, nm.M(16.0f), nm.M(20.0f), true, null);
        mu4 mu4Var = new mu4(this, context);
        this.y = mu4Var;
        cke.s(mu4Var, aje.u7, wieVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ne2 groupCall;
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
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i52 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i52, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i7 = sg6Var.e;
                                if (i7 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i7).S1().t(sg6Var.c, j2)) != null) {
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
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o02Var2 != null) {
                                    j3 = o02Var2.a();
                                }
                                if (xa7.E0(xa7Var.k) == j3) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                Bundle bundle = new Bundle();
                                if (fj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (fj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", xa7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ek6.f(i9).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i9).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(sv5Var);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            pa9 pa9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (pa9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var2 = fragmentContextView.H;
                                if (z3) {
                                    pa9Var2.I(0);
                                } else {
                                    pa9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        cke.s(this.I, i5, wieVar, mode);
        this.I.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ne2 groupCall;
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
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i52 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i52, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i7 = sg6Var.e;
                                if (i7 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i7).S1().t(sg6Var.c, j2)) != null) {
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
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o02Var2 != null) {
                                    j3 = o02Var2.a();
                                }
                                if (xa7.E0(xa7Var.k) == j3) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                Bundle bundle = new Bundle();
                                if (fj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (fj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", xa7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ek6.f(i9).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i9).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(sv5Var);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            pa9 pa9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (pa9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var2 = fragmentContextView.H;
                                if (z3) {
                                    pa9Var2.I(0);
                                } else {
                                    pa9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        addView(a6Var, nqh.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ne2 groupCall;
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
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i52 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i52 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i52, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.a0;
                        if (i6 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i7 = sg6Var.e;
                                if (i7 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i7).S1().t(sg6Var.c, j2)) != null) {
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
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        return;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (o02Var2 != null) {
                                    j3 = o02Var2.a();
                                }
                                if (xa7.E0(xa7Var.k) == j3) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                Bundle bundle = new Bundle();
                                if (fj3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (fj3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", xa7Var.j1());
                                eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!ek6.f(i9).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i9).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            yv1 yv1Var = (yv1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(sv5Var);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            pa9 pa9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (pa9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var2 = fragmentContextView.H;
                                if (z3) {
                                    pa9Var2.I(0);
                                } else {
                                    pa9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        o02 o02Var = this.n;
        if (o02Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                mfa A = eVar.getSendMessagesHelper().A(o02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || o02Var.q() || ((visibleDialog instanceof sv5) && !((sv5) visibleDialog).L)) && A != null) {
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
                        this.f.setInterpolator(h63.f);
                        this.f.addListener(new iu4(this, (byte) 3));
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
                        ou4 ou4Var = this.s0;
                        if (ou4Var != null) {
                            ((pna) ou4Var).b(true);
                            ((pna) this.s0).b(false);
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
                            ou4 ou4Var2 = this.s0;
                            if (ou4Var2 != null) {
                                ((pna) ou4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new iu4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(nm.X2(ki6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof zm3;
        if (z2) {
            if (ek6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = ek6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        ju4 ju4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            nm.r(ju4Var);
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
            this.f.addListener(new iu4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new vma(getContext(), 1));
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
                this.f.addListener(new iu4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = ki6.M0(2131748479, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(ek6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                dk6 dk6Var = (dk6) arrayList.get(0);
                long E0 = xa7.E0(dk6Var.h.k);
                boolean D = fj3.D(E0);
                xa7 xa7Var = dk6Var.h;
                if (D) {
                    G = n6f.k(gj7.w1(xa7Var.K1).b2(Long.valueOf(E0)), true);
                    M0 = ki6.M0(2131753918, null);
                } else {
                    tub O0 = gj7.w1(xa7Var.K1).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = ki6.M0(2131753917, null);
                }
            } else {
                G = ki6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = ki6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                ku4 ku4Var = this.d;
                if (i3 == 0) {
                    nextTextView = ku4Var.getTextView();
                } else {
                    nextTextView = ku4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        ju4Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        d1c d1cVar;
        String str;
        int i3;
        if (i == yv7.M4) {
            d(false);
        } else if (i == yv7.H2) {
            e(false);
        } else {
            int i4 = yv7.O4;
            o02 o02Var = this.n;
            if (i == i4) {
                if (o02Var != null) {
                    if (o02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != yv7.j2 && i != yv7.i2 && i != yv7.h2 && i != yv7.E2) {
                int i5 = yv7.w2;
                if (i != i5 && i != yv7.x2 && i != yv7.G2) {
                    if (i == yv7.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            ne2 groupCall = o02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(ki6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    a1c a1cVar = groupCall.b;
                                    int i6 = a1cVar.participants_count;
                                    ku4 ku4Var = this.e;
                                    boolean z = a1cVar.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742981;
                                        } else {
                                            i3 = 2131748253;
                                        }
                                        ku4Var.b(ki6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        ku4Var.b(ki6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == yv7.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == yv7.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = yv7.W4;
                        sc1 sc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                aje.E0().a(Math.max(this.P0, this.Q0));
                                sc1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == yv7.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                aje.E0().a(Math.max(this.P0, this.Q0));
                                sc1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == yv7.g2 && this.a0 == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (d1cVar = (d1c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, sharedInstance.getChat())) {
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
        sg6 sg6Var = sg6.Q;
        cp cpVar = this.x0;
        int i = 0;
        if (sg6Var != null) {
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
                this.f.setInterpolator(h63.f);
                this.f.addListener(new iu4(this, (byte) 6));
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
                        this.f.setInterpolator(h63.f);
                        this.f.addListener(new iu4(this, (byte) 7));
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
                    this.f.setInterpolator(h63.f);
                    this.f.addListener(new iu4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        sg6 sg6Var2 = sg6.Q;
        if (sg6Var2 != null && this.a0 == 6) {
            ku4 ku4Var = this.d;
            a1c a1cVar = sg6Var2.s;
            if (a1cVar != null) {
                i = a1cVar.participants_count;
            }
            ku4Var.setText(ki6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        qzc qzcVar;
        int i2;
        String format;
        TextView nextTextView;
        o02 o02Var = this.n;
        if (o02Var != null && this.d != null) {
            b();
            long a = o02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) ek6.f(currentAccount).c.f(a);
            if (!this.u0) {
                ek6 f = ek6.f(currentAccount);
                xo6 xo6Var = f.K;
                if (xo6Var.h(a) < 0) {
                    xo6Var.k(a, Boolean.TRUE);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = f.getMessagesController().n1(a);
                    tLMethod.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod, new vw2(f, a, (byte) 3));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = b6f.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                qzcVar = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long G1 = xa7.G1(message.from_id);
                        if (qzcVar == null && G1 != e) {
                            qzcVar = gj7.w1(currentAccount).b2(Long.valueOf(G1));
                        }
                        i2++;
                    }
                }
                i = 0;
            } else {
                i = 0;
                qzcVar = null;
                i2 = 0;
            }
            if (this.v0 != i2) {
                this.v0 = i2;
                String M0 = ki6.M0(2131748479, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (ek6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && qzcVar != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = n6f.k(qzcVar, true);
                                String a0 = ki6.a0("SharingYouAndOtherName", null, 2131744924, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = ki6.M0(2131752107, null);
                                int i5 = i;
                                String G = ki6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = ki6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = n6f.k(qzcVar, true);
                            String G2 = ki6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = n6f.k(qzcVar, true);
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
                        ku4 ku4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = ku4Var.getTextView();
                        } else {
                            nextTextView = ku4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        o02 o02Var;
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
        xa7 xa7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        cp cpVar = this.x0;
        if (xa7Var != null && xa7Var.j1() != 0 && !xa7.Y4(xa7Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(nm.N(getStyleHeight()));
                ou4 ou4Var = this.s0;
                if (ou4Var != null) {
                    ((pna) ou4Var).b(true);
                    ((pna) this.s0).b(false);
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
                    ou4 ou4Var2 = this.s0;
                    if (ou4Var2 != null) {
                        ((pna) ou4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new iu4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            xn8 xn8Var = this.c;
            if (G) {
                xn8Var.a(false, !z2);
                this.b.setContentDescription(ki6.M0(2131754925, null));
            } else {
                xn8Var.a(true, !z2);
                this.b.setContentDescription(ki6.M0(2131754926, null));
            }
            if (this.U == xa7Var && i2 == 0) {
                return;
            }
            this.U = xa7Var;
            if (!xa7.e5(xa7Var.k) && !this.U.t4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (xa7Var.P0() > 600.0d ? 1 : (xa7Var.P0() == 600.0d ? 0 : -1));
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
                spannableStringBuilder = new SpannableStringBuilder(rh4.r(xa7Var.B1(true), " - ", xa7Var.D1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    ku4 ku4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = ku4Var.getTextView();
                    } else {
                        nextTextView2 = ku4Var.getNextTextView();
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
                spannableStringBuilder = new SpannableStringBuilder(rh4.r(xa7Var.B1(true), " ", xa7Var.D1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    ku4 ku4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = ku4Var2.getTextView();
                    } else {
                        nextTextView = ku4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), 0, xa7Var.B1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !rh5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (o02Var = this.n) != null && !rh5.d()) {
            ne2 groupCall = o02Var.getGroupCall();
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
            if (r7Var3 != null && r7Var3.y()) {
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
            cpVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            ou4 ou4Var3 = this.s0;
            if (ou4Var3 != null) {
                ((pna) ou4Var3).b(true);
            }
            this.f.addListener(new iu4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public sc1 getCapsuleBlobDrawable() {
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
        int i = aje.d5;
        wie wieVar = this.t0;
        r7 r7Var = new r7(context, null, 0, aje.u0(i, wieVar), false, this.t0);
        this.J = r7Var;
        if (r7Var.getIconView() != null) {
            cke.s(this.J.getIconView(), i, wieVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(nm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(ki6.M0(2131754800, null));
        this.J.setDelegate(new eu4(this));
        r7 r7Var2 = this.J;
        axa axaVar = new axa();
        this.K = axaVar;
        r7Var2.setIcon(axaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wieVar);
        this.L = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new fa2(this, (byte) 29));
        p7 A = this.J.A(0, 2131232388, ki6.M0(2131744719, null));
        p7[] p7VarArr = this.M;
        p7VarArr[0] = A;
        p7VarArr[1] = this.J.A(1, 2131232387, ki6.M0(2131744720, null));
        p7VarArr[2] = this.J.A(2, 2131232386, ki6.M0(2131744721, null));
        p7VarArr[3] = this.J.A(3, 2131232385, ki6.M0(2131744723, null));
        p7VarArr[4] = this.J.A(4, 2131232390, ki6.M0(2131744717, null));
        p7VarArr[5] = this.J.A(5, 2131232389, ki6.M0(2131744718, null));
        if (nm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(nm.M(8.0f));
        addView(this.J, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new uh3(this, fArr, (byte) 14));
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

    public final void k(dk6 dk6Var) {
        if (dk6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(dk6Var.h.K1);
                qj6 qj6Var = new qj6(2);
                qj6Var.O0(dk6Var.h);
                qj6Var.P0 = new j12(dk6Var, xa7.E0(dk6Var.h.k), (byte) 6);
                launchActivity.u0(qj6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        fha fhaVar = this.O0;
        if (fhaVar != null) {
            fhaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            vv7[] vv7VarArr = this.N0;
            vv7 vv7Var = vv7VarArr[i];
            if (vv7Var != null) {
                vv7Var.a();
                vv7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        uf1 uf1Var = this.R;
        if (uf1Var != null && uf1Var.g >= 1.0f) {
            this.R0 = false;
            nm.i3(new hu4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        ne2 ne2Var;
        int i;
        qzc qzcVar;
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
            o02 o02Var = this.n;
            if (i4 == 4) {
                if (o02Var != null) {
                    ne2Var = o02Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    ne2Var = null;
                }
                i = i5;
                qzcVar = null;
            } else if (VoIPService.getSharedInstance() != null) {
                ne2Var = VoIPService.getSharedInstance().groupCall;
                if (o02Var != null) {
                    qzcVar = null;
                } else {
                    qzcVar = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                ne2Var = null;
                i = i5;
                qzcVar = null;
            }
            int i6 = 0;
            if (ne2Var != null) {
                ArrayList arrayList = ne2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    ie0 ie0Var = this.e0;
                    if (i7 < size) {
                        ie0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        ie0Var.b(i7, i, null);
                    }
                }
            } else if (qzcVar != null) {
                this.e0.b(0, i, qzcVar);
                for (int i8 = 1; i8 < 3; i8++) {
                    this.e0.b(i8, i, null);
                }
            } else {
                for (int i9 = 0; i9 < 3; i9++) {
                    this.e0.b(i9, i, null);
                }
            }
            this.e0.a(z);
            if (this.a0 == 4 && ne2Var != null) {
                if (!ne2Var.b.rtmp_stream) {
                    i6 = Math.min(3, ne2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = mq1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                ku4 ku4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) ku4Var.getLayoutParams()).leftMargin;
                    if (nm.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - nm.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        h63 h63Var = h63.f;
                        duration.setInterpolator(h63Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(h63Var);
                    }
                } else {
                    ku4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                ku4 ku4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (ne2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                ku4Var2.setLayoutParams(nqh.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                ku4 ku4Var3 = this.e;
                if (ne2Var.k()) {
                    i12 = 90;
                }
                ku4Var3.setLayoutParams(nqh.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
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
            fha fhaVar = new fha(yv7.e(), this);
            fhaVar.b(yv7.M4);
            fhaVar.b(yv7.O4);
            this.O0 = fhaVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                fha fhaVar2 = new fha(yv7.f(i2), this);
                fhaVar2.b(yv7.h2);
                fhaVar2.b(yv7.i2);
                fhaVar2.b(yv7.j2);
                fhaVar2.b(yv7.x2);
                fhaVar2.b(yv7.D2);
                fhaVar2.b(yv7.x1);
                fhaVar2.b(yv7.H2);
                fhaVar2.b(yv7.g2);
                this.N0[i2] = fhaVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            fha fhaVar3 = new fha(yv7.e(), this);
            fhaVar3.b(yv7.S4);
            fhaVar3.b(yv7.w2);
            fhaVar3.b(yv7.E2);
            fhaVar3.b(yv7.X4);
            fhaVar3.b(yv7.W4);
            fhaVar3.b(yv7.G2);
            this.O0 = fhaVar3;
            if (sg6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !rh5.d()) {
                a(true);
            } else {
                o02 o02Var = this.n;
                if (o02Var != null && this.h.getSendMessagesHelper().A(o02Var.a()) != null && !j()) {
                    c(true);
                } else if (o02Var != null && o02Var.getGroupCall() != null && o02Var.getGroupCall().A() && !rh5.d() && !j()) {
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
            ArrayList arrayList = aje.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            sc1 sc1Var = this.a;
            if (!sc1Var.u) {
                sc1Var.u = true;
                sc1Var.t = SystemClock.elapsedRealtime();
                dj2.e().a(60, sc1Var.F);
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
                pa9 pa9Var = this.H;
                if (!z) {
                    i = 29;
                }
                pa9Var.L(i);
                pa9 pa9Var2 = this.H;
                pa9Var2.J(pa9Var2.f - 1, false, true);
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
        sc1 sc1Var = this.a;
        if (z2 != z) {
            this.S = z;
            pa9 pa9Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            pa9Var.L(i);
            pa9 pa9Var2 = this.H;
            pa9Var2.J(pa9Var2.f - 1, false, true);
            this.y.invalidate();
            aje.E0().c(this.W);
            sc1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            aje.E0().a(0.0f);
            sc1Var.f(0.0f);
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
            r E0 = aje.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            sc1 sc1Var = this.a;
            if (sc1Var.u) {
                sc1Var.u = false;
                dj2.e().h(sc1Var.F);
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
                    this.X0.c(new nu4(this.s, groupCallMessage), true);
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
        ne2 ne2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(ki6.M0(2131742837, null), false);
                } else if (sharedInstance.isConference() && (ne2Var = sharedInstance.groupCall) != null) {
                    if (ne2Var.e.size() <= 1) {
                        this.d.b(ki6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fj3.r(sharedInstance.getAccount(), fj3.n(((d1c) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(ki6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    tub chat = sharedInstance.getChat();
                    o02 o02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (o02Var != null && o02Var.e() != null && o02Var.e().id == sharedInstance.getChat().id) {
                            tub e = o02Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(ki6.M0(2131742893, null), false);
                                return;
                            }
                            boolean W = pe2.W(e);
                            ku4 ku4Var = this.d;
                            if (W) {
                                ku4Var.b(ki6.M0(2131742893, null), false);
                            } else {
                                ku4Var.b(ki6.M0(2131742752, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        qzc user = sharedInstance.getUser();
                        if (o02Var != null && o02Var.i() != null && o02Var.i().id == user.id) {
                            this.d.setText(ki6.M0(2131745607, null));
                        } else {
                            this.d.setText(hx2.m(0, user.first_name, user.last_name));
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
                wie wieVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    p7 p7Var = p7VarArr[i];
                    int i2 = aje.zi;
                    p7Var.a(aje.u0(i2, wieVar), aje.u0(i2, wieVar));
                } else {
                    p7 p7Var2 = p7VarArr[i];
                    int i3 = aje.y8;
                    p7Var2.a(aje.u0(i3, wieVar), aje.u0(i3, wieVar));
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
        ku4 ku4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        ku4 ku4Var2;
        TextView nextTextView2;
        ku4 ku4Var3;
        int i5;
        TextView nextTextView3;
        ku4 ku4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            sc1 sc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = aje.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (sc1Var.u) {
                    sc1Var.u = false;
                    dj2.e().h(sc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                ej9 ej9Var = this.X0;
                if (ej9Var != null) {
                    ej9Var.c(null, true);
                }
            }
            this.a0 = i;
            u6a u6aVar = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            u6aVar.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            ie0 ie0Var = this.e0;
            if (ie0Var != null) {
                ie0Var.setStyle(this.a0);
                this.e0.setLayoutParams(nqh.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(nqh.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != nm.N(getStyleHeight())) {
                setTopPadding(nm.N(getStyleHeight()));
            }
            wie wieVar = this.t0;
            if (i == 6) {
                this.w.setBackground(aje.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.u0(aje.Wk, wieVar), aje.u0(aje.Xk, wieVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(aje.u7));
                while (true) {
                    ku4 ku4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = ku4Var5.getTextView();
                        } else {
                            nextTextView5 = ku4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            cke.X(nextTextView5, aje.u7, wieVar);
                            nextTextView5.setTypeface(nm.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        ku4Var5.setLayoutParams(nqh.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(aje.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(aje.p7));
                int i8 = 0;
                while (true) {
                    ku4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = ku4Var4.getTextView();
                    } else {
                        nextTextView4 = ku4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        cke.X(nextTextView4, aje.o7, wieVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                ku4Var4.setTag(Integer.valueOf(aje.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(ki6.M0(2131754896, null));
                r7 r7Var = this.J;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(aje.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(aje.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        ku4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = ku4Var3.getTextView();
                        } else {
                            nextTextView3 = ku4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            cke.X(nextTextView3, aje.n7, wieVar);
                            nextTextView3.setTypeface(nm.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    ku4Var3.setTag(Integer.valueOf(aje.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    o02 o02Var = this.n;
                    if (o02Var == null || o02Var.getGroupCall() == null || o02Var.getGroupCall().b == null || !o02Var.getGroupCall().b.rtmp_stream) {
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
                    mu4 mu4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    mu4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    pa9 pa9Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    pa9Var.L(i4);
                    pa9 pa9Var2 = this.H;
                    pa9Var2.J(pa9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = aje.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!sc1Var.u) {
                        sc1Var.u = true;
                        sc1Var.t = SystemClock.elapsedRealtime();
                        dj2.e().a(60, sc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        ku4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = ku4Var2.getTextView();
                        } else {
                            nextTextView2 = ku4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            cke.X(nextTextView2, aje.u7, wieVar);
                            nextTextView2.setTypeface(nm.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    ku4Var2.setTag(Integer.valueOf(aje.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(nqh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(nm.M(88.0f), 0, nm.M(88.0f) + this.Q, 0);
                    r7 r7Var3 = this.J;
                    if (r7Var3 != null) {
                        r7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(aje.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(aje.p7));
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
                    ku4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = ku4Var.getTextView();
                    } else {
                        nextTextView = ku4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        cke.X(nextTextView, aje.o7, wieVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                ku4Var.setTag(Integer.valueOf(aje.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var4 = this.J;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(ki6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(ki6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(ou4 ou4Var) {
        this.s0 = ou4Var;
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
        sa9 sa9Var = this.x;
        if (sa9Var != null) {
            sa9Var.setTranslationX(f);
        }
        ku4 ku4Var = this.d;
        if (ku4Var != null) {
            ku4Var.setTranslationX(f);
        }
        ku4 ku4Var2 = this.e;
        if (ku4Var2 != null) {
            ku4Var2.setTranslationX(f);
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
        a3f[] a3fVarArr;
        TextView nextTextView2;
        sc1 sc1Var = this.a;
        int i2 = sc1Var.A;
        if (i2 >= 0) {
            sc1Var.E = 1.0f;
            sc1Var.a(sc1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = aje.zi;
        } else {
            i = aje.r7;
        }
        wie wieVar = this.t0;
        int u0 = aje.u0(i, wieVar);
        axa axaVar = this.K;
        if (axaVar != null) {
            axaVar.a.u(u0);
            Paint paint = axaVar.b;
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
                    aje.G1(background, u0 & 436207615, true);
                }
            } else {
                r7 r7Var2 = this.J;
                wu9 d0 = aje.d0(436207615 & u0, 1, nm.M(14.0f));
                this.H0 = d0;
                r7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = aje.u0(aje.q7, wieVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = aje.u0(aje.r7, wieVar);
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
                ku4 ku4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = ku4Var.getTextView();
                } else {
                    nextTextView2 = ku4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(aje.u0(aje.r7, wieVar));
                }
            }
        }
        ku4 ku4Var2 = this.d;
        if (ku4Var2 != null) {
            Object tag = ku4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    ku4 ku4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = ku4Var3.getTextView();
                    } else {
                        nextTextView = ku4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(aje.u0(intValue, wieVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (a3fVarArr = (a3f[]) ((Spanned) text).getSpans(0, text.length(), a3f.class)) != null) {
                            for (a3f a3fVar : a3fVarArr) {
                                a3fVar.b = aje.u0(aje.n7, wieVar);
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

    public FragmentContextView(Context context, zm3 zm3Var, boolean z) {
        this(context, zm3Var, null, z, null);
    }
}
