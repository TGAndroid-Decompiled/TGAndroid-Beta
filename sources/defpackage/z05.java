package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z05 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public z05(tte tteVar, long j, ArrayList arrayList, long j2, p50 p50Var) {
        this.a = (byte) 8;
        this.d = tteVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = p50Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? t8cVar;
        int i = 0;
        switch (this.a) {
            case 0:
                g15 g15Var = (g15) this.d;
                j00 j00Var = (j00) this.e;
                long j = this.b;
                s00 s00Var = (s00) this.f;
                long j2 = this.c;
                if (!o5b.v(g15Var.currentAccount, false).e) {
                    j00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    g15Var.k(j, s00Var, j2, j00Var);
                    return;
                }
            case 1:
                tte tteVar = (tte) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    pcd pcdVar = (pcd) tLObject;
                    tL_forumTopic.totalMessagesCount = pcdVar.count;
                    tteVar.getMessagesStorage().m2(j3, tL_forumTopic, 16);
                    if (pcdVar.count == 0 && tteVar.getMessagesController().F2(j3)) {
                        xl7 messagesStorage = tteVar.getMessagesStorage();
                        messagesStorage.a.b(new xj7(messagesStorage, j3, j4, (byte) 2));
                        tteVar.t(-j3, j4);
                    }
                    yv7.f(tteVar.currentAccount).k(329, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                yp0 yp0Var = (yp0) this.d;
                gkc gkcVar = (gkc) this.e;
                ikc ikcVar = (ikc) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = mp0.n(yp0Var.g2);
                int i2 = yp0Var.d2;
                int i3 = f78.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                yp0Var.k2.b(true);
                ArrayList arrayList = yp0Var.W1;
                ArrayList arrayList2 = yp0Var.Y1;
                tub tubVar = yp0Var.V1;
                boolean z2 = yp0Var.r2;
                boolean z3 = yp0Var.q2;
                int i4 = gkcVar.quantity;
                String str = yp0Var.p2;
                up0 up0Var = new up0(yp0Var, ikcVar, j5, j6, gkcVar);
                rp0 rp0Var = new rp0(yp0Var, (byte) 6);
                gj7 w1 = gj7.w1(b6f.w0);
                ?? connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                if (gkcVar instanceof hkc) {
                    t8cVar = new q8c();
                    t8cVar.only_new_subscribers = z;
                    t8cVar.winners_are_visible = z2;
                    t8cVar.prize_description = str;
                    t8cVar.until_date = n;
                    int i5 = t8cVar.flags;
                    t8cVar.flags = i5 | 6;
                    if (z3) {
                        t8cVar.flags = i5 | 22;
                    }
                    t8cVar.random_id = System.currentTimeMillis();
                    t8cVar.additional_peers = new ArrayList<>();
                    t8cVar.boost_peer = w1.n1(-tubVar.id);
                    t8cVar.currency = "";
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        t8cVar.countries_iso2.add(((t8d) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof tub) {
                            t8cVar.additional_peers.add(w1.n1(-((tub) tLObject2).id));
                        }
                    }
                } else if (gkcVar instanceof ikc) {
                    t8cVar = new t8c();
                    t8cVar.only_new_subscribers = z;
                    t8cVar.winners_are_visible = z2;
                    t8cVar.prize_description = str;
                    t8cVar.until_date = n;
                    int i8 = t8cVar.flags;
                    t8cVar.flags = i8 | 6;
                    if (z3) {
                        t8cVar.flags = i8 | 22;
                    }
                    t8cVar.random_id = System.currentTimeMillis();
                    t8cVar.additional_peers = new ArrayList<>();
                    t8cVar.boost_peer = w1.n1(-tubVar.id);
                    t8cVar.currency = "";
                    t8cVar.stars = ((ikc) gkcVar).stars;
                    t8cVar.users = gkcVar.quantity;
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj3 = arrayList2.get(i9);
                        i9++;
                        t8cVar.countries_iso2.add(((t8d) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof tub) {
                            t8cVar.additional_peers.add(w1.n1(-((tub) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.giveaway_id = gkcVar.id;
                tLMethod.peer = w1.n1(-tubVar.id);
                tLMethod.purpose = t8cVar;
                connectionsManager.sendRequest(tLMethod, new dp0((d8f) rp0Var, w1, (d8f) up0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((g16) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((yv1) this.e).presentFragment(new r39(bundle, (wie) this.f));
                return;
            case 4:
                zf4 zf4Var = (zf4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = zf4Var.h(j9, j10, zf4Var.M);
                } catch (Throwable th) {
                    tg4.g(th, true);
                    jArr[0] = 0;
                }
                if (zf4Var.X == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((sy6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                xl7 xl7Var = (xl7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                xl7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = xl7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        countDownLatch2.countDown();
                        throw th2;
                    }
                } catch (Exception e) {
                    xl7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((xl7) this.d).Y1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                tte tteVar2 = (tte) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                p50 p50Var = (p50) this.f;
                tteVar2.getClass();
                if (y21.a) {
                    StringBuilder o = vs8.o(j13, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    h50.q(i, o);
                }
                tteVar2.v(j13, arrayList3, null, true, 0, -1);
                tteVar2.z(j13, true);
                if (tteVar2.g(j13, j14) != null) {
                    p50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                tteVar2.w(j13, arrayList4, p50Var);
                return;
        }
    }

    public z05(g15 g15Var, j00 j00Var, long j, s00 s00Var, long j2) {
        this.a = (byte) 0;
        this.d = g15Var;
        this.e = j00Var;
        this.b = j;
        this.f = s00Var;
        this.c = j2;
    }

    public z05(sy6 sy6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = sy6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public z05(zf4 zf4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = zf4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public z05(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public z05(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
