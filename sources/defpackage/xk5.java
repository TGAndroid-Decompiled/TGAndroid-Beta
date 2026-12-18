package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xk5 extends an9 {
    public bg2 c;
    public final int d;
    public ArrayList h;
    public mi5 n;
    public final rk5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public xk5(bg2 bg2Var, int i, rk5 rk5Var) {
        this.c = bg2Var;
        this.d = i;
        this.r = rk5Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, mi5 mi5Var) {
        this.h = arrayList;
        this.n = mi5Var;
    }

    public final void F(ii5 ii5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < ii5Var.getChildCount(); i++) {
            View childAt = ii5Var.getChildAt(i);
            if (childAt instanceof wk5) {
                wk5 wk5Var = (wk5) childAt;
                if (wk5Var.getVideoParticipant() != null) {
                    wk5Var.b(z);
                }
            }
        }
    }

    public final void G(bn9 bn9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            bg2 bg2Var = this.c;
            if (!bg2Var.b.rtmp_stream) {
                arrayList2.addAll(bg2Var.g);
            }
            arrayList.clear();
            bg2 bg2Var2 = this.c;
            if (!bg2Var2.b.rtmp_stream) {
                arrayList.addAll(bg2Var2.f);
            }
            h18.a(new uk5(this, arrayList4, arrayList3), true).c(this);
            cm.Y3(bn9Var);
            return;
        }
        arrayList2.clear();
        bg2 bg2Var3 = this.c;
        if (!bg2Var3.b.rtmp_stream) {
            arrayList2.addAll(bg2Var3.g);
        }
        arrayList.clear();
        bg2 bg2Var4 = this.c;
        if (!bg2Var4.b.rtmp_stream) {
            arrayList.addAll(bg2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        cg2 cg2Var;
        wk5 wk5Var = (wk5) co9Var.a;
        cg2 cg2Var2 = wk5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            cg2Var = (cg2) arrayList.get(i);
            groupCallParticipant = ((cg2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                cg2Var = null;
            } else {
                return;
            }
        }
        wk5Var.e(cg2Var, groupCallParticipant);
        if (cg2Var2 != null && !cg2Var2.equals(cg2Var) && wk5Var.O && wk5Var.getRenderer() != null) {
            wk5Var.b(false);
            if (cg2Var != null) {
                wk5Var.b(true);
            }
        } else if (wk5Var.O) {
            if (wk5Var.getRenderer() == null && cg2Var != null && this.s) {
                wk5Var.b(true);
            } else if (wk5Var.getRenderer() != null && cg2Var == null) {
                wk5Var.b(false);
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new wk5(this, viewGroup.getContext()));
    }
}
