package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class zb7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final qm6 c;
    public final qm6 d;

    public zb7(qh7 qh7Var, qm6 qm6Var, qm6 qm6Var2, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = qm6Var;
        this.d = qm6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        k97 k97Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                qh7 qh7Var = this.b;
                qm6 qm6Var = this.c;
                qm6 qm6Var2 = this.d;
                if (qm6Var != null) {
                    int i = 0;
                    for (int m = qm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) qm6Var.n(i);
                        long j = qm6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qh7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (qm6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        k97Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = qm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = qm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) qm6Var2.n(i2);
                        if (z && k97Var != null && k97Var.K1 == qh7Var.currentAccount && k97.B0(k97Var.k) == j2 && arrayList3.contains(Integer.valueOf(k97Var.f1()))) {
                            int f1 = k97Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            k97Var.I0 = true;
                            long T = qh7Var.T(f1, j2);
                            arrayList = arrayList3;
                            qh7 qh7Var2 = qh7Var;
                            c = c2;
                            qh7Var = qh7Var2;
                            SecretMediaViewer.d().o1 = new o40(qh7Var2, T, j2, f1, (byte) 4);
                            yt7 notificationCenter = qh7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = k97Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            gk7 messagesStorage = qh7Var.getMessagesStorage();
                            messagesStorage.a.b(new nj7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new zb7(qh7Var, qm6Var, qm6Var2, (byte) 3));
                return;
            case 1:
                qh7 qh7Var3 = this.b;
                qm6 qm6Var3 = this.c;
                qm6 qm6Var4 = this.d;
                qh7Var3.Z = qm6Var3;
                qh7Var3.a0 = qm6Var4;
                return;
            case 2:
                qh7 qh7Var4 = this.b;
                qm6 qm6Var5 = this.c;
                qm6 qm6Var6 = this.d;
                qh7Var4.O1 = true;
                gk7 messagesStorage2 = qh7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ci7(messagesStorage2, qm6Var5, qm6Var6, (byte) 1));
                return;
            default:
                qh7 qh7Var5 = this.b;
                Utilities.d.b(new zb7(qh7Var5, this.c, this.d, (byte) 2));
                qh7Var5.P1 = 0;
                qh7Var5.Q1 = null;
                qh7Var5.R1 = null;
                return;
        }
    }
}
