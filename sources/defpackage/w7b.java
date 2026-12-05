package defpackage;

import java.util.ArrayList;
public final class w7b implements Runnable {
    public final byte a;
    public final c9b b;
    public final ArrayList c;

    public w7b(c9b c9bVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = c9bVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        c9b c9bVar = this.b;
        switch (b) {
            case 0:
                fdb fdbVar = c9bVar.D0;
                fdbVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!fdbVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!fdbVar.q(0, arrayList, z)) {
                    c9bVar.m0();
                    c9bVar.r0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = c9bVar.w0;
                ArrayList arrayList3 = c9bVar.v0;
                c9bVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        e97 e97Var = (e97) arrayList.get(i3);
                        int i4 = c9bVar.t0.get(e97Var.f1(), -1);
                        if (i4 >= 0 && ((z8b) arrayList3.get(i4)).b() == e97Var.f1()) {
                            ((z8b) arrayList3.get(i4)).b = e97Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            z8b z8bVar = (z8b) arrayList3.get(i);
                            if (z8bVar.b == null) {
                                c9bVar.s0 = z8bVar.b();
                            } else {
                                arrayList2.add(z8bVar);
                                i++;
                            }
                        }
                    }
                    c9bVar.r0();
                    c9bVar.T.setItemAnimator(null);
                    c9bVar.C0.e();
                    return;
                }
                return;
        }
    }
}
