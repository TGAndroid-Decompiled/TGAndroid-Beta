package defpackage;
public final class wzc implements Runnable {
    public final byte a = 0;
    public final yzc b;
    public final xzc c;
    public final nzc d;

    public wzc(yzc yzcVar, nzc nzcVar, xzc xzcVar) {
        this.b = yzcVar;
        this.d = nzcVar;
        this.c = xzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nzc nzcVar = this.d;
        xzc xzcVar = this.c;
        yzc yzcVar = this.b;
        switch (b) {
            case 0:
                if (nzcVar != null) {
                    yzcVar.a(xzcVar, nzcVar);
                    return;
                } else if (xzcVar.e != null) {
                    yzcVar.c(xzcVar);
                    return;
                } else {
                    yzcVar.e(xzcVar);
                    return;
                }
            default:
                yzcVar.a(xzcVar, nzcVar);
                return;
        }
    }

    public wzc(yzc yzcVar, xzc xzcVar, nzc nzcVar) {
        this.b = yzcVar;
        this.c = xzcVar;
        this.d = nzcVar;
    }
}
