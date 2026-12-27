package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class wn {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((vn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        vn vnVar = (vn) this.a.remove(i);
        HashMap hashMap = this.b;
        yn ynVar = (yn) hashMap.get(vnVar.c);
        if (ynVar != null) {
            ArrayList arrayList = ynVar.b;
            arrayList.remove(vnVar);
            if (arrayList.isEmpty()) {
                hashMap.remove(vnVar.c);
                this.c.remove(ynVar);
            }
            pn pnVar = vnVar.f;
            if (pnVar != null) {
                pnVar.n(vnVar);
                return;
            }
            return;
        }
        ar4.i("!!!");
    }
}
