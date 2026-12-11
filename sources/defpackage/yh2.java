package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class yh2 extends xe9 {
    public final zh2 E;
    public final Context c;
    public final g3a h;
    public xh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public vn6 e = new vn6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public yh2(zh2 zh2Var, Context context) {
        this.E = zh2Var;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.h = g3aVar;
        g3aVar.a = new wh2(this);
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        g3a g3aVar = this.h;
        ArrayList arrayList = g3aVar.e;
        ArrayList arrayList2 = g3aVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 != 0 && size3 + 1 > i && i != 0) {
            return (TLObject) arrayList.get(i - 1);
        }
        return null;
    }

    public final void F(String str) {
        boolean z;
        long j;
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        g3a g3aVar = this.h;
        zh2 zh2Var = this.E;
        if (zh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (ve2.T(zh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        g3aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            cr3 cr3Var = Utilities.g;
            xh2 xh2Var = new xh2(this, str, (byte) 0);
            this.n = xh2Var;
            cr3Var.c(xh2Var, 300L);
        }
    }

    @Override
    public final int b() {
        return this.r;
    }

    @Override
    public final int d(int i) {
        if (i != this.y && i != this.w && i != this.x) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        bv bvVar;
        this.r = 0;
        g3a g3aVar = this.h;
        int size = g3aVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = g3aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        zh2 zh2Var = this.E;
        if (zh2Var.o1 && (bvVar = zh2Var.c) != null) {
            df9 adapter = bvVar.getAdapter();
            yh2 yh2Var = zh2Var.e;
            if (adapter != yh2Var) {
                bv bvVar2 = zh2Var.c;
                bvVar2.X1 = true;
                bvVar2.Y1 = false;
                bvVar2.setAdapter(yh2Var);
                zh2Var.c.setFastScrollVisible(false);
                zh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.zf9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh2.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        ewb ewbVar;
        zh2 zh2Var = this.E;
        if (i != 0) {
            ewbVar = ((e) zh2Var).resourceProvider;
            view = new ab5(26, ewbVar, this.c);
            view.setBackground(null);
        } else {
            if (zh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            ip6 ip6Var = new ip6(this.c, 2, 2, z, null);
            ip6Var.H = true;
            ip6Var.setDelegate(new wh2(this));
            view = ip6Var;
        }
        return new zf9(view);
    }
}
