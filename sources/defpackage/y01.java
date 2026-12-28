package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y01 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public y01(int i, qzc qzcVar, TLRPC.Document document, int i2, pv0 pv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = qzcVar;
        this.f = document;
        this.d = i2;
        this.e = pv0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y01.run():void");
    }

    public y01(o11 o11Var, int i, Object obj, int i2, f11 f11Var, byte b) {
        this.a = b;
        this.b = o11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = f11Var;
    }

    public y01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public y01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public y01(TLObject tLObject, jl9 jl9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = jl9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
