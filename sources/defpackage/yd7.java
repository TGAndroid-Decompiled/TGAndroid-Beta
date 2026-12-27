package defpackage;

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
public final class yd7 extends ii0 {
    public static final yd7[] b = new yd7[4];
    public final LongSparseArray a;

    public yd7(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static yd7 a(int i) {
        yd7 yd7Var;
        yd7[] yd7VarArr = b;
        yd7 yd7Var2 = yd7VarArr[i];
        if (yd7Var2 == null) {
            synchronized (yd7.class) {
                yd7Var = yd7VarArr[i];
                if (yd7Var == null) {
                    yd7Var = new yd7(i);
                    yd7VarArr[i] = yd7Var;
                }
            }
            return yd7Var;
        }
        return yd7Var2;
    }

    public final void b(qdc qdcVar) {
        long j = -vh7.F1(qdcVar.peer);
        this.a.put(j, null);
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            P0.requests_pending = qdcVar.requests_pending;
            P0.recent_requesters = qdcVar.recent_requesters;
            P0.flags |= 131072;
            getMessagesStorage().T1(P0, false);
            e38 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(e38.V, P0, 0, bool, bool);
        }
    }
}
