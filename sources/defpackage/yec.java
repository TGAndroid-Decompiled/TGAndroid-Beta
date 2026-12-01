package defpackage;

import java.io.IOException;
public final class yec {
    public static xec a(Object obj) {
        xw4 xw4Var = (xw4) obj;
        xec xecVar = xw4Var.unknownFields;
        if (xecVar == xec.f) {
            xec xecVar2 = new xec(0, new int[8], new Object[8], true);
            xw4Var.unknownFields = xecVar2;
            return xecVar2;
        }
        return xecVar;
    }

    public static boolean b(int i, mf0 mf0Var, Object obj) {
        yl2 yl2Var = (yl2) mf0Var.d;
        int i2 = mf0Var.a;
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
                            mf0Var.B(5);
                            ((xec) obj).c((i3 << 3) | 5, Integer.valueOf(yl2Var.j()));
                            return true;
                        }
                        throw bv5.b();
                    }
                    xec xecVar = new xec(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (mf0Var.c() != Integer.MAX_VALUE && b(i7, mf0Var, xecVar)) {
                        }
                        if (i6 == mf0Var.a) {
                            if (xecVar.e) {
                                xecVar.e = false;
                            }
                            ((xec) obj).c(i5 | 3, xecVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((xec) obj).c((i3 << 3) | 2, mf0Var.h());
                return true;
            }
            mf0Var.B(1);
            ((xec) obj).c((i3 << 3) | 1, Long.valueOf(yl2Var.k()));
            return true;
        }
        mf0Var.B(0);
        ((xec) obj).c(i3 << 3, Long.valueOf(yl2Var.n()));
        return true;
    }
}
