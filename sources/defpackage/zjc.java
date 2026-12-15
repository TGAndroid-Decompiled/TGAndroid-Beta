package defpackage;

import java.io.IOException;
public final class zjc {
    public static yjc a(Object obj) {
        zy4 zy4Var = (zy4) obj;
        yjc yjcVar = zy4Var.unknownFields;
        if (yjcVar == yjc.f) {
            yjc yjcVar2 = new yjc(0, new int[8], new Object[8], true);
            zy4Var.unknownFields = yjcVar2;
            return yjcVar2;
        }
        return yjcVar;
    }

    public static boolean b(int i, lg0 lg0Var, Object obj) {
        hn2 hn2Var = (hn2) lg0Var.d;
        int i2 = lg0Var.a;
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
                            lg0Var.B(5);
                            ((yjc) obj).c((i3 << 3) | 5, Integer.valueOf(hn2Var.j()));
                            return true;
                        }
                        throw ly5.b();
                    }
                    yjc yjcVar = new yjc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, yjcVar)) {
                        }
                        if (i6 == lg0Var.a) {
                            if (yjcVar.e) {
                                yjcVar.e = false;
                            }
                            ((yjc) obj).c(i5 | 3, yjcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((yjc) obj).c((i3 << 3) | 2, lg0Var.h());
                return true;
            }
            lg0Var.B(1);
            ((yjc) obj).c((i3 << 3) | 1, Long.valueOf(hn2Var.k()));
            return true;
        }
        lg0Var.B(0);
        ((yjc) obj).c(i3 << 3, Long.valueOf(hn2Var.n()));
        return true;
    }
}
