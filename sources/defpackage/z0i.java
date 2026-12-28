package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class z0i extends z33 {
    public final byte b;

    public z0i(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                iyh iyhVar = (iyh) obj;
                ym7 c = ym7.c();
                return new uzh(c.b(), (zqa) c.a(zqa.class), new bzh(ym7.c().b(), iyhVar), iyhVar.a);
            case 1:
                ym7 c2 = ym7.c();
                return new h3i(c2.b(), (zqa) c2.a(zqa.class), new y2i(ym7.c().b(), (l2i) obj));
            case 2:
                ym7 c3 = ym7.c();
                return new c6i(c3.b(), (zqa) c3.a(zqa.class), new q5i(ym7.c().b(), (j5i) obj));
            case 3:
                ym7 c4 = ym7.c();
                Context b = ym7.c().b();
                ArrayList arrayList = new ArrayList();
                ((kei) obj).getClass();
                Object obj2 = new Object();
                j71 j71Var = j71.e;
                p0f.b(b);
                p0f.a().c(j71Var);
                j71.d.contains(new v64("json"));
                arrayList.add(obj2);
                return new hfi(c4.b(), (zqa) c4.a(zqa.class));
            default:
                ym7 c5 = ym7.c();
                return new sgi(c5.b(), (zqa) c5.a(zqa.class), new ngi(ym7.c().b(), (ggi) obj));
        }
    }
}
