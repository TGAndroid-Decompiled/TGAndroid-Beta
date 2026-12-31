package defpackage;

import java.util.Arrays;
public final class vxf implements lp {
    public final byte a;

    public vxf(u10 u10Var) {
        this.a = u10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vxf) && t5i.a(Integer.valueOf(this.a), Integer.valueOf(((vxf) obj).a)) && t5i.a(1, 1) && t5i.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (t5i.a(bool, bool)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
