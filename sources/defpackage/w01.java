package defpackage;

import java.util.LinkedHashMap;
public final class w01 {
    public final long a;
    public int b;
    public u01 c;
    public u01 d;
    public int e;
    public long f;
    public boolean g;
    public byte[] h;
    public int i;
    public int j;
    public final LinkedHashMap k = new LinkedHashMap();
    public long l;

    public w01(long j) {
        this.a = j;
    }

    public final boolean a() {
        if (this.h != null) {
            for (e11 e11Var : this.k.values()) {
                if (e11Var.i == null) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
