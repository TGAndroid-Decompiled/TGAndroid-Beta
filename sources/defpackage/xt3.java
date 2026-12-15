package defpackage;

import java.util.ArrayList;
public final class xt3 implements Runnable {
    public final byte a;
    public final cnc b;
    public final ArrayList c;

    public xt3(cnc cncVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(arrayList);
                return;
            default:
                if (cncVar != null) {
                    cncVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
