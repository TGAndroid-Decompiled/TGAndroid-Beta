package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class w07 {
    public final p07 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final xu4 d;
    public jr4 e;

    public w07(p07 p07Var, boolean z) {
        this.a = p07Var;
        this.d = (xu4) p07Var.d;
        this.c = z;
    }

    public final x07 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x07 x07Var = (x07) obj;
            if (x07Var.b.equals(str)) {
                return x07Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
