package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vua implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final tua d;

    public vua(tua tuaVar) {
        this.d = tuaVar;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it == null) {
            Iterator it2 = this.d.b.entrySet().iterator();
            this.c = it2;
            return it2;
        }
        return it;
    }

    @Override
    public final boolean hasNext() {
        int i = this.a + 1;
        tua tuaVar = this.d;
        if (i < tuaVar.a.size() || (!tuaVar.b.isEmpty() && a().hasNext())) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        tua tuaVar = this.d;
        if (i < tuaVar.a.size()) {
            return (Map.Entry) tuaVar.a.get(this.a);
        }
        return (Map.Entry) a().next();
    }

    @Override
    public final void remove() {
        if (this.b) {
            this.b = false;
            int i = tua.f;
            tua tuaVar = this.d;
            tuaVar.c();
            if (this.a < tuaVar.a.size()) {
                int i2 = this.a;
                this.a = i2 - 1;
                tuaVar.i(i2);
                return;
            }
            a().remove();
            return;
        }
        xob.c("remove() was called before next()");
    }
}
