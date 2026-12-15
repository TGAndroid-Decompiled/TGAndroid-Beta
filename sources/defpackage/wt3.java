package defpackage;

import java.util.ArrayList;
public final class wt3 implements Runnable {
    public final byte a;
    public final xmc b;
    public final ArrayList c;

    public wt3(xmc xmcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(arrayList);
                return;
            default:
                if (xmcVar != null) {
                    xmcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
