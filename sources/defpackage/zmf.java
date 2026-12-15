package defpackage;
public final class zmf {
    public Object a;
    public auf b;
    public xvf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        auf aufVar = this.b;
        if (aufVar != null) {
            msf msfVar = aufVar.b;
            msfVar.getClass();
            if (obj == null) {
                obj = qkf.h;
            }
            if (qkf.f.d(msfVar, null, obj)) {
                qkf.d(msfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        xvf xvfVar;
        auf aufVar = this.b;
        if (aufVar != null) {
            msf msfVar = aufVar.b;
            if (!msfVar.isDone()) {
                if (qkf.f.d(msfVar, null, new sle(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    qkf.d(msfVar);
                }
            }
        }
        if (!this.d && (xvfVar = this.c) != null) {
            xvfVar.i(null);
        }
    }
}
