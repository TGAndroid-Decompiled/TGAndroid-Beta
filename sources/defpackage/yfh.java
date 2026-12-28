package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class yfh extends thh {
    public final ung a;
    public final int b;

    public yfh(ung ungVar) {
        ungVar.getClass();
        this.a = ungVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            ung ungVar2 = this.a;
            if (i >= ungVar2.s) {
                break;
            }
            int a = ((thh) ungVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.b;
    }

    @Override
    public final int compareTo(Object obj) {
        ung ungVar = this.a;
        int i = ungVar.s;
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - thhVar.zza();
        }
        ung ungVar2 = ((yfh) thhVar).a;
        int i2 = ungVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((thh) ungVar.get(i3)).compareTo((thh) ungVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yfh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yfh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        ung ungVar = this.a;
        if (ungVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = ungVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((thh) ungVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(zcf.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(zcf.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            yl7.j(e);
            return null;
        }
    }
}
