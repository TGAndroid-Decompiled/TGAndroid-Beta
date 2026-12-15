package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class w67 extends zg0 {
    public static final w67[] b = new w67[4];
    public final LongSparseArray a;

    public w67(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static w67 a(int i) {
        w67 w67Var;
        w67[] w67VarArr = b;
        w67 w67Var2 = w67VarArr[i];
        if (w67Var2 == null) {
            synchronized (w67.class) {
                w67Var = w67VarArr[i];
                if (w67Var == null) {
                    w67Var = new w67(i);
                    w67VarArr[i] = w67Var;
                }
            }
            return w67Var;
        }
        return w67Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -xa7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().R1(N0, false);
            ov7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ov7.V, N0, 0, bool, bool);
        }
    }
}
