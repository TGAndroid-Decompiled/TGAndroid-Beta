package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wf4 implements il2 {
    public final File a;
    public final eea b;
    public final hv5 c;
    public final sf4 d;
    public final AtomicBoolean e;
    public final yn7 f;

    public wf4(File file, eea eeaVar, hv5 hv5Var, sf4 sf4Var) {
        eeaVar.getClass();
        hv5Var.getClass();
        this.a = file;
        this.b = eeaVar;
        this.c = hv5Var;
        this.d = sf4Var;
        this.e = new AtomicBoolean(false);
        this.f = new yn7();
    }

    public final java.lang.Object a(defpackage.w93 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf4.a(w93, xy2):java.lang.Object");
    }

    public final java.lang.Object b(defpackage.ma3 r10, defpackage.xy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf4.b(ma3, xy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.e.set(true);
        this.d.invoke();
    }
}
