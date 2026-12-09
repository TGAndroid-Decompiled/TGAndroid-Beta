package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class yse extends nte {
    public final int a;
    public final kxd b;

    public yse(kxd kxdVar) {
        kxdVar.getClass();
        this.b = kxdVar;
        lic u = kxdVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((nte) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((nte) entry.getValue()).a();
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
        nte nteVar = (nte) obj;
        int zza = nteVar.zza();
        int c = nte.c((byte) -96);
        if (c != zza) {
            return c - nteVar.zza();
        }
        kxd kxdVar = ((yse) nteVar).b;
        kxd kxdVar2 = this.b;
        if (kxdVar2.d.size() != kxdVar.d.size()) {
            return kxdVar2.d.size() - kxdVar.d.size();
        }
        lic u = kxdVar2.entrySet().u();
        lic u2 = kxdVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((nte) entry.getKey()).compareTo((nte) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((nte) entry.getValue()).compareTo((nte) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yse.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((yse) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nte.c((byte) -96)), this.b});
    }

    public final String toString() {
        kxd kxdVar = this.b;
        if (kxdVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        lic u = kxdVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((nte) entry.getKey()).toString().replace("\n", "\n  "), ((nte) entry.getValue()).toString().replace("\n", "\n  "));
        }
        ?? obj = new Object();
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            ief.a(sb, linkedHashMap.entrySet().iterator(), obj);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            w47.b(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return nte.c((byte) -96);
    }
}
