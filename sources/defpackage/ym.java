package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ym {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((xm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        xm xmVar = (xm) this.a.remove(i);
        HashMap hashMap = this.b;
        an anVar = (an) hashMap.get(xmVar.c);
        if (anVar != null) {
            ArrayList arrayList = anVar.b;
            arrayList.remove(xmVar);
            if (arrayList.isEmpty()) {
                hashMap.remove(xmVar.c);
                this.c.remove(anVar);
            }
            rm rmVar = xmVar.f;
            if (rmVar != null) {
                rmVar.n(xmVar);
                return;
            }
            return;
        }
        cq4.i("!!!");
    }
}
