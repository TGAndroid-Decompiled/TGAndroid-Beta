package defpackage;

import android.content.Context;
public final class y53 implements uc9 {
    public final byte a;
    public final v9 b;

    public y53(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new p97((Context) v9Var.a, new Object(), new ipf((byte) 29), false, (byte) 29);
            default:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName == null) {
                    ild.c("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
