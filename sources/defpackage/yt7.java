package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class yt7 implements zmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yt7(z3d z3dVar, zmc zmcVar, c cVar, q95 q95Var) {
        this.a = (byte) 16;
        this.c = z3dVar;
        this.d = zmcVar;
        this.b = q95Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt7.a(java.lang.Object):void");
    }

    public yt7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public yt7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public yt7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
