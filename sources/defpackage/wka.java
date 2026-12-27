package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class wka implements qhe {
    public final byte a;
    public final yka b;
    public final boolean c;

    public wka(yka ykaVar, boolean z, byte b) {
        this.a = b;
        this.b = ykaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = ykaVar.a2;
                if (z) {
                    ykaVar.b2.addAll(list);
                }
                if (ykaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    ykaVar.e1(true, true);
                    ykaVar.a1(true);
                    return;
                }
                return;
            default:
                ykaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
