package defpackage;

import java.util.ArrayList;
public final class yqc extends brc {
    public boolean a = false;
    public int b = 0;
    public final zqc c;

    public yqc(zqc zqcVar) {
        this.c = zqcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            brc brcVar = (brc) this.c.e;
            if (brcVar != null) {
                brcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        zqc zqcVar = this.c;
        if (i == ((ArrayList) zqcVar.c).size()) {
            brc brcVar = (brc) zqcVar.e;
            if (brcVar != null) {
                brcVar.c();
            }
            this.b = 0;
            this.a = false;
            zqcVar.b = false;
        }
    }
}
