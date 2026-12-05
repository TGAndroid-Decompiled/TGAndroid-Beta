package defpackage;

import android.content.Context;
public final class y33 implements l39 {
    public final byte a;
    public final su5 b;

    public y33(su5 su5Var, byte b) {
        this.a = b;
        this.b = su5Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        su5 su5Var = this.b;
        switch (b) {
            case 0:
                return new z17((Context) su5Var.a, new Object(), new fff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) su5Var.a).getPackageName();
                if (packageName == null) {
                    b8d.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
