package defpackage;

import java.util.ArrayList;
public final class zrf extends csf {
    public boolean a = false;
    public int b = 0;
    public final asf c;

    public zrf(asf asfVar) {
        this.c = asfVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            csf csfVar = (csf) this.c.e;
            if (csfVar != null) {
                csfVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        asf asfVar = this.c;
        if (i == ((ArrayList) asfVar.c).size()) {
            csf csfVar = (csf) asfVar.e;
            if (csfVar != null) {
                csfVar.c();
            }
            this.b = 0;
            this.a = false;
            asfVar.b = false;
        }
    }
}
