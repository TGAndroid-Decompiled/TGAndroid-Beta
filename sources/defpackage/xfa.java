package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xfa implements Runnable {
    public final byte a = 0;
    public final tga b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final db7 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public xfa(tga tgaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, db7 db7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = tgaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = db7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfa.run():void");
    }

    public xfa(tga tgaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, db7 db7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = tgaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = db7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
