package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class z37 extends bg0 {
    public static final z37[] b = new z37[4];
    public final LongSparseArray a;

    public z37(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static z37 a(int i) {
        z37 z37Var;
        z37[] z37VarArr = b;
        z37 z37Var2 = z37VarArr[i];
        if (z37Var2 == null) {
            synchronized (z37.class) {
                z37Var = z37VarArr[i];
                if (z37Var == null) {
                    z37Var = new z37(i);
                    z37VarArr[i] = z37Var;
                }
            }
            return z37Var;
        }
        return z37Var2;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -a87.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            nr7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(nr7.T, N0, 0, bool, bool);
        }
    }
}
