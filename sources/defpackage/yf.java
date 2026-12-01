package defpackage;

import java.util.HashMap;
public final class yf implements Runnable {
    public final byte a;
    public final shc b;
    public final HashMap c;

    public yf(shc shcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(hashMap);
                return;
            default:
                shcVar.a(hashMap);
                return;
        }
    }
}
