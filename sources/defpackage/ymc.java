package defpackage;

import java.util.ArrayList;
public final class ymc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public ymc(anc ancVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = ancVar.b;
        this.b = ancVar.i;
        this.c = ancVar.j;
        arrayList.add(ancVar);
    }

    public final anc a() {
        ArrayList arrayList = this.d;
        anc ancVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            anc ancVar2 = (anc) obj;
            if (ancVar2.b()) {
                return ancVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            anc ancVar3 = (anc) arrayList.get(i2);
            if (ancVar3.k < j && bnc.C0(ancVar3.m)) {
                j = ancVar3.k;
                ancVar = ancVar3;
            }
        }
        if (ancVar != null) {
            return ancVar;
        }
        return (anc) arrayList.get(0);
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
        boolean z = tla.M0;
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
                str = " (" + ag6.M0(2131746124, null) + ")";
            }
            sb.append(str);
            sb.append("\n");
            ArrayList arrayList = this.d;
            sb.append(pl.j0((long) ((anc) arrayList.get(0)).l, false, false).replace(" ", ""));
            sb.append("/s");
            if (((anc) arrayList.get(0)).m != null) {
                str2 = ", " + ((anc) arrayList.get(0)).m;
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("p");
        if (z2) {
            str2 = " (" + ag6.M0(2131746124, null) + ")";
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
