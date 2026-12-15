package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class zcd extends WindowInsetsAnimation$Callback {
    public final pcd a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public zcd(pcd pcdVar) {
        super(0);
        this.d = new HashMap();
        this.a = pcdVar;
    }

    public final cdd a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        cdd cddVar = (cdd) hashMap.get(windowInsetsAnimation);
        if (cddVar == null) {
            cddVar = new cdd(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                cddVar.a = new add(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, cddVar);
        }
        return cddVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = DesugarCollections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            cdd a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        rdd h = rdd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        hza e = this.a.e(a(windowInsetsAnimation), new hza(bounds));
        e.getClass();
        pf3.d();
        return pf3.a(((xw5) e.b).d(), ((xw5) e.c).d());
    }
}
