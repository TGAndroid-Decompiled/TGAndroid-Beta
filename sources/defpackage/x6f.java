package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class x6f extends k33 {
    public final byte b;

    public x6f(byte b) {
        super((byte) 4);
        this.b = b;
    }

    @Override
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                h4f h4fVar = (h4f) obj;
                ni7 c = ni7.c();
                return new s5f(c.b(), (fma) c.a(fma.class), new z4f(ni7.c().b(), h4fVar), h4fVar.a);
            case 1:
                ni7 c2 = ni7.c();
                return new f9f(c2.b(), (fma) c2.a(fma.class), new w8f(ni7.c().b(), (k8f) obj));
            case 2:
                ni7 c3 = ni7.c();
                return new zbf(c3.b(), (fma) c3.a(fma.class), new nbf(ni7.c().b(), (hbf) obj));
            case 3:
                ni7 c4 = ni7.c();
                Context b = ni7.c().b();
                ArrayList arrayList = new ArrayList();
                ((jkf) obj).getClass();
                Object obj2 = new Object();
                q61 q61Var = q61.e;
                i8c.b(b);
                i8c.a().c(q61Var);
                q61.d.contains(new s44("json"));
                arrayList.add(obj2);
                return new glf(c4.b(), (fma) c4.a(fma.class));
            default:
                ni7 c5 = ni7.c();
                return new rmf(c5.b(), (fma) c5.a(fma.class), new mmf(ni7.c().b(), (fmf) obj));
        }
    }
}
