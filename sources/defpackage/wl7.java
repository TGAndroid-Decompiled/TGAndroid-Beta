package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wl7 {
    public final LinkedHashMap a;
    public final rk6 b;

    public wl7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new rk6(z);
    }

    public final Map a() {
        a08 a08Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = um6.b(bn2.c(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                a08Var = new a08(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                a08Var = new a08(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(a08Var.a, a08Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (!((AtomicBoolean) this.b.b).get()) {
            return;
        }
        okb.g("Do mutate preferences once returned to DataStore.");
    }

    public final void c(lm8 lm8Var, Object obj) {
        lm8Var.getClass();
        d(lm8Var, obj);
    }

    public final void d(lm8 lm8Var, Object obj) {
        lm8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(lm8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(zm2.m((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(lm8Var, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(lm8Var, Arrays.copyOf(bArr, bArr.length));
        } else {
            linkedHashMap.put(lm8Var, obj);
        }
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                hashCode = Arrays.hashCode((byte[]) value);
            } else {
                hashCode = value.hashCode();
            }
            i += hashCode;
        }
        return i;
    }

    public final String toString() {
        return zm2.f(this.a.entrySet(), ",\n", "{\n", "\n}", ce4.d, 24);
    }

    public wl7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
