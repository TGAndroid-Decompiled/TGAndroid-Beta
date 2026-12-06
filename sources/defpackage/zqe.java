package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class zqe extends use {
    public final syd a;
    public final int b;

    public zqe(syd sydVar) {
        sydVar.getClass();
        this.a = sydVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            syd sydVar2 = this.a;
            if (i >= sydVar2.s) {
                break;
            }
            int a = ((use) sydVar2.get(i)).a();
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
        syd sydVar = this.a;
        int i = sydVar.s;
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - useVar.zza();
        }
        syd sydVar2 = ((zqe) useVar).a;
        int i2 = sydVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((use) sydVar.get(i3)).compareTo((use) sydVar2.get(i3));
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
        if (obj == null || zqe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zqe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        syd sydVar = this.a;
        if (sydVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = sydVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((use) sydVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(npd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(npd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            s37.b(e);
            return null;
        }
    }
}
