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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public class FragmentContextView extends FrameLayout implements ss7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tue {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public wj5 E0;
    public ViewGroup F0;
    public long G0;
    public a79 H;
    public rq9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public dsa K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final ts7[] N0;
    public ImageView O;
    public r7g O0;
    public ky0 P;
    public float P0;
    public int Q;
    public float Q0;
    public gf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public z77 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final lf9 X0;
    public int Y0;
    public final ec1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public vk8 c;
    public boolean c0;
    public xr4 d;
    public boolean d0;
    public xr4 e;
    public de0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final wo m0;
    public final lz1 n;
    public a61 n0;
    public boolean o0;
    public final wr4 p0;
    public final int q0;
    public o2a r;
    public final boolean r0;
    public c6 s;
    public bs4 s0;
    public final wue t0;
    public boolean u0;
    public int v0;
    public View w;
    public final wr4 w0;
    public d79 x;
    public final ep x0;
    public zr4 y;
    public final ep y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wue wueVar) {
        super(context);
        this.a = new ec1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new wo(false, true, true);
        this.p0 = new wr4(this, (byte) 0);
        this.q0 = zhf.w0;
        this.v0 = -1;
        this.w0 = new wr4(this, (byte) 1);
        this.x0 = new ep((int[]) null);
        this.y0 = new ep(new int[]{ws7.C});
        this.N0 = new ts7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new lf9(new rr4(this), t43.h, 450L);
        this.Y0 = 0;
        this.t0 = wueVar;
        this.h = eVar;
        if (eVar instanceof lz1) {
            this.n = (lz1) eVar;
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
        wue wueVar = this.t0;
        if (i == 4) {
            return ave.u0(ave.n7, wueVar);
        }
        if (i != 1 && i != 3) {
            return ave.u0(ave.o7, wueVar);
        }
        return ave.u0(ave.u7, wueVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null && z77.f5(z77Var.k)) {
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
        o2a o2aVar = new o2a(this, context);
        this.r = o2aVar;
        this.n0 = new a61(o2aVar);
        int i = pm.q.x;
        wo woVar = this.m0;
        woVar.N = i;
        woVar.B = 0.4f;
        woVar.setCallback(o2aVar);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        addView(this.r, g2i.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, g2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = ave.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wue wueVar = this.t0;
        bwe.s(imageView2, i2, wueVar, mode);
        ImageView imageView3 = this.b;
        vk8 vk8Var = new vk8(16);
        this.c = vk8Var;
        imageView3.setImageDrawable(vk8Var);
        this.b.setBackground(ave.d0(ave.u0(i2, wueVar) & 436207615, 1, pm.M(14.0f)));
        addView(this.b, g2i.e(36, 36, 51));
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
                e0d t;
                int i4;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i6 = id6Var.e;
                                if (i6 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i6).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i5 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        return;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (lz1Var2 != null) {
                                    j3 = lz1Var2.a();
                                }
                                if (z77.E0(z77Var.k) == j3) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = z77.E0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (nth.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (nth.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", z77Var.j1());
                                eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ih6.f(i8).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i8).M.get(0);
                                            j = hh6Var.a;
                                            i3 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ks5Var);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            a79 a79Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (a79Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var2 = fragmentContextView.H;
                                if (z3) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        bwe.B(this.x, ave.I(pm.M(22.0f), ave.u0(i2, wueVar)), bwe.M(i2), wueVar);
        addView(this.x, g2i.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        xr4 xr4Var = new xr4(this, context, context, (byte) 0);
        this.d = xr4Var;
        addView(xr4Var, g2i.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        xr4 xr4Var2 = new xr4(this, context, context, (byte) 1);
        this.e = xr4Var2;
        addView(xr4Var2, g2i.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.R = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        ky0 ky0Var = new ky0((byte) 3, context, this);
        this.P = ky0Var;
        ky0Var.setText(rf6.M0(2131742850, null));
        bwe.X(this.P, ave.Bi, wueVar);
        ky0 ky0Var2 = this.P;
        int M = pm.M(16.0f);
        int i3 = ave.xi;
        int u0 = ave.u0(i3, wueVar);
        int i4 = ave.zi;
        int u02 = ave.u0(i4, wueVar);
        bwe.R(ky0Var2, ave.h0(M, M, M, M, u0, u02, u02), bwe.M(i3), bwe.M(i4), wueVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(pm.o());
        this.P.setGravity(17);
        this.P.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(this.P, g2i.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i6 = id6Var.e;
                                if (i6 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i6).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i5 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        return;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (lz1Var2 != null) {
                                    j3 = lz1Var2.a();
                                }
                                if (z77.E0(z77Var.k) == j3) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = z77.E0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (nth.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (nth.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", z77Var.j1());
                                eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ih6.f(i8).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i8).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ks5Var);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            a79 a79Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (a79Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var2 = fragmentContextView.H;
                                if (z3) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        int i5 = ave.r7;
        bwe.s(imageView6, i5, wueVar, mode);
        this.N.addView(this.O, g2i.e(20, 20, 17));
        this.N.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.N.setContentDescription(rf6.M0(2131743262, null));
        this.N.setOnClickListener(new u20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        de0 de0Var = new de0(context, false);
        this.e0 = de0Var;
        de0Var.setAvatarsTextSize(pm.M(21.0f));
        this.e0.setDelegate(new ur4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, g2i.e(108, 36, 51));
        this.H = new a79(2131624348, pm.M(16.0f), pm.M(20.0f), true, null);
        zr4 zr4Var = new zr4(this, context);
        this.y = zr4Var;
        bwe.s(zr4Var, ave.u7, wueVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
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
                e0d t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i6 = id6Var.e;
                                if (i6 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i6).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        return;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (lz1Var2 != null) {
                                    j3 = lz1Var2.a();
                                }
                                if (z77.E0(z77Var.k) == j3) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = z77.E0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (nth.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (nth.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", z77Var.j1());
                                eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ih6.f(i8).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i8).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ks5Var);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            a79 a79Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (a79Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var2 = fragmentContextView.H;
                                if (z3) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        bwe.s(this.I, i5, wueVar, mode);
        this.I.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i6 = id6Var.e;
                                if (i6 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i6).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        return;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (lz1Var2 != null) {
                                    j3 = lz1Var2.a();
                                }
                                if (z77.E0(z77Var.k) == j3) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = z77.E0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (nth.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (nth.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", z77Var.j1());
                                eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ih6.f(i8).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i8).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ks5Var);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            a79 a79Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (a79Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var2 = fragmentContextView.H;
                                if (z3) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        c6 c6Var = new c6(getContext(), (byte) 16);
        this.s = c6Var;
        addView(c6Var, g2i.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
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
                e0d t;
                int i42;
                byte b = r2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i6 = id6Var.e;
                                if (i6 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i6).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        long j3 = 0;
                        if (i52 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        return;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (lz1Var2 != null) {
                                    j3 = lz1Var2.a();
                                }
                                if (z77.E0(z77Var.k) == j3) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = z77.E0(z77Var.k);
                                Bundle bundle = new Bundle();
                                if (nth.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (nth.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", z77Var.j1());
                                eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ih6.f(i8).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i8).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            wu1 wu1Var = (wu1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(ks5Var);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            a79 a79Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (a79Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var2 = fragmentContextView.H;
                                if (z3) {
                                    a79Var2.I(0);
                                } else {
                                    a79Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        lz1 lz1Var = this.n;
        if (lz1Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                zaa A = eVar.getSendMessagesHelper().A(lz1Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || lz1Var.p() || ((visibleDialog instanceof ks5) && !((ks5) visibleDialog).L)) && A != null) {
                    A = null;
                }
                ep epVar = this.x0;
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
                        epVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(t43.f);
                        this.f.addListener(new vr4(this, (byte) 3));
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
                        setTopPadding(pm.N(getStyleHeight()));
                        bs4 bs4Var = this.s0;
                        if (bs4Var != null) {
                            ((yia) bs4Var).b(true);
                            ((yia) this.s0).b(false);
                        }
                    }
                    if (!this.W) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            epVar.d();
                            this.f = new AnimatorSet();
                            bs4 bs4Var2 = this.s0;
                            if (bs4Var2 != null) {
                                ((yia) bs4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new vr4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(pm.X2(rf6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof jl3;
        if (z2) {
            if (ih6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = ih6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        wr4 wr4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            pm.r(wr4Var);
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
            this.f.addListener(new vr4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new fia(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(pm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new vr4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = rf6.M0(2131748476, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(ih6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                hh6 hh6Var = (hh6) arrayList.get(0);
                long E0 = z77.E0(hh6Var.h.k);
                boolean D = nth.D(E0);
                z77 z77Var = hh6Var.h;
                if (D) {
                    G = iif.k(gg7.w1(z77Var.K1).b2(Long.valueOf(E0)), true);
                    M0 = rf6.M0(2131753918, null);
                } else {
                    iqb O0 = gg7.w1(z77Var.K1).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        G = O0.title;
                    } else {
                        G = "";
                    }
                    M0 = rf6.M0(2131753917, null);
                }
            } else {
                G = rf6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = rf6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                xr4 xr4Var = this.d;
                if (i3 == 0) {
                    nextTextView = xr4Var.getTextView();
                } else {
                    nextTextView = xr4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        wr4Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        xyb xybVar;
        String str;
        int i3;
        if (i == ws7.M4) {
            d(false);
        } else if (i == ws7.H2) {
            e(false);
        } else {
            int i4 = ws7.O4;
            lz1 lz1Var = this.n;
            if (i == i4) {
                if (lz1Var != null) {
                    if (lz1Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != ws7.j2 && i != ws7.i2 && i != ws7.h2 && i != ws7.E2) {
                int i5 = ws7.w2;
                if (i != i5 && i != ws7.x2 && i != ws7.G2) {
                    if (i == ws7.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            ed2 groupCall = lz1Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(rf6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    tyb tybVar = groupCall.b;
                                    int i6 = tybVar.participants_count;
                                    xr4 xr4Var = this.e;
                                    boolean z = tybVar.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742944;
                                        } else {
                                            i3 = 2131748220;
                                        }
                                        xr4Var.b(rf6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        xr4Var.b(rf6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == ws7.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == ws7.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = ws7.W4;
                        ec1 ec1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                ave.E0().a(Math.max(this.P0, this.Q0));
                                ec1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == ws7.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                ave.E0().a(Math.max(this.P0, this.Q0));
                                ec1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == ws7.g2 && this.a0 == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (xybVar = (xyb) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, sharedInstance.getChat())) {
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
        id6 id6Var = id6.Q;
        ep epVar = this.x0;
        int i = 0;
        if (id6Var != null) {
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
                epVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(t43.f);
                this.f.addListener(new vr4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(t43.f);
                        this.f.addListener(new vr4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(pm.N(getStyleHeight()));
                        n();
                    }
                    this.W = true;
                    setVisibility(0);
                } else {
                    setTopPadding(pm.N(getStyleHeight()));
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
                    epVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(t43.f);
                    this.f.addListener(new vr4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        id6 id6Var2 = id6.Q;
        if (id6Var2 != null && this.a0 == 6) {
            xr4 xr4Var = this.d;
            tyb tybVar = id6Var2.s;
            if (tybVar != null) {
                i = tybVar.participants_count;
            }
            xr4Var.setText(rf6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        s8d s8dVar;
        int i2;
        String format;
        TextView nextTextView;
        lz1 lz1Var = this.n;
        if (lz1Var != null && this.d != null) {
            b();
            long a = lz1Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) ih6.f(currentAccount).c.f(a);
            if (!this.u0) {
                ih6 f = ih6.f(currentAccount);
                bm6 bm6Var = f.K;
                if (bm6Var.h(a) < 0) {
                    bm6Var.k(a, Boolean.TRUE);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = f.getMessagesController().n1(a);
                    tLMethod.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod, new hv2(f, a, (byte) 3));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = zhf.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                s8dVar = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fac facVar = (fac) arrayList.get(i3);
                    mfc mfcVar = facVar.media;
                    if (mfcVar != null && facVar.date + mfcVar.period > currentTime) {
                        long G1 = z77.G1(facVar.from_id);
                        if (s8dVar == null && G1 != e) {
                            s8dVar = gg7.w1(currentAccount).b2(Long.valueOf(G1));
                        }
                        i2++;
                    }
                }
                i = 0;
            } else {
                i = 0;
                s8dVar = null;
                i2 = 0;
            }
            if (this.v0 != i2) {
                this.v0 = i2;
                String M0 = rf6.M0(2131748476, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (ih6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && s8dVar != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = iif.k(s8dVar, true);
                                String a0 = rf6.a0("SharingYouAndOtherName", null, 2131744891, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = rf6.M0(2131752107, null);
                                int i5 = i;
                                String G = rf6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = rf6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = iif.k(s8dVar, true);
                            String G2 = rf6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = iif.k(s8dVar, true);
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
                        xr4 xr4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = xr4Var.getTextView();
                        } else {
                            nextTextView = xr4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        lz1 lz1Var;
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
        z77 z77Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        ep epVar = this.x0;
        if (z77Var != null && z77Var.j1() != 0 && !z77.Z4(z77Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(pm.N(getStyleHeight()));
                bs4 bs4Var = this.s0;
                if (bs4Var != null) {
                    ((yia) bs4Var).b(true);
                    ((yia) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    epVar.d();
                    this.f = new AnimatorSet();
                    bs4 bs4Var2 = this.s0;
                    if (bs4Var2 != null) {
                        ((yia) bs4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new vr4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            vk8 vk8Var = this.c;
            if (G) {
                vk8Var.a(false, !z2);
                this.b.setContentDescription(rf6.M0(2131754925, null));
            } else {
                vk8Var.a(true, !z2);
                this.b.setContentDescription(rf6.M0(2131754926, null));
            }
            if (this.U == z77Var && i2 == 0) {
                return;
            }
            this.U = z77Var;
            if (!z77.f5(z77Var.k) && !this.U.u4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (z77Var.P0() > 600.0d ? 1 : (z77Var.P0() == 600.0d ? 0 : -1));
                    t7 t7Var = this.J;
                    if (i3 >= 0) {
                        t7Var.setAlpha(1.0f);
                        this.J.setEnabled(true);
                        this.d.setPadding(0, 0, pm.M(44.0f) + this.Q, 0);
                        q(false);
                    } else {
                        t7Var.setAlpha(0.0f);
                        this.J.setEnabled(false);
                        this.d.setPadding(0, 0, this.Q, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.Q, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(of4.s(z77Var.B1(true), " - ", z77Var.D1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    xr4 xr4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = xr4Var.getTextView();
                    } else {
                        nextTextView2 = xr4Var.getNextTextView();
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
                this.d.setPadding(0, 0, pm.M(44.0f) + this.Q, 0);
                spannableStringBuilder = new SpannableStringBuilder(of4.s(z77Var.B1(true), " ", z77Var.D1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    xr4 xr4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = xr4Var2.getTextView();
                    } else {
                        nextTextView = xr4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), 0, z77Var.B1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !we5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (lz1Var = this.n) != null && !we5.d()) {
            ed2 groupCall = lz1Var.getGroupCall();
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
            if (t7Var3 != null && t7Var3.z()) {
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
            epVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            bs4 bs4Var3 = this.s0;
            if (bs4Var3 != null) {
                ((yia) bs4Var3).b(true);
            }
            this.f.addListener(new vr4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public ec1 getCapsuleBlobDrawable() {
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
        int i = ave.d5;
        wue wueVar = this.t0;
        t7 t7Var = new t7(context, null, 0, ave.u0(i, wueVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            bwe.s(this.J.getIconView(), i, wueVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(pm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(rf6.M0(2131754800, null));
        this.J.setDelegate(new rr4(this));
        t7 t7Var2 = this.J;
        dsa dsaVar = new dsa();
        this.K = dsaVar;
        t7Var2.setIcon(dsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), wueVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new z82(this, (byte) 29));
        r7 B = this.J.B(0, 2131232388, rf6.M0(2131744684, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = B;
        r7VarArr[1] = this.J.B(1, 2131232387, rf6.M0(2131744685, null));
        r7VarArr[2] = this.J.B(2, 2131232386, rf6.M0(2131744686, null));
        r7VarArr[3] = this.J.B(3, 2131232385, rf6.M0(2131744688, null));
        r7VarArr[4] = this.J.B(4, 2131232390, rf6.M0(2131744682, null));
        r7VarArr[5] = this.J.B(5, 2131232389, rf6.M0(2131744683, null));
        if (pm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(pm.M(8.0f));
        addView(this.J, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new ug3(this, fArr, (byte) 13));
        this.J.setOnLongClickListener(new lu(this, (byte) 4));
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

    public final void k(hh6 hh6Var) {
        if (hh6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(hh6Var.h.K1);
                vg6 vg6Var = new vg6(2);
                vg6Var.O0(hh6Var.h);
                vg6Var.P0 = new g02(hh6Var, z77.E0(hh6Var.h.k), (byte) 6);
                launchActivity.u0(vg6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        r7g r7gVar = this.O0;
        if (r7gVar != null) {
            r7gVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ts7[] ts7VarArr = this.N0;
            ts7 ts7Var = ts7VarArr[i];
            if (ts7Var != null) {
                ts7Var.a();
                ts7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        gf1 gf1Var = this.R;
        if (gf1Var != null && gf1Var.g >= 1.0f) {
            this.R0 = false;
            pm.i3(new ur4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        ed2 ed2Var;
        int i;
        s8d s8dVar;
        int i2;
        int i3;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        ce0 ce0Var = this.e0.a;
        if (ce0Var.f == null) {
            int i4 = this.a0;
            int i5 = this.q0;
            lz1 lz1Var = this.n;
            if (i4 == 4) {
                if (lz1Var != null) {
                    ed2Var = lz1Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    ed2Var = null;
                }
                i = i5;
                s8dVar = null;
            } else if (VoIPService.getSharedInstance() != null) {
                ed2Var = VoIPService.getSharedInstance().groupCall;
                if (lz1Var != null) {
                    s8dVar = null;
                } else {
                    s8dVar = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                ed2Var = null;
                i = i5;
                s8dVar = null;
            }
            int i6 = 0;
            if (ed2Var != null) {
                ArrayList arrayList = ed2Var.e;
                int size = arrayList.size();
                for (int i7 = 0; i7 < 3; i7++) {
                    de0 de0Var = this.e0;
                    if (i7 < size) {
                        de0Var.b(i7, i, (TLObject) arrayList.get(i7));
                    } else {
                        de0Var.b(i7, i, null);
                    }
                }
            } else if (s8dVar != null) {
                this.e0.b(0, i, s8dVar);
                for (int i8 = 1; i8 < 3; i8++) {
                    this.e0.b(i8, i, null);
                }
            } else {
                for (int i9 = 0; i9 < 3; i9++) {
                    this.e0.b(i9, i, null);
                }
            }
            this.e0.a(z);
            if (this.a0 == 4 && ed2Var != null) {
                if (!ed2Var.b.rtmp_stream) {
                    i6 = Math.min(3, ed2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = vp1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                xr4 xr4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) xr4Var.getLayoutParams()).leftMargin;
                    if (pm.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - pm.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        t43 t43Var = t43.f;
                        duration.setInterpolator(t43Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(t43Var);
                    }
                } else {
                    xr4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                xr4 xr4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (ed2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                xr4Var2.setLayoutParams(g2i.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                xr4 xr4Var3 = this.e;
                if (ed2Var.k()) {
                    i12 = 90;
                }
                xr4Var3.setLayoutParams(g2i.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
                return;
            }
            return;
        }
        ce0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.r0) {
            r7g r7gVar = new r7g(ws7.e(), this);
            r7gVar.b(ws7.M4);
            r7gVar.b(ws7.O4);
            this.O0 = r7gVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                r7g r7gVar2 = new r7g(ws7.f(i2), this);
                r7gVar2.b(ws7.h2);
                r7gVar2.b(ws7.i2);
                r7gVar2.b(ws7.j2);
                r7gVar2.b(ws7.x2);
                r7gVar2.b(ws7.D2);
                r7gVar2.b(ws7.x1);
                r7gVar2.b(ws7.H2);
                r7gVar2.b(ws7.g2);
                this.N0[i2] = r7gVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            r7g r7gVar3 = new r7g(ws7.e(), this);
            r7gVar3.b(ws7.S4);
            r7gVar3.b(ws7.w2);
            r7gVar3.b(ws7.E2);
            r7gVar3.b(ws7.X4);
            r7gVar3.b(ws7.W4);
            r7gVar3.b(ws7.G2);
            this.O0 = r7gVar3;
            if (id6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !we5.d()) {
                a(true);
            } else {
                lz1 lz1Var = this.n;
                if (lz1Var != null && this.h.getSendMessagesHelper().A(lz1Var.a()) != null && !j()) {
                    c(true);
                } else if (lz1Var != null && lz1Var.getGroupCall() != null && lz1Var.getGroupCall().A() && !we5.d() && !j()) {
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
            ArrayList arrayList = ave.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ec1 ec1Var = this.a;
            if (!ec1Var.u) {
                ec1Var.u = true;
                ec1Var.t = SystemClock.elapsedRealtime();
                sh2.e().a(60, ec1Var.F);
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
                a79 a79Var = this.H;
                if (!z) {
                    i = 29;
                }
                a79Var.L(i);
                a79 a79Var2 = this.H;
                a79Var2.J(a79Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(pm.N(getStyleHeight()));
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
        ec1 ec1Var = this.a;
        if (z2 != z) {
            this.S = z;
            a79 a79Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            a79Var.L(i);
            a79 a79Var2 = this.H;
            a79Var2.J(a79Var2.f - 1, false, true);
            this.y.invalidate();
            ave.E0().c(this.W);
            ec1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            ave.E0().a(0.0f);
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
        if (this.o0) {
            pm.r(this.p0);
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
            r E0 = ave.E0();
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
                sh2.e().h(ec1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, pm.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.a0;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.Y0++;
                if (!groupCallMessage.isOut()) {
                    this.X0.c(new as4(this.s, groupCallMessage), true);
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
        ed2 ed2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(rf6.M0(2131742800, null), false);
                } else if (sharedInstance.isConference() && (ed2Var = sharedInstance.groupCall) != null) {
                    if (ed2Var.e.size() <= 1) {
                        this.d.b(rf6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(nth.r(sharedInstance.getAccount(), nth.n(((xyb) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(rf6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    iqb chat = sharedInstance.getChat();
                    lz1 lz1Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (lz1Var != null && lz1Var.g() != null && lz1Var.g().id == sharedInstance.getChat().id) {
                            iqb g = lz1Var.g();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(rf6.M0(2131742856, null), false);
                                return;
                            }
                            boolean W = gd2.W(g);
                            xr4 xr4Var = this.d;
                            if (W) {
                                xr4Var.b(rf6.M0(2131742856, null), false);
                            } else {
                                xr4Var.b(rf6.M0(2131742715, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        s8d user = sharedInstance.getUser();
                        if (lz1Var != null && lz1Var.h() != null && lz1Var.h().id == user.id) {
                            this.d.setText(rf6.M0(2131745574, null));
                        } else {
                            this.d.setText(uv2.m(0, user.first_name, user.last_name));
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
                wue wueVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = ave.zi;
                    r7Var.a(ave.u0(i2, wueVar), ave.u0(i2, wueVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = ave.y8;
                    r7Var2.a(ave.u0(i3, wueVar), ave.u0(i3, wueVar));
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
        xr4 xr4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        xr4 xr4Var2;
        TextView nextTextView2;
        xr4 xr4Var3;
        int i5;
        TextView nextTextView3;
        xr4 xr4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            ec1 ec1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = ave.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (ec1Var.u) {
                    ec1Var.u = false;
                    sh2.e().h(ec1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                lf9 lf9Var = this.X0;
                if (lf9Var != null) {
                    lf9Var.c(null, true);
                }
            }
            this.a0 = i;
            o2a o2aVar = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            o2aVar.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            de0 de0Var = this.e0;
            if (de0Var != null) {
                de0Var.setStyle(this.a0);
                this.e0.setLayoutParams(g2i.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(g2i.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != pm.N(getStyleHeight())) {
                setTopPadding(pm.N(getStyleHeight()));
            }
            wue wueVar = this.t0;
            if (i == 6) {
                this.w.setBackground(ave.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.u0(ave.Wk, wueVar), ave.u0(ave.Xk, wueVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(ave.u7));
                while (true) {
                    xr4 xr4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = xr4Var5.getTextView();
                        } else {
                            nextTextView5 = xr4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            bwe.X(nextTextView5, ave.u7, wueVar);
                            nextTextView5.setTypeface(pm.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        xr4Var5.setLayoutParams(g2i.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(ave.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ave.p7));
                int i8 = 0;
                while (true) {
                    xr4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = xr4Var4.getTextView();
                    } else {
                        nextTextView4 = xr4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        bwe.X(nextTextView4, ave.o7, wueVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                xr4Var4.setTag(Integer.valueOf(ave.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(rf6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(ave.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(ave.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        xr4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = xr4Var3.getTextView();
                        } else {
                            nextTextView3 = xr4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            bwe.X(nextTextView3, ave.n7, wueVar);
                            nextTextView3.setTypeface(pm.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    xr4Var3.setTag(Integer.valueOf(ave.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    lz1 lz1Var = this.n;
                    if (lz1Var == null || lz1Var.getGroupCall() == null || lz1Var.getGroupCall().b == null || !lz1Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    de0 de0Var2 = this.e0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    de0Var2.setVisibility(i5);
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-pm.M(36.0f));
                        this.e.setTranslationX(-pm.M(36.0f));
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
                    de0 de0Var3 = this.e0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    de0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.e0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    zr4 zr4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    zr4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    a79 a79Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    a79Var.L(i4);
                    a79 a79Var2 = this.H;
                    a79Var2.J(a79Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = ave.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!ec1Var.u) {
                        ec1Var.u = true;
                        ec1Var.t = SystemClock.elapsedRealtime();
                        sh2.e().a(60, ec1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        xr4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = xr4Var2.getTextView();
                        } else {
                            nextTextView2 = xr4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            bwe.X(nextTextView2, ave.u7, wueVar);
                            nextTextView2.setTypeface(pm.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    xr4Var2.setTag(Integer.valueOf(ave.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(g2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(pm.M(88.0f), 0, pm.M(88.0f) + this.Q, 0);
                    t7 t7Var3 = this.J;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(ave.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ave.p7));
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
                    xr4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = xr4Var.getTextView();
                    } else {
                        nextTextView = xr4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        bwe.X(nextTextView, ave.o7, wueVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                xr4Var.setTag(Integer.valueOf(ave.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.J;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(rf6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(rf6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(bs4 bs4Var) {
        this.s0 = bs4Var;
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
        d79 d79Var = this.x;
        if (d79Var != null) {
            d79Var.setTranslationX(f);
        }
        xr4 xr4Var = this.d;
        if (xr4Var != null) {
            xr4Var.setTranslationX(f);
        }
        xr4 xr4Var2 = this.e;
        if (xr4Var2 != null) {
            xr4Var2.setTranslationX(f);
        }
        de0 de0Var = this.e0;
        if (de0Var != null) {
            de0Var.setTranslationX(f);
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
        xef[] xefVarArr;
        TextView nextTextView2;
        ec1 ec1Var = this.a;
        int i2 = ec1Var.A;
        if (i2 >= 0) {
            ec1Var.E = 1.0f;
            ec1Var.a(ec1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = ave.zi;
        } else {
            i = ave.r7;
        }
        wue wueVar = this.t0;
        int u0 = ave.u0(i, wueVar);
        dsa dsaVar = this.K;
        if (dsaVar != null) {
            dsaVar.a.u(u0);
            Paint paint = dsaVar.b;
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
                    ave.G1(background, u0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.J;
                rq9 d0 = ave.d0(436207615 & u0, 1, pm.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = ave.u0(ave.q7, wueVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = ave.u0(ave.r7, wueVar);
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
                xr4 xr4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = xr4Var.getTextView();
                } else {
                    nextTextView2 = xr4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(ave.u0(ave.r7, wueVar));
                }
            }
        }
        xr4 xr4Var2 = this.d;
        if (xr4Var2 != null) {
            Object tag = xr4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    xr4 xr4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = xr4Var3.getTextView();
                    } else {
                        nextTextView = xr4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(ave.u0(intValue, wueVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (xefVarArr = (xef[]) ((Spanned) text).getSpans(0, text.length(), xef.class)) != null) {
                            for (xef xefVar : xefVarArr) {
                                xefVar.b = ave.u0(ave.n7, wueVar);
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

    public FragmentContextView(Context context, jl3 jl3Var, boolean z) {
        this(context, jl3Var, null, z, null);
    }
}
