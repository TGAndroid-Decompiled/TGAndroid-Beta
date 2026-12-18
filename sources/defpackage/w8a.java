package defpackage;

import java.util.Iterator;
public final class w8a extends z8a implements Iterator {
    public x8a a;
    public x8a b;
    public final byte c;

    public w8a(x8a x8aVar, x8a x8aVar2, byte b) {
        this.c = b;
        this.a = x8aVar2;
        this.b = x8aVar;
    }

    @Override
    public final void a(x8a x8aVar) {
        x8a x8aVar2;
        x8a x8aVar3 = this.a;
        x8a x8aVar4 = null;
        if (x8aVar3 == x8aVar && x8aVar == this.b) {
            this.b = null;
            this.a = null;
            x8aVar3 = null;
        }
        x8a x8aVar5 = x8aVar3;
        if (x8aVar3 == x8aVar) {
            switch (this.c) {
                case 0:
                    x8aVar2 = x8aVar3.d;
                    break;
                default:
                    x8aVar2 = x8aVar3.c;
                    break;
            }
            x8aVar5 = x8aVar2;
            this.a = x8aVar5;
        }
        x8a x8aVar6 = this.b;
        if (x8aVar6 == x8aVar) {
            if (x8aVar6 != x8aVar5 && x8aVar5 != null) {
                x8aVar4 = b(x8aVar6);
            }
            this.b = x8aVar4;
        }
    }

    public final x8a b(x8a x8aVar) {
        switch (this.c) {
            case 0:
                return x8aVar.c;
            default:
                return x8aVar.d;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        x8a x8aVar;
        x8a x8aVar2 = this.b;
        x8a x8aVar3 = this.a;
        if (x8aVar2 != x8aVar3 && x8aVar3 != null) {
            x8aVar = b(x8aVar2);
        } else {
            x8aVar = null;
        }
        this.b = x8aVar;
        return x8aVar2;
    }
}
