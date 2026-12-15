package defpackage;
public final class xmf {
    public Object a;
    public ytf b;
    public vvf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ytf ytfVar = this.b;
        if (ytfVar != null) {
            ksf ksfVar = ytfVar.b;
            ksfVar.getClass();
            if (obj == null) {
                obj = okf.h;
            }
            if (okf.f.d(ksfVar, null, obj)) {
                okf.d(ksfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        vvf vvfVar;
        ytf ytfVar = this.b;
        if (ytfVar != null) {
            ksf ksfVar = ytfVar.b;
            if (!ksfVar.isDone()) {
                if (okf.f.d(ksfVar, null, new qle(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    okf.d(ksfVar);
                }
            }
        }
        if (!this.d && (vvfVar = this.c) != null) {
            vvfVar.i(null);
        }
    }
}
