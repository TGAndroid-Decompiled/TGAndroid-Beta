package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
public abstract class zl6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof rl6) {
            return ((rl6) map).a();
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

    public static Map c(oz7... oz7VarArr) {
        if (oz7VarArr.length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b(oz7VarArr.length));
            d(linkedHashMap, oz7VarArr);
            return linkedHashMap;
        }
        return h34.a;
    }

    public static final void d(LinkedHashMap linkedHashMap, oz7[] oz7VarArr) {
        for (oz7 oz7Var : oz7VarArr) {
            linkedHashMap.put(oz7Var.a, oz7Var.b);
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
                    oz7 oz7Var = (oz7) obj;
                    linkedHashMap.put(oz7Var.a, oz7Var.b);
                }
                return linkedHashMap;
            }
            oz7 oz7Var2 = (oz7) arrayList.get(0);
            oz7Var2.getClass();
            Map singletonMap = Collections.singletonMap(oz7Var2.a, oz7Var2.b);
            singletonMap.getClass();
            return singletonMap;
        }
        return h34.a;
    }
}
