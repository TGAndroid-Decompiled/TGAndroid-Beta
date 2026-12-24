package defpackage;

import java.util.HashSet;
public final class wf1 {
    public static final wf1 b = new wf1(new int[]{0, 1, 2, 3, 4, 5, 6, 7});
    public final HashSet a = new HashSet();

    static {
        new wf1(new int[]{1, 2, 3, 4, 5, 6, 7});
    }

    public wf1(int[] iArr) {
        for (int i : iArr) {
            this.a.add(Integer.valueOf(i));
        }
    }
}
