package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class z08 implements cxc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public z08(pfd pfdVar, cxc cxcVar, c cVar, lf5 lf5Var) {
        this.a = (byte) 19;
        this.c = pfdVar;
        this.d = cxcVar;
        this.b = lf5Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z08.a(java.lang.Object):void");
    }

    public z08(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public z08(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public z08(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 21;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
