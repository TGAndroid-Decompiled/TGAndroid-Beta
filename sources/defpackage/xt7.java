package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class xt7 implements xmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xt7(x3d x3dVar, xmc xmcVar, c cVar, p95 p95Var) {
        this.a = (byte) 16;
        this.c = x3dVar;
        this.d = xmcVar;
        this.b = p95Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt7.a(java.lang.Object):void");
    }

    public xt7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public xt7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public xt7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
