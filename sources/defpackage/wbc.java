package defpackage;

import java.util.ArrayList;
public final class wbc implements Runnable {
    public final byte a;
    public final ncc b;
    public final long c;

    public wbc(ncc nccVar, long j, byte b) {
        this.a = b;
        this.b = nccVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                rt7.f(nccVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) nccVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        e97 e97Var = (e97) arrayList.get(i);
                        if (e97Var != null && e97Var.k != null) {
                            arrayList2.add(nccVar.getMessagesStorage().e0(e97Var.f1(), e97.B0(e97Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    pl.e3(new lw6(nccVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}
