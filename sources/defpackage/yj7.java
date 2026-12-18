package defpackage;

import java.util.ArrayList;
public final class yj7 implements Runnable {
    public final byte a = 2;
    public final ep7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public yj7(ep7 ep7Var, long j, long j2, ArrayList arrayList) {
        this.b = ep7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                ep7Var.getMessagesStorage().W1(j, -j, arrayList, ep7Var.getMessagesStorage().S0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                ep7 ep7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                cm.f3(new xj7(ep7Var2, arrayList2, j2, (byte) 1));
                sr7 messagesStorage = ep7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                ep7Var2.getMessagesStorage().W1(j3, j2, arrayList2, ep7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                khc khcVar = ep7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                khcVar.B(0, j4, j5, false);
                ep7Var.getMessagesStorage().n2(0, j4, j5, false);
                ep7Var.getNotificationCenter().k(308, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public yj7(ep7 ep7Var, long j, ArrayList arrayList, long j2) {
        this.b = ep7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public yj7(ep7 ep7Var, ArrayList arrayList, long j, long j2) {
        this.b = ep7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
