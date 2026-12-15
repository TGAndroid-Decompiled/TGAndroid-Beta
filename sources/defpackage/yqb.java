package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class yqb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public yqb(Handler handler) {
        this.a = handler;
    }

    public static xqb d() {
        xqb xqbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                xqbVar = new Object();
            } else {
                xqbVar = (xqb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return xqbVar;
    }

    public final xqb a(int i) {
        xqb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final xqb b(int i, int i2, int i3) {
        xqb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final xqb c(int i, Object obj) {
        xqb d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
