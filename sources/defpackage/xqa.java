package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xqa extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final nsa f;

    public xqa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(boolean z) {
        nsa nsaVar = this.f;
        long j = nsaVar.m1;
        e eVar = nsaVar.y1;
        if (eVar != null) {
            if (ri3.y(j)) {
                TLRPC.Chat M0 = ij7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (ij7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ii7 L0 = ij7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && bf2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !wkc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final int d(int i) {
        if (this.e > 0 && i == this.d.size() - 1) {
            return 18;
        }
        return 17;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        d49 d49Var;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 17) {
            if (view instanceof d49) {
                d49Var = (d49) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof kra) {
                d49Var = ((kra) view).b;
            } else {
                return;
            }
        } else {
            d49Var = null;
        }
        d49 d49Var2 = d49Var;
        if (d49Var2 != null) {
            ArrayList arrayList = this.d;
            d49Var2.z(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            d49Var2.M = z;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        nsa nsaVar = this.f;
        if (i == 18) {
            e eVar = nsaVar.y1;
            if (eVar == null) {
                currentAccount = wkc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (nsaVar.m1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new kra(i2, this.c, z2, nsaVar.I1, new wea(this, (byte) 9));
        } else {
            d49 d49Var = new d49(this.c, nsaVar.I1);
            d49Var.F0 = true;
            view = d49Var;
        }
        view.setLayoutParams(new ng9(-1, -2));
        return new bh9(view);
    }
}
