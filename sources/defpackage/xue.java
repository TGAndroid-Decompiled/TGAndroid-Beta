package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class xue extends mve {
    public final int a;
    public final jzd b;

    public xue(jzd jzdVar) {
        jzdVar.getClass();
        this.b = jzdVar;
        fkc u = jzdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((mve) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((mve) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.a;
    }

    @Override
    public final int compareTo(Object obj) {
        int compareTo;
        mve mveVar = (mve) obj;
        int zza = mveVar.zza();
        int c = mve.c((byte) -96);
        if (c != zza) {
            return c - mveVar.zza();
        }
        jzd jzdVar = ((xue) mveVar).b;
        jzd jzdVar2 = this.b;
        if (jzdVar2.d.size() != jzdVar.d.size()) {
            return jzdVar2.d.size() - jzdVar.d.size();
        }
        fkc u = jzdVar2.entrySet().u();
        fkc u2 = jzdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((mve) entry.getKey()).compareTo((mve) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((mve) entry.getValue()).compareTo((mve) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xue.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((xue) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mve.c((byte) -96)), this.b});
    }

    public final String toString() {
        jzd jzdVar = this.b;
        if (jzdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fkc u = jzdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((mve) entry.getKey()).toString().replace("\n", "\n  "), ((mve) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            hgf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            l57.a(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return mve.c((byte) -96);
    }
}
