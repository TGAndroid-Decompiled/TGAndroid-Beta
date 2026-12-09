package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class wf4 implements rl2 {
    public final File a;
    public final sga b;
    public final AtomicBoolean c;

    public wf4(File file, sga sgaVar) {
        sgaVar.getClass();
        this.a = file;
        this.b = sgaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.wf4 r7, defpackage.hz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf4.a(wf4, hz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
