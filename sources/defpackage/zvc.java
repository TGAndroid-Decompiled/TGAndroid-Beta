package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class zvc implements gfc {
    public final byte a;
    public final cwc b;
    public final m01 c;

    public zvc(cwc cwcVar, m01 m01Var, byte b) {
        this.a = b;
        this.b = cwcVar;
        this.c = m01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        cwc cwcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                m01Var.c(false);
                if (str != null) {
                    e31.b0(cwcVar).f0(str, false);
                    return;
                }
                vl5 parentLayout = cwcVar.getParentLayout();
                if (parentLayout == null) {
                    cwcVar.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    e eVar = (e) obj2;
                    if ((eVar instanceof hxc) || (eVar instanceof jwc) || (eVar instanceof oxc) || (eVar instanceof cwc)) {
                        ((ActionBarLayout) parentLayout).c0(eVar, false);
                    }
                }
                cwcVar.finishFragment();
                return;
            default:
                m01Var.c(false);
                vl5 parentLayout2 = cwcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof hxc) || (eVar2 instanceof jwc) || (eVar2 instanceof oxc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str != null) {
                    e31.b0(cwcVar).f0(str, false);
                    return;
                }
                w21 I = e31.b0(cwcVar).I(2131623990, sc6.M0(2131742834, null), sc6.M0(2131742832, null));
                I.j = 5000;
                I.j();
                return;
        }
    }
}
