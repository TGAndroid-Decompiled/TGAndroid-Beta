package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y81 extends oa {
    public final a91 d;

    public y81(a91 a91Var) {
        this.d = a91Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        return ((z81) this.d.c.get(i)).a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String m;
        a91 a91Var = this.d;
        ArrayList arrayList = a91Var.c;
        if (((z81) arrayList.get(i)).a == 2) {
            jfe jfeVar = (jfe) pp9Var.a;
            r81 r81Var = ((z81) arrayList.get(i)).c;
            TLObject f2 = a91Var.getMessagesController().f2(r81Var.a);
            boolean z = false;
            String str = null;
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                if (user.self) {
                    m = qo6.M0(2131745463, null);
                } else {
                    m = b03.m(0, user.first_name, user.last_name);
                }
                str = m;
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            }
            jfeVar.setSelfAsSavedMessages(true);
            String f = t81.f(r81Var.b);
            if (i == arrayList.size() - 1 || ((z81) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            jfeVar.d(f2, str, f, z);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hod hodVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hod hodVar2 = new hod(viewGroup.getContext());
                        hodVar2.k(qo6.M0(2131747480, null), false);
                        hodVar2.g(-1, ord.j7);
                        qsd.h(ord.X5, null, hodVar2);
                        hodVar = hodVar2;
                    }
                } else {
                    hodVar = new iva(viewGroup.getContext(), (de9) null);
                }
            } else {
                View jfeVar = new jfe(4, 0, null, viewGroup.getContext(), false, false);
                qsd.h(ord.X5, null, jfeVar);
                view = jfeVar;
            }
            return qz6.h(view, view, -1, -2);
        }
        hod hodVar3 = new hod(viewGroup.getContext());
        hodVar3.o(2131232114, qo6.M0(2131747488, null), true);
        hodVar3.g(ord.p6, ord.o6);
        qsd.h(ord.X5, null, hodVar3);
        hodVar = hodVar3;
        view = hodVar;
        return qz6.h(view, view, -1, -2);
    }
}
