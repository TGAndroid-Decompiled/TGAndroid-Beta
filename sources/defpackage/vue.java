package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class vue extends kve {
    public final int a;
    public final hzd b;

    public vue(hzd hzdVar) {
        hzdVar.getClass();
        this.b = hzdVar;
        dkc u = hzdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((kve) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((kve) entry.getValue()).a();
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
        kve kveVar = (kve) obj;
        int zza = kveVar.zza();
        int c = kve.c((byte) -96);
        if (c != zza) {
            return c - kveVar.zza();
        }
        hzd hzdVar = ((vue) kveVar).b;
        hzd hzdVar2 = this.b;
        if (hzdVar2.d.size() != hzdVar.d.size()) {
            return hzdVar2.d.size() - hzdVar.d.size();
        }
        dkc u = hzdVar2.entrySet().u();
        dkc u2 = hzdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((kve) entry.getKey()).compareTo((kve) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((kve) entry.getValue()).compareTo((kve) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vue.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((vue) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(kve.c((byte) -96)), this.b});
    }

    public final String toString() {
        hzd hzdVar = this.b;
        if (hzdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        dkc u = hzdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((kve) entry.getKey()).toString().replace("\n", "\n  "), ((kve) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            fgf.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            j57.a(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return kve.c((byte) -96);
    }
}
