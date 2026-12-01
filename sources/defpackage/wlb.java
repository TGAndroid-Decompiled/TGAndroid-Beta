package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class wlb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public wlb(Handler handler) {
        this.a = handler;
    }

    public static vlb d() {
        vlb vlbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                vlbVar = new Object();
            } else {
                vlbVar = (vlb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return vlbVar;
    }

    public final vlb a(int i) {
        vlb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final vlb b(int i, int i2, int i3) {
        vlb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final vlb c(int i, Object obj) {
        vlb d = d();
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
        u1f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
