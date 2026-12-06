package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class yd7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final qm6 c;

    public yd7(qh7 qh7Var, qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = qm6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                qh7 qh7Var = this.b;
                qm6 qm6Var = this.c;
                xv7 notificationsController = qh7Var.getNotificationsController();
                notificationsController.getClass();
                if (qm6Var.m() != 0) {
                    for (int i = 0; i < qm6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) qm6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                k97 k97Var = (k97) arrayList.get(i2);
                                if (k97Var != null && (message = k97Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, k97Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    xv7.l0.b(new sj7(notificationsController, qm6Var, (byte) 22));
                }
                l6c l6cVar = qh7Var.j4;
                l6cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < qm6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) qm6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) l6cVar.e.f(l6c.p(((k97) arrayList2.get(i4)).f1(), -k97.B0(((k97) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((k97) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-k97.B0(((k97) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                ul.e3(new yd7(this.b, this.c, (byte) 0));
                return;
            default:
                qh7 qh7Var2 = this.b;
                qm6 qm6Var2 = this.c;
                for (int i5 = 0; i5 < qm6Var2.m(); i5++) {
                    qh7Var2.A5(0, qm6Var2.j(i5), (ArrayList) qm6Var2.n(i5));
                }
                qh7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
