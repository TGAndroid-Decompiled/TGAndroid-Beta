package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class z2a implements Runnable {
    public final byte a;
    public final g3a b;
    public final long c;

    public z2a(g3a g3aVar, long j, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = g3aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) zl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    g3aVar.getMessagesController().S.l(dialog.id);
                }
                g3aVar.getMessagesStorage().a.c(new z2a(g3aVar, j2, (byte) 1));
                oj7 messagesStorage = g3aVar.getMessagesStorage();
                messagesStorage.a.c(new lh7(messagesStorage, 1, j2, (byte) 0));
                g3aVar.getNotificationCenter().k(3, new Object[0]);
                g3aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                ol.d3(new z2a(g3aVar, j, (byte) 2));
                return;
            case 2:
                eu7 notificationsController = g3aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                g3aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                g3aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
