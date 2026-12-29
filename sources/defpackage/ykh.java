package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ykh extends nlh {
    public final int a;
    public final npg b;

    public ykh(npg npgVar) {
        npgVar.getClass();
        this.b = npgVar;
        s8f u = npgVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((nlh) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((nlh) entry.getValue()).a();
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
        nlh nlhVar = (nlh) obj;
        int zza = nlhVar.zza();
        int c = nlh.c((byte) -96);
        if (c != zza) {
            return c - nlhVar.zza();
        }
        npg npgVar = ((ykh) nlhVar).b;
        npg npgVar2 = this.b;
        if (npgVar2.d.size() != npgVar.d.size()) {
            return npgVar2.d.size() - npgVar.d.size();
        }
        s8f u = npgVar2.entrySet().u();
        s8f u2 = npgVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((nlh) entry.getKey()).compareTo((nlh) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((nlh) entry.getValue()).compareTo((nlh) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ykh.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((ykh) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(nlh.c((byte) -96)), this.b});
    }

    public final String toString() {
        npg npgVar = this.b;
        if (npgVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        s8f u = npgVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((nlh) entry.getKey()).toString().replace("\n", "\n  "), ((nlh) entry.getValue()).toString().replace("\n", "\n  "));
        }
        vgf vgfVar = new vgf((byte) 2);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            k7i.a(sb, linkedHashMap.entrySet().iterator(), vgfVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            dn7.j(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return nlh.c((byte) -96);
    }
}
