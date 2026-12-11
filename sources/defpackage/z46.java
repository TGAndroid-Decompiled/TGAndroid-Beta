package defpackage;

import java.util.Comparator;
import java.util.List;
public final class z46 implements Comparator {
    public final byte a;
    public final gh6 b;

    public z46(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        gh6 gh6Var2 = (gh6) obj;
        gh6 gh6Var3 = (gh6) obj2;
        switch (b) {
            case 0:
                if (gh6Var2 != gh6Var) {
                    if (gh6Var3 != gh6Var) {
                        int i = gh6Var2.k;
                        int i2 = gh6Var3.k;
                        if (i == i2) {
                            return gh6Var2.a.compareTo(gh6Var3.a);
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
                if (gh6Var2 != gh6Var) {
                    if (gh6Var3 != gh6Var) {
                        List list = hdc.O;
                        int indexOf = list.indexOf(gh6Var2.f);
                        int indexOf2 = list.indexOf(gh6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = gh6Var2.k;
                            int i4 = gh6Var3.k;
                            if (i3 == i4) {
                                return gh6Var2.a.compareTo(gh6Var3.a);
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
