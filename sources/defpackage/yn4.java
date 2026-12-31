package defpackage;

import java.util.ArrayList;
public final class yn4 implements pu3 {
    public final ArrayList a;
    public final v33 b;

    public yn4(v33 v33Var, ArrayList arrayList) {
        this.b = v33Var;
        this.a = arrayList;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
        ArrayList arrayList = ataVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(ataVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
