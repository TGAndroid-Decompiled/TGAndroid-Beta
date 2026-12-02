package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class xf4 implements il2 {
    public final File a;
    public final fea b;
    public final iv5 c;
    public final tf4 d;
    public final AtomicBoolean e;
    public final zn7 f;

    public xf4(File file, fea feaVar, iv5 iv5Var, tf4 tf4Var) {
        feaVar.getClass();
        iv5Var.getClass();
        this.a = file;
        this.b = feaVar;
        this.c = iv5Var;
        this.d = tf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new zn7();
    }

    public final java.lang.Object a(defpackage.w93 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf4.a(w93, xy2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ma3 r10, defpackage.xy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf4.b(ma3, xy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
