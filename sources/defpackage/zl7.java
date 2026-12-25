package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zl7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayList f;

    public zl7(cq7 cq7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = this.d;
                int i2 = this.e;
                if (i == 0) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) cq7Var.W.f(j2);
                    if (dialog == null) {
                        cq7Var.getMessagesStorage().V1(j2, i2, true, false);
                        return;
                    }
                    int i3 = dialog.unread_poll_votes_count + i2;
                    dialog.unread_poll_votes_count = i3;
                    if (i3 < 0) {
                        dialog.unread_poll_votes_count = 0;
                    }
                    cq7Var.getMessagesStorage().n2(dialog.unread_poll_votes_count, j2, 0L, false);
                    cq7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                    return;
                }
                int C = cq7Var.getMessagesController().m4.C(i2, j2, j, true);
                if (C >= 0) {
                    cq7Var.getMessagesStorage().n2(C, j2, j, true);
                    cq7Var.getNotificationCenter().k(312, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                    return;
                }
                return;
            case 1:
                long j3 = this.c;
                int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                long j4 = this.d;
                int i5 = this.e;
                if (i4 == 0) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) cq7Var.W.f(j4);
                    if (dialog2 == null) {
                        cq7Var.getMessagesStorage().V1(j4, i5, true, true);
                        return;
                    }
                    int i6 = dialog2.unread_reactions_count + i5;
                    dialog2.unread_reactions_count = i6;
                    if (i6 < 0) {
                        dialog2.unread_reactions_count = 0;
                    }
                    cq7Var.getMessagesStorage().o2(dialog2.unread_reactions_count, j4, 0L, false);
                    if (cq7Var.z2(j4) || cq7Var.F2(j4) || j4 > 0) {
                        cq7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                        return;
                    }
                    return;
                }
                int D = cq7Var.getMessagesController().m4.D(i5, j4, j3, true);
                if (D >= 0) {
                    cq7Var.getMessagesStorage().o2(D, j4, j3, true);
                    if (cq7Var.z2(j4) || cq7Var.F2(j4) || j4 > 0) {
                        cq7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                jv6 jv6Var = cq7Var.W;
                long j5 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) jv6Var.f(j5);
                int i7 = this.e;
                if (dialog3 == null) {
                    cq7Var.getMessagesStorage().V1(j5, i7, false, false);
                    return;
                }
                dialog3.unread_poll_votes_count = i7;
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                long j6 = this.d;
                messagesStorage.n2(i7, j5, j6, false);
                cq7Var.getNotificationCenter().k(312, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i7), arrayList);
                return;
            case 3:
                gic gicVar = cq7Var.getMessagesController().m4;
                int i8 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                gicVar.C(i8, j7, j8, false);
                cq7Var.getMessagesStorage().n2(i8, j7, j8, false);
                cq7Var.getNotificationCenter().k(312, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i8), arrayList);
                return;
            case 4:
                jv6 jv6Var2 = cq7Var.W;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) jv6Var2.f(j9);
                int i9 = this.e;
                if (dialog4 == null) {
                    cq7Var.getMessagesStorage().V1(j9, i9, false, true);
                    return;
                }
                dialog4.unread_reactions_count = i9;
                qs7 messagesStorage2 = cq7Var.getMessagesStorage();
                long j10 = this.d;
                messagesStorage2.o2(i9, j9, j10, false);
                cq7Var.getNotificationCenter().k(311, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i9), arrayList);
                return;
            case 5:
                gic gicVar2 = cq7Var.getMessagesController().m4;
                int i10 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                gicVar2.D(i10, j11, j12, false);
                cq7Var.getMessagesStorage().o2(i10, j11, j12, false);
                cq7Var.getNotificationCenter().k(311, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i10), arrayList);
                return;
            default:
                gic gicVar3 = cq7Var.getMessagesController().m4;
                int i11 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                gicVar3.D(i11, j13, j14, false);
                cq7Var.getMessagesStorage().o2(i11, j13, j14, false);
                cq7Var.getNotificationCenter().k(311, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i11), arrayList);
                return;
        }
    }

    public zl7(cq7 cq7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
