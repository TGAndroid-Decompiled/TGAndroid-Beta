package defpackage;

import java.util.Comparator;
import java.util.List;
public final class w36 implements Comparator {
    public final byte a;
    public final cg6 b;

    public w36(cg6 cg6Var, byte b) {
        this.a = b;
        this.b = cg6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        cg6 cg6Var = this.b;
        cg6 cg6Var2 = (cg6) obj;
        cg6 cg6Var3 = (cg6) obj2;
        switch (b) {
            case 0:
                if (cg6Var2 != cg6Var) {
                    if (cg6Var3 != cg6Var) {
                        int i = cg6Var2.k;
                        int i2 = cg6Var3.k;
                        if (i == i2) {
                            return cg6Var2.a.compareTo(cg6Var3.a);
                        }
                        if (i <= i2) {
                            if (i >= i2) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            default:
                if (cg6Var2 != cg6Var) {
                    if (cg6Var3 != cg6Var) {
                        List list = tcc.O;
                        int indexOf = list.indexOf(cg6Var2.f);
                        int indexOf2 = list.indexOf(cg6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = cg6Var2.k;
                            int i4 = cg6Var3.k;
                            if (i3 == i4) {
                                return cg6Var2.a.compareTo(cg6Var3.a);
                            }
                            if (i3 <= i4) {
                                if (i3 >= i4) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
        }
    }
}
