package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
public final class zt1 implements mz1 {
    public int a;
    public final ov1 b;

    public zt1(ov1 ov1Var) {
        this.b = ov1Var;
    }

    @Override
    public final void A1() {
        int indexOfChild;
        int i;
        ov1 ov1Var = this.b;
        if (ov1Var.getParentActivity() != null) {
            if ((ov1Var.e != null || ov1Var.t8 != null) && ov1Var.fragmentView != null) {
                kj5 kj5Var = ov1Var.u2;
                if ((kj5Var == null || !kj5Var.W) && (indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U)) != -1) {
                    try {
                        ov1Var.fragmentView.performHapticFeedback(3, 2);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    kj5 kj5Var2 = ov1Var.u2;
                    if (kj5Var2 == null) {
                        kj5Var2 = ov1Var.x4(310.0f, 3, indexOfChild + 1, false);
                        ov1Var.u2 = kj5Var2;
                    }
                    TLRPC.UserFull userFull = ov1Var.t8;
                    if (userFull != null && userFull.voice_messages_forbidden) {
                        if (ov1Var.a0.d1) {
                            i = 2131743236;
                        } else {
                            i = 2131743159;
                        }
                        kj5Var2.u(gl.T2(ue6.a0(null, null, i, ov1Var.f.first_name)));
                    } else if (!ae2.v(ov1Var.e) && !ae2.s(ov1Var.e)) {
                        if (!ov1Var.V4()) {
                            boolean z = ov1Var.a0.d1;
                            kj5 kj5Var3 = ov1Var.u2;
                            TLRPC.Chat chat = ov1Var.e;
                            if (z) {
                                kj5Var3.u(ae2.L(21, chat));
                            } else {
                                kj5Var3.u(ae2.L(20, chat));
                            }
                        } else {
                            return;
                        }
                    } else if (ae2.P(20, ov1Var.e)) {
                        ov1Var.u2.u(ue6.M0(2131749300, null));
                    } else if (ae2.P(21, ov1Var.e)) {
                        ov1Var.u2.u(ue6.M0(2131749303, null));
                    } else if (ae2.P(7, ov1Var.e)) {
                        ov1Var.u2.u(ue6.M0(2131749306, null));
                    } else {
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = ov1Var.e.banned_rights;
                        if (tL_chatBannedRights != null) {
                            boolean C1 = gl.C1(tL_chatBannedRights);
                            kj5 kj5Var4 = ov1Var.u2;
                            if (C1) {
                                kj5Var4.u(ue6.M0(2131753940, null));
                            } else {
                                kj5Var4.u(ue6.a0("AttachMediaRestricted", null, 2131753941, ue6.v(ov1Var.e.banned_rights.until_date)));
                            }
                        } else {
                            return;
                        }
                    }
                    View sendButton = ov1Var.a0.getSendButton();
                    View audioVideoButtonContainer = ov1Var.a0.getAudioVideoButtonContainer();
                    if (sendButton.getAlpha() < audioVideoButtonContainer.getAlpha()) {
                        sendButton = audioVideoButtonContainer;
                    }
                    ov1Var.u2.y(sendButton, true);
                }
            }
        }
    }

