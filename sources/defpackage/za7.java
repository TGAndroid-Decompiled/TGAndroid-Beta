package defpackage;

import java.util.ArrayList;
public final class za7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final ArrayList c;
    public final long d;

    public za7(gg7 gg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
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
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                long j4 = this.d;
                ArrayList arrayList2 = this.c;
                gg7Var.getMessagesStorage().Y1(j4, -j4, arrayList2, messagesStorage.U0(j4, arrayList2, false, true, 0, 0));
                return;
            case 1:
                gg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j3), Boolean.FALSE);
                if (j3 == 0) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        z77 z77Var = (z77) gg7Var.a0.get(((Integer) arrayList.get(i2)).intValue());
                        if (z77Var != null) {
                            z77Var.Z = true;
                        }
                    }
                    return;
                }
                ArrayList arrayList3 = (ArrayList) gg7Var.X.f(-j3);
                if (arrayList3 != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        z77 z77Var2 = (z77) arrayList3.get(i3);
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (z77Var2.j1() == ((Integer) arrayList.get(i4)).intValue()) {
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
                pm.h3(new za7(this.b, this.d, this.c, (byte) 5));
                return;
            case 3:
                if (arrayList != null) {
                    gg7Var.getClass();
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        fyb fybVar = (fyb) arrayList.get(i5);
                        gg7 messagesController = gg7Var.getMessagesController();
                        int i6 = fybVar.top_message;
                        fac facVar = fybVar.topMessage;
                        if (facVar != null) {
                            i = facVar.date;
                        } else {
                            i = 0;
                        }
                        long j5 = this.d;
                        if (gg7Var.F2(j5)) {
                            j = nth.n(fybVar.from_id);
                        } else {
                            j = fybVar.id;
                        }
                        messagesController.u3(j5, i6, 0, i, false, j, 0, true, 0);
                        wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                        long j6 = -j5;
                        if (gg7Var.F2(j5)) {
                            j2 = nth.n(fybVar.from_id);
                        } else {
                            j2 = fybVar.id;
                        }
                        messagesStorage2.l2(fybVar.top_message, 0, j6, j2);
                    }
                }
                gg7Var.getMessagesStorage().a.b(new xa7(gg7Var, (byte) 28));
                return;
            case 4:
                gg7Var.E5(0, -j3, arrayList);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                gg7Var.E5(0, j3, arrayList);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }

    public za7(gg7 gg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
