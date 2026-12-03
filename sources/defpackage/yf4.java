package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yf4 implements jl2 {
    public final File a;
    public final fea b;
    public final jv5 c;
    public final uf4 d;
    public final AtomicBoolean e;
    public final zn7 f;

    public yf4(File file, fea feaVar, jv5 jv5Var, uf4 uf4Var) {
        feaVar.getClass();
        jv5Var.getClass();
        this.a = file;
        this.b = feaVar;
        this.c = jv5Var;
        this.d = uf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new zn7();
    }

    public final java.lang.Object a(defpackage.x93 r8, defpackage.yy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf4.a(x93, yy2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.na3 r10, defpackage.yy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf4.b(na3, yy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
