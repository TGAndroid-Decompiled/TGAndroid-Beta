package defpackage;

import org.telegram.ui.ActionBar.e;
public final class w8a implements Runnable {
    public final byte a;
    public final hba b;
    public final jxb c;
    public final e d;
    public final y8e e;

    public w8a(hba hbaVar, jxb jxbVar, e eVar, y8e y8eVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = jxbVar;
        this.d = eVar;
        this.e = y8eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y8e y8eVar = this.e;
        e eVar = this.d;
        jxb jxbVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                sk.c0(hbaVar.currentAccount, jxbVar, eVar, y8eVar, new Object[0]);
                return;
            default:
                sk.c0(hbaVar.currentAccount, jxbVar, eVar, y8eVar, new Object[0]);
                return;
        }
    }
}
