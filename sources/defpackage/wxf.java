package defpackage;

import java.util.Comparator;
public final class wxf implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int i = (t9f.h(((Integer) obj).intValue()).c0 > t9f.h(((Integer) obj2).intValue()).c0 ? 1 : (t9f.h(((Integer) obj).intValue()).c0 == t9f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i > 0) {
                    return 1;
                }
                if (i < 0) {
                    return -1;
                }
                return 0;
            case 1:
                return Integer.compare(((a1g) obj).a.b, ((a1g) obj2).a.b);
            case 2:
                return Long.compare(((z0g) obj).b, ((z0g) obj2).b);
            default:
                return Long.compare(((w1g) obj2).A, ((w1g) obj).A);
        }
    }
}
