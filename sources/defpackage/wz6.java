package defpackage;

import android.content.ComponentName;
import java.util.ArrayList;
public final class wz6 {
    public final qz6 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final lh3 d;
    public lq4 e;

    public wz6(qz6 qz6Var, boolean z) {
        this.a = qz6Var;
        this.d = (lh3) qz6Var.d;
        this.c = z;
    }

    public final xz6 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xz6 xz6Var = (xz6) obj;
            if (xz6Var.b.equals(str)) {
                return xz6Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
