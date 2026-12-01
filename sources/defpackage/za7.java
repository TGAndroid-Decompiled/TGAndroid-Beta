package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class za7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final ArrayList c;
    public final long d;

    public za7(fg7 fg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fg7Var;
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
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                fg7Var.getMessagesStorage().T1(j4, -j4, arrayList2, messagesStorage.P0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                fg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        z77 z77Var = (z77) fg7Var.V.get(((Integer) arrayList.get(i2)).intValue());
                        if (z77Var != null) {
                            z77Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) fg7Var.S.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        z77 z77Var2 = (z77) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (z77Var2.e1() == ((Integer) arrayList.get(i4)).intValue()) {
                                z77Var2.Z = true;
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
                    fg7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i5);
                        fg7 messagesController = fg7Var.getMessagesController();
                        int i6 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null) {
                            i = message.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (fg7Var.B2(j5)) {
                            j = bh3.n(tL_forumTopic.from_id);
                        } else {
                            j = tL_forumTopic.id;
                        }
                        messagesController.r3(j5, i6, 0, i, false, j, 0, true, 0);
                        vi7 messagesStorage2 = fg7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (fg7Var.B2(j5)) {
                            j2 = bh3.n(tL_forumTopic.from_id);
                        } else {
                            j2 = tL_forumTopic.id;
                        }
                        messagesStorage2.f2(tL_forumTopic.top_message, 0, j6, j2);
                    }
                }
                fg7Var.getMessagesStorage().a.c(new ae7(fg7Var, (byte) 2));
                return;
            case 3:
                fg7Var.z5(0, -j3, arrayList);
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 4:
                gl.d3(new za7(this.b, this.d, this.c, (byte) 5));
                return;
            default:
                fg7Var.z5(0, j3, arrayList);
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public za7(fg7 fg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
