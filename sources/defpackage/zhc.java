package defpackage;

import java.io.IOException;
public final class zhc {
    public static yhc a(Object obj) {
        jy4 jy4Var = (jy4) obj;
        yhc yhcVar = jy4Var.unknownFields;
        if (yhcVar == yhc.f) {
            yhc yhcVar2 = new yhc(0, new int[8], new Object[8], true);
            jy4Var.unknownFields = yhcVar2;
            return yhcVar2;
        }
        return yhcVar;
    }

    public static boolean b(int i, kg0 kg0Var, Object obj) {
        vm2 vm2Var = (vm2) kg0Var.d;
        int i2 = kg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return false;
                        }
                        if (i4 == 5) {
                            kg0Var.B(5);
                            ((yhc) obj).c((i3 << 3) | 5, Integer.valueOf(vm2Var.j()));
                            return true;
                        }
                        throw nx5.b();
                    }
                    yhc yhcVar = new yhc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (kg0Var.c() != Integer.MAX_VALUE && b(i7, kg0Var, yhcVar)) {
                        }
                        if (i6 == kg0Var.a) {
                            if (yhcVar.e) {
                                yhcVar.e = false;
                            }
                            ((yhc) obj).c(i5 | 3, yhcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((yhc) obj).c((i3 << 3) | 2, kg0Var.h());
                return true;
            }
            kg0Var.B(1);
            ((yhc) obj).c((i3 << 3) | 1, Long.valueOf(vm2Var.k()));
            return true;
        }
        kg0Var.B(0);
        ((yhc) obj).c(i3 << 3, Long.valueOf(vm2Var.n()));
        return true;
    }
}
