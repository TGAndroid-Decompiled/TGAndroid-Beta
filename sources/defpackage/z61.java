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
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
    public final void t(od9 od9Var, int i) {
        String m;
        b71 b71Var = this.d;
        ArrayList arrayList = b71Var.c;
        if (((a71) arrayList.get(i)).a == 2) {
            ugc ugcVar = (ugc) od9Var.a;
            s61 s61Var = ((a71) arrayList.get(i)).c;
            TLObject b2 = b71Var.getMessagesController().b2(s61Var.a);
            boolean z = false;
            String str = null;
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    m = of6.M0(2131745616, null);
                } else {
                    m = ix2.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            }
            ugcVar.setSelfAsSavedMessages(true);
            String f = u61.f(s61Var.b);
            if (i == arrayList.size() - 1 || ((a71) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ugcVar.d(b2, str, f, z);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        pqb pqbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pqb pqbVar2 = new pqb(viewGroup.getContext());
                        pqbVar2.k(of6.M0(2131747629, null), false);
                        pqbVar2.g(-1, wtb.p7);
                        uub.h(wtb.d6, null, pqbVar2);
                        pqbVar = pqbVar2;
                    }
                } else {
                    pqbVar = new eia(viewGroup.getContext(), (cn9) null);
                }
            } else {
                View ugcVar = new ugc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, ugcVar);
                view = ugcVar;
            }
            return my6.h(view, view, -1, -2);
        }
        pqb pqbVar3 = new pqb(viewGroup.getContext());
        pqbVar3.o(2131232107, of6.M0(2131747637, null), true);
        pqbVar3.g(wtb.v6, wtb.u6);
        uub.h(wtb.d6, null, pqbVar3);
        pqbVar = pqbVar3;
        view = pqbVar;
        return my6.h(view, view, -1, -2);
    }
}
