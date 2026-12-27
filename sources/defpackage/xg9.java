package defpackage;

import org.telegram.ui.ActionBar.e;
public final class xg9 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qhe c;
    public final e d;

    public xg9(String str, qhe qheVar, e eVar) {
        this.b = str;
        this.c = qheVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qhe qheVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                zg9.p(eVar, 0, new xg9(str, qheVar, eVar));
                return;
            default:
                if (str != null) {
                    qheVar.a(str);
                    return;
                } else {
                    x51.b0(eVar).N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public xg9(e eVar, String str, qhe qheVar) {
        this.d = eVar;
        this.b = str;
        this.c = qheVar;
    }
}
