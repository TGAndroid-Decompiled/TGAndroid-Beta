package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class whf extends a36 {
    public final qzc l1;
    public final tub m1;
    public final String n1;
    public final p5c o1;
    public final boolean p1;
    public final boolean q1;
    public final Activity r1;
    public final e s1;
    public final j5 t1;

    public whf(Context context, tub tubVar, qzc qzcVar, tub tubVar2, String str, p5c p5cVar, boolean z, boolean z2, Activity activity, e eVar, j5 j5Var) {
        super(context, tubVar);
        this.l1 = qzcVar;
        this.m1 = tubVar2;
        this.n1 = str;
        this.o1 = p5cVar;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = j5Var;
    }

    @Override
    public final void z0() {
        yhf.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
