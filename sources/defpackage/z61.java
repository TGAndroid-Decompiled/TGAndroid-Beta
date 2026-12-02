package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z61 extends la {
    public final b71 d;

    public z61(b71 b71Var) {
        this.d = b71Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 1 || i == 2 || i == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.c.size();
    }

    @Override
    public final int d(int i) {
        return ((a71) this.d.c.get(i)).a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String m;
        b71 b71Var = this.d;
        ArrayList arrayList = b71Var.c;
        if (((a71) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) pd9Var.a;
            s61 s61Var = ((a71) arrayList.get(i)).c;
            TLObject b2 = b71Var.getMessagesController().b2(s61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = pf6.M0(2131745616, null);
                } else {
                    m = ix2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            vgcVar.setSelfAsSavedMessages(true);
            String f = u61.f(s61Var.b);
            if (i == arrayList.size() - 1 || ((a71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vgcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        qqb qqbVar2 = new qqb(viewGroup.getContext());
                        qqbVar2.k(pf6.M0(2131747629, null), false);
                        qqbVar2.g(-1, xtb.p7);
                        vub.h(xtb.d6, null, qqbVar2);
                        qqbVar = qqbVar2;
                    }
                } else {
                    qqbVar = new fia(viewGroup.getContext(), (dn9) null);
                }
            } else {
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                vub.h(xtb.d6, null, vgcVar);
                view = vgcVar;
            }
            return ny6.h(view, view, -1, -2);
        }
        qqb qqbVar3 = new qqb(viewGroup.getContext());
        qqbVar3.o(2131232107, pf6.M0(2131747637, null), true);
        qqbVar3.g(xtb.v6, xtb.u6);
        vub.h(xtb.d6, null, qqbVar3);
        qqbVar = qqbVar3;
        view = qqbVar;
        return ny6.h(view, view, -1, -2);
    }
}
