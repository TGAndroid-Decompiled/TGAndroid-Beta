package defpackage;

import java.util.ArrayList;
public final class xs3 implements Runnable {
    public final byte a;
    public final yjf b;
    public final ArrayList c;

    public xs3(yjf yjfVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(arrayList);
                return;
            default:
                if (yjfVar != null) {
                    yjfVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
