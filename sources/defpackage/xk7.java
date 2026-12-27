package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xk7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final ArrayList c;
    public final long d;

    public xk7(kq7 kq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        int i;
        long j;
        long j2;
        byte b = this.a;
        long j3 = this.d;
        ArrayList arrayList = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                at7 messagesStorage = kq7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                kq7Var.getMessagesStorage().X1(j4, -j4, arrayList2, messagesStorage.T0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                kq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        vh7 vh7Var = (vh7) kq7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (vh7Var != null) {
                            vh7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) kq7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        vh7 vh7Var2 = (vh7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (vh7Var2.i1() == ((Integer) arrayList.get(i4)).intValue()) {
                                vh7Var2.Z = true;
                            } else {
                                i4++;
                            }
                        }
                    }
                    return;
                }
                return;
            case 2:
                an.h3(new xk7(this.b, this.d, this.c, (byte) 5));
                return;
            case 3:
                if (arrayList != null) {
                    kq7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        kq7 messagesController = kq7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (kq7Var.F2(j5)) {
                            j = dm3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.w3(j5, i6, 0, i, false, j, 0, true, 0);
                        at7 messagesStorage2 = kq7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (kq7Var.F2(j5)) {
                            j2 = dm3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.k2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                kq7Var.getMessagesStorage().a.b(new xn7(kq7Var, (byte) 4));
                return;
            case 4:
                kq7Var.G5(0, -j3, arrayList);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                kq7Var.G5(0, j3, arrayList);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public xk7(kq7 kq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
