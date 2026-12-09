package defpackage;

import java.util.ArrayList;
public final class wcc implements Runnable {
    public final byte a;
    public final ndc b;
    public final long c;

    public wcc(ndc ndcVar, long j, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ndc ndcVar = this.b;
        switch (b) {
            case 0:
                dv7.f(ndcVar.currentAccount).k(133, Long.valueOf(j));
                return;
            default:
                ArrayList arrayList = (ArrayList) ndcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        pa7 pa7Var = (pa7) arrayList.get(i);
                        if (pa7Var != null && pa7Var.k != null) {
                            arrayList2.add(ndcVar.getMessagesStorage().e0(pa7Var.f1(), pa7.B0(pa7Var.k)));
                        } else {
                            arrayList2.add(null);
                        }
                    }
                    bm.f3(new wx6(ndcVar, arrayList2, arrayList, (byte) 5));
                    return;
                }
                return;
        }
    }
}
