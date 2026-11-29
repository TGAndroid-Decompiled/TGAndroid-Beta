package defpackage;

import java.util.HashMap;
public final class zg implements Runnable {
    public final byte a;
    public final rfc b;
    public final HashMap c;

    public zg(rfc rfcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(hashMap);
                return;
            default:
                rfcVar.a(hashMap);
                return;
        }
    }
}
