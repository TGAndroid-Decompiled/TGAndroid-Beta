package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w19 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final rfc c;
    public final e d;

    public w19(String str, rfc rfcVar, e eVar) {
        this.b = str;
        this.c = rfcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        rfc rfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                y19.p(eVar, 0, new w19(str, rfcVar, eVar));
                return;
            default:
                if (str != null) {
                    rfcVar.a(str);
                    return;
                } else {
                    d41.b0(eVar).N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                    return;
                }
        }
    }

    public w19(e eVar, String str, rfc rfcVar) {
        this.d = eVar;
        this.b = str;
        this.c = rfcVar;
    }
}
