package defpackage;

import java.io.File;
public final class x83 extends n26 implements hu4 {
    public final byte b;
    public final Object c;

    public x83(Object obj, byte b) {
        super(1);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                Throwable th = (Throwable) obj;
                a93 a93Var = (a93) this.c;
                if (th != null) {
                    a93Var.h.K(new bk4(th));
                }
                if (a93Var.j.b != ojh.d) {
                    ((vf4) a93Var.j.getValue()).close();
                }
                return fgf.a;
            default:
                File file = (File) obj;
                file.getClass();
                return new mm7(((fx2) this.c).a, file);
        }
    }
}
