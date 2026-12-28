package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w79 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final d8f c;
    public final e d;

    public w79(String str, d8f d8fVar, e eVar) {
        this.b = str;
        this.c = d8fVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        d8f d8fVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                y79.p(eVar, 0, new w79(str, d8fVar, eVar));
                return;
            default:
                if (str != null) {
                    d8fVar.a(str);
                    return;
                } else {
                    u41.b0(eVar).N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                    return;
                }
        }
    }

    public w79(e eVar, String str, d8f d8fVar) {
        this.d = eVar;
        this.b = str;
        this.c = d8fVar;
    }
}
