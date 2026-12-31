package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class zjb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public zjb(Handler handler) {
        this.a = handler;
    }

    public static yjb e() {
        yjb yjbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                yjbVar = new Object();
            } else {
                yjbVar = (yjb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return yjbVar;
    }

    public final yjb a(int i) {
        yjb e = e();
        e.a = this.a.obtainMessage(i);
        return e;
    }

    public final yjb b(int i, int i2, int i3) {
        yjb e = e();
        e.a = this.a.obtainMessage(i, i2, i3);
        return e;
    }

    public final yjb c(int i, Object obj) {
        yjb e = e();
        e.a = this.a.obtainMessage(i, obj);
        return e;
    }

    public final yjb d(Object obj, int i, int i2, int i3) {
        yjb e = e();
        e.a = this.a.obtainMessage(i, i2, i3, obj);
        return e;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(Runnable runnable, long j) {
        this.a.postDelayed(runnable, j);
    }

    public final void h() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void i(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.a.removeMessages(i);
    }

    public final void j(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void k(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
