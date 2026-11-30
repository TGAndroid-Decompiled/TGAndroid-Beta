package defpackage;

import java.util.HashMap;
public final class zf implements Runnable {
    public final byte a;
    public final ngc b;
    public final HashMap c;

    public zf(ngc ngcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(hashMap);
                return;
            default:
                ngcVar.a(hashMap);
                return;
        }
    }
}
