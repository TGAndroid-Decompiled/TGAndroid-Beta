package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class yp {
    public Object a;
    public Object b;

    public yp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        al alVar = (al) this.a;
        if (alVar != null) {
            try {
                ((bq) this.b).e.unregisterReceiver(alVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof uib) {
            uib uibVar = (uib) menuItem;
            poa poaVar = (poa) this.b;
            if (poaVar == null) {
                poaVar = new poa(0);
                this.b = poaVar;
            }
            MenuItem menuItem2 = (MenuItem) poaVar.get(uibVar);
            if (menuItem2 == null) {
                l47 l47Var = new l47((Context) this.a, uibVar);
                ((poa) this.b).put(uibVar, l47Var);
                return l47Var;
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
        al alVar = (al) this.a;
        if (alVar == null) {
            alVar = new al(this, (byte) 1);
            this.a = alVar;
        }
        ((bq) this.b).e.registerReceiver(alVar, d);
    }

    public yp(Context context) {
        this.a = context;
    }

    public yp(bq bqVar) {
        this.b = bqVar;
    }
}
