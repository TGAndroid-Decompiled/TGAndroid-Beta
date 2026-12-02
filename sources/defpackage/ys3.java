package defpackage;

import java.util.ArrayList;
public final class ys3 implements Runnable {
    public final byte a;
    public final qic b;
    public final ArrayList c;

    public ys3(qic qicVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(arrayList);
                return;
            default:
                if (qicVar != null) {
                    qicVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
