package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zoa implements Runnable {
    public final byte a = 0;
    public final wpa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final vh7 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public zoa(wpa wpaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = wpaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = vh7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zoa.run():void");
    }

    public zoa(wpa wpaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = vh7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
