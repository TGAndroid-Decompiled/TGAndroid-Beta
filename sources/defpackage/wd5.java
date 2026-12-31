package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wd5 extends qb9 {
    public ed2 c;
    public final int d;
    public ArrayList h;
    public dc5 n;
    public final rd5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public wd5(ed2 ed2Var, int i, rd5 rd5Var) {
        this.c = ed2Var;
        this.d = i;
        this.r = rd5Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, dc5 dc5Var) {
        this.h = arrayList;
        this.n = dc5Var;
    }

    public final void F(pv pvVar, boolean z) {
        this.s = z;
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            View childAt = pvVar.getChildAt(i);
            if (childAt instanceof vd5) {
                vd5 vd5Var = (vd5) childAt;
                if (vd5Var.getVideoParticipant() != null) {
                    vd5Var.b(z);
                }
            }
        }
    }

    public final void G(rb9 rb9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ed2 ed2Var = this.c;
            if (!ed2Var.b.rtmp_stream) {
                arrayList2.addAll(ed2Var.g);
            }
            arrayList.clear();
            ed2 ed2Var2 = this.c;
            if (!ed2Var2.b.rtmp_stream) {
                arrayList.addAll(ed2Var2.f);
            }
            f48.a(new td5(this, arrayList4, arrayList3), true).c(this);
            pm.a4(rb9Var);
            return;
        }
        arrayList2.clear();
        ed2 ed2Var3 = this.c;
        if (!ed2Var3.b.rtmp_stream) {
            arrayList2.addAll(ed2Var3.g);
        }
        arrayList.clear();
        ed2 ed2Var4 = this.c;
        if (!ed2Var4.b.rtmp_stream) {
            arrayList.addAll(ed2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        xyb xybVar;
        fd2 fd2Var;
        vd5 vd5Var = (vd5) rc9Var.a;
        fd2 fd2Var2 = vd5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            fd2Var = (fd2) arrayList.get(i);
            xybVar = ((fd2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                xybVar = (xyb) arrayList2.get(i - arrayList.size());
                fd2Var = null;
            } else {
                return;
            }
        }
        vd5Var.e(fd2Var, xybVar);
        if (fd2Var2 != null && !fd2Var2.equals(fd2Var) && vd5Var.O && vd5Var.getRenderer() != null) {
            vd5Var.b(false);
            if (fd2Var != null) {
                vd5Var.b(true);
            }
        } else if (vd5Var.O) {
            if (vd5Var.getRenderer() == null && fd2Var != null && this.s) {
                vd5Var.b(true);
            } else if (vd5Var.getRenderer() != null && fd2Var == null) {
                vd5Var.b(false);
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new rc9(new vd5(this, viewGroup.getContext()));
    }
}
