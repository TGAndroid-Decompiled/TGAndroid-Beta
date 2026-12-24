package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;
public final class zzd {
    public final Context a;
    public final String b;
    public final pyd c;
    public final qg1 d;
    public final h5e e;

    public zzd(Context context, qg1 qg1Var, h5e h5eVar) {
        String h;
        boolean isEmpty = DesugarCollections.unmodifiableList(qg1Var.b).isEmpty();
        String str = qg1Var.a;
        if (isEmpty) {
            h = uje.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(qg1Var.b);
            if (str != null) {
                if (unmodifiableList != null) {
                    h = e6b.h(new e6b(str, unmodifiableList));
                } else {
                    wo6.j("namespaces cannot be null");
                    throw null;
                }
            } else {
                wo6.j("applicationId cannot be null");
                throw null;
            }
        }
        this.c = new pyd(this);
        this.a = context.getApplicationContext();
        zkf.f(h);
        this.b = h;
        this.d = qg1Var;
        this.e = h5eVar;
    }
}
