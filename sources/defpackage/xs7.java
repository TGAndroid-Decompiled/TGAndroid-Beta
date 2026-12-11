package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class xs7 implements xkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xs7(t1d t1dVar, xkc xkcVar, c cVar, w85 w85Var) {
        this.a = (byte) 16;
        this.c = t1dVar;
        this.d = xkcVar;
        this.b = w85Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs7.a(java.lang.Object):void");
    }

    public xs7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public xs7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public xs7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
