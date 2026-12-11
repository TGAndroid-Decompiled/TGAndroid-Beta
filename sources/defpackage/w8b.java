package defpackage;

import java.util.ArrayList;
public final class w8b implements Runnable {
    public final byte a;
    public final cab b;
    public final ArrayList c;

    public w8b(cab cabVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cabVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.c;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                feb febVar = cabVar.D0;
                febVar.getClass();
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!febVar.j.containsKey((Integer) obj)) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (!febVar.q(0, arrayList, z)) {
                    cabVar.n0();
                    cabVar.s0();
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = cabVar.w0;
                ArrayList arrayList3 = cabVar.v0;
                cabVar.A0 = false;
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ca7 ca7Var = (ca7) arrayList.get(i3);
                        int i4 = cabVar.t0.get(ca7Var.f1(), -1);
                        if (i4 >= 0 && ((z9b) arrayList3.get(i4)).b() == ca7Var.f1()) {
                            ((z9b) arrayList3.get(i4)).b = ca7Var;
                        }
                    }
                    arrayList2.clear();
                    int size3 = arrayList3.size();
                    while (true) {
                        if (i < size3) {
                            z9b z9bVar = (z9b) arrayList3.get(i);
                            if (z9bVar.b == null) {
                                cabVar.s0 = z9bVar.b();
                            } else {
                                arrayList2.add(z9bVar);
                                i++;
                            }
                        }
                    }
                    cabVar.s0();
                    cabVar.T.setItemAnimator(null);
                    cabVar.C0.e();
                    return;
                }
                return;
        }
    }
}
