package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
public final class xqg extends mrg {
    public final int a;
    public final mvf b;

    public xqg(mvf mvfVar) {
        mvfVar.getClass();
        this.b = mvfVar;
        jee u = mvfVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((mrg) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((mrg) entry.getValue()).a();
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
        mrg mrgVar = (mrg) obj;
        int zza = mrgVar.zza();
        int c = mrg.c((byte) -96);
        if (c != zza) {
            return c - mrgVar.zza();
        }
        mvf mvfVar = ((xqg) mrgVar).b;
        mvf mvfVar2 = this.b;
        if (mvfVar2.d.size() != mvfVar.d.size()) {
            return mvfVar2.d.size() - mvfVar.d.size();
        }
        jee u = mvfVar2.entrySet().u();
        jee u2 = mvfVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((mrg) entry.getKey()).compareTo((mrg) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((mrg) entry.getValue()).compareTo((mrg) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xqg.class != obj.getClass()) {
            return false;
        }
        return this.b.equals(((xqg) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mrg.c((byte) -96)), this.b});
    }

    public final String toString() {
        mvf mvfVar = this.b;
        if (mvfVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        jee u = mvfVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((mrg) entry.getKey()).toString().replace("\n", "\n  "), ((mrg) entry.getValue()).toString().replace("\n", "\n  "));
        }
        qff qffVar = new qff((byte) 1);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            adh.a(sb, linkedHashMap.entrySet().iterator(), qffVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            bt7.j(e);
            return null;
        }
    }

    @Override
    public final int zza() {
        return mrg.c((byte) -96);
    }
}
