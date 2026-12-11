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
public class FragmentContextView extends FrameLayout implements nu7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, bwb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public xl5 B0;
    public ViewGroup C0;
    public long D0;
    public z99 E;
    public pg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public t7 G;
    public PorterDuffColorFilter G0;
    public cxa H;
    public int H0;
    public x7 I;
    public int I0;
    public final r7[] J;
    public int J0;
    public FrameLayout K;
    public final ou7[] K0;
    public ImageView L;
    public k7d L0;
    public ny0 M;
    public float M0;
    public int N;
    public float N0;
    public pf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public ca7 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final ri9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final nc1 a;
    public boolean a0;
    public ImageView b;
    public rd0 b0;
    public dn8 c;
    public Paint c0;
    public at4 d;
    public LinearGradient d0;
    public at4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final ho j0;
    public e61 k0;
    public boolean l0;
    public final ys4 m0;
    public final r02 n;
    public final int n0;
    public final boolean o0;
    public et4 p0;
    public final ewb q0;
    public zs4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final ow3 t0;
    public final po u0;
    public final po v0;
    public View w;
    public boolean w0;
    public ca9 x;
    public boolean x0;
    public ct4 y;
    public boolean y0;
    public boolean z0;

    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, ewb ewbVar) {
        super(context);
        this.a = new nc1();
        this.J = new r7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new ho(false, true, true);
        this.m0 = new ys4(this);
        this.n0 = djc.t0;
        this.s0 = -1;
        this.t0 = new ow3(this, (byte) 9);
        this.u0 = new po((int[]) null);
        this.v0 = new po(new int[]{ru7.C});
        this.K0 = new ou7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new ri9(new ts4(this), r63.h, 450L);
        this.V0 = 0;
        this.q0 = ewbVar;
        this.h = eVar;
        if (eVar instanceof r02) {
            this.n = (r02) eVar;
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
        ewb ewbVar = this.q0;
        if (i == 4) {
            return jwb.w0(jwb.t7, ewbVar);
        }
        if (i != 1 && i != 3) {
            return jwb.w0(jwb.u7, ewbVar);
        }
        return jwb.w0(jwb.A7, ewbVar);
    }

    public static boolean i(float f, float f2) {
        if (Math.abs(f - f2) < 0.05f) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7.R4(ca7Var.k)) {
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
        zs4 zs4Var = new zs4(this, context);
        this.r = zs4Var;
        this.k0 = new e61(zs4Var);
        int i = am.q.x;
        ho hoVar = this.j0;
        hoVar.N = i;
        hoVar.B = 0.4f;
        hoVar.setCallback(zs4Var);
        hoVar.u(-1);
        hoVar.w(am.M(14.0f));
        hoVar.x(am.o());
        addView(this.r, b1f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, b1f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = jwb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ewb ewbVar = this.q0;
        hxb.s(imageView2, i2, ewbVar, mode);
        ImageView imageView3 = this.b;
        dn8 dn8Var = new dn8(16);
        this.c = dn8Var;
        imageView3.setImageDrawable(dn8Var);
        this.b.setBackground(jwb.f0(jwb.w0(i2, ewbVar) & 436207615, 1, am.M(14.0f)));
        addView(this.b, b1f.e(36, 36, 51));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                te2 groupCall;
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
                        r02 r02Var = fragmentContextView.n;
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i5 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i5 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i5, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i7 = rf6Var.e;
                                if (i7 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i7).O1().t(rf6Var.c, j2)) != null) {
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
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        return;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (r02Var2 != null) {
                                    j3 = r02Var2.a();
                                }
                                if (ca7.B0(ca7Var.k) == j3) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = ca7.B0(ca7Var.k);
                                Bundle bundle = new Bundle();
                                if (fi3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fi3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", ca7Var.f1());
                                eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!dj6.f(i9).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i9).J.get(0);
                                            j = cj6Var.a;
                                            i3 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i3).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            hw1 hw1Var = (hw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(qu5Var);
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
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            z99 z99Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i4 = 15;
                            } else {
                                i4 = 29;
                            }
                            if (z99Var.L(i4)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var2 = fragmentContextView.E;
                                if (z3) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        this.x.f(2131624066, 30, 30, null);
        hxb.B(this.x, jwb.K(am.M(22.0f), jwb.w0(i2, ewbVar)), hxb.M(i2), ewbVar);
        addView(this.x, b1f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        at4 at4Var = new at4(this, context, context, (byte) 0);
        this.d = at4Var;
        addView(at4Var, b1f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        at4 at4Var2 = new at4(this, context, context, (byte) 1);
        this.e = at4Var2;
        addView(at4Var2, b1f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        pf1 pf1Var = new pf1();
        this.O = pf1Var;
        pf1Var.g = 1.0f;
        pf1Var.j = false;
        ny0 ny0Var = new ny0((byte) 3, context, this);
        this.M = ny0Var;
        ny0Var.setText(jh6.M0(2131743013, null));
        hxb.X(this.M, jwb.Hi, ewbVar);
        ny0 ny0Var2 = this.M;
        int M = am.M(16.0f);
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, ewbVar);
        int i4 = jwb.Fi;
        int w02 = jwb.w0(i4, ewbVar);
        hxb.R(ny0Var2, jwb.i0(M, M, M, M, w0, w02, w02), hxb.M(i3), hxb.M(i4), ewbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(am.o());
        this.M.setGravity(17);
        this.M.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        addView(this.M, b1f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                te2 groupCall;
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
                        r02 r02Var = fragmentContextView.n;
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i5 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i5 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i5, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i7 = rf6Var.e;
                                if (i7 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i7).O1().t(rf6Var.c, j2)) != null) {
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
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        return;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (r02Var2 != null) {
                                    j3 = r02Var2.a();
                                }
                                if (ca7.B0(ca7Var.k) == j3) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = ca7.B0(ca7Var.k);
                                Bundle bundle = new Bundle();
                                if (fi3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fi3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", ca7Var.f1());
                                eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!dj6.f(i9).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i9).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            hw1 hw1Var = (hw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(qu5Var);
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
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            z99 z99Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (z99Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var2 = fragmentContextView.E;
                                if (z3) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        imageView5.setImageResource(2131232266);
        ImageView imageView6 = this.L;
        int i5 = jwb.x7;
        hxb.s(imageView6, i5, ewbVar, mode);
        this.K.addView(this.L, b1f.e(20, 20, 17));
        this.K.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.K.setContentDescription(jh6.M0(2131743423, null));
        this.K.setOnClickListener(new f20((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        rd0 rd0Var = new rd0(context, false);
        this.b0 = rd0Var;
        rd0Var.setAvatarsTextSize(am.M(21.0f));
        this.b0.setDelegate(new ws4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, b1f.e(108, 36, 51));
        this.E = new z99(2131624331, am.M(16.0f), am.M(20.0f), true, null);
        ct4 ct4Var = new ct4(this, context);
        this.y = ct4Var;
        hxb.s(ct4Var, jwb.A7, ewbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                te2 groupCall;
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
                        r02 r02Var = fragmentContextView.n;
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i52 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i52 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i52, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i7 = rf6Var.e;
                                if (i7 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i7).O1().t(rf6Var.c, j2)) != null) {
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
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        return;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (r02Var2 != null) {
                                    j3 = r02Var2.a();
                                }
                                if (ca7.B0(ca7Var.k) == j3) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = ca7.B0(ca7Var.k);
                                Bundle bundle = new Bundle();
                                if (fi3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fi3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", ca7Var.f1());
                                eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!dj6.f(i9).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i9).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            hw1 hw1Var = (hw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(qu5Var);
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
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            z99 z99Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (z99Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var2 = fragmentContextView.E;
                                if (z3) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        imageView7.setImageResource(2131231992);
        hxb.s(this.F, i5, ewbVar, mode);
        this.F.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                te2 groupCall;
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
                        r02 r02Var = fragmentContextView.n;
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i52 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i52 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i52, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i7 = rf6Var.e;
                                if (i7 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i7).O1().t(rf6Var.c, j2)) != null) {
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
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        return;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (r02Var2 != null) {
                                    j3 = r02Var2.a();
                                }
                                if (ca7.B0(ca7Var.k) == j3) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = ca7.B0(ca7Var.k);
                                Bundle bundle = new Bundle();
                                if (fi3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fi3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", ca7Var.f1());
                                eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!dj6.f(i9).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i9).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            hw1 hw1Var = (hw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(qu5Var);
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
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            z99 z99Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (z99Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var2 = fragmentContextView.E;
                                if (z3) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        addView(b6Var, b1f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) {
            public final FragmentContextView b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                te2 groupCall;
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
                        r02 r02Var = fragmentContextView.n;
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i52 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i52 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i52, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
                                return;
                            }
                            return;
                        }
                        MediaController.y().l(true, true, false, false);
                        return;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i6 = fragmentContextView.U;
                        if (i6 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i7 = rf6Var.e;
                                if (i7 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i7);
                                    } else {
                                        return;
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i7).O1().t(rf6Var.c, j2)) != null) {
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
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        return;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                if (r02Var2 != null) {
                                    j3 = r02Var2.a();
                                }
                                if (ca7.B0(ca7Var.k) == j3) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    return;
                                }
                                long B0 = ca7.B0(ca7Var.k);
                                Bundle bundle = new Bundle();
                                if (fi3.B(B0)) {
                                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                } else if (fi3.D(B0)) {
                                    bundle.putLong("user_id", B0);
                                } else {
                                    bundle.putLong("chat_id", -B0);
                                }
                                bundle.putInt("message_id", ca7Var.f1());
                                eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                return;
                            }
                            return;
                        } else if (i6 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), LaunchActivity.class).setAction("voip"));
                            return;
                        } else if (i6 == 2) {
                            int i8 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i9 = 0; i9 < 4; i9++) {
                                        if (!dj6.f(i9).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i9).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i8;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                return;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                return;
                            }
                        } else if (i6 == 3) {
                            if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                                xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                                return;
                            }
                            return;
                        } else if (i6 == 4) {
                            if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                return;
                            }
                            return;
                        } else if (i6 == 5) {
                            hw1 hw1Var = (hw1) eVar2;
                            if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                eVar2.showDialog(qu5Var);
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
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                return;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                    return;
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            z99 z99Var = fragmentContextView.E;
                            if (fragmentContextView.P) {
                                i42 = 15;
                            } else {
                                i42 = 29;
                            }
                            if (z99Var.L(i42)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var2 = fragmentContextView.E;
                                if (z3) {
                                    z99Var2.I(0);
                                } else {
                                    z99Var2.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        r02 r02Var = this.n;
        if (r02Var != null) {
            if (!this.T || ((i = this.U) != 1 && i != 3)) {
                b();
                org.telegram.ui.ActionBar.e eVar = this.h;
                zea A = eVar.getSendMessagesHelper().A(r02Var.a());
                View fragmentView = eVar.getFragmentView();
                if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                    z = true;
                }
                Dialog visibleDialog = eVar.getVisibleDialog();
                if ((j() || r02Var.o() || ((visibleDialog instanceof qu5) && !((qu5) visibleDialog).I)) && A != null) {
                    A = null;
                }
                po poVar = this.u0;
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
                        poVar.d();
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.f = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(r63.f);
                        this.f.addListener(new xs4(this, (byte) 3));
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
                        setTopPadding(am.N(getStyleHeight()));
                        et4 et4Var = this.p0;
                        if (et4Var != null) {
                            ((ena) et4Var).b(true);
                            ((ena) this.p0).b(false);
                        }
                    }
                    if (!this.T) {
                        if (!z) {
                            AnimatorSet animatorSet3 = this.f;
                            if (animatorSet3 != null) {
                                animatorSet3.cancel();
                                this.f = null;
                            }
                            poVar.d();
                            this.f = new AnimatorSet();
                            et4 et4Var2 = this.p0;
                            if (et4Var2 != null) {
                                ((ena) et4Var2).b(true);
                            }
                            this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                            this.f.setDuration(200L);
                            this.f.addListener(new xs4(this, (byte) 4));
                            this.f.start();
                        }
                        this.T = true;
                        setVisibility(0);
                    }
                    int i3 = this.Q;
                    int i4 = A.l;
                    if (i3 != i4) {
                        this.Q = i4;
                        this.d.b(am.V2(jh6.a0("ImportUploading", null, 2131748952, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof am3;
        if (z2) {
            if (dj6.g() != 0) {
                i = true;
            } else {
                i = false;
            }
        } else {
            i = dj6.f(eVar.getCurrentAccount()).i(this.n.a());
        }
        ow3 ow3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            am.r(ow3Var);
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
            this.f.addListener(new xs4(this, (byte) 11));
            this.f.start();
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new kma(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(am.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new xs4(this, (byte) 0));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (z2) {
            String M02 = jh6.M0(2131748567, null);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 4; i2++) {
                arrayList.addAll(dj6.f(i2).J);
            }
            if (arrayList.size() == 1) {
                cj6 cj6Var = (cj6) arrayList.get(0);
                long B0 = ca7.B0(cj6Var.h.k);
                boolean D = fi3.D(B0);
                ca7 ca7Var = cj6Var.h;
                if (D) {
                    G = rjc.k(li7.s1(ca7Var.K1).X1(Long.valueOf(B0)), true);
                    M0 = jh6.M0(2131753950, null);
                } else {
                    TLRPC.Chat M03 = li7.s1(ca7Var.K1).M0(Long.valueOf(-B0));
                    if (M03 != null) {
                        G = M03.title;
                    } else {
                        G = "";
                    }
                    M0 = jh6.M0(2131753949, null);
                }
            } else {
                G = jh6.G(arrayList.size(), "Chats", new Object[0]);
                M0 = jh6.M0(2131753948, null);
            }
            String format = String.format(M0, M02, G);
            int indexOf = format.indexOf(M02);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            for (int i3 = 0; i3 < 2; i3++) {
                at4 at4Var = this.d;
                if (i3 == 0) {
                    nextTextView = at4Var.getTextView();
                } else {
                    nextTextView = at4Var.getNextTextView();
                }
                if (nextTextView != null) {
                    nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
            this.d.b(spannableStringBuilder, false);
            return;
        }
        ow3Var.run();
        f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        String str;
        int i3;
        if (i == ru7.I4) {
            d(false);
        } else if (i == ru7.H2) {
            e(false);
        } else {
            int i4 = ru7.K4;
            r02 r02Var = this.n;
            if (i == i4) {
                if (r02Var != null) {
                    if (r02Var.a() == ((Long) objArr[0]).longValue()) {
                        f();
                    }
                }
            } else if (i != ru7.j2 && i != ru7.i2 && i != ru7.h2 && i != ru7.E2) {
                int i5 = ru7.w2;
                if (i != i5 && i != ru7.x2 && i != ru7.G2) {
                    if (i == ru7.D2) {
                        b();
                        if (this.T && this.U == 4) {
                            te2 groupCall = r02Var.getGroupCall();
                            if (groupCall != null && this.e != null) {
                                if (groupCall.k()) {
                                    this.e.b(jh6.W(4, groupCall.b.schedule_date, true), false);
                                } else {
                                    TLRPC.GroupCall groupCall2 = groupCall.b;
                                    int i6 = groupCall2.participants_count;
                                    at4 at4Var = this.e;
                                    boolean z = groupCall2.rtmp_stream;
                                    if (i6 == 0) {
                                        if (z) {
                                            i3 = 2131743106;
                                        } else {
                                            i3 = 2131748341;
                                        }
                                        at4Var.b(jh6.M0(i3, null), false);
                                    } else {
                                        if (z) {
                                            str = "ViewersWatching";
                                        } else {
                                            str = "Participants";
                                        }
                                        at4Var.b(jh6.G(i6, str, new Object[0]), false);
                                    }
                                }
                            }
                            o(true);
                            return;
                        }
                        return;
                    } else if (i == ru7.x1) {
                        int i7 = this.U;
                        if (i7 == 1 || i7 == 3 || i7 == 4) {
                            a(false);
                        }
                        c(false);
                        return;
                    } else if (i == ru7.O4) {
                        q(true);
                        return;
                    } else {
                        int i8 = ru7.S4;
                        nc1 nc1Var = this.a;
                        if (i == i8) {
                            if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
                            } else {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                jwb.F0().a(Math.max(this.M0, this.N0));
                                nc1Var.f(Math.max(this.M0, this.N0));
                                return;
                            }
                            return;
                        } else if (i == ru7.T4) {
                            b();
                            this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
                            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                                this.N0 = 0.0f;
                            }
                            if (VoIPService.getSharedInstance() != null) {
                                jwb.F0().a(Math.max(this.M0, this.N0));
                                nc1Var.f(Math.max(this.M0, this.N0));
                            }
                            this.b0.invalidate();
                            return;
                        } else if (i == ru7.g2 && this.U == 0) {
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
                    if (callState != 1 && callState != 2 && callState != 6 && callState != 5 && this.y != null && (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, sharedInstance.getChat())) {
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
        rf6 rf6Var = rf6.N;
        po poVar = this.u0;
        int i = 0;
        if (rf6Var != null) {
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
                poVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r63.f);
                this.f.addListener(new xs4(this, (byte) 6));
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
                        this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                        this.f.setDuration(220L);
                        this.f.setInterpolator(r63.f);
                        this.f.addListener(new xs4(this, (byte) 7));
                        this.f.start();
                    } else {
                        setTopPadding(am.N(getStyleHeight()));
                        n();
                    }
                    this.T = true;
                    setVisibility(0);
                } else {
                    setTopPadding(am.N(getStyleHeight()));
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
                    poVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r63.f);
                    this.f.addListener(new xs4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        rf6 rf6Var2 = rf6.N;
        if (rf6Var2 != null && this.U == 6) {
            at4 at4Var = this.d;
            TLRPC.GroupCall groupCall = rf6Var2.s;
            if (groupCall != null) {
                i = groupCall.participants_count;
            }
            at4Var.setText(jh6.H(',', "LiveStoryTopPanelWatching", Math.max(1, i)));
        }
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        TextView nextTextView;
        r02 r02Var = this.n;
        if (r02Var != null && this.d != null) {
            b();
            long a = r02Var.a();
            int currentAccount = this.h.getCurrentAccount();
            ArrayList arrayList = (ArrayList) dj6.f(currentAccount).c.f(a);
            if (!this.r0) {
                dj6 f = dj6.f(currentAccount);
                vn6 vn6Var = f.H;
                if (vn6Var.h(a) < 0) {
                    vn6Var.k(a, Boolean.TRUE);
                    TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                    tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                    tL_messages_getRecentLocations.limit = 100;
                    f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new dx2(f, a, (byte) 2));
                }
                this.r0 = true;
            }
            if (arrayList != null) {
                long e = djc.h(currentAccount).e();
                int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
                user = null;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                        long C1 = ca7.C1(message.from_id);
                        if (user == null && C1 != e) {
                            user = li7.s1(currentAccount).X1(Long.valueOf(C1));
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
                String M0 = jh6.M0(2131748567, null);
                if (i2 == 0) {
                    format = M0;
                } else {
                    int i4 = i2 - 1;
                    if (dj6.f(currentAccount).i(a)) {
                        if (i4 != 0) {
                            if (i4 == 1 && user != null) {
                                Object[] objArr = new Object[1];
                                objArr[i] = rjc.k(user, true);
                                String a0 = jh6.a0("SharingYouAndOtherName", null, 2131745018, objArr);
                                Object[] objArr2 = new Object[2];
                                objArr2[i] = M0;
                                objArr2[1] = a0;
                                format = String.format("%1$s - %2$s", objArr2);
                            } else {
                                String M02 = jh6.M0(2131752143, null);
                                int i5 = i;
                                String G = jh6.G(i4, "AndOther", new Object[i5]);
                                Object[] objArr3 = new Object[3];
                                objArr3[i5] = M0;
                                objArr3[1] = M02;
                                objArr3[2] = G;
                                format = String.format("%1$s - %2$s %3$s", objArr3);
                            }
                        } else {
                            String M03 = jh6.M0(2131752143, null);
                            Object[] objArr4 = new Object[2];
                            objArr4[i] = M0;
                            objArr4[1] = M03;
                            format = String.format("%1$s - %2$s", objArr4);
                        }
                    } else {
                        int i6 = i;
                        if (i4 != 0) {
                            String k = rjc.k(user, true);
                            String G2 = jh6.G(i4, "AndOther", new Object[i6]);
                            Object[] objArr5 = new Object[3];
                            objArr5[i6] = M0;
                            objArr5[1] = k;
                            objArr5[2] = G2;
                            format = String.format("%1$s - %2$s %3$s", objArr5);
                        } else {
                            String k2 = rjc.k(user, true);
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
                        at4 at4Var = this.d;
                        if (i7 == 0) {
                            nextTextView = at4Var.getTextView();
                        } else {
                            nextTextView = at4Var.getNextTextView();
                        }
                        if (nextTextView != null) {
                            nextTextView.setEllipsize(TextUtils.TruncateAt.END);
                        }
                    }
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
                    }
                    this.d.b(spannableStringBuilder, false);
                }
            }
        }
    }

    public final void g(boolean z) {
        boolean z2;
        boolean z3;
        r02 r02Var;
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
        ca7 ca7Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z2 = true;
        } else {
            z2 = z;
        }
        boolean z5 = this.T;
        po poVar = this.u0;
        if (ca7Var != null && ca7Var.f1() != 0 && !ca7.L4(ca7Var.k)) {
            b();
            int i2 = this.U;
            if (i2 != 0 && this.f != null && !z2) {
                this.y0 = true;
                return;
            }
            r(0);
            if (z2 && this.S == 0.0f) {
                setTopPadding(am.N(getStyleHeight()));
                et4 et4Var = this.p0;
                if (et4Var != null) {
                    ((ena) et4Var).b(true);
                    ((ena) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z2) {
                    AnimatorSet animatorSet = this.f;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.f = null;
                    }
                    poVar.d();
                    this.f = new AnimatorSet();
                    et4 et4Var2 = this.p0;
                    if (et4Var2 != null) {
                        ((ena) et4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new xs4(this, (byte) 2));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            boolean H = MediaController.y().H();
            dn8 dn8Var = this.c;
            if (H) {
                dn8Var.a(false, !z2);
                this.b.setContentDescription(jh6.M0(2131754925, null));
            } else {
                dn8Var.a(true, !z2);
                this.b.setContentDescription(jh6.M0(2131754926, null));
            }
            if (this.R == ca7Var && i2 == 0) {
                return;
            }
            this.R = ca7Var;
            if (!ca7.R4(ca7Var.k) && !this.R.h4()) {
                this.W = true;
                if (this.G != null) {
                    int i3 = (ca7Var.M0() > 600.0d ? 1 : (ca7Var.M0() == 600.0d ? 0 : -1));
                    t7 t7Var = this.G;
                    if (i3 >= 0) {
                        t7Var.setAlpha(1.0f);
                        this.G.setEnabled(true);
                        this.d.setPadding(0, 0, am.M(44.0f) + this.N, 0);
                        q(false);
                    } else {
                        t7Var.setAlpha(0.0f);
                        this.G.setEnabled(false);
                        this.d.setPadding(0, 0, this.N, 0);
                    }
                } else {
                    this.d.setPadding(0, 0, this.N, 0);
                }
                spannableStringBuilder = new SpannableStringBuilder(ah4.p(ca7Var.x1(true), " - ", ca7Var.z1(true)));
                for (int i4 = 0; i4 < 2; i4++) {
                    at4 at4Var = this.d;
                    if (i4 == 0) {
                        nextTextView2 = at4Var.getTextView();
                    } else {
                        nextTextView2 = at4Var.getNextTextView();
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
                this.d.setPadding(0, 0, am.M(44.0f) + this.N, 0);
                spannableStringBuilder = new SpannableStringBuilder(ah4.p(ca7Var.x1(true), " ", ca7Var.z1(true)));
                for (int i5 = 0; i5 < 2; i5++) {
                    at4 at4Var2 = this.d;
                    if (i5 == 0) {
                        nextTextView = at4Var2.getTextView();
                    } else {
                        nextTextView = at4Var2.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    }
                }
                q(false);
            }
            spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), 0, ca7Var.x1(true).length(), 18);
            this.d.b(spannableStringBuilder, (!z2 && z5 && this.W) ? false : false);
            return;
        }
        this.R = null;
        if (this.a0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !fg5.d()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!j() && !z3 && (r02Var = this.n) != null && !fg5.d()) {
            te2 groupCall = r02Var.getGroupCall();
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
            poVar.d();
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.f = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            et4 et4Var3 = this.p0;
            if (et4Var3 != null) {
                ((ena) et4Var3).b(true);
            }
            this.f.addListener(new xs4(this, (byte) 1));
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
        int i = jwb.j5;
        ewb ewbVar = this.q0;
        t7 t7Var = new t7(context, null, 0, jwb.w0(i, ewbVar), false, this.q0);
        this.G = t7Var;
        if (t7Var.getIconView() != null) {
            hxb.s(this.G.getIconView(), i, ewbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(am.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(jh6.M0(2131754800, null));
        this.G.setDelegate(new ts4(this));
        t7 t7Var2 = this.G;
        cxa cxaVar = new cxa();
        this.H = cxaVar;
        t7Var2.setIcon(cxaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), ewbVar);
        this.I = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ia2(this, (byte) 29));
        r7 A = this.G.A(0, 2131232383, jh6.M0(2131744842, null));
        r7[] r7VarArr = this.J;
        r7VarArr[0] = A;
        r7VarArr[1] = this.G.A(1, 2131232382, jh6.M0(2131744843, null));
        r7VarArr[2] = this.G.A(2, 2131232381, jh6.M0(2131744844, null));
        r7VarArr[3] = this.G.A(3, 2131232380, jh6.M0(2131744846, null));
        r7VarArr[4] = this.G.A(4, 2131232385, jh6.M0(2131744840, null));
        r7VarArr[5] = this.G.A(5, 2131232384, jh6.M0(2131744841, null));
        if (am.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(am.M(8.0f));
        addView(this.G, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new sg3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new xt(this, (byte) 4));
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

    public final void k(cj6 cj6Var) {
        if (cj6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(cj6Var.h.K1);
                pi6 pi6Var = new pi6(2);
                pi6Var.H0(cj6Var.h);
                pi6Var.M0 = new m12(cj6Var, ca7.B0(cj6Var.h.k), (byte) 6);
                launchActivity.t0(pi6Var);
            }
        }
    }

    public final void l(float r12, float r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.FragmentContextView.l(float, float, boolean):void");
    }

    public final void m() {
        k7d k7dVar = this.L0;
        if (k7dVar != null) {
            k7dVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ou7[] ou7VarArr = this.K0;
            ou7 ou7Var = ou7VarArr[i];
            if (ou7Var != null) {
                ou7Var.a();
                ou7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        pf1 pf1Var = this.O;
        if (pf1Var != null && pf1Var.g >= 1.0f) {
            this.O0 = false;
            am.g3(new ws4(this, (byte) 0), 150L);
            return;
        }
        this.O0 = true;
    }

    public final void o(boolean z) {
        te2 te2Var;
        int i;
        TLRPC.User user;
        int j;
        int i2;
        float f;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        qd0 qd0Var = this.b0.a;
        if (qd0Var.f == null) {
            int i3 = this.U;
            int i4 = this.n0;
            r02 r02Var = this.n;
            if (i3 == 4) {
                if (r02Var != null) {
                    te2Var = r02Var.getGroupCall();
                    i4 = this.h.getCurrentAccount();
                } else {
                    te2Var = null;
                }
                i = i4;
                user = null;
            } else if (VoIPService.getSharedInstance() != null) {
                te2Var = VoIPService.getSharedInstance().groupCall;
                if (r02Var != null) {
                    user = null;
                } else {
                    user = VoIPService.getSharedInstance().getUser();
                }
                i = VoIPService.getSharedInstance().getAccount();
            } else {
                te2Var = null;
                i = i4;
                user = null;
            }
            int i5 = 0;
            if (te2Var != null) {
                ArrayList arrayList = te2Var.e;
                int size = arrayList.size();
                for (int i6 = 0; i6 < 3; i6++) {
                    rd0 rd0Var = this.b0;
                    if (i6 < size) {
                        rd0Var.b(i6, i, (TLObject) arrayList.get(i6));
                    } else {
                        rd0Var.b(i6, i, null);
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
            if (this.U == 4 && te2Var != null) {
                if (!te2Var.b.rtmp_stream) {
                    i5 = Math.min(3, te2Var.e.size());
                }
                if (i5 == 0) {
                    j = 10;
                } else {
                    j = kq1.j(i5, 1, 24, 52);
                }
                int i9 = j + 3;
                at4 at4Var = this.d;
                if (z) {
                    int i10 = ((FrameLayout.LayoutParams) at4Var.getLayoutParams()).leftMargin;
                    if (am.M(i9) != i10) {
                        float translationX = (this.d.getTranslationX() + i10) - am.M(f);
                        this.d.setTranslationX(translationX);
                        this.e.setTranslationX(translationX);
                        ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                        r63 r63Var = r63.f;
                        duration.setInterpolator(r63Var);
                        this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(r63Var);
                    }
                } else {
                    at4Var.animate().cancel();
                    this.e.animate().cancel();
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                at4 at4Var2 = this.d;
                float f2 = i9;
                int i11 = 36;
                if (te2Var.k()) {
                    i2 = 90;
                } else {
                    i2 = 36;
                }
                at4Var2.setLayoutParams(b1f.d(-1, 20.0f, 51, f2, 5.0f, i2, 0.0f));
                at4 at4Var3 = this.e;
                if (te2Var.k()) {
                    i11 = 90;
                }
                at4Var3.setLayoutParams(b1f.d(-1, 20.0f, 51, f2, 25.0f, i11, 0.0f));
                return;
            }
            return;
        }
        qd0Var.g = true;
    }

    @Override
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        m();
        int i = 15;
        if (this.o0) {
            k7d k7dVar = new k7d(ru7.e(), this);
            k7dVar.b(ru7.I4);
            k7dVar.b(ru7.K4);
            this.L0 = k7dVar;
            d(true);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                k7d k7dVar2 = new k7d(ru7.f(i2), this);
                k7dVar2.b(ru7.h2);
                k7dVar2.b(ru7.i2);
                k7dVar2.b(ru7.j2);
                k7dVar2.b(ru7.x2);
                k7dVar2.b(ru7.D2);
                k7dVar2.b(ru7.x1);
                k7dVar2.b(ru7.H2);
                k7dVar2.b(ru7.g2);
                this.K0[i2] = k7dVar2;
                GroupCallMessagesController.getInstance(i2).subscribeToCallMessages(0L, this);
            }
            k7d k7dVar3 = new k7d(ru7.e(), this);
            k7dVar3.b(ru7.O4);
            k7dVar3.b(ru7.w2);
            k7dVar3.b(ru7.E2);
            k7dVar3.b(ru7.T4);
            k7dVar3.b(ru7.S4);
            k7dVar3.b(ru7.G2);
            this.L0 = k7dVar3;
            if (rf6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isHangingUp() && VoIPService.getSharedInstance().getCallState() != 15 && !fg5.d()) {
                a(true);
            } else {
                r02 r02Var = this.n;
                if (r02Var != null && this.h.getSendMessagesHelper().A(r02Var.a()) != null && !j()) {
                    c(true);
                } else if (r02Var != null && r02Var.getGroupCall() != null && r02Var.getGroupCall().A() && !fg5.d() && !j()) {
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
            ArrayList arrayList = jwb.F0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            nc1 nc1Var = this.a;
            if (!nc1Var.u) {
                nc1Var.u = true;
                nc1Var.t = SystemClock.elapsedRealtime();
                hj2.d().a(60, nc1Var.F);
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
                z99 z99Var = this.E;
                if (!z) {
                    i = 29;
                }
                z99Var.L(i);
                z99 z99Var2 = this.E;
                z99Var2.J(z99Var2.f - 1, false, true);
                this.y.invalidate();
            }
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(am.N(getStyleHeight()));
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
            z99 z99Var = this.E;
            if (z) {
                i = 15;
            } else {
                i = 29;
            }
            z99Var.L(i);
            z99 z99Var2 = this.E;
            z99Var2.J(z99Var2.f - 1, false, true);
            this.y.invalidate();
            jwb.F0().c(this.T);
            nc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            jwb.F0().a(0.0f);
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
            am.r(this.m0);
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
            q F0 = jwb.F0();
            ArrayList arrayList = F0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                F0.d = F0.b;
                F0.b = null;
                F0.c = null;
            }
            nc1 nc1Var = this.a;
            if (nc1Var.u) {
                nc1Var.u = false;
                hj2.d().g(nc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, am.N(getStyleHeight()));
    }

    @Override
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (!groupCallMessage.isOut()) {
                    this.U0.h(new dt4(this.s, groupCallMessage), true);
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
        te2 te2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(jh6.M0(2131742963, null), false);
                } else if (sharedInstance.isConference() && (te2Var = sharedInstance.groupCall) != null) {
                    if (te2Var.e.size() <= 1) {
                        this.d.b(jh6.M0(2131751782, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fi3.r(sharedInstance.getAccount(), fi3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(jh6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                } else {
                    TLRPC.Chat chat = sharedInstance.getChat();
                    r02 r02Var = this.n;
                    if (chat != null) {
                        if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                            this.d.b(sharedInstance.groupCall.b.title, false);
                        } else if (r02Var != null && r02Var.f() != null && r02Var.f().id == sharedInstance.getChat().id) {
                            TLRPC.Chat f = r02Var.f();
                            if (VoIPService.hasRtmpStream()) {
                                this.d.b(jh6.M0(2131743019, null), false);
                                return;
                            }
                            boolean W = ve2.W(f);
                            at4 at4Var = this.d;
                            if (W) {
                                at4Var.b(jh6.M0(2131743019, null), false);
                            } else {
                                at4Var.b(jh6.M0(2131742878, null), false);
                            }
                        } else {
                            this.d.b(sharedInstance.getChat().title, false);
                        }
                    } else if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (r02Var != null && r02Var.i() != null && r02Var.i().id == user.id) {
                            this.d.setText(jh6.M0(2131745701, null));
                        } else {
                            this.d.setText(px2.m(0, user.first_name, user.last_name));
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
                ewb ewbVar = this.q0;
                if (!z3 && Math.abs(z2 - W0[i]) < 0.05f) {
                    r7 r7Var = r7VarArr[i];
                    int i2 = jwb.Fi;
                    r7Var.a(jwb.w0(i2, ewbVar), jwb.w0(i2, ewbVar));
                } else {
                    r7 r7Var2 = r7VarArr[i];
                    int i3 = jwb.E8;
                    r7Var2.a(jwb.w0(i3, ewbVar), jwb.w0(i3, ewbVar));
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
        at4 at4Var;
        TextView nextTextView;
        int i2;
        int i3;
        boolean z2;
        int i4;
        at4 at4Var2;
        TextView nextTextView2;
        at4 at4Var3;
        int i5;
        TextView nextTextView3;
        at4 at4Var4;
        TextView nextTextView4;
        TextView nextTextView5;
        if (this.U != i) {
            b();
            int i6 = this.U;
            nc1 nc1Var = this.a;
            boolean z3 = true;
            int i7 = 0;
            if (i6 == 3 || i6 == 1) {
                q F0 = jwb.F0();
                ArrayList arrayList = F0.l;
                arrayList.remove(this);
                if (arrayList.isEmpty()) {
                    F0.d = F0.b;
                    F0.b = null;
                    F0.c = null;
                }
                if (nc1Var.u) {
                    nc1Var.u = false;
                    hj2.d().g(nc1Var.F);
                }
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().unregisterStateListener(this);
                }
                ri9 ri9Var = this.U0;
                if (ri9Var != null) {
                    ri9Var.h(null, true);
                }
            }
            this.U = i;
            zs4 zs4Var = this.r;
            if (i != 4) {
                z = true;
            } else {
                z = false;
            }
            zs4Var.setWillNotDraw(z);
            if (i != 4) {
                this.h0 = false;
            }
            rd0 rd0Var = this.b0;
            if (rd0Var != null) {
                rd0Var.setStyle(this.U);
                this.b0.setLayoutParams(b1f.e(108, getStyleHeight(), 51));
            }
            this.r.setLayoutParams(b1f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
            float f = this.S;
            if (f > 0.0f && f != am.N(getStyleHeight())) {
                setTopPadding(am.N(getStyleHeight()));
            }
            ewb ewbVar = this.q0;
            if (i == 6) {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.w0(jwb.cl, ewbVar), jwb.w0(jwb.dl, ewbVar)}));
                this.r.setTag(null);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                this.d.setTag(Integer.valueOf(jwb.A7));
                while (true) {
                    at4 at4Var5 = this.d;
                    if (i7 < 2) {
                        if (i7 == 0) {
                            nextTextView5 = at4Var5.getTextView();
                        } else {
                            nextTextView5 = at4Var5.getNextTextView();
                        }
                        if (nextTextView5 != null) {
                            nextTextView5.setGravity(19);
                            hxb.X(nextTextView5, jwb.A7, ewbVar);
                            nextTextView5.setTypeface(am.o());
                            nextTextView5.setTextSize(1, 15.0f);
                        }
                        i7++;
                    } else {
                        at4Var5.setLayoutParams(b1f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                        return;
                    }
                }
            } else if (i == 5) {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(jwb.v7));
                int i8 = 0;
                while (true) {
                    at4Var4 = this.d;
                    if (i8 >= 2) {
                        break;
                    }
                    if (i8 == 0) {
                        nextTextView4 = at4Var4.getTextView();
                    } else {
                        nextTextView4 = at4Var4.getNextTextView();
                    }
                    if (nextTextView4 != null) {
                        nextTextView4.setGravity(19);
                        hxb.X(nextTextView4, jwb.u7, ewbVar);
                        nextTextView4.setTypeface(Typeface.DEFAULT);
                        nextTextView4.setTextSize(1, 15.0f);
                    }
                    i8++;
                }
                at4Var4.setTag(Integer.valueOf(jwb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(jh6.M0(2131754896, null));
                t7 t7Var = this.G;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
            } else if (i != 0 && i != 2) {
                if (i == 4) {
                    this.w.setBackground(jwb.M0(false));
                    this.r.setBackgroundColor(0);
                    this.r.setTag(Integer.valueOf(jwb.v7));
                    this.y.setVisibility(8);
                    this.e.setVisibility(0);
                    int i9 = 0;
                    while (true) {
                        at4Var3 = this.d;
                        if (i9 >= 2) {
                            break;
                        }
                        if (i9 == 0) {
                            nextTextView3 = at4Var3.getTextView();
                        } else {
                            nextTextView3 = at4Var3.getNextTextView();
                        }
                        if (nextTextView3 != null) {
                            nextTextView3.setGravity(51);
                            hxb.X(nextTextView3, jwb.t7, ewbVar);
                            nextTextView3.setTypeface(am.o());
                            nextTextView3.setTextSize(1, 15.0f);
                        }
                        i9++;
                    }
                    at4Var3.setTag(Integer.valueOf(jwb.t7));
                    this.d.setPadding(0, 0, this.N, 0);
                    this.x.setVisibility(8);
                    this.x.i();
                    r02 r02Var = this.n;
                    if (r02Var == null || r02Var.getGroupCall() == null || r02Var.getGroupCall().b == null || !r02Var.getGroupCall().b.rtmp_stream) {
                        z3 = false;
                    }
                    rd0 rd0Var2 = this.b0;
                    if (!z3) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    rd0Var2.setVisibility(i5);
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(-am.M(36.0f));
                        this.e.setTranslationX(-am.M(36.0f));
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
                    rd0 rd0Var3 = this.b0;
                    if (!hasRtmpStream) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    rd0Var3.setVisibility(i2);
                    if (i == 3 && VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().registerStateListener(this);
                    }
                    if (this.b0.getVisibility() != 8) {
                        o(false);
                    } else {
                        this.d.setTranslationX(0.0f);
                        this.e.setTranslationX(0.0f);
                    }
                    ct4 ct4Var = this.y;
                    if (!hasRtmpStream) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    ct4Var.setVisibility(i3);
                    if (VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P = z2;
                    z99 z99Var = this.E;
                    if (z2) {
                        i4 = 15;
                    } else {
                        i4 = 29;
                    }
                    z99Var.L(i4);
                    z99 z99Var2 = this.E;
                    z99Var2.J(z99Var2.f - 1, false, true);
                    this.y.invalidate();
                    this.r.setBackground(null);
                    this.r.setBackgroundColor(0);
                    this.x.setVisibility(8);
                    this.x.i();
                    ArrayList arrayList2 = jwb.F0().l;
                    if (!arrayList2.contains(this)) {
                        arrayList2.add(this);
                    }
                    if (!nc1Var.u) {
                        nc1Var.u = true;
                        nc1Var.t = SystemClock.elapsedRealtime();
                        hj2.d().a(60, nc1Var.F);
                    }
                    invalidate();
                    int i10 = 0;
                    while (true) {
                        at4Var2 = this.d;
                        if (i10 >= 2) {
                            break;
                        }
                        if (i10 == 0) {
                            nextTextView2 = at4Var2.getTextView();
                        } else {
                            nextTextView2 = at4Var2.getNextTextView();
                        }
                        if (nextTextView2 != null) {
                            nextTextView2.setGravity(19);
                            hxb.X(nextTextView2, jwb.A7, ewbVar);
                            nextTextView2.setTypeface(am.o());
                            nextTextView2.setTextSize(1, 14.0f);
                        }
                        i10++;
                    }
                    at4Var2.setTag(Integer.valueOf(jwb.A7));
                    this.F.setVisibility(8);
                    this.b.setVisibility(8);
                    this.e.setVisibility(8);
                    this.M.setVisibility(8);
                    this.d.setLayoutParams(b1f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setPadding(am.M(88.0f), 0, am.M(88.0f) + this.N, 0);
                    t7 t7Var3 = this.G;
                    if (t7Var3 != null) {
                        t7Var3.setVisibility(8);
                        this.G.setTag(null);
                    }
                }
            } else {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(jwb.v7));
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
                    at4Var = this.d;
                    if (i11 >= 2) {
                        break;
                    }
                    if (i11 == 0) {
                        nextTextView = at4Var.getTextView();
                    } else {
                        nextTextView = at4Var.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setGravity(19);
                        hxb.X(nextTextView, jwb.u7, ewbVar);
                        nextTextView.setTypeface(Typeface.DEFAULT);
                        nextTextView.setTextSize(1, 15.0f);
                    }
                    i11++;
                }
                at4Var.setTag(Integer.valueOf(jwb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                } else if (i == 0) {
                    imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var4 = this.G;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(jh6.M0(2131754896, null));
                } else {
                    imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setContentDescription(jh6.M0(2131754750, null));
                }
            }
        }
    }

    public void setDelegate(et4 et4Var) {
        this.p0 = et4Var;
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
        ca9 ca9Var = this.x;
        if (ca9Var != null) {
            ca9Var.setTranslationX(f);
        }
        at4 at4Var = this.d;
        if (at4Var != null) {
            at4Var.setTranslationX(f);
        }
        at4 at4Var2 = this.e;
        if (at4Var2 != null) {
            at4Var2.setTranslationX(f);
        }
        rd0 rd0Var = this.b0;
        if (rd0Var != null) {
            rd0Var.setTranslationX(f);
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
        dgc[] dgcVarArr;
        TextView nextTextView2;
        nc1 nc1Var = this.a;
        int i2 = nc1Var.A;
        if (i2 >= 0) {
            nc1Var.E = 1.0f;
            nc1Var.a(nc1.e(i2));
        }
        if (!i(MediaController.y().z(this.W), 1.0f)) {
            i = jwb.Fi;
        } else {
            i = jwb.x7;
        }
        ewb ewbVar = this.q0;
        int w0 = jwb.w0(i, ewbVar);
        cxa cxaVar = this.H;
        if (cxaVar != null) {
            cxaVar.a.u(w0);
            Paint paint = cxaVar.b;
            if (paint != null) {
                paint.setColor(w0);
            }
        }
        t7 t7Var = this.G;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background != null && background == this.E0) {
                if (w0 != this.J0) {
                    this.J0 = w0;
                    jwb.H1(background, w0 & 436207615, true);
                }
            } else {
                t7 t7Var2 = this.G;
                pg0 f0 = jwb.f0(436207615 & w0, 1, am.M(14.0f));
                this.E0 = f0;
                t7Var2.setBackground(f0);
                this.J0 = w0;
            }
        }
        if (this.b != null) {
            int w02 = jwb.w0(jwb.w7, ewbVar);
            if (this.F0 == null || w02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = w02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int w03 = jwb.w0(jwb.x7, ewbVar);
            if (this.G0 == null || w03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = w03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            for (int i3 = 0; i3 < 2; i3++) {
                at4 at4Var = this.e;
                if (i3 == 0) {
                    nextTextView2 = at4Var.getTextView();
                } else {
                    nextTextView2 = at4Var.getNextTextView();
                }
                if (nextTextView2 != null) {
                    nextTextView2.setTextColor(jwb.w0(jwb.x7, ewbVar));
                }
            }
        }
        at4 at4Var2 = this.d;
        if (at4Var2 != null) {
            Object tag = at4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                for (int i4 = 0; i4 < 2; i4++) {
                    at4 at4Var3 = this.d;
                    if (i4 == 0) {
                        nextTextView = at4Var3.getTextView();
                    } else {
                        nextTextView = at4Var3.getNextTextView();
                    }
                    if (nextTextView != null) {
                        nextTextView.setTextColor(jwb.w0(intValue, ewbVar));
                        CharSequence text = nextTextView.getText();
                        if ((text instanceof Spanned) && (dgcVarArr = (dgc[]) ((Spanned) text).getSpans(0, text.length(), dgc.class)) != null) {
                            for (dgc dgcVar : dgcVarArr) {
                                dgcVar.b = jwb.w0(jwb.t7, ewbVar);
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

    public FragmentContextView(Context context, am3 am3Var, boolean z) {
        this(context, am3Var, null, z, null);
    }
}
