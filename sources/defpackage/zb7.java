package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class zb7 implements Runnable {
    public final byte a = 1;
    public final zg7 b;
    public final long c;
    public final int d;
    public final long e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public zb7(zg7 zg7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, am6 am6Var, int i, long j2) {
        this.b = zg7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = am6Var;
        this.d = i;
        this.e = j2;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                zg7 zg7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                pj7 pj7Var = (pj7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                og7 og7Var = (og7) this.r;
                if (!zArr[0]) {
                    ol.d3(new xe(zg7Var, zArr, pj7Var.P(j), r8, j2, i2, og7Var, (byte) 3));
                    return;
                }
                return;
            default:
                zg7 zg7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                am6 am6Var = (am6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] c2 = zg7Var2.getMessagesStorage().c2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c2 != null) {
                            sparseArray.put(tL_updateMessageID.id, c2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        ol.d3(new qd7(zg7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.c(new ke7(zg7Var2, updates_channeldifference, j3, chat, am6Var, i3, j4));
                return;
        }
    }

    public zb7(zg7 zg7Var, boolean[] zArr, pj7 pj7Var, long j, Runnable[] runnableArr, long j2, int i, og7 og7Var) {
        this.b = zg7Var;
        this.f = zArr;
        this.h = pj7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = og7Var;
    }
}
