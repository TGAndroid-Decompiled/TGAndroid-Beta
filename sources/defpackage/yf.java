package defpackage;

import java.util.HashMap;
public final class yf implements Runnable {
    public final byte a;
    public final vhc b;
    public final HashMap c;

    public yf(vhc vhcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(hashMap);
                return;
            default:
                vhcVar.a(hashMap);
                return;
        }
    }
}
