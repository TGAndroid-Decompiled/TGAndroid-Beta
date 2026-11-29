package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class xjb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public xjb(Handler handler) {
        this.a = handler;
    }

    public static wjb d() {
        wjb wjbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                wjbVar = new Object();
            } else {
                wjbVar = (wjb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return wjbVar;
    }

    public final wjb a(int i) {
        wjb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final wjb b(int i, int i2, int i3) {
        wjb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final wjb c(int i, Object obj) {
        wjb d = d();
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
        kze.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
