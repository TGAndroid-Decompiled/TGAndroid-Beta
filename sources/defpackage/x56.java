package defpackage;

import java.util.Comparator;
import java.util.List;
public final class x56 implements Comparator {
    public final byte a;
    public final ei6 b;

    public x56(ei6 ei6Var, byte b) {
        this.a = b;
        this.b = ei6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ei6 ei6Var = this.b;
        ei6 ei6Var2 = (ei6) obj;
        ei6 ei6Var3 = (ei6) obj2;
        switch (b) {
            case 0:
                if (ei6Var2 != ei6Var) {
                    if (ei6Var3 != ei6Var) {
                        int i = ei6Var2.k;
                        int i2 = ei6Var3.k;
                        if (i == i2) {
                            return ei6Var2.a.compareTo(ei6Var3.a);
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
                if (ei6Var2 != ei6Var) {
                    if (ei6Var3 != ei6Var) {
                        List list = hfc.O;
                        int indexOf = list.indexOf(ei6Var2.f);
                        int indexOf2 = list.indexOf(ei6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ei6Var2.k;
                            int i4 = ei6Var3.k;
                            if (i3 == i4) {
                                return ei6Var2.a.compareTo(ei6Var3.a);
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
