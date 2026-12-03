package defpackage;

import android.content.Context;
public final class y33 implements d29 {
    public final byte a;
    public final nz3 b;

    public y33(nz3 nz3Var, byte b) {
        this.a = b;
        this.b = nz3Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                return new n17((Context) nz3Var.b, new Object(), new qdf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) nz3Var.b).getPackageName();
                if (packageName == null) {
                    g7d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
