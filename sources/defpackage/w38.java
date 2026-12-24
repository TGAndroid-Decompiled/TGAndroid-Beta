package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class w38 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public w38(dh8 dh8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 12;
        this.d = dh8Var;
        this.b = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        u69 u69Var = (u69) this.d;
        u69Var.V = new o69((e) this.b, (TL_wallet.card) this.c, (byte) 0);
        u69Var.dismiss();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w38.run():void");
    }

    public w38(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
