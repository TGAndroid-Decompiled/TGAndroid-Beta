package defpackage;

import java.util.ArrayList;
public final class yo0 implements Runnable {
    public final byte a;
    public final iqb b;
    public final int c;
    public final ArrayList d;
    public final yjf e;

    public yo0(iqb iqbVar, int i, ArrayList arrayList, yjf yjfVar, byte b) {
        this.a = b;
        this.b = iqbVar;
        this.c = i;
        this.d = arrayList;
        this.e = yjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                if (iqbVar == null) {
                    fp0.o(i, arrayList);
                }
                yjfVar.a(arrayList);
                return;
            default:
                if (iqbVar == null) {
                    fp0.o(i, arrayList);
                }
                yjfVar.a(arrayList);
                return;
        }
    }
}
