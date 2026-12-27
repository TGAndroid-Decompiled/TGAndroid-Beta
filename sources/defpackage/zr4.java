package defpackage;

import android.content.Context;
public final class zr4 implements ie9 {
    public final byte a;
    public final zo4 b;

    public zr4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                yq4 yq4Var = (yq4) zo4Var.b;
                yq4Var.getClass();
                jsa jsaVar = jsa.a;
                return jsa.a(yq4Var);
            default:
                return new bo6((Context) zo4Var.b);
        }
    }
}
