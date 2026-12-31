package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vz9 implements Runnable {
    public final byte a;
    public final b0a b;

    public vz9(b0a b0aVar, byte b) {
        this.a = b;
        this.b = b0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = b0aVar.d;
                le4.I(i).A(arrayList);
                le4.I(i).S(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    le4.I(i);
                    if (le4.P(((z77) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((z77) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    le4.I(i);
                    if (!le4.P(((z77) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((z77) arrayList2.get(i3));
                    }
                }
                pm.h3(new yy8(b0aVar, arrayList3, arrayList4, (byte) 22));
                return;
            default:
                e eVar = b0aVar.K;
                eVar.showDialog(new gq8(eVar, 2, false));
                return;
        }
    }
}
