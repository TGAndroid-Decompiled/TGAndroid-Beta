package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class z0d implements fkc {
    public final byte a;
    public final c1d b;
    public final k11 c;

    public z0d(c1d c1dVar, k11 k11Var, byte b) {
        this.a = b;
        this.b = c1dVar;
        this.c = k11Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k11 k11Var = this.c;
        c1d c1dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                k11Var.c(false);
                if (str != null) {
                    c41.b0(c1dVar).f0(str, false);
                    return;
                }
                zo5 parentLayout = c1dVar.getParentLayout();
                if (parentLayout == null) {
                    c1dVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof f2d) || (eVar instanceof j1d) || (eVar instanceof u2d) || (eVar instanceof c1d)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                c1dVar.finishFragment();
                return;
            default:
                k11Var.c(false);
                zo5 parentLayout2 = c1dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof f2d) || (eVar2 instanceof j1d) || (eVar2 instanceof u2d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    c41.b0(c1dVar).f0(str, false);
                    return;
                }
                u31 I = c41.b0(c1dVar).I(2131623990, ag6.M0(2131742783, null), ag6.M0(2131742781, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
