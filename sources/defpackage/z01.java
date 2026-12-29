package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z01 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final int d;
    public final Object e;
    public final Object f;

    public z01(int i, k2d k2dVar, TLRPC.Document document, int i2, pv0 pv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = k2dVar;
        this.f = document;
        this.d = i2;
        this.e = pv0Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z01.run():void");
    }

    public z01(p11 p11Var, int i, Object obj, int i2, g11 g11Var, byte b) {
        this.a = b;
        this.b = p11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = g11Var;
    }

    public z01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public z01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public z01(TLObject tLObject, yn9 yn9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = yn9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
