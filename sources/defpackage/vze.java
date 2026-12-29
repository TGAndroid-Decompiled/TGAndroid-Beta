package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
public final class vze {
    public final int a;
    public final et4 b;
    public boolean i;
    public byte[] j;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayDeque f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();
    public final HashMap h = new HashMap();
    public long k = -9223372036854775807L;

    public vze(int i, et4 et4Var) {
        this.a = i;
        this.b = et4Var;
    }

    public final int a() {
        et4 et4Var = this.b;
        if (xn7.i(et4Var.t)) {
            int i = et4Var.P;
            if (i != -1) {
                return i;
            }
            return 48000;
        }
        return 90000;
    }
}
