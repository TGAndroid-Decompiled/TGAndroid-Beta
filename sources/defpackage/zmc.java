package defpackage;

import java.util.ArrayList;
public final class zmc extends cnc {
    public boolean a = false;
    public int b = 0;
    public final anc c;

    public zmc(anc ancVar) {
        this.c = ancVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            cnc cncVar = (cnc) this.c.e;
            if (cncVar != null) {
                cncVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        anc ancVar = this.c;
        if (i == ((ArrayList) ancVar.c).size()) {
            cnc cncVar = (cnc) ancVar.e;
            if (cncVar != null) {
                cncVar.c();
            }
            this.b = 0;
            this.a = false;
            ancVar.b = false;
        }
    }
}
