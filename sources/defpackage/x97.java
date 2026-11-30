package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class x97 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final ej6 c;

    public x97(ce7 ce7Var, ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = ej6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                ce7 ce7Var = this.b;
                ej6 ej6Var = this.c;
                dr7 notificationsController = ce7Var.getNotificationsController();
                notificationsController.getClass();
                if (ej6Var.m() != 0) {
                    for (int i = 0; i < ej6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) ej6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                y57 y57Var = (y57) arrayList.get(i2);
                                if (y57Var != null && (message = y57Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, y57Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    dr7.l0.c(new an7(notificationsController, ej6Var, (byte) 12));
                }
                h1c h1cVar = ce7Var.h4;
                h1cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < ej6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) ej6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) h1cVar.e.f(h1c.p(((y57) arrayList2.get(i4)).e1(), -y57.B0(((y57) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((y57) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-y57.B0(((y57) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    h1cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                gl.d3(new x97(this.b, this.c, (byte) 0));
                return;
            default:
                ce7 ce7Var2 = this.b;
                ej6 ej6Var2 = this.c;
                for (int i5 = 0; i5 < ej6Var2.m(); i5++) {
                    ce7Var2.z5(0, ej6Var2.j(i5), (ArrayList) ej6Var2.n(i5));
                }
                ce7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
