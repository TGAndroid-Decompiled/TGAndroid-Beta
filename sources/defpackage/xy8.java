package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xy8 implements yjf {
    public final byte a;
    public final cz8 b;
    public final etc c;

    public xy8(cz8 cz8Var, etc etcVar, byte b) {
        this.a = b;
        this.b = cz8Var;
        this.c = etcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        etc etcVar = this.c;
        cz8 cz8Var = this.b;
        switch (b) {
            case 0:
                cz8Var.a.e.b(new xy8(cz8Var, etcVar, (byte) 1), (String) obj);
                return;
            default:
                kxc kxcVar = (kxc) obj;
                sja sjaVar = cz8Var.a;
                b0b b0bVar = sjaVar.e;
                int i = kxcVar.collection_id;
                b0bVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(etcVar);
                b0bVar.a(i, arrayList);
                sjaVar.f(true);
                trf trfVar = sjaVar.n;
                int i2 = kxcVar.collection_id;
                trfVar.f(i2, sjaVar.e.f(i2) + 1);
                e eVar = sjaVar.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                sjaVar.r();
                j41.b0(eVar).R(roe.b(etcVar.gift), pm.X2(rf6.a0(null, null, 2131750273, zxa.t1(etcVar.gift), kxcVar.title))).j();
                return;
        }
    }
}
