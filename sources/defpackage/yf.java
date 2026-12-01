package defpackage;

import java.util.HashMap;
public final class yf implements Runnable {
    public final byte a;
    public final phc b;
    public final HashMap c;

    public yf(phc phcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = phcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(hashMap);
                return;
            default:
                phcVar.a(hashMap);
                return;
        }
    }
}
