package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class wsa extends lqb implements nx4 {
    public zsa a;
    public nr7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? lqbVar = new lqb(3, (wy2) obj3);
        lqbVar.a = (zsa) obj;
        lqbVar.b = (nr7) obj2;
        return lqbVar.invokeSuspend(a8f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        wzh.b(obj);
        zsa zsaVar = this.a;
        nr7 nr7Var = this.b;
        Set<eu8> keySet = nr7Var.a().keySet();
        ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
        for (eu8 eu8Var : keySet) {
            arrayList.add(eu8Var.a);
        }
        Map<String, ?> all = zsaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = zsaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ws6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = nn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        nr7 nr7Var2 = new nr7(new LinkedHashMap(nr7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                nr7Var2.d(new eu8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                nr7Var2.d(new eu8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                nr7Var2.d(new eu8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                nr7Var2.d(new eu8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                nr7Var2.d(new eu8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                nr7Var2.d(new eu8(str), (Set) value2);
            }
        }
        return new nr7(new LinkedHashMap(nr7Var2.a()), true);
    }
}
