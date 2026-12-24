package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yl4 implements jo2 {
    public final File a;
    public final jra b;
    public final j46 c;
    public final ul4 d;
    public final AtomicBoolean e;
    public final wx7 f;

    public yl4(File file, jra jraVar, j46 j46Var, ul4 ul4Var) {
        jraVar.getClass();
        j46Var.getClass();
        this.a = file;
        this.b = jraVar;
        this.c = j46Var;
        this.d = ul4Var;
        this.e = new AtomicBoolean(false);
        this.f = new wx7();
    }

    public final java.lang.Object a(defpackage.cd3 r8, defpackage.y13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl4.a(cd3, y13):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.sd3 r10, defpackage.y13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl4.b(sd3, y13):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
