package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class zqh {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        ebh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(eph.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gx4 gx4Var) {
        if (list instanceof RandomAccess) {
            return new bf6(list, gx4Var);
        }
        return new cf6(list, gx4Var);
    }
}
