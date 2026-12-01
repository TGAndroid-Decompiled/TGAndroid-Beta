package defpackage;

import android.os.Bundle;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vx4 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vx4(s3c s3cVar, long j, ArrayList arrayList, long j2, x30 x30Var) {
        this.a = (byte) 9;
        this.d = s3cVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = x30Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? tL_inputStorePaymentStarsGiveaway;
        int i = 0;
        switch (this.a) {
            case 0:
                cy4 cy4Var = (cy4) this.d;
                vy vyVar = (vy) this.e;
                long j = this.b;
                ez ezVar = (ez) this.f;
                long j2 = this.c;
                if (!f2b.v(cy4Var.currentAccount, false).e) {
                    vyVar.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    cy4Var.k(j, ezVar, j2, vyVar);
                    return;
                }
            case 1:
                s3c s3cVar = (s3c) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    s3cVar.getMessagesStorage().h2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && s3cVar.getMessagesController().B2(j3)) {
                        ui7 messagesStorage = s3cVar.getMessagesStorage();
                        messagesStorage.a.c(new jh7(messagesStorage, j3, j4, (byte) 2));
                        s3cVar.s(-j3, j4);
                    }
                    kr7.f(s3cVar.currentAccount).k(323, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                lo0 lo0Var = (lo0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = zn0.n(lo0Var.d2);
                int i2 = lo0Var.a2;
                int i3 = p28.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                lo0Var.h2.b(true);
                ArrayList arrayList = lo0Var.T1;
                ArrayList arrayList2 = lo0Var.V1;
                TLRPC.Chat chat = lo0Var.S1;
                boolean z2 = lo0Var.o2;
                boolean z3 = lo0Var.n2;
                int i4 = prepaidGiveaway.quantity;
                String str = lo0Var.m2;
                ho0 ho0Var = new ho0(lo0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                eo0 eo0Var = new eo0(lo0Var, (byte) 6);
                fg7 s1 = fg7.s1(yfc.t0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yfc.t0);
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i5 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i5 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i5 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = s1.j1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject2).id));
                        }
                    }
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i8 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i8 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i8 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = s1.j1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    tL_inputStorePaymentStarsGiveaway.stars = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
                    tL_inputStorePaymentStarsGiveaway.users = prepaidGiveaway.quantity;
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj3 = arrayList2.get(i9);
                        i9++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                TLRPC.TL_payments_launchPrepaidGiveaway tL_payments_launchPrepaidGiveaway = new TLRPC.TL_payments_launchPrepaidGiveaway();
                tL_payments_launchPrepaidGiveaway.giveaway_id = prepaidGiveaway.id;
                tL_payments_launchPrepaidGiveaway.peer = s1.j1(-chat.id);
                tL_payments_launchPrepaidGiveaway.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(tL_payments_launchPrepaidGiveaway, new qn0((phc) eo0Var, s1, (phc) ho0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((hx5) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((ov1) this.e).presentFragment(new oz8(bundle, (vsb) this.f));
                return;
            case 4:
                ed4 ed4Var = (ed4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = ed4Var.f(j9, j10, ed4Var.M);
                } catch (Throwable th) {
                    zd4.g(th, true);
                    jArr[0] = 0;
                }
                if (ed4Var.Y == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                MediaController mediaController = (MediaController) this.d;
                ar6 ar6Var = (ar6) this.e;
                long j11 = this.b;
                long j12 = this.c;
                no1 no1Var = (no1) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (MediaController.cropOpusFile(mediaController.k1.getAbsolutePath(), ar6Var.getAbsolutePath(), j11, j12)) {
                    File file = mediaController.k1;
                    if (file != null) {
                        file.delete();
                    }
                    mediaController.k1 = ar6Var;
                    mediaController.l1 = j12 - j11;
                    gl.d3(no1Var);
                    return;
                }
                return;
            case 6:
                ((nv6) this.d).getNotificationCenter().k(74, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 7:
                ui7 ui7Var = (ui7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                ui7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = ui7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j13 + " AND mid = " + j14 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Exception e) {
                        ui7Var.p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                    countDownLatch2.countDown();
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    countDownLatch2.countDown();
                    throw th2;
                }
            case 8:
                ((ui7) this.d).U1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                s3c s3cVar2 = (s3c) this.d;
                long j15 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j16 = this.c;
                x30 x30Var = (x30) this.f;
                s3cVar2.getClass();
                if (r11.a) {
                    StringBuilder o = vo8.o(j15, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    m00.q(i, o);
                }
                s3cVar2.u(j15, arrayList3, null, true, 0, -1);
                s3cVar2.y(j15, true);
                if (s3cVar2.f(j15, j16) != null) {
                    x30Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j16;
                s3cVar2.v(j15, arrayList4, x30Var);
                return;
        }
    }

    public vx4(nv6 nv6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 6;
        this.d = nv6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public vx4(cy4 cy4Var, vy vyVar, long j, ez ezVar, long j2) {
        this.a = (byte) 0;
        this.d = cy4Var;
        this.e = vyVar;
        this.b = j;
        this.f = ezVar;
        this.c = j2;
    }

    public vx4(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public vx4(Object obj, Serializable serializable, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = serializable;
        this.b = j;
        this.c = j2;
        this.f = obj2;
    }

    public vx4(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
