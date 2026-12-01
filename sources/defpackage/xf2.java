package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class xf2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public xf2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        ArrayList arrayList = (ArrayList) this.d;
        ov1 ov1Var = ((yu1) this.c).a;
        i = ((e) ov1Var).currentAccount;
        ij.q0(nca.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, ov1Var.i7(), ov1Var.y5), null, ov1Var);
    }

    private final void b() {
        int i = ChatActivityEnterView.X7;
        ((zy1) this.d).run();
        r4f.c(((ChatActivityEnterView) this.c).R, this.b);
    }

    private final void c() {
        yx0 yx0Var;
        j22 j22Var = (j22) this.c;
        Context context = j22Var.getContext();
        l02 l02Var = new l02(j22Var, (byte) 17);
        red I = ij.I(context, this.b, l02Var, (ysb) this.d);
        if (I != null) {
            yx0Var = (yx0) I.a;
        } else {
            yx0Var = null;
        }
        j22Var.n1 = yx0Var;
    }

    private final void d() {
        z62 z62Var;
        b72 b72Var = (b72) this.c;
        z62 z62Var2 = (z62) this.d;
        c72 c72Var = b72Var.Q;
        if (!c72Var.K.J1 && b72Var.E == this.b && (z62Var = b72Var.G) == z62Var2) {
            c72Var.V = z62Var;
            c72Var.b0 = z62Var.a.a;
            c72Var.W = false;
            b72Var.H = 0.0f;
            b72Var.invalidate();
            ValueAnimator valueAnimator = c72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new x62(b72Var, (byte) 1));
            c72Var.a0.setDuration(200L);
            c72Var.a0.start();
            z62 z62Var3 = c72Var.V;
            RectF e = z62Var3.e(z62Var3.c());
            RectF b = c72Var.V.b();
            c72Var.S = (((c72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            c72Var.R = (c72Var.Q - e.top) / e.height();
            c72Var.T = b.width();
            c72Var.U = b.height();
            try {
                c72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        eh2 eh2Var = (eh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        eh2Var.getMessagesController().d0(eh2Var.N, user);
        eh2Var.y0(this.b);
        if (eh2Var.n != null && user != null && p31.a(eh2Var)) {
            p31.D(eh2Var, user, eh2Var.n.title).j();
        }
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        uh3 uh3Var = (uh3) this.c;
        th3 th3Var = (th3) this.d;
        dbb dbbVar = uh3Var.s;
        ArrayList arrayList = uh3Var.y;
        yk3 yk3Var = uh3Var.f0;
        if (yk3Var != null && yk3Var.getParentActivity() != null) {
            int i = th3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((rh3) arrayList.get(i2)).c;
                    if (j != bgc.h(uh3Var.f).n && dbbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (th3Var.G && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(th3Var.F));
                z3 = false;
                z2 = true;
            } else if (!th3Var.G && dbbVar.K(th3Var.F)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((rh3) arrayList.get(i3)).c;
                    if (!th3Var.G && dbbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == th3Var.F) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (dbbVar.J(((rh3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((rh3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            nhb orCreateStoryViewer = yk3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new ht(uh3Var, this.b, (byte) 13));
            Context context = uh3Var.getContext();
            lbb a = lbb.a(uh3Var.h);
            a.e = new f51((byte) 4, uh3Var, z2);
            if (uh3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void g() {
        yk3 yk3Var = (yk3) this.c;
        x30 x30Var = (x30) this.d;
        if (yk3Var.H.bot_admin_rights != null) {
            yk3Var.getMessagesController().d5(-this.b, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), yk3Var.H.bot_admin_rights, null, false, yk3Var, true, true, null, x30Var, new ku2(x30Var, (byte) 24));
            return;
        }
        x30Var.run();
    }

    private final void h() {
        n05 n05Var = (n05) this.c;
        shc shcVar = (shc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        n05Var.dismiss();
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        jc5 jc5Var = (jc5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        jc5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (update2 instanceof TL_update.TL_updateMessageID) {
                    i = ((TL_update.TL_updateMessageID) update2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        yd2 yd2Var = jc5Var.P2;
        if (yd2Var != null && i != 0) {
            HashMap hashMap = yd2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            jc5Var.y0(true);
        }
    }

    private final void j() {
        ((lz5) this.c).Fd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            ov1 fa = ov1.fa(l.longValue());
            S.presentFragment(fa);
            TLRPC.Chat M0 = fg7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                gl.e3(new b46(fa, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = LaunchActivity.C1;
        gl.d3(new vv5(launchActivity, vi7.a0(launchActivity.P).i0(this.b), (m46) this.d, (byte) 9));
    }

    private final void m() {
        bg6 bg6Var = (bg6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (bg6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            bg6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            bg6Var.getMessagesController().j4(messages_messages.users, false);
            bg6Var.getMessagesController().c4(messages_messages.chats, false);
            gl6 gl6Var = bg6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            gl6Var.k(j, arrayList);
            bg6Var.getNotificationCenter().k(nr7.I4, Long.valueOf(j));
            bg6Var.j0(messages_messages.messages);
            bg6Var.getLocationController().j(bg6Var.m0);
            if (bg6Var.Q0 == null) {
                kf6 kf6Var = new kf6(bg6Var, (byte) 0);
                bg6Var.Q0 = kf6Var;
                gl.e3(kf6Var, 5000L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf2.run():void");
    }

    public xf2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
