package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xea implements Runnable {
    public final byte a = 0;
    public final vfa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final xa7 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public xea(vfa vfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = vfaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xea.run():void");
    }

    public xea(vfa vfaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
