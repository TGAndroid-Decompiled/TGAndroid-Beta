package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xya extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final m0b f;

    public xya(m0b m0bVar, Context context) {
        this.f = m0bVar;
        this.c = context;
        E(false);
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(boolean z) {
        m0b m0bVar = this.f;
        long j = m0bVar.a1;
        e eVar = m0bVar.i1;
        if (eVar != null) {
            if (gl3.y(j)) {
                TLRPC.Chat M0 = ep7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !dg2.V(M0)) {
                    return;
                }
            } else if (ep7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            fo7 L0 = ep7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && dg2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !ztc.h(eVar.getCurrentAccount()).p()) {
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
    public final void t(co9 co9Var, int i) {
        cb9 cb9Var;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 17) {
            if (view instanceof cb9) {
                cb9Var = (cb9) view;
            } else {
                return;
            }
        } else if (i2 == 18) {
            if (view instanceof jza) {
                cb9Var = ((jza) view).b;
            } else {
                return;
            }
        } else {
            cb9Var = null;
        }
        cb9 cb9Var2 = cb9Var;
        if (cb9Var2 != null) {
            ArrayList arrayList = this.d;
            cb9Var2.x(arrayList.get(i), null, null, null, false, false);
            boolean z = true;
            if (i == arrayList.size() - 1) {
                z = false;
            }
            cb9Var2.P = z;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        int currentAccount;
        boolean z = true;
        m0b m0bVar = this.f;
        if (i == 18) {
            e eVar = m0bVar.i1;
            if (eVar == null) {
                currentAccount = ztc.w0;
            } else {
                currentAccount = eVar.getCurrentAccount();
            }
            int i2 = currentAccount;
            if (m0bVar.a1 <= 0) {
                z = false;
            }
            boolean z2 = z;
            view = new jza(i2, this.c, z2, m0bVar.s1, new cla(this, (byte) 14));
        } else {
            cb9 cb9Var = new cb9(this.c, m0bVar.s1);
            cb9Var.I0 = true;
            view = cb9Var;
        }
        view.setLayoutParams(new on9(-1, -2));
        return new co9(view);
    }
}
