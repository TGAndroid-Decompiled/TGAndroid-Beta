package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wo7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final long d;
    public final Object e;

    public wo7(Object obj, boolean z, long j, long j2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull O0;
        boolean z;
        long j;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.e;
                boolean z2 = this.b;
                long j2 = this.c;
                long j3 = this.d;
                if (z2 && (O0 = pq7Var.O0(j2)) != null) {
                    int i = O0.flags2;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    O0.flags2 = the.b(i, 8388608, z);
                    O0.guard_bot_id = j3;
                    pq7Var.getMessagesStorage().S1(O0, false);
                    j38 notificationCenter = pq7Var.getNotificationCenter();
                    Boolean bool = Boolean.FALSE;
                    notificationCenter.k(33, O0, 0, bool, bool);
                }
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            default:
                f7a f7aVar = (f7a) this.e;
                boolean z3 = this.b;
                long j4 = this.c;
                long j5 = this.d;
                if (f7aVar.k0 == 6) {
                    long j6 = 1000;
                    if (z3) {
                        long j7 = j4 + j5;
                        ArrayList arrayList = f7aVar.Q;
                        ArrayList arrayList2 = f7aVar.P;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            long longValue = ((Long) arrayList.get(size)).longValue();
                            long j8 = j4 * j6;
                            if (longValue >= j8 && longValue <= j7 * j6) {
                                j = j6;
                                arrayList.set(size, Long.valueOf(Math.max(0L, longValue - j8)));
                            } else {
                                j = j6;
                                ((Bitmap) arrayList2.remove(size)).recycle();
                                arrayList.remove(size);
                            }
                            size--;
                            j6 = j;
                        }
                    }
                    f7aVar.N = j5;
                    f7aVar.W = 0L;
                    f7aVar.S = 0L;
                    f7aVar.T = j5;
                    f7aVar.D(2);
                    f7aVar.l.Y(f7aVar.c0, f7aVar.N * j6, f7aVar.u);
                    return;
                }
                return;
        }
    }
}
