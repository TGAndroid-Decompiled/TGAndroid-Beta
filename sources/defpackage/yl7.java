package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;
public final class yl7 {
    public final dq4 a;
    public final j37 b;
    public final HashMap c;

    public yl7(Context context, j37 j37Var) {
        dq4 dq4Var = new dq4(context);
        this.c = new HashMap();
        this.a = dq4Var;
        this.b = j37Var;
    }

    public final synchronized qdc a(String str) {
        if (this.c.containsKey(str)) {
            return (qdc) this.c.get(str);
        }
        CctBackendFactory j = this.a.j(str);
        if (j == null) {
            return null;
        }
        j37 j37Var = this.b;
        qdc create = j.create(new wa0((Context) j37Var.b, (nl2) j37Var.c, (nl2) j37Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
