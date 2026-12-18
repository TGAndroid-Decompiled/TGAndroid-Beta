package defpackage;

import java.lang.reflect.Method;
public final class zl2 {
    public final byte a;
    public final Method b;

    public zl2(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zl2) {
                zl2 zl2Var = (zl2) obj;
                if (this.a == zl2Var.a && this.b.getName().equals(zl2Var.b.getName())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
