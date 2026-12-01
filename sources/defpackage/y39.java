package defpackage;

import org.telegram.ui.ActionBar.e;
public final class y39 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final shc c;
    public final e d;

    public y39(String str, shc shcVar, e eVar) {
        this.b = str;
        this.c = shcVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        shc shcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                a49.p(eVar, 0, new y39(str, shcVar, eVar));
                return;
            default:
                if (str != null) {
                    shcVar.a(str);
                    return;
                } else {
                    p31.b0(eVar).N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                    return;
                }
        }
    }

    public y39(e eVar, String str, shc shcVar) {
        this.d = eVar;
        this.b = str;
        this.c = shcVar;
    }
}
