package defpackage;

import java.util.Iterator;
public final class y8a extends z8a implements Iterator {
    public x8a a;
    public boolean b = true;
    public final a9a c;

    public y8a(a9a a9aVar) {
        this.c = a9aVar;
    }

    @Override
    public final void a(x8a x8aVar) {
        boolean z;
        x8a x8aVar2 = this.a;
        if (x8aVar == x8aVar2) {
            x8a x8aVar3 = x8aVar2.d;
            this.a = x8aVar3;
            if (x8aVar3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b) {
            if (this.c.a != null) {
                return true;
            }
            return false;
        }
        x8a x8aVar = this.a;
        if (x8aVar != null && x8aVar.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        x8a x8aVar;
        if (this.b) {
            this.b = false;
            x8a x8aVar2 = this.c.a;
            this.a = x8aVar2;
            return x8aVar2;
        }
        x8a x8aVar3 = this.a;
        if (x8aVar3 != null) {
            x8aVar = x8aVar3.c;
        } else {
            x8aVar = null;
        }
        this.a = x8aVar;
        return x8aVar;
    }
}
