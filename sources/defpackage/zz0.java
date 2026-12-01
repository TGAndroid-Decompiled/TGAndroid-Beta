package defpackage;

import java.util.LinkedHashMap;
public final class zz0 {
    public final long a;
    public int b;
    public xz0 c;
    public xz0 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public zz0(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (h01 h01Var : this.k.values()) {
                if (h01Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
