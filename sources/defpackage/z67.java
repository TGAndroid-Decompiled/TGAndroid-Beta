package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class z67 extends zg0 {
    public static final z67[] b = new z67[4];
    public final LongSparseArray a;

    public z67(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static z67 a(int i) {
        z67 z67Var;
        z67[] z67VarArr = b;
        z67 z67Var2 = z67VarArr[i];
        if (z67Var2 == null) {
            synchronized (z67.class) {
                z67Var = z67VarArr[i];
                if (z67Var == null) {
                    z67Var = new z67(i);
                    z67VarArr[i] = z67Var;
                }
            }
            return z67Var;
        }
        return z67Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -ab7.C1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().S1(N0, false);
            rv7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(rv7.V, N0, 0, bool, bool);
        }
    }
}
