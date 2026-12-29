package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class ws6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof os6) {
            return ((os6) map).a();
        }
        Object obj2 = map.get(obj);
        if (obj2 == null && !map.containsKey(obj)) {
            throw new NoSuchElementException("Key " + obj + " is missing in the map.");
        }
        return obj2;
    }

    public static int b(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map c(e88... e88VarArr) {
        if (e88VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(e88VarArr.length));
            d(linkedHashMap, e88VarArr);
            return linkedHashMap;
        }
        return e64.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, e88[] e88VarArr) {
        for (e88 e88Var : e88VarArr) {
            linkedHashMap.put(e88Var.a, e88Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            int i = 0;
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    e88 e88Var = (e88) obj;
                    linkedHashMap.put(e88Var.a, e88Var.b);
                }
                return linkedHashMap;
            }
            e88 e88Var2 = (e88) arrayList.get(0);
            e88Var2.getClass();
            Map singletonMap = Collections.singletonMap(e88Var2.a, e88Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return e64.a;
    }
}
