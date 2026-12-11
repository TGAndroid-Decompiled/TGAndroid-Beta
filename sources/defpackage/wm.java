package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class wm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((vm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        vm vmVar = (vm) this.a.remove(i);
        HashMap hashMap = this.b;
        ym ymVar = (ym) hashMap.get(vmVar.c);
        if (ymVar != null) {
            ArrayList arrayList = ymVar.b;
            arrayList.remove(vmVar);
            ymVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(vmVar.c);
                this.c.remove(ymVar);
            }
            pm pmVar = vmVar.f;
            if (pmVar != null) {
                pmVar.n(vmVar);
                return;
            }
            return;
        }
        ul4.i("!!!");
    }
}
