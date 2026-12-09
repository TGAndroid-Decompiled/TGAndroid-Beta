package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class z1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        s5e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(jze.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, pv4 pv4Var) {
        if (list instanceof RandomAccess) {
            return new zd6(list, pv4Var);
        }
        return new ae6(list, pv4Var);
    }
}
