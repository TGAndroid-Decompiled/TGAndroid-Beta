package defpackage;

import java.util.Arrays;
public final class zo {
    public final int a;
    public final so b;
    public final po c;
    public final String d;

    public zo(so soVar, po poVar, String str) {
        this.b = soVar;
        this.c = poVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{soVar, poVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zo)) {
            return false;
        }
        zo zoVar = (zo) obj;
        if (!o3f.a(this.b, zoVar.b) || !o3f.a(this.c, zoVar.c) || !o3f.a(this.d, zoVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
