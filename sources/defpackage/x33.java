package defpackage;

import android.content.Context;
public final class x33 implements e79 {
    public final byte a;
    public final t9 b;

    public x33(t9 t9Var, byte b) {
        this.a = b;
        this.b = t9Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        t9 t9Var = this.b;
        switch (b) {
            case 0:
                return new cl2((Context) t9Var.a, new Object(), new yji((byte) 29), (byte) 3);
            default:
                return new g4a(g4a.d, (Context) t9Var.a, "com.google.android.datatransport.events");
        }
    }
}
