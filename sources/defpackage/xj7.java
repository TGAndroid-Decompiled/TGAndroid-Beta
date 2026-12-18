package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xj7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final ArrayList c;
    public final long d;

    public xj7(ep7 ep7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ep7Var;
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
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                ep7Var.getMessagesStorage().W1(j4, -j4, arrayList2, messagesStorage.S0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                ep7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ug7 ug7Var = (ug7) ep7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (ug7Var != null) {
                            ug7Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) ep7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        ug7 ug7Var2 = (ug7) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (ug7Var2.f1() == ((Integer) arrayList.get(i4)).intValue()) {
                                ug7Var2.Z = true;
                            } else {
                                i4++;
                            }
                        }
                    }
                    return;
                }
                return;
            case 2:
                if (arrayList != null) {
                    ep7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        ep7 messagesController = ep7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (ep7Var.B2(j5)) {
                            j = gl3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.r3(j5, i6, 0, i, false, j, 0, true, 0);
                        sr7 messagesStorage2 = ep7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (ep7Var.B2(j5)) {
                            j2 = gl3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.j2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                ep7Var.getMessagesStorage().a.b(new pm7(ep7Var, (byte) 3));
                return;
            case 3:
                ep7Var.A5(0, -j3, arrayList);
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                cm.f3(new xj7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                ep7Var.A5(0, j3, arrayList);
                ep7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public xj7(ep7 ep7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = arrayList;
        this.d = j;
    }
}
