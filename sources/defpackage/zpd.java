package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class zpd extends WindowInsetsAnimation$Callback {
    public final ppd a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public zpd(ppd ppdVar) {
        super(0);
        this.d = new HashMap();
        this.a = ppdVar;
    }

    public final cqd a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        cqd cqdVar = (cqd) hashMap.get(windowInsetsAnimation);
        if (cqdVar == null) {
            cqdVar = new cqd(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                cqdVar.a = new aqd(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, cqdVar);
        }
        return cqdVar;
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
            cqd a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        rqd h = rqd.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        e6b e = this.a.e(a(windowInsetsAnimation), new e6b(bounds));
        e.getClass();
        si3.d();
        return si3.a(((b36) e.b).d(), ((b36) e.c).d());
    }
}
