package defpackage;

import android.content.Context;
public final class z33 implements e29 {
    public final byte a;
    public final oz3 b;

    public z33(oz3 oz3Var, byte b) {
        this.a = b;
        this.b = oz3Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        oz3 oz3Var = this.b;
        switch (b) {
            case 0:
                return new p17((Context) oz3Var.b, new Object(), new qdf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) oz3Var.b).getPackageName();
                if (packageName == null) {
                    h7d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
