package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class zsa extends zpb implements iw4 {
    public cta a;
    public dq7 b;

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ?? zpbVar = new zpb(3, (qz2) obj3);
        zpbVar.a = (cta) obj;
        zpbVar.b = (dq7) obj2;
        return zpbVar.invokeSuspend(mjc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        a9f.b(obj);
        cta ctaVar = this.a;
        dq7 dq7Var = this.b;
        Set<ts8> keySet = dq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
        for (ts8 ts8Var : keySet) {
            arrayList.add(ts8Var.a);
        }
        Map<String, ?> all = ctaVar.a.getAll();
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
            LinkedHashSet linkedHashSet = ctaVar.b;
            if (linkedHashSet != null) {
                z = linkedHashSet.contains(key);
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(nr6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = eo2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        dq7 dq7Var2 = new dq7(new LinkedHashMap(dq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                dq7Var2.d(new ts8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                dq7Var2.d(new ts8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                dq7Var2.d(new ts8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                dq7Var2.d(new ts8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                dq7Var2.d(new ts8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                dq7Var2.d(new ts8(str), (Set) value2);
            }
        }
        return new dq7(new LinkedHashMap(dq7Var2.a()), true);
    }
}
