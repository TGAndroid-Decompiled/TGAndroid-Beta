package defpackage;

import java.util.HashSet;
public final class x18 implements kyc {
    public final byte a;
    public final b28 b;

    public x18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.m0((HashSet) obj);
                return;
            case 1:
                b28Var.s0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = b28Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                b28Var.k0();
                return;
            case 3:
                b28Var.n0((String) obj);
                return;
            case 4:
                b28Var.o0((String) obj);
                return;
            default:
                b28Var.f = true;
                b28Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
