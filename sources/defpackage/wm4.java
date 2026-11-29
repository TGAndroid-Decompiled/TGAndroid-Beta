package defpackage;

import java.util.ArrayList;
public final class wm4 implements yt3 {
    public final ArrayList a;
    public final t43 b;

    public wm4(t43 t43Var, ArrayList arrayList) {
        this.b = t43Var;
        this.a = arrayList;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        ArrayList arrayList = qsaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(qsaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
