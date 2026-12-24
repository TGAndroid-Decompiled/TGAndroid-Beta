package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class zq {
    public Object a;
    public Object b;

    public zq() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        vl vlVar = (vl) this.a;
        if (vlVar != null) {
            try {
                ((cr) this.b).e.unregisterReceiver(vlVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof d0c) {
            d0c d0cVar = (d0c) menuItem;
            f5b f5bVar = (f5b) this.b;
            if (f5bVar == null) {
                f5bVar = new f5b(0);
                this.b = f5bVar;
            }
            MenuItem menuItem2 = (MenuItem) f5bVar.get(d0cVar);
            if (menuItem2 == null) {
                yf7 yf7Var = new yf7((Context) this.a, d0cVar);
                ((f5b) this.b).put(d0cVar, yf7Var);
                return yf7Var;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public final int g(int i, int i2) {
        int i3 = i(i);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = i(i6);
            i4 += i7;
            if (i4 == i2) {
                i5++;
                i4 = 0;
            } else if (i4 > i2) {
                i5++;
                i4 = i7;
            }
        }
        if (i4 + i3 > i2) {
            return i5 + 1;
        }
        return i5;
    }

    public int h(int i, int i2) {
        int i3 = i(i);
        if (i3 != i2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i(i5);
                i4 += i6;
                if (i4 == i2) {
                    i4 = 0;
                } else if (i4 > i2) {
                    i4 = i6;
                }
            }
            if (i3 + i4 <= i2) {
                return i4;
            }
        }
        return 0;
    }

    public abstract int i(int i);

    public final void j() {
        ((SparseIntArray) this.a).clear();
    }

    public abstract void k();

    public final void l() {
        c();
        IntentFilter d = d();
        if (d.countActions() == 0) {
            return;
        }
        vl vlVar = (vl) this.a;
        if (vlVar == null) {
            vlVar = new vl(this, (byte) 1);
            this.a = vlVar;
        }
        ((cr) this.b).e.registerReceiver(vlVar, d);
    }

    public zq(Context context) {
        this.a = context;
    }

    public zq(cr crVar) {
        this.b = crVar;
    }
}
