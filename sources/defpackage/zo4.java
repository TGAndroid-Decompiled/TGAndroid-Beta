package defpackage;

import java.util.ArrayList;
public final class zo4 implements zu3 {
    public final ArrayList a;
    public final t53 b;

    public zo4(t53 t53Var, ArrayList arrayList) {
        this.b = t53Var;
        this.a = arrayList;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = zxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(zxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
