package defpackage;

import java.util.ArrayList;
public final class yff extends bgf {
    public boolean a = false;
    public int b = 0;
    public final zff c;

    public yff(zff zffVar) {
        this.c = zffVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            bgf bgfVar = (bgf) this.c.e;
            if (bgfVar != null) {
                bgfVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        zff zffVar = this.c;
        if (i == ((ArrayList) zffVar.c).size()) {
            bgf bgfVar = (bgf) zffVar.e;
            if (bgfVar != null) {
                bgfVar.c();
            }
            this.b = 0;
            this.a = false;
            zffVar.b = false;
        }
    }
}
