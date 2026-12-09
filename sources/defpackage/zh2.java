package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class zh2 extends gf9 {
    public final ai2 E;
    public final Context c;
    public final p3a h;
    public yh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public wn6 e = new wn6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public zh2(ai2 ai2Var, Context context) {
        this.E = ai2Var;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.h = p3aVar;
        p3aVar.a = new xh2(this);
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        p3a p3aVar = this.h;
        ArrayList arrayList = p3aVar.e;
        ArrayList arrayList2 = p3aVar.g;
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
        p3a p3aVar = this.h;
        ai2 ai2Var = this.E;
        if (ai2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (we2.T(ai2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        p3aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            dr3 dr3Var = Utilities.g;
            yh2 yh2Var = new yh2(this, str, (byte) 0);
            this.n = yh2Var;
            dr3Var.c(yh2Var, 300L);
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
        cv cvVar;
        this.r = 0;
        p3a p3aVar = this.h;
        int size = p3aVar.g.size();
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
        int size3 = p3aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ai2 ai2Var = this.E;
        if (ai2Var.o1 && (cvVar = ai2Var.c) != null) {
            mf9 adapter = cvVar.getAdapter();
            zh2 zh2Var = ai2Var.e;
            if (adapter != zh2Var) {
                cv cvVar2 = ai2Var.c;
                cvVar2.X1 = true;
                cvVar2.Y1 = false;
                cvVar2.setAdapter(zh2Var);
                ai2Var.c.setFastScrollVisible(false);
                ai2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.ig9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh2.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        iwb iwbVar;
        ai2 ai2Var = this.E;
        if (i != 0) {
            iwbVar = ((e) ai2Var).resourceProvider;
            view = new bb5(26, iwbVar, this.c);
            view.setBackground(null);
        } else {
            if (ai2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            jp6 jp6Var = new jp6(this.c, 2, 2, z, null);
            jp6Var.H = true;
            jp6Var.setDelegate(new xh2(this));
            view = jp6Var;
        }
        return new ig9(view);
    }
}
