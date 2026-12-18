package defpackage;

import java.util.ArrayList;
public final class yzc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public yzc(a0d a0dVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = a0dVar.b;
        this.b = a0dVar.i;
        this.c = a0dVar.j;
        arrayList.add(a0dVar);
    }

    public final a0d a() {
        ArrayList arrayList = this.d;
        a0d a0dVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a0d a0dVar2 = (a0d) obj;
            if (a0dVar2.b()) {
                return a0dVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a0d a0dVar3 = (a0d) arrayList.get(i2);
            if (a0dVar3.k < j && b0d.D0(a0dVar3.m)) {
                j = a0dVar3.k;
                a0dVar = a0dVar3;
            }
        }
        if (a0dVar != null) {
            return a0dVar;
        }
        return (a0d) arrayList.get(0);
    }

    public final int b() {
        int min = Math.min(this.b, this.c);
        if (Math.abs(min - 2160) < 55) {
            return 2160;
        }
        if (Math.abs(min - 1440) < 55) {
            return 1440;
        }
        if (Math.abs(min - 1080) < 55) {
            return 1080;
        }
        if (Math.abs(min - 720) < 55) {
            return 720;
        }
        if (Math.abs(min - 480) < 55) {
            return 480;
        }
        if (Math.abs(min - 360) < 55) {
            return 360;
        }
        if (Math.abs(min - 240) < 55) {
            return 240;
        }
        if (Math.abs(min - 144) < 55) {
            return 144;
        }
        return min;
    }

    public final String toString() {
        String str;
        boolean z = hwa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append("x");
            sb.append(this.c);
            if (!z2) {
                str = "";
            } else {
                str = " (" + on6.M0(2131746056, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(cm.j0((long) ((a0d) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((a0d) arrayList.get(0)).m != null) {
                str2 = ", " + ((a0d) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + on6.M0(2131746056, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
