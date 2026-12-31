package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class w2i {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        knh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(h1i.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, ru4 ru4Var) {
        if (list instanceof RandomAccess) {
            return new rb6(list, ru4Var);
        }
        return new sb6(list, ru4Var);
    }
}
