package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class y3f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        s7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(f1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, cw4 cw4Var) {
        if (list instanceof RandomAccess) {
            return new we6(list, cw4Var);
        }
        return new xe6(list, cw4Var);
    }
}
