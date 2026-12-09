package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class w7b extends erc {
    public final Context a;
    public final int b;
    public final boolean c;
    public final int d;
    public final iwb e;
    public final long f;
    public kf9 g;
    public y35 h;
    public final ArrayList i = new ArrayList();

    public w7b(Context context, int i, boolean z, long j, int i2, iwb iwbVar) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = iwbVar;
        this.f = j;
        i();
    }

    @Override
    public final void b(View view, int i, int i2) {
        kf9 kf9Var = this.g;
        if (kf9Var != null) {
            kf9Var.L(view);
        }
    }

    @Override
    public final View d(int i) {
        v7b v7bVar = new v7b(this.a, this.c, this.f, i, this.b, this.d, this.e);
        if (this.g != null) {
            v7bVar.setClipChildren(false);
            v7bVar.setClipToPadding(false);
            gic gicVar = v7bVar.a;
            gicVar.setClipToPadding(false);
            gicVar.z1(bm.M(12.0f), bm.M(16.0f), false);
            gicVar.h3.r = false;
            gicVar.setCaptureSectionsDecoratorAllowed(true);
            gicVar.setOverScrollMode(0);
            y35 y35Var = this.h;
            if (y35Var != null) {
                y35Var.b(gicVar);
            }
        }
        return v7bVar;
    }

    @Override
    public final int e() {
        return this.i.size();
    }

    @Override
    public final CharSequence g(int i) {
        int h = h(i);
        if (h != 0) {
            if (h != 1) {
                if (h != 2) {
                    return "";
                }
                return kh6.M0(2131744508, null);
            }
            return kh6.M0(2131744509, null);
        }
        return kh6.M0(2131744510, null);
    }

    @Override
    public final int h(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.i;
            if (i < arrayList.size()) {
                return ((sgc) arrayList.get(i)).A;
            }
            return 0;
        }
        return 0;
    }

    public final void i() {
        ArrayList arrayList = this.i;
        arrayList.clear();
        long j = this.f;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i == 0) {
            s5b v = s5b.v(i2, this.c);
            arrayList.add(sgc.E(0));
            if (v.K(1)) {
                arrayList.add(sgc.E(1));
            }
            if (v.K(2)) {
                arrayList.add(sgc.E(2));
                return;
            }
            return;
        }
        tu0 g = tu0.g(i2);
        arrayList.add(sgc.E(0));
        if (!g.k(j).a[1].isEmpty()) {
            arrayList.add(sgc.E(1));
        }
        if (!g.k(j).a[2].isEmpty()) {
            arrayList.add(sgc.E(2));
        }
    }
}
