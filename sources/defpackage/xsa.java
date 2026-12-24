package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xsa extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final kua f;

    public xsa(kua kuaVar, Context context) {
        this.f = kuaVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(boolean z) {
        kua kuaVar = this.f;
        long j = kuaVar.Z0;
        e eVar = kuaVar.h1;
        if (eVar != null) {
            if (qi3.y(j)) {
                TLRPC.Chat M0 = pk7.u1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !bf2.V(M0)) {
                    return;
                }
            } else if (pk7.u1(eVar.getCurrentAccount()).Z1(Long.valueOf(j)) == null) {
                return;
            }
            qj7 L0 = pk7.u1(eVar.getCurrentAccount()).L0(j);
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
            if (!arrayList.isEmpty() && !znc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(cj9 cj9Var, int i) {
        d69 d69Var;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 17) {
            if (view instanceof d69) {
                d69Var = (d69) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof ita) {
                d69Var = ((ita) view).b;
            } else {
                return;
            }
        } else {
            d69Var = null;
        }
        d69 d69Var2 = d69Var;
        if (d69Var2 != null) {
            ArrayList arrayList = this.d;
            d69Var2.x(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            d69Var2.M = z;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        kua kuaVar = this.f;
        if (i == 18) {
            e eVar = kuaVar.h1;
            if (eVar == null) {
                currentAccount = znc.t0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (kuaVar.Z0 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new ita(i2, this.c, z2, kuaVar.r1, new jha(this, (byte) 8));
        } else {
            d69 d69Var = new d69(this.c, kuaVar.r1);
            d69Var.F0 = true;
            view = d69Var;
        }
        view.setLayoutParams(new oi9(-1, -2));
        return new cj9(view);
    }
}
