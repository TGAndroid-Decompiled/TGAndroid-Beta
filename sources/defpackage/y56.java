package defpackage;

import java.util.Comparator;
import java.util.List;
public final class y56 implements Comparator {
    public final byte a;
    public final fi6 b;

    public y56(fi6 fi6Var, byte b) {
        this.a = b;
        this.b = fi6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        fi6 fi6Var = this.b;
        fi6 fi6Var2 = (fi6) obj;
        fi6 fi6Var3 = (fi6) obj2;
        switch (b) {
            case 0:
                if (fi6Var2 != fi6Var) {
                    if (fi6Var3 != fi6Var) {
                        int i = fi6Var2.k;
                        int i2 = fi6Var3.k;
                        if (i == i2) {
                            return fi6Var2.a.compareTo(fi6Var3.a);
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
                if (fi6Var2 != fi6Var) {
                    if (fi6Var3 != fi6Var) {
                        List list = jfc.O;
                        int indexOf = list.indexOf(fi6Var2.f);
                        int indexOf2 = list.indexOf(fi6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = fi6Var2.k;
                            int i4 = fi6Var3.k;
                            if (i3 == i4) {
                                return fi6Var2.a.compareTo(fi6Var3.a);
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
