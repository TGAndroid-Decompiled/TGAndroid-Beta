package defpackage;

import java.util.ArrayList;
public final class zs0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new at0[]{new ct0(4, 2131753020, 0)});
    }

    public final void b(re reVar) {
        if (reVar != null) {
            at0[][] at0VarArr = (at0[][]) reVar.c;
            int length = at0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = at0VarArr[i].length;
                at0[] at0VarArr2 = new at0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    at0VarArr2[i2] = at0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(at0VarArr2);
                if ((reVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final re c() {
        ArrayList arrayList = this.a;
        return new re((at0[][]) arrayList.toArray(new at0[arrayList.size()]), this.b, (byte) 2);
    }
}
