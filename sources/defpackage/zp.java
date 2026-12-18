package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class zp {
    public Object a;
    public Object b;

    public zp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        vk vkVar = (vk) this.a;
        if (vkVar != null) {
            try {
                ((cq) this.b).e.unregisterReceiver(vkVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof ayb) {
            ayb aybVar = (ayb) menuItem;
            j3b j3bVar = (j3b) this.b;
            if (j3bVar == null) {
                j3bVar = new j3b(0);
                this.b = j3bVar;
            }
            MenuItem menuItem2 = (MenuItem) j3bVar.get(aybVar);
            if (menuItem2 == null) {
                le7 le7Var = new le7((Context) this.a, aybVar);
                ((j3b) this.b).put(aybVar, le7Var);
                return le7Var;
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
        vk vkVar = (vk) this.a;
        if (vkVar == null) {
            vkVar = new vk(this, (byte) 1);
            this.a = vkVar;
        }
        ((cq) this.b).e.registerReceiver(vkVar, d);
    }

    public zp(Context context) {
        this.a = context;
    }

    public zp(cq cqVar) {
        this.b = cqVar;
    }
}
