package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class xmd {
    public final Context a;
    public final String b;
    public final kld c;
    public final ze1 d;
    public final isd e;

    public xmd(Context context, ze1 ze1Var, isd isdVar) {
        String j;
        boolean isEmpty = DesugarCollections.unmodifiableList(ze1Var.b).isEmpty();
        String str = ze1Var.a;
        if (isEmpty) {
            j = k6e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ze1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    j = eza.j(new eza(str, unmodifiableList));
                } else {
                    gi6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                gi6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new kld(this);
        this.a = context.getApplicationContext();
        j7f.f(j);
        this.b = j;
        this.d = ze1Var;
        this.e = isdVar;
    }
}
