package defpackage;

import java.util.HashSet;
public final class xd1 {
    public static final xd1 b = new xd1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new xd1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public xd1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
