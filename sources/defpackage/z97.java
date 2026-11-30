package defpackage;

import java.util.ArrayList;
public final class z97 implements Runnable {
    public final byte a = 2;
    public final ef7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public z97(ef7 ef7Var, long j, long j2, ArrayList arrayList) {
        this.b = ef7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                ef7Var.getMessagesStorage().T1(j, -j, arrayList, ef7Var.getMessagesStorage().P0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                ef7 ef7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                hl.d3(new y97(ef7Var2, arrayList2, j2, (byte) 1));
                uh7 messagesStorage = ef7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                ef7Var2.getMessagesStorage().T1(j3, j2, arrayList2, ef7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                p2c p2cVar = ef7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                p2cVar.B(0, j4, j5, false);
                ef7Var.getMessagesStorage().j2(0, j4, j5, false);
                ef7Var.getNotificationCenter().k(306, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public z97(ef7 ef7Var, long j, ArrayList arrayList, long j2) {
        this.b = ef7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public z97(ef7 ef7Var, ArrayList arrayList, long j, long j2) {
        this.b = ef7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
