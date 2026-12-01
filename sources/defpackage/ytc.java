package defpackage;

import java.util.Arrays;
public final class ytc implements vn {
    public final byte a;

    public ytc(o00 o00Var) {
        this.a = o00Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ytc) && r0f.a(Integer.valueOf(this.a), Integer.valueOf(((ytc) obj).a)) && r0f.a(1, 1) && r0f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (r0f.a(bool, bool)) {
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
