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
public class FragmentContextView extends FrameLayout implements f38, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, e8c {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ws5 E0;
    public ViewGroup F0;
    public long G0;
    public vj9 H;
    public l4a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public j8b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final g38[] N0;
    public ImageView O;
    public qra O0;
    public a01 P;
    public float P0;
    public int Q;
    public float Q0;
    public jh1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public fi7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final os9 X0;
    public int Y0;
    public final ge1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public mw8 c;
    public boolean c0;
    public qy4 d;
    public boolean d0;
    public qy4 e;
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
    public final q22 n;
    public v71 n0;
    public boolean o0;
    public final oy4 p0;
    public final int q0;
    public py4 r;
    public final boolean r0;
    public b6 s;
    public uy4 s0;
    public final h8c t0;
    public boolean u0;
    public int v0;
    public View w;
    public final z04 w0;
    public yj9 x;
    public final rp x0;
    public sy4 y;
    public final rp y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, h8c h8cVar) {
        super(context);
        this.a = new ge1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new jp(false, true, true);
        this.p0 = new oy4(this);
        this.q0 = hwc.w0;
        this.v0 = -1;
        this.w0 = new z04(this, (byte) 9);
        this.x0 = new rp((int[]) null);
        this.y0 = new rp(new int[]{j38.C});
        this.N0 = new g38[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new os9(new jy4(this), m93.h, 450L);
        this.Y0 = 0;
        this.t0 = h8cVar;
        this.h = eVar;
        if (eVar instanceof q22) {
            this.n = (q22) eVar;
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
        h8c h8cVar = this.t0;
        if (i == 4) {
            return l8c.u0(l8c.n7, h8cVar);
        }
        if (i != 1 && i != 3) {
            return l8c.u0(l8c.o7, h8cVar);
        }
        return l8c.u0(l8c.u7, h8cVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7.d5(fi7Var.k)) {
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
        py4 py4Var = new py4(this, context);
        this.r = py4Var;
        this.n0 = new v71(py4Var);
        int i = cn.q.x;
        jp jpVar = this.m0;
        jpVar.N = i;
        jpVar.B = 0.4f;
        jpVar.setCallback(py4Var);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        addView(this.r, mgf.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, mgf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = l8c.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        h8c h8cVar = this.t0;
        n9c.s(imageView2, i2, h8cVar, mode);
        ImageView imageView3 = this.b;
        mw8 mw8Var = new mw8(16);
        this.c = mw8Var;
        imageView3.setImageDrawable(mw8Var);
        this.b.setBackground(l8c.d0(l8c.u0(i2, h8cVar) & 436207615, 1, cn.M(14.0f)));
        addView(this.b, mgf.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                fh2 groupCall;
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
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i6 = fn6Var.e;
                                if (i6 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i6).R1().t(fn6Var.c, j3)) != null) {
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
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (q22Var2 != null) {
                                    j4 = q22Var2.a();
                                }
                                if (fi7.E0(fi7Var.k) == j4) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                Bundle bundle = new Bundle();
                                if (km3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (km3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fi7Var.i1());
                                eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!sq6.f(i8).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i8).M.get(0);
                                            j = rq6Var.a;
                                            i3 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            yx1 yx1Var = (yx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(q16Var);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vj9 vj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (vj9Var.L(i4)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        n9c.B(this.x, l8c.I(cn.M(22.0f), l8c.u0(i2, h8cVar)), n9c.M(i2), h8cVar);
        addView(this.x, mgf.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        qy4 qy4Var = new qy4(this, context, context, (byte) 0);
        this.d = qy4Var;
        addView(qy4Var, mgf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        qy4 qy4Var2 = new qy4(this, context, context, (byte) 1);
        this.e = qy4Var2;
        addView(qy4Var2, mgf.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        jh1 jh1Var = new jh1();
        this.R = jh1Var;
        jh1Var.g = 1.0f;
        jh1Var.j = false;
        a01 a01Var = new a01((byte) 3, context, this);
        this.P = a01Var;
        a01Var.setText(xo6.M0(2131742884, null));
        n9c.X(this.P, l8c.Bi, h8cVar);
        a01 a01Var2 = this.P;
        int M = cn.M(16.0f);
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, h8cVar);
        int i4 = l8c.zi;
        int u02 = l8c.u0(i4, h8cVar);
        n9c.R(a01Var2, l8c.h0(M, M, M, M, u0, u02, u02), n9c.M(i3), n9c.M(i4), h8cVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(cn.o());
        this.P.setGravity(17);
        this.P.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(this.P, mgf.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                fh2 groupCall;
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
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i6 = fn6Var.e;
                                if (i6 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i6).R1().t(fn6Var.c, j3)) != null) {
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
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (q22Var2 != null) {
                                    j4 = q22Var2.a();
                                }
                                if (fi7.E0(fi7Var.k) == j4) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                Bundle bundle = new Bundle();
                                if (km3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (km3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fi7Var.i1());
                                eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                return;
                            }
                            return;
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i5 == 2) {
                            int i7 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!sq6.f(i8).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i8).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                return;
                            }
                        } else if (i5 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i5 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i5 == 5) {
                            yx1 yx1Var = (yx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(q16Var);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vj9 vj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        int i5 = l8c.r7;
        n9c.s(imageView6, i5, h8cVar, mode);
        this.N.addView(this.O, mgf.e(20, 20, 17));
        this.N.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.N.setContentDescription(xo6.M0(2131743295, null));
        this.N.setOnClickListener(new q30((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        df0 df0Var = new df0(context, false);
        this.e0 = df0Var;
        df0Var.setAvatarsTextSize(cn.M(21.0f));
        this.e0.setDelegate(new my4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, mgf.e(108, 36, 51));
        this.H = new vj9(2131624348, cn.M(16.0f), cn.M(20.0f), true, null);
        sy4 sy4Var = new sy4(this, context);
        this.y = sy4Var;
        n9c.s(sy4Var, l8c.u7, h8cVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                fh2 groupCall;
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
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i6 = fn6Var.e;
                                if (i6 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i6).R1().t(fn6Var.c, j3)) != null) {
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
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (q22Var2 != null) {
                                    j4 = q22Var2.a();
                                }
                                if (fi7.E0(fi7Var.k) == j4) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                Bundle bundle = new Bundle();
                                if (km3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (km3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fi7Var.i1());
                                eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!sq6.f(i8).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i8).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            yx1 yx1Var = (yx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(q16Var);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vj9 vj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        n9c.s(this.I, i5, h8cVar, mode);
        this.I.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                fh2 groupCall;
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
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i6 = fn6Var.e;
                                if (i6 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i6).R1().t(fn6Var.c, j3)) != null) {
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
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (q22Var2 != null) {
                                    j4 = q22Var2.a();
                                }
                                if (fi7.E0(fi7Var.k) == j4) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                Bundle bundle = new Bundle();
                                if (km3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (km3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fi7Var.i1());
                                eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!sq6.f(i8).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i8).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            yx1 yx1Var = (yx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(q16Var);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vj9 vj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        addView(b6Var, mgf.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                fh2 groupCall;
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
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.x().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i6 = fn6Var.e;
                                if (i6 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    } else {
                                        return;
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i6).R1().t(fn6Var.c, j3)) != null) {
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
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        return;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (q22Var2 != null) {
                                    j4 = q22Var2.a();
                                }
                                if (fi7.E0(fi7Var.k) == j4) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long E0 = fi7.E0(fi7Var.k);
                                Bundle bundle = new Bundle();
                                if (km3.B(E0)) {
                                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                } else if (km3.D(E0)) {
                                    bundle.putLong("user_id", E0);
                                } else {
                                    bundle.putLong("chat_id", -E0);
                                }
                                bundle.putInt("message_id", fi7Var.i1());
                                eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                return;
                            }
                            return;
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i52 == 2) {
                            int i7 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!sq6.f(i8).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i8).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                return;
                            }
                        } else if (i52 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i52 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i52 == 5) {
                            yx1 yx1Var = (yx1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(q16Var);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            vj9 vj9Var = fragmentContextView.H;
                            if (fragmentContextView.S) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (vj9Var.L(i42)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var2 = fragmentContextView.H;
                                if (z3) {
                                    vj9Var2.I(0);
                                } else {
                                    vj9Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        q22 q22Var = this.n;
        if (q22Var != null) {
            if (!this.W || ((i = this.a0) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                vpa A = eVar.getSendMessagesHelper().A(q22Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || q22Var.p() || ((visibleDialog instanceof q16) && !((q16) visibleDialog).L)) && A != null) {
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
                        this.f.setInterpolator(m93.f);
                        this.f.addListener(new ny4(this, (byte) 3));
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
                        uy4 uy4Var = this.s0;
                        if (uy4Var != null) {
                            ((iya) uy4Var).b(true);
                            ((iya) this.s0).b(false);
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
                            uy4 uy4Var2 = this.s0;
                            if (uy4Var2 != null) {
                                ((iya) uy4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new ny4(this, (byte) 4));
                            this.f.start();
                        }
                        this.W = true;
                        setVisibility(0);
                    }
                    int i3 = this.T;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.T = i4;
                        this.d.b(cn.W2(xo6.a0("ImportUploading", null, 2131748861, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof gq3;
        if (z2) {
            if (sq6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = sq6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        z04 z04Var = this.w0;
        if (!i) {
            this.v0 = -1;
            cn.r(z04Var);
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
            this.f.addListener(new ny4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new nxa(getContext(), 1));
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
                this.f.addListener(new ny4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = xo6.M0(2131748476, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(sq6.f(i2).M);
            }
            if (arrayList.size() == 1) {
                rq6 rq6Var = (rq6) arrayList.get(0);
                long E0 = fi7.E0(rq6Var.h.k);
                boolean D = km3.D(E0);
                fi7 fi7Var = rq6Var.h;
                if (D) {
                    G = uwc.k(pq7.v1(fi7Var.K1).a2(Long.valueOf(E0)), true);
                    M0 = xo6.M0(2131753918, null);
                } else {
                    TLRPC.Chat N0 = pq7.v1(fi7Var.K1).N0(Long.valueOf(-E0));
                    if (N0 != null) {
                        G = N0.title;
                    } else {
                        G = "";
                    }
                    M0 = xo6.M0(2131753917, null);
                }
            } else {
                G = xo6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = xo6.M0(2131753916, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                qy4 qy4Var = this.d;
                if (i3 == 0) {
                    nextTextView = qy4Var.getTextView();
                } else {
                    nextTextView = qy4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        z04Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == j38.M4) {
            d(false);
        } else if (i == j38.H2) {
            e(false);
        } else {
            int i4 = j38.O4;
            q22 q22Var = this.n;
            if (i == i4) {
                if (q22Var != null) {
                    if (q22Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != j38.j2 && i != j38.i2 && i != j38.h2 && i != j38.E2) {
                int i5 = j38.w2;
                if (i != i5 && i != j38.x2 && i != j38.G2) {
                    if (i == j38.D2) {
                        b();
                        if (this.W && this.a0 == 4) {
                            fh2 groupCall = q22Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(xo6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    qy4 qy4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131742978;
                                        } else {
                                            i3 = 2131748250;
                                        }
                                        qy4Var.b(xo6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        qy4Var.b(xo6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == j38.x1) {
                        int i7 = this.a0;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == j38.S4) {
                        q(true);
                        return;
                    } else {
                        int i8 = j38.W4;
                        ge1 ge1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                l8c.E0().a(Math.max(this.P0, this.Q0));
                                ge1Var.f(Math.max(this.P0, this.Q0));
                                return;
                            }
                            return;
                        } else if (i == j38.X4) {
                            b();
                            this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.Q0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                l8c.E0().a(Math.max(this.P0, this.Q0));
                                ge1Var.f(Math.max(this.P0, this.Q0));
                            }
                            this.e0.invalidate();
                            return;
                        } else if (i == j38.g2 && this.a0 == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, sharedInstance.getChat())) {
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
        fn6 fn6Var = fn6.Q;
        rp rpVar = this.x0;
        int i = 0;
        if (fn6Var != null) {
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
                this.f.setInterpolator(m93.f);
                this.f.addListener(new ny4(this, (byte) 6));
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
                        this.f.setInterpolator(m93.f);
                        this.f.addListener(new ny4(this, (byte) 7));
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
                    this.f.setInterpolator(m93.f);
                    this.f.addListener(new ny4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        fn6 fn6Var2 = fn6.Q;
        if (fn6Var2 != null && this.a0 == 6) {
            qy4 qy4Var = this.d;
            TLRPC.GroupCall groupCall = fn6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            qy4Var.setText(xo6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        q22 q22Var = this.n;
        if (q22Var != null && this.d != null) {
            b();
            long a = q22Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) sq6.f(currentAccount).c.f(a);
            if (!this.u0) {
                sq6 f = sq6.f(currentAccount);
                mv6 mv6Var = f.K;
                if (mv6Var.h(a) < 0) {
                    mv6Var.k(a, Boolean.TRUE);
                    TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
                    tLMethod_messages_getRecentLocations.peer = f.getMessagesController().m1(a);
                    tLMethod_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new xz2(f, a, (byte) 2));
                }
                this.u0 = true;
            }
            if (arrayList != null) {
                long e = hwc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long F1 = fi7.F1(message.from_id);
                        if (user == null && F1 != e) {
                            user = pq7.v1(currentAccount).a2(Long.valueOf(F1));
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
                String M0 = xo6.M0(2131748476, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (sq6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = uwc.k(user, true);
                                String a0 = xo6.a0("SharingYouAndOtherName", null, 2131744921, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = xo6.M0(2131752107, null);
                                int i5 = i;
                                String G = xo6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = xo6.M0(2131752107, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = uwc.k(user, true);
                            String G2 = xo6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = uwc.k(user, true);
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
                        qy4 qy4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = qy4Var.getTextView();
                        } else {
                            nextTextView = qy4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        q22 q22Var;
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
        fi7 fi7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.W;
        rp rpVar = this.x0;
        if (fi7Var != null && fi7Var.i1() != 0 && !fi7.X4(fi7Var.k)) {
            b();
            int i2 = this.a0;
            if (i2 != 0 && this.f != null && !z2) {
                this.B0 = true;
                return;
            }
            r(0);
            if (z2 && this.V == 0.0f) {
                setTopPadding(cn.N(getStyleHeight()));
                uy4 uy4Var = this.s0;
                if (uy4Var != null) {
                    ((iya) uy4Var).b(true);
                    ((iya) this.s0).b(false);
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
                    uy4 uy4Var2 = this.s0;
                    if (uy4Var2 != null) {
                        ((iya) uy4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ny4(this, (byte) 2));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            boolean G = MediaController.x().G();
            mw8 mw8Var = this.c;
            if (G) {
                mw8Var.a(false, !z2);
                this.b.setContentDescription(xo6.M0(2131754925, null));
            } else {
                mw8Var.a(true, !z2);
                this.b.setContentDescription(xo6.M0(2131754926, null));
            }
            if (this.U == fi7Var && i2 == 0) {
                return;
            }
            this.U = fi7Var;
            if (!fi7.d5(fi7Var.k) && !this.U.s4()) {
                this.c0 = true;
                if (this.J != null) {
                    int i3 = (fi7Var.P0() > 600.0d ? 1 : (fi7Var.P0() == 600.0d ? 0 : -1));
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
                spannableStringBuilder = new SpannableStringBuilder(rl4.r(fi7Var.A1(true), " - ", fi7Var.C1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    qy4 qy4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = qy4Var.getTextView();
                    } else {
                        nextTextView2 = qy4Var.getNextTextView();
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
                spannableStringBuilder = new SpannableStringBuilder(rl4.r(fi7Var.A1(true), " ", fi7Var.C1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    qy4 qy4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = qy4Var2.getTextView();
                    } else {
                        nextTextView = qy4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), 0, fi7Var.A1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.c0) ? false : false);
            return;
        }
        this.U = null;
        if (this.d0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !fn5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (q22Var = this.n) != null && !fn5.d()) {
            fh2 groupCall = q22Var.getGroupCall();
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
            uy4 uy4Var3 = this.s0;
            if (uy4Var3 != null) {
                ((iya) uy4Var3).b(true);
            }
            this.f.addListener(new ny4(this, (byte) 1));
            this.f.start();
        } else {
            setVisibility(8);
        }
    }

    public ge1 getCapsuleBlobDrawable() {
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
        int i = l8c.d5;
        h8c h8cVar = this.t0;
        t7 t7Var = new t7(context, null, 0, l8c.u0(i, h8cVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            n9c.s(this.J.getIconView(), i, h8cVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(cn.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(xo6.M0(2131754800, null));
        this.J.setDelegate(new jy4(this));
        t7 t7Var2 = this.J;
        j8b j8bVar = new j8b();
        this.K = j8bVar;
        t7Var2.setIcon(j8bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), h8cVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new pc2(this, (byte) 29));
        r7 A = this.J.A(0, 2131232388, xo6.M0(2131744716, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, 2131232387, xo6.M0(2131744717, null));
        r7VarArr[2] = this.J.A(2, 2131232386, xo6.M0(2131744718, null));
        r7VarArr[3] = this.J.A(3, 2131232385, xo6.M0(2131744720, null));
        r7VarArr[4] = this.J.A(4, 2131232390, xo6.M0(2131744714, null));
        r7VarArr[5] = this.J.A(5, 2131232389, xo6.M0(2131744715, null));
        if (cn.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(cn.M(8.0f));
        addView(this.J, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new yk3(this, fArr, (byte) 14));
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

    public final void k(rq6 rq6Var) {
        if (rq6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(rq6Var.h.K1);
                eq6 eq6Var = new eq6(2);
                eq6Var.O0(rq6Var.h);
                eq6Var.P0 = new l32(rq6Var, fi7.E0(rq6Var.h.k), (byte) 6);
                launchActivity.u0(eq6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        qra qraVar = this.O0;
        if (qraVar != null) {
            qraVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            g38[] g38VarArr = this.N0;
            g38 g38Var = g38VarArr[i];
            if (g38Var != null) {
                g38Var.a();
                g38VarArr[i] = null;
            }
        }
    }

    public final void n() {
        jh1 jh1Var = this.R;
        if (jh1Var != null && jh1Var.g >= 1.0f) {
            this.R0 = false;
            cn.h3(new my4(this, (byte) 0), 150L);
            return;
        }
        this.R0 = true;
    }

    public final void o(boolean z) {
        fh2 fh2Var;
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
            q22 q22Var = this.n;
            if (i4 == 4) {
                if (q22Var != null) {
                    fh2Var = q22Var.getGroupCall();
                    i5 = this.h.getCurrentAccount();
                } else {
                    fh2Var = null;
                }
                i = i5;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                fh2Var = VoIPService.getSharedInstance().groupCall;
                if (q22Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                fh2Var = null;
                i = i5;
                user = null;
            }
            int i6 = 0;
            if (fh2Var != null) {
                ArrayList arrayList = fh2Var.e;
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
            if (this.a0 == 4 && fh2Var != null) {
                if (!fh2Var.b.rtmp_stream) {
                    i6 = Math.min(3, fh2Var.e.size());
                }
                if (i6 == 0) {
                    i2 = 10;
                } else {
                    i2 = ds1.i(i6, 1, 24, 52);
                }
                int i10 = i2 + 3;
                qy4 qy4Var = this.d;
                if (z) {
                    int i11 = ((FrameLayout.LayoutParams) qy4Var.getLayoutParams()).leftMargin;
                    if (cn.M(i10) != i11) {
                        float translationX = (this.d.getTranslationX() + i11) - cn.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        m93 m93Var = m93.f;
                        duration.setInterpolator(m93Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(m93Var);
                    }
                } else {
                    qy4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                qy4 qy4Var2 = this.d;
                float f2 = i10;
                int i12 = 36;
                if (fh2Var.k()) {
                    i3 = 90;
                } else {
                    i3 = 36;
                }
                qy4Var2.setLayoutParams(mgf.d(-1, 20.0f, 51, f2, 5.0f, i3, 0.0f));
                qy4 qy4Var3 = this.e;
                if (fh2Var.k()) {
                    i12 = 90;
                }
                qy4Var3.setLayoutParams(mgf.d(-1, 20.0f, 51, f2, 25.0f, i12, 0.0f));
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
            qra qraVar = new qra(j38.e(), this);
            qraVar.b(j38.M4);
            qraVar.b(j38.O4);
            this.O0 = qraVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                qra qraVar2 = new qra(j38.f(i2), this);
                qraVar2.b(j38.h2);
                qraVar2.b(j38.i2);
                qraVar2.b(j38.j2);
                qraVar2.b(j38.x2);
                qraVar2.b(j38.D2);
                qraVar2.b(j38.x1);
                qraVar2.b(j38.H2);
                qraVar2.b(j38.g2);
                this.N0[i2] = qraVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            qra qraVar3 = new qra(j38.e(), this);
            qraVar3.b(j38.S4);
            qraVar3.b(j38.w2);
            qraVar3.b(j38.E2);
            qraVar3.b(j38.X4);
            qraVar3.b(j38.W4);
            qraVar3.b(j38.G2);
            this.O0 = qraVar3;
            if (fn6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !fn5.d()) {
                a(true);
            } else {
                q22 q22Var = this.n;
                if (q22Var != null && this.h.getSendMessagesHelper().A(q22Var.a()) != null && !j()) {
                    c(true);
                } else if (q22Var != null && q22Var.getGroupCall() != null && q22Var.getGroupCall().A() && !fn5.d() && !j()) {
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
            ArrayList arrayList = l8c.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ge1 ge1Var = this.a;
            if (!ge1Var.u) {
                ge1Var.u = true;
                ge1Var.t = SystemClock.elapsedRealtime();
                zl2.e().a(60, ge1Var.F);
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
                vj9 vj9Var = this.H;
                if (!z) {
                    i = 29;
                }
                vj9Var.L(i);
                vj9 vj9Var2 = this.H;
                vj9Var2.J(vj9Var2.f - 1, false, true);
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
        ge1 ge1Var = this.a;
        if (z2 != z) {
            this.S = z;
            vj9 vj9Var = this.H;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            vj9Var.L(i);
            vj9 vj9Var2 = this.H;
            vj9Var2.J(vj9Var2.f - 1, false, true);
            this.y.invalidate();
            l8c.E0().c(this.W);
            ge1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            l8c.E0().a(0.0f);
            ge1Var.f(0.0f);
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
            r E0 = l8c.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ge1 ge1Var = this.a;
            if (ge1Var.u) {
                ge1Var.u = false;
                zl2.e().h(ge1Var.F);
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
                    this.X0.c(new ty4(this.s, groupCallMessage), true);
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
        fh2 fh2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(xo6.M0(2131742834, null), false);
                } else if (sharedInstance.isConference() && (fh2Var = sharedInstance.groupCall) != null) {
                    if (fh2Var.e.size() <= 1) {
                        this.d.b(xo6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(km3.r(sharedInstance.getAccount(), km3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(xo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    q22 q22Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (q22Var != null && q22Var.e() != null && q22Var.e().id == sharedInstance.getChat().id) {
                            TLRPC.Chat e = q22Var.e();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(xo6.M0(2131742890, null), false);
                                return;
                            }
                            boolean W = hh2.W(e);
                            qy4 qy4Var = this.d;
                            if (W) {
                                qy4Var.b(xo6.M0(2131742890, null), false);
                            } else {
                                qy4Var.b(xo6.M0(2131742749, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (q22Var != null && q22Var.j() != null && q22Var.j().id == user.id) {
                            this.d.setText(xo6.M0(2131745604, null));
                        } else {
                            this.d.setText(j03.m(0, user.first_name, user.last_name));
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
                h8c h8cVar = this.t0;
                if (!z2 && Math.abs(y - Z0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = l8c.zi;
                    r7Var.a(l8c.u0(i2, h8cVar), l8c.u0(i2, h8cVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = l8c.y8;
                    r7Var2.a(l8c.u0(i3, h8cVar), l8c.u0(i3, h8cVar));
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
        qy4 qy4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        qy4 qy4Var2;
        TextView nextTextView2;
        qy4 qy4Var3;
        int i5;
        TextView nextTextView3;
        qy4 qy4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.a0 != i) {
            b();
            int i6 = this.a0;
            ge1 ge1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                r E0 = l8c.E0();
                ArrayList arrayList = E0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    E0.d = E0.b;
                    E0.b = null;
                    E0.c = null;
                }
                if (ge1Var.u) {
                    ge1Var.u = false;
                    zl2.e().h(ge1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                os9 os9Var = this.X0;
                if (os9Var != null) {
                    os9Var.c(null, true);
                }
            }
            this.a0 = i;
            py4 py4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            py4Var.setWillNotDraw(z);
            if (i != 4) {
                this.k0 = false;
            }
            df0 df0Var = this.e0;
            if (df0Var != null) {
                df0Var.setStyle(this.a0);
                this.e0.setLayoutParams(mgf.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(mgf.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.V;
            if (f > 0.0f && f != cn.N(getStyleHeight())) {
                setTopPadding(cn.N(getStyleHeight()));
            }
            h8c h8cVar = this.t0;
            if (i == 6) {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.u0(l8c.Wk, h8cVar), l8c.u0(l8c.Xk, h8cVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                this.d.setTag(Integer.valueOf(l8c.u7));
                while (true) {
                    qy4 qy4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = qy4Var5.getTextView();
                        } else {
                            nextTextView5 = qy4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            n9c.X(nextTextView5, l8c.u7, h8cVar);
                            nextTextView5.setTypeface(cn.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        qy4Var5.setLayoutParams(mgf.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(l8c.p7));
                int i8 = 0;
                while (true) {
                    qy4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = qy4Var4.getTextView();
                    } else {
                        nextTextView4 = qy4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        n9c.X(nextTextView4, l8c.o7, h8cVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                qy4Var4.setTag(Integer.valueOf(l8c.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(xo6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(l8c.L0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(l8c.p7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        qy4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = qy4Var3.getTextView();
                        } else {
                            nextTextView3 = qy4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            n9c.X(nextTextView3, l8c.n7, h8cVar);
                            nextTextView3.setTypeface(cn.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    qy4Var3.setTag(Integer.valueOf(l8c.n7));
                    this.d.setPadding(0, 0, this.Q, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    q22 q22Var = this.n;
                    if (q22Var == null || q22Var.getGroupCall() == null || q22Var.getGroupCall().b == null || !q22Var.getGroupCall().b.rtmp_stream) {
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
                    sy4 sy4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    sy4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S = z2;
                    vj9 vj9Var = this.H;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    vj9Var.L(i4);
                    vj9 vj9Var2 = this.H;
                    vj9Var2.J(vj9Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = l8c.E0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!ge1Var.u) {
                        ge1Var.u = true;
                        ge1Var.t = SystemClock.elapsedRealtime();
                        zl2.e().a(60, ge1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        qy4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = qy4Var2.getTextView();
                        } else {
                            nextTextView2 = qy4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            n9c.X(nextTextView2, l8c.u7, h8cVar);
                            nextTextView2.setTypeface(cn.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    qy4Var2.setTag(Integer.valueOf(l8c.u7));
                    this.I.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.P.setVisibility(8);
                    this.d.setLayoutParams(mgf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(cn.M(88.0f), 0, cn.M(88.0f) + this.Q, 0);
                    t7 t7Var3 = this.J;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.J.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(l8c.p7));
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
                    qy4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = qy4Var.getTextView();
                    } else {
                        nextTextView = qy4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        n9c.X(nextTextView, l8c.o7, h8cVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                qy4Var.setTag(Integer.valueOf(l8c.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.J;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(xo6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setContentDescription(xo6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(uy4 uy4Var) {
        this.s0 = uy4Var;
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
        yj9 yj9Var = this.x;
        if (yj9Var != null) {
            yj9Var.setTranslationX(f);
        }
        qy4 qy4Var = this.d;
        if (qy4Var != null) {
            qy4Var.setTranslationX(f);
        }
        qy4 qy4Var2 = this.e;
        if (qy4Var2 != null) {
            qy4Var2.setTranslationX(f);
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
        etc[] etcVarArr;
        TextView nextTextView2;
        ge1 ge1Var = this.a;
        int i2 = ge1Var.A;
        if (i2 >= 0) {
            ge1Var.E = 1.0f;
            ge1Var.a(ge1.e(i2));
        }
        if (!i(MediaController.x().y(this.c0), 1.0f)) {
            i = l8c.zi;
        } else {
            i = l8c.r7;
        }
        h8c h8cVar = this.t0;
        int u0 = l8c.u0(i, h8cVar);
        j8b j8bVar = this.K;
        if (j8bVar != null) {
            j8bVar.a.u(u0);
            Paint paint = j8bVar.b;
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
                    l8c.G1(background, u0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.J;
                l4a d0 = l8c.d0(436207615 & u0, 1, cn.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            }
        }
        if (this.b != null) {
            int u02 = l8c.u0(l8c.q7, h8cVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = l8c.u0(l8c.r7, h8cVar);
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
                qy4 qy4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = qy4Var.getTextView();
                } else {
                    nextTextView2 = qy4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(l8c.u0(l8c.r7, h8cVar));
                }
            }
        }
        qy4 qy4Var2 = this.d;
        if (qy4Var2 != null) {
            Object tag = qy4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    qy4 qy4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = qy4Var3.getTextView();
                    } else {
                        nextTextView = qy4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(l8c.u0(intValue, h8cVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (etcVarArr = (etc[]) ((Spanned) text).getSpans(0, text.length(), etc.class)) != null) {
                            for (etc etcVar : etcVarArr) {
                                etcVar.b = l8c.u0(l8c.n7, h8cVar);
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

    public FragmentContextView(Context context, gq3 gq3Var, boolean z) {
        this(context, gq3Var, null, z, null);
    }
}
