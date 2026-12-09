package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class xm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((wm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        wm wmVar = (wm) this.a.remove(i);
        HashMap hashMap = this.b;
        zm zmVar = (zm) hashMap.get(wmVar.c);
        if (zmVar != null) {
            ArrayList arrayList = zmVar.b;
            arrayList.remove(wmVar);
            zmVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(wmVar.c);
                this.c.remove(zmVar);
            }
            qm qmVar = wmVar.f;
            if (qmVar != null) {
                qmVar.n(wmVar);
                return;
            }
            return;
        }
        ul4.j("!!!");
    }
}
