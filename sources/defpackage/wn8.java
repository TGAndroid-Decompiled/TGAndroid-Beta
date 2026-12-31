package defpackage;

import java.util.Arrays;
import java.util.Comparator;
public final class wn8 implements Comparator {
    public final do8 a;

    public wn8(do8 do8Var) {
        this.a = do8Var;
    }

    public final int a(co8 co8Var) {
        soc socVar = this.a.r1;
        int size = socVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(socVar.answers.get(i).option, co8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int a = a((co8) obj);
        int a2 = a((co8) obj2);
        if (a > a2) {
            return 1;
        }
        if (a < a2) {
            return -1;
        }
        return 0;
    }
}
