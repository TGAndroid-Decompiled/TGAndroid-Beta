package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wl4 implements ho2 {
    public final File a;
    public final jqa b;
    public final g46 c;
    public final sl4 d;
    public final AtomicBoolean e;
    public final ix7 f;

    public wl4(File file, jqa jqaVar, g46 g46Var, sl4 sl4Var) {
        jqaVar.getClass();
        g46Var.getClass();
        this.a = file;
        this.b = jqaVar;
        this.c = g46Var;
        this.d = sl4Var;
        this.e = new AtomicBoolean(false);
        this.f = new ix7();
    }

    public final java.lang.Object a(defpackage.ad3 r8, defpackage.w13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.a(ad3, w13):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.qd3 r10, defpackage.w13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.b(qd3, w13):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
