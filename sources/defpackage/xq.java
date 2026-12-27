package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class xq {
    public Object a;
    public Object b;

    public xq() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        tl tlVar = (tl) this.a;
        if (tlVar != null) {
            try {
                ((ar) this.b).e.unregisterReceiver(tlVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof wzb) {
            wzb wzbVar = (wzb) menuItem;
            x4b x4bVar = (x4b) this.b;
            if (x4bVar == null) {
                x4bVar = new x4b(0);
                this.b = x4bVar;
            }
            MenuItem menuItem2 = (MenuItem) x4bVar.get(wzbVar);
            if (menuItem2 == null) {
                pf7 pf7Var = new pf7((Context) this.a, wzbVar);
                ((x4b) this.b).put(wzbVar, pf7Var);
                return pf7Var;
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
        tl tlVar = (tl) this.a;
        if (tlVar == null) {
            tlVar = new tl(this, (byte) 1);
            this.a = tlVar;
        }
        ((ar) this.b).e.registerReceiver(tlVar, d);
    }

    public xq(Context context) {
        this.a = context;
    }

    public xq(ar arVar) {
        this.b = arVar;
    }
}
