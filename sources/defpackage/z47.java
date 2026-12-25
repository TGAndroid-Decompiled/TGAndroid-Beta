package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z47 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public z47(TLObject tLObject, cq7 cq7Var, dka dkaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = cq7Var;
        this.b = dkaVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z47.run():void");
    }

    public z47(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public z47(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public z47(TLRPC.TL_error tL_error, cxc cxcVar, cxc cxcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = cxcVar;
        this.d = cxcVar2;
    }
}
