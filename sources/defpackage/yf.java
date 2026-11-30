package defpackage;

import java.util.HashMap;
public final class yf implements Runnable {
    public final byte a;
    public final gfc b;
    public final HashMap c;

    public yf(gfc gfcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(hashMap);
                return;
            default:
                gfcVar.a(hashMap);
                return;
        }
    }
}
