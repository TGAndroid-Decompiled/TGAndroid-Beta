package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public final class yag extends WindowInsetsAnimation$Callback {
    public final oag a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public yag(oag oagVar) {
        super(0);
        this.d = new HashMap();
        this.a = oagVar;
    }

    public final bbg a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        bbg bbgVar = (bbg) hashMap.get(windowInsetsAnimation);
        if (bbgVar == null) {
            bbgVar = new bbg(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                bbgVar.a = new zag(windowInsetsAnimation);
            }
            hashMap.put(windowInsetsAnimation, bbgVar);
        }
        return bbgVar;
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
            bbg a = a(windowInsetsAnimation);
            a.a.d(windowInsetsAnimation.getFraction());
            this.c.add(a);
        }
        qbg h = qbg.h(null, windowInsets);
        this.a.d(h, this.b);
        return h.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        xc9 e = this.a.e(a(windowInsetsAnimation), new xc9(bounds));
        e.getClass();
        yd3.d();
        return yd3.a(((ut5) e.b).d(), ((ut5) e.c).d());
    }
}
