package defpackage;

import java.util.ArrayList;
public final class xt3 implements Runnable {
    public final byte a;
    public final zmc b;
    public final ArrayList c;

    public xt3(zmc zmcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(arrayList);
                return;
            default:
                if (zmcVar != null) {
                    zmcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
