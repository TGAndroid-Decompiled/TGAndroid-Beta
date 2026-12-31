package defpackage;

import java.util.Comparator;
import java.util.List;
public final class z26 implements Comparator {
    public final byte a;
    public final of6 b;

    public z26(of6 of6Var, byte b) {
        this.a = b;
        this.b = of6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        of6 of6Var = this.b;
        of6 of6Var2 = (of6) obj;
        of6 of6Var3 = (of6) obj2;
        switch (b) {
            case 0:
                if (of6Var2 != of6Var) {
                    if (of6Var3 != of6Var) {
                        int i = of6Var2.k;
                        int i2 = of6Var3.k;
                        if (i == i2) {
                            return of6Var2.a.compareTo(of6Var3.a);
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
                if (of6Var2 != of6Var) {
                    if (of6Var3 != of6Var) {
                        List list = ecf.W;
                        int indexOf = list.indexOf(of6Var2.f);
                        int indexOf2 = list.indexOf(of6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = of6Var2.k;
                            int i4 = of6Var3.k;
                            if (i3 == i4) {
                                return of6Var2.a.compareTo(of6Var3.a);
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
