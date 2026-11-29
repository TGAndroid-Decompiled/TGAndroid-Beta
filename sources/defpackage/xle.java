package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class xle extends sne {
    public final otd a;
    public final int b;

    public xle(otd otdVar) {
        otdVar.getClass();
        this.a = otdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            otd otdVar2 = this.a;
            if (i >= otdVar2.s) {
                break;
            }
            int a = ((sne) otdVar2.get(i)).a();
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
        otd otdVar = this.a;
        int i = otdVar.s;
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - sneVar.zza();
        }
        otd otdVar2 = ((xle) sneVar).a;
        int i2 = otdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((sne) otdVar.get(i3)).compareTo((sne) otdVar2.get(i3));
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
        if (obj == null || xle.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xle) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        otd otdVar = this.a;
        if (otdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = otdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((sne) otdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(jkd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(jkd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            c17.c(e);
            return null;
        }
    }
}
