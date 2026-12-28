package defpackage;

import android.content.Context;
public final class w33 implements m59 {
    public final byte a;
    public final t9 b;

    public w33(t9 t9Var, byte b) {
        this.a = b;
        this.b = t9Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        t9 t9Var = this.b;
        switch (b) {
            case 0:
                return new bl2((Context) t9Var.a, new Object(), new egi((byte) 29), (byte) 3);
            default:
                return new l2a(l2a.d, (Context) t9Var.a, "com.google.android.datatransport.events");
        }
    }
}
