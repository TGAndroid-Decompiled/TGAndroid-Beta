package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yf5 extends zf9 {
    public ze2 c;
    public final int d;
    public ArrayList h;
    public od5 n;
    public final sf5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public yf5(ze2 ze2Var, int i, sf5 sf5Var) {
        this.c = ze2Var;
        this.d = i;
        this.r = sf5Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    public final void E(ArrayList arrayList, od5 od5Var) {
        this.h = arrayList;
        this.n = od5Var;
    }

    public final void F(kd5 kd5Var, boolean z) {
        this.s = z;
        for (int i = 0; i < kd5Var.getChildCount(); i++) {
            View childAt = kd5Var.getChildAt(i);
            if (childAt instanceof xf5) {
                xf5 xf5Var = (xf5) childAt;
                if (xf5Var.getVideoParticipant() != null) {
                    xf5Var.b(z);
                }
            }
        }
    }

    public final void G(ag9 ag9Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (z) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            ArrayList arrayList4 = new ArrayList(arrayList);
            arrayList2.clear();
            ze2 ze2Var = this.c;
            if (!ze2Var.b.rtmp_stream) {
                arrayList2.addAll(ze2Var.g);
            }
            arrayList.clear();
            ze2 ze2Var2 = this.c;
            if (!ze2Var2.b.rtmp_stream) {
                arrayList.addAll(ze2Var2.f);
            }
            n68.a(new vf5(this, arrayList4, arrayList3), true).c(this);
            bm.Y3(ag9Var);
            return;
        }
        arrayList2.clear();
        ze2 ze2Var3 = this.c;
        if (!ze2Var3.b.rtmp_stream) {
            arrayList2.addAll(ze2Var3.g);
        }
        arrayList.clear();
        ze2 ze2Var4 = this.c;
        if (!ze2Var4.b.rtmp_stream) {
            arrayList.addAll(ze2Var4.f);
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        af2 af2Var;
        xf5 xf5Var = (xf5) bh9Var.a;
        af2 af2Var2 = xf5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            af2Var = (af2) arrayList.get(i);
            groupCallParticipant = ((af2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size < arrayList2.size()) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList2.get(i - arrayList.size());
                af2Var = null;
            } else {
                return;
            }
        }
        xf5Var.e(af2Var, groupCallParticipant);
        if (af2Var2 != null && !af2Var2.equals(af2Var) && xf5Var.L && xf5Var.getRenderer() != null) {
            xf5Var.b(false);
            if (af2Var != null) {
                xf5Var.b(true);
            }
        } else if (xf5Var.L) {
            if (xf5Var.getRenderer() == null && af2Var != null && this.s) {
                xf5Var.b(true);
            } else if (xf5Var.getRenderer() != null && af2Var == null) {
                xf5Var.b(false);
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new xf5(this, viewGroup.getContext()));
    }
}
