package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zd5 extends be9 {
    public qe2 c;
    public final int d;
    public ArrayList h;
    public ob5 n;
    public final td5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public zd5(qe2 qe2Var, int i, td5 td5Var) {
        this.c = qe2Var;
        this.d = i;
        this.r = td5Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ob5 ob5Var) {
        this.h = arrayList;
        this.n = ob5Var;
    }

    public final void F(kb5 kb5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < kb5Var.getChildCount(); i++) {
            View childAt = kb5Var.getChildAt(i);
            if (childAt instanceof yd5) {
                yd5 yd5Var = (yd5) childAt;
                if (yd5Var.getVideoParticipant() != null) {
                    yd5Var.b(z);
                }
            }
        }
    }

    public final void G(ce9 ce9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            qe2 qe2Var = this.c;
            if (!qe2Var.b.rtmp_stream) {
                arrayList2.addAll(qe2Var.g);
            }
            arrayList.clear();
            qe2 qe2Var2 = this.c;
            if (!qe2Var2.b.rtmp_stream) {
                arrayList.addAll(qe2Var2.f);
            }
            p48.a(new wd5(this, arrayList4, arrayList3), true).c(this);
            ul.X3(ce9Var);
            return;
        }
        arrayList2.clear();
        qe2 qe2Var3 = this.c;
        if (!qe2Var3.b.rtmp_stream) {
            arrayList2.addAll(qe2Var3.g);
        }
        arrayList.clear();
        qe2 qe2Var4 = this.c;
        if (!qe2Var4.b.rtmp_stream) {
            arrayList.addAll(qe2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        re2 re2Var;
        yd5 yd5Var = (yd5) ef9Var.a;
        re2 re2Var2 = yd5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            re2Var = (re2) arrayList.get(i);
            groupCallParticipant = ((re2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                re2Var = null;
            } else {
                return;
            }
        }
        yd5Var.e(re2Var, groupCallParticipant);
        if (re2Var2 != null && !re2Var2.equals(re2Var) && yd5Var.L && yd5Var.getRenderer() != null) {
            yd5Var.b(false);
            if (re2Var != null) {
                yd5Var.b(true);
            }
        } else if (yd5Var.L) {
            if (yd5Var.getRenderer() == null && re2Var != null && this.s) {
                yd5Var.b(true);
            } else if (yd5Var.getRenderer() != null && re2Var == null) {
                yd5Var.b(false);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new yd5(this, viewGroup.getContext()));
    }
}
