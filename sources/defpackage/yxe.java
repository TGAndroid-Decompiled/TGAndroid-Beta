package defpackage;

import java.util.Iterator;
public final class yxe implements re {
    public final aye a;

    public yxe(aye ayeVar) {
        this.a = ayeVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        dye dyeVar = this.a.a;
        Iterator it = dyeVar.e.iterator();
        while (it.hasNext()) {
            dyeVar.h0(((Integer) it.next()).intValue());
        }
        dyeVar.e.clear();
        dyeVar.i0();
    }
}
