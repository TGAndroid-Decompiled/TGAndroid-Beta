package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class y3f extends t5f {
    public final qbe a;
    public final int b;

    public y3f(qbe qbeVar) {
        qbeVar.getClass();
        this.a = qbeVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            qbe qbeVar2 = this.a;
            if (i >= qbeVar2.s) {
                break;
            }
            int a = ((t5f) qbeVar2.get(i)).a();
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
        qbe qbeVar = this.a;
        int i = qbeVar.s;
        t5f t5fVar = (t5f) obj;
        int zza = t5fVar.zza();
        int c = t5f.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - t5fVar.zza();
        }
        qbe qbeVar2 = ((y3f) t5fVar).a;
        int i2 = qbeVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((t5f) qbeVar.get(i3)).compareTo((t5f) qbeVar2.get(i3));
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
        if (obj == null || y3f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((y3f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t5f.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        qbe qbeVar = this.a;
        if (qbeVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = qbeVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((t5f) qbeVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(xtd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(xtd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            tr7.i(e);
            return null;
        }
    }
}
