package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class zh7 {
    public final pk4 a;
    public final oz6 b;
    public final HashMap c;

    public zh7(Context context, oz6 oz6Var) {
        pk4 pk4Var = new pk4(context, (byte) 11);
        this.c = new HashMap();
        this.a = pk4Var;
        this.b = oz6Var;
    }

    public final synchronized e8c a(String str) {
        if (this.c.containsKey(str)) {
            return (e8c) this.c.get(str);
        }
        CctBackendFactory l = this.a.l(str);
        if (l == null) {
            return null;
        }
        oz6 oz6Var = this.b;
        e8c create = l.create(new oa0((Context) oz6Var.b, (wk2) oz6Var.c, (wk2) oz6Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