    @Override
    public final void B() {
        boolean z;
        ov1 ov1Var = this.b;
        as1 as1Var = ov1Var.a0;
        boolean z2 = as1Var.o4;
        bz1 bz1Var = as1Var.V0;
        boolean z3 = false;
        if (bz1Var != null && bz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        qm0 qm0Var = ov1Var.xd;
        if (z2 && !z) {
            z3 = true;
        }
        qm0Var.a(z3, true);
    }

    @Override
    public final int B0() {
        return this.b.m1.getHeight();
    }

    @Override
    public final void C(boolean z) {
        this.b.yc(false, z);
    }

    @Override
    public final TL_stories.StoryItem C0() {
        return null;
    }

    @Override
    public final boolean E0(long j) {
        return false;
    }

    @Override
    public final void E1(boolean z) {
        ov1 ov1Var = this.b;
        View view = ov1Var.L2;
        if (view != null) {
            view.setVisibility(8);
        }
        ov1Var.t5 = !z;
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
        ov1 ov1Var = this.b;
        boolean z2 = false;
        if (ov1Var.q3 == null && CameraView.isCameraAllowed() && ov1Var.getParentActivity() != null) {
            Activity parentActivity = ov1Var.getParentActivity();
            mv1 mv1Var = ov1Var.Da;
            int i4 = cu5.e;
            r rVar = new r(parentActivity, ov1Var, mv1Var, true);
            ov1Var.q3 = rVar;
            rVar.setAnimationCallback(new sl1(ov1Var, (byte) 7));
            ov1Var.q3.setTrimCallback(new sl1(ov1Var, (byte) 8));
            ov1Var.q3.setRecordingUiFrameCallback(new xl6(ov1Var, (byte) 17));
            ov1Var.q3.setClipToPadding(false);
            r rVar2 = ov1Var.q3;
            wl0 wl0Var = ov1Var.L;
            yq1 yq1Var = ov1Var.x;
            View view = rVar2.G;
            ul0 c = wl0Var.c(view, yq1Var, false);
            c.r(gl.M(6.0f));
            c.s(gl.M(21.0f));
            view.setBackground(c);
            int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
            if (indexOfChild < 0) {
                indexOfChild = ov1Var.m1.getChildCount();
            }
            ov1Var.m1.addView(ov1Var.q3, Math.min(indexOfChild + 1, ov1Var.m1.getChildCount()), vxe.e(-1, -1, 51));
        }
        r rVar3 = ov1Var.q3;
        if (rVar3 != null) {
            if (i == 0) {
                rVar3.v();
                ov1Var.A0.G0();
                ov1Var.D0.O();
            } else if (i != 1 && i != 3 && i != 4) {
                if (i != 2) {
                    if (i != 5) {
                        return;
                    }
                } else {
                    z2 = true;
                }
                rVar3.f(z2);
            } else {
                rVar3.u(i, i2, i3, j, j2, z);
            }
        }
    }

    @Override
    public final boolean G0() {
        cu9 cu9Var;
        r rVar = this.b.q3;
        if (rVar != null && (cu9Var = rVar.S) != null) {
            int i = cu9Var.a;
            if (i == 4 || i == 5 || i == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void G1() {
        ov1 ov1Var = this.b;
        kj5 kj5Var = ov1Var.v2;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        kj5 kj5Var2 = ov1Var.x2;
        if (kj5Var2 != null) {
            kj5Var2.f(true);
        }
    }

    @Override
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3;
        CharSequence charSequence2;
        long j;
        kj5 kj5Var;
        TLRPC.ChatFull chatFull;
        MediaController z4 = MediaController.z();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z5 = false;
        ov1 ov1Var = this.b;
        if (isEmpty && !ov1Var.a0.T0()) {
            z3 = false;
        } else {
            z3 = true;
        }
        z4.N = z3;
        sr1 sr1Var = ov1Var.X1;
        if (sr1Var != null && sr1Var.getAdapter() != null) {
            charSequence2 = charSequence;
            ov1Var.X1.getAdapter().U(charSequence2, ov1Var.a0.getCursorPosition(), ov1Var.M6, false, false);
        } else {
            charSequence2 = charSequence;
        }
        vu4 vu4Var = ov1Var.b6;
        if (vu4Var != null) {
            gl.r(vu4Var);
            ov1Var.b6 = null;
        }
        TLRPC.Chat chat = ov1Var.e;
        if (chat == null || ae2.m(chat)) {
            as1 as1Var = ov1Var.a0;
            if (as1Var.N3 && (!as1Var.T0() || !ov1Var.a0.P2)) {
                if (z) {
                    ov1Var.ub(charSequence2, true);
                } else {
                    ov1Var.Y4(charSequence2);
                    vu4 vu4Var2 = new vu4(this, charSequence2, false, (byte) 4);
                    ov1Var.b6 = vu4Var2;
                    if (gl.S == null) {
                        j = 3000;
                    } else {
                        j = 1000;
                    }
                    gl.e3(vu4Var2, j);
                }
            }
        }
        ls1 ls1Var = ov1Var.Wa;
        if (ls1Var != null) {
            ArrayList arrayList = ls1Var.G;
            for (int i = 0; i < arrayList.size(); i++) {
                ((cx3) arrayList.get(i)).n = true;
            }
        }
        k99 k99Var = k99.B;
        if (k99Var != null) {
            k99Var.l = true;
        }
        k99 k99Var2 = k99.C;
        if (k99Var2 != null) {
            k99Var2.l = true;
        }
        if (!z2) {
            kj5 kj5Var2 = ov1Var.v2;
            if ((kj5Var2 != null && kj5Var2.W) || ((kj5Var = ov1Var.x2) != null && kj5Var.W)) {
                if (kj5Var2 != null) {
                    kj5Var2.f(true);
                }
                kj5 kj5Var3 = ov1Var.x2;
                if (kj5Var3 != null) {
                    kj5Var3.f(true);
                    return;
                }
                return;
            }
            vm1 vm1Var = ov1Var.nb;
            if (rgc.D(ov1Var.f) || ((chatFull = ov1Var.s8) != null && chatFull.slowmode_next_send_date > 0 && ov1Var.g4 == 0)) {
                z5 = true;
            }
            if (!ov1Var.y2 && !ov1Var.w2 && !z5 && wja.L < 3 && !ov1Var.a0.T0()) {
                gl.r(vm1Var);
                gl.e3(vm1Var, 4000L);
            }
        }
    }

    @Override
    public final void H1() {
        a aVar;
        ov1 ov1Var = this.b;
        aVar = ((e) ov1Var).actionBar;
        if (!aVar.o0) {
            r7 r7Var = ov1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(0);
            }
            q6 q6Var = ov1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            bs2 bs2Var = ov1Var.f0;
            if (bs2Var != null) {
                bs2Var.b(false);
            }
        }
    }

    @Override
    public final void I() {
        dkb dkbVar = this.b.s1;
        if (dkbVar != null) {
            dkbVar.f();
        }
    }

    @Override
    public final void I0() {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.y();
        }
    }

    @Override
    public final dv1 J() {
        return this.b.D5;
    }

    @Override
    public final boolean K0() {
        ov1 ov1Var = this.b;
        TLRPC.User user = ov1Var.f;
        if (user != null && !rgc.D(user) && !ov1Var.f.bot && ov1Var.h == null && ov1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void L() {
        a aVar;
        ov1 ov1Var = this.b;
        aVar = ((e) ov1Var).actionBar;
        if (!aVar.o0 && !ov1Var.f8() && TextUtils.isEmpty(ov1Var.a0.getSlowModeTimer())) {
            r7 r7Var = ov1Var.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = ov1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            bs2 bs2Var = ov1Var.f0;
            if (bs2Var != null) {
                bs2Var.b(true);
            }
        }
    }

    @Override
    public final void O0() {
        int i;
        ov1 ov1Var = this.b;
        Activity parentActivity = ov1Var.getParentActivity();
        i = ((e) ov1Var).currentAccount;
        long j = ov1Var.l6;
        la7 la7Var = ov1Var.y5;
        if (la7Var == null) {
            la7Var = la7.a();
        }
        new ka7(parentActivity, i, j, la7Var, ov1Var, ov1Var.getResourceProvider(), 0, new ul1(ov1Var, (byte) 9)).show();
    }

    @Override
    public final void R1() {
        ov1 ov1Var = this.b;
        r41 r41Var = ov1Var.Y1;
        if (r41Var != null) {
            r41Var.U0(0, null);
        }
        ov1Var.ma();
    }

    @Override
    public final void W0() {
        this.b.S4();
    }

    @Override
    public final void Y0() {
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        ov1 ov1Var = this.b;
        ov1Var.i5();
        as1 as1Var = ov1Var.a0;
        boolean z3 = as1Var.o4;
        bz1 bz1Var = as1Var.V0;
        if (bz1Var != null && bz1Var.getCurrentPage() == 0) {
            z = true;
        } else {
            z = false;
        }
        qm0 qm0Var = ov1Var.xd;
        if (z3 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        qm0Var.a(z2, true);
        if (z3) {
            Activity parentActivity = ov1Var.getParentActivity();
            i2 = ((e) ov1Var).classGuid;
            gl.h3(parentActivity, i2);
            h31 h31Var = h31.x;
            if (h31Var != null && h31Var.m) {
                h31Var.b();
            }
        } else {
            Activity parentActivity2 = ov1Var.getParentActivity();
            i = ((e) ov1Var).classGuid;
            gl.W2(parentActivity2, i);
        }
        sr1 sr1Var = ov1Var.X1;
        float f2 = 0.0f;
        if (sr1Var != null) {
            ViewPropertyAnimator animate = sr1Var.animate();
            if (!z3 && !ov1Var.isInPreviewMode()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).setInterpolator(q53.f).start();
        }
        dkb dkbVar = ov1Var.s1;
        if (dkbVar != null) {
            dkbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = ov1Var.s1.animate();
            if (!z3 && !ov1Var.isInPreviewMode()) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setInterpolator(q53.f).withEndAction(new cgc((byte) 9, this, z3)).start();
        }
    }

    @Override
    public final void a() {
        this.b.cd();
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
        ov1 ov1Var = this.b;
        ov1Var.uc(view, charSequence, z);
        r7 r7Var = ov1Var.j0;
        if (r7Var != null && r7Var.getVisibility() != 0) {
            ov1Var.j0.setVisibility(0);
            q6 q6Var = ov1Var.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            bs2 bs2Var = ov1Var.f0;
            if (bs2Var != null) {
                bs2Var.b(false);
            }
        }
    }

    @Override
    public final boolean b0() {
        int i;
        ov1 ov1Var = this.b;
        if ((!ov1Var.getMessagesController().v2(ov1Var.a()) || ov1Var.x4) && (i = ov1Var.g4) != 9 && ov1Var.h4 > 0) {
            if (i != 0) {
                if (i == 3 && ov1Var.e7() == ov1Var.getUserConfig().e()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void c0() {
        ov1 ov1Var = this.b;
        ov1Var.N9 = true;
        xt1 xt1Var = ov1Var.D0;
        if (xt1Var != null) {
            xt1Var.F(true);
        }
    }

    @Override
    public final void c1(CharSequence charSequence) {
        this.b.ub(charSequence, true);
    }

    @Override
    public final boolean d1() {
        b87 b87Var;
        d87 d87Var = this.b.x5;
        if (d87Var != null && (b87Var = d87Var.b) != null && !b87Var.e.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        dkb dkbVar = this.b.s1;
        if (dkbVar != null) {
            dkbVar.f();
        }
    }

    @Override
    public final void e1() {
        int i;
        long j;
        long j2;
        ov1 ov1Var = this.b;
        i = ((e) ov1Var).currentAccount;
        hq0 b = hq0.b(i);
        long j3 = ov1Var.l6;
        long c = (int) ov1Var.c();
        vr9 vr9Var = b.a;
        LongSparseArray u = vr9Var.u(j3, c);
        if (u != null && u.size() > 0) {
            int size = u.size();
            cq0 cq0Var = null;
            int i2 = 0;
            long j4 = 0;
            while (true) {
                if (i2 < size) {
                    j4 = u.keyAt(i2);
                    cq0Var = (cq0) u.valueAt(i2);
                    j = 0;
                    if (!cq0Var.e) {
                        break;
                    }
                    i2++;
                } else {
                    j = 0;
                    break;
                }
            }
            cq0 cq0Var2 = cq0Var;
            long j5 = j4;
            if (cq0Var2 != null && !cq0Var2.e) {
                Runnable runnable = cq0Var2.f;
                if (runnable != null) {
                    gl.r(runnable);
                }
                b.b.C(j3, c, j5, new Object());
                if (cq0Var2.d) {
                    cq0Var2.e = true;
                    j2 = j5;
                } else {
                    vr9Var.D(j3, c, j5);
                    j2 = j5;
                    or7 notificationCenter = b.getNotificationCenter();
                    dq0 dq0Var = new dq0(j3, cq0Var2.b, c);
                    c = c;
                    notificationCenter.k(or7.O5, dq0Var);
                }
                TLRPC.TL_sendMessageStopDraftAction tL_sendMessageStopDraftAction = new TLRPC.TL_sendMessageStopDraftAction();
                tL_sendMessageStopDraftAction.random_id = j2;
                TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                tL_messages_setTyping.peer = b.getMessagesController().j1(j3);
                tL_messages_setTyping.action = tL_sendMessageStopDraftAction;
                if (c != j) {
                    tL_messages_setTyping.flags |= 1;
                    tL_messages_setTyping.top_msg_id = (int) c;
                }
                b.getConnectionsManager().sendRequestTyped(tL_messages_setTyping, new aq0((byte) 0));
            }
        }
        ov1Var.o5(true);
    }

    @Override
    public final void f0() {
        this.b.za(0, false);
    }

    @Override
    public final boolean i() {
        return this.b.V4();
    }

    @Override
    public final int j() {
        return this.b.m1.Q();
    }

    @Override
    public final void j1() {
        int i;
        int i2;
        ov1 ov1Var = this.b;
        if (!ov1Var.a8() && (i = ov1Var.g4) != 6 && i != 8) {
            fg7 messagesController = ov1Var.getMessagesController();
            long j = ov1Var.l6;
            long j2 = ov1Var.s4;
            i2 = ((e) ov1Var).classGuid;
            messagesController.P4(0, i2, j, j2, null);
        }
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final void n() {
        boolean z;
        ov1 ov1Var = this.b;
        if (ov1Var.B0 != null) {
            ov1Var.d0 = ov1Var.a0.getBackgroundTop();
        }
        sr1 sr1Var = ov1Var.X1;
        if (sr1Var != null) {
            sr1Var.getAdapter().g0 = true;
        }
        if (ov1Var.H5 != null) {
            gl.e3(new no1(this, (byte) 9), 30L);
        }
        if (ov1Var.a0.U0()) {
            ov1Var.a0.P1();
            z = true;
        } else {
            z = false;
        }
        ov1Var.a0.G1(true, true, z);
        if (ov1Var.G5 != 0) {
            ov1Var.getConnectionsManager().cancelRequest(ov1Var.G5, true);
            ov1Var.G5 = 0;
        }
        ov1Var.fd(0, true);
        ov1Var.Oc(false);
        ov1Var.Fd(false);
    }

    @Override
    public final void n0() {
        ov1 ov1Var = this.b;
        oca sendMessagesHelper = ov1Var.getSendMessagesHelper();
        long j = ov1Var.l6;
        SparseArray sparseArray = sendMessagesHelper.e;
        SparseArray sparseArray2 = sendMessagesHelper.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < sparseArray2.size()) {
                TLRPC.Message message = (TLRPC.Message) sparseArray2.valueAt(i2);
                if (message.dialog_id == j) {
                    i = message.id;
                    break;
                }
                i2++;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseArray.size()) {
                        break;
                    }
                    TLRPC.Message message2 = (TLRPC.Message) sparseArray.valueAt(i3);
                    if (message2.dialog_id == j) {
                        i = message2.id;
                        break;
                    }
                    i3++;
                }
            }
        }
        int i4 = i;
        if (i4 != 0) {
            ov1Var.K(i4, 0, 0, 0, true, true);
        }
    }

    @Override
    public final void o(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        ov1 ov1Var = this.b;
        if (i != 0) {
            ov1Var.R4 = true;
        }
        ov1Var.N7();
        ov1Var.P7();
        ov1Var.ud(false, false);
        ov1Var.m1.invalidate();
        h31 h31Var = h31.x;
        if (h31Var != null && ov1Var.Wc != null) {
            h31Var.l();
        }
    }

    @Override
    public final void p(boolean z) {
        int i;
        int i2;
        ov1 ov1Var = this.b;
        if (z) {
            Activity parentActivity = ov1Var.getParentActivity();
            i2 = ((e) ov1Var).classGuid;
            gl.h3(parentActivity, i2);
            ov1Var.fragmentView.requestLayout();
            return;
        }
        Activity parentActivity2 = ov1Var.getParentActivity();
        i = ((e) ov1Var).classGuid;
        gl.W2(parentActivity2, i);
    }

    @Override
    public final void r() {
        this.b.yc(true, false);
    }

    @Override
    public final void s1() {
        dkb dkbVar = this.b.s1;
        if (dkbVar != null) {
            dkbVar.e();
        }
    }

    @Override
    public final void v() {
        dkb dkbVar = this.b.s1;
        if (dkbVar != null) {
            dkbVar.e();
        }
    }

    @Override
    public final void v1(int i) {
        int i2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.M(72.0f);
        ov1 ov1Var = this.b;
        if (i < currentActionBarHeight) {
            ov1Var.r5 = false;
            if (ov1Var.s1.getVisibility() == 0) {
                ov1Var.s1.setVisibility(4);
            }
        } else {
            ov1Var.r5 = true;
            if (ov1Var.s1.getVisibility() == 4 && !ov1Var.isInPreviewMode()) {
                ov1Var.s1.setVisibility(0);
            }
        }
        ov1Var.s5 = !ov1Var.a0.U0();
        if (ov1Var.a0.U0()) {
            i2 = 65536;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.a != i3) {
            ov1Var.d0 = 0;
        }
        this.a = i3;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        p14 p14Var;
        z77 z77Var;
        int i3;
        long b2;
        d87 d87Var;
        b87 b87Var;
        boolean z2;
        TLRPC.Message message;
        b87 b87Var2;
        ov1 ov1Var = this.b;
        ArrayList arrayList = ov1Var.M6;
        if (ov1Var.B0 != null) {
            ov1Var.d0 = ov1Var.a0.getBackgroundTop();
        }
        sr1 sr1Var = ov1Var.X1;
        if (sr1Var != null && sr1Var.getAdapter() != null) {
            ov1Var.X1.getAdapter().x.a(charSequence);
        }
        if (i != 0) {
            int i4 = ov1Var.h4;
            if (i4 == -1) {
                ov1Var.h4 = 0;
                i4 = 0;
            }
            if (charSequence != null) {
                ov1Var.h4 = i4 + 1;
            }
            d87 d87Var2 = ov1Var.x5;
            if (d87Var2 != null && (b87Var2 = d87Var2.b) != null && !b87Var2.e.isEmpty()) {
                ov1Var.h4 = ov1Var.x5.b.e.size() + ov1Var.h4;
            }
            ov1Var.ld(false);
        }
        if (!TextUtils.isEmpty(charSequence) && (d87Var = ov1Var.x5) != null && (b87Var = d87Var.b) != null && !b87Var.e.isEmpty() && ov1Var.x5.d == null && j <= 0) {
            ArrayList arrayList2 = new ArrayList();
            ov1Var.x5.b.b(arrayList2);
            if (arrayList2.size() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            TLRPC.Peer y1 = ov1Var.getMessagesController().y1(ov1Var.l6);
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList2.size()) {
                    break;
                }
                z77 z77Var2 = (z77) arrayList2.get(i5);
                if (z77Var2 != null && (message = z77Var2.k) != null && !z77.u5(message.peer_id, y1)) {
                    z2 = false;
                    break;
                }
                i5++;
            }
            if (z2) {
                h31 I = p31.b0(ov1Var).I(2131624048, ue6.M0(2131743946, null), ue6.M0(2131743945, null));
                w69 w69Var = ((e31) I.e).a;
                w69Var.setScaleX(1.8f);
                w69Var.setScaleY(1.8f);
                I.k(true);
            }
        }
        if (ae2.c0(ov1Var.e) && !ov1Var.x4 && (z77Var = ov1Var.F5) != null) {
            TLRPC.TL_forumTopic tL_forumTopic = z77Var.j1;
            if (tL_forumTopic == null) {
                i3 = ((e) ov1Var).currentAccount;
                b2 = z77.b2(i3, ov1Var.F5.k, true, false);
            } else {
                b2 = tL_forumTopic.id;
            }
            long j2 = b2;
            if (j2 != 0) {
                ov1Var.getMediaDataController().F(ov1Var.l6, j2, false);
            }
        }
        ov1Var.ac(false, null, null, null, null, z, i, null, false, j, null, true);
        as1 as1Var = ov1Var.a0;
        if (as1Var != null && as1Var.getEmojiView() != null && (p14Var = ov1Var.a0.getEmojiView().U0) != null) {
            if (p14Var.e) {
                fg7.s1(p14Var.a).P4(2, 0, p14Var.b, p14Var.c, null);
            }
            p14Var.f = -1L;
        }
        if (!ov1Var.getMessagesController().M3() && ov1Var.getMessagesController().H3 <= 0 && ov1Var.getMessagesController().b4 < 2 && !ov1Var.getUserConfig().p() && !TextUtils.isEmpty(charSequence) && arrayList != null) {
            for (int i6 = 1; i6 < Math.min(5, arrayList.size()); i6++) {
                z77 z77Var3 = (z77) arrayList.get(i6);
                if (z77Var3 != null && !z77Var3.O3() && ((z77.Q4(z77Var3.k) || z77Var3.g4()) && z77Var3.k.media_unread)) {
                    z7c.z(z77Var3, true);
                }
            }
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return this.b.Ga;
    }

    @Override
    public final void y(float f, int i) {
        r rVar = this.b.q3;
        if (rVar != null) {
            rVar.h(f, i);
        }
    }

    @Override
    public final void z0(int i) {
        int i2;
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ov1 ov1Var = this.b;
        if (ov1Var.r3.getVisibility() != i2) {
            ov1Var.r3.setVisibility(i2);
        }
    }
}
