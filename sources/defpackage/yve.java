package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class yve {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        qzd.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(ite.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gt4 gt4Var) {
        if (list instanceof RandomAccess) {
            return new ea6(list, gt4Var);
        }
        return new fa6(list, gt4Var);
    }
}
