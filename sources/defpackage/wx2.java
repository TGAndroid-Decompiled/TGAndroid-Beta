package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class wx2 implements aae {
    public final byte a;
    public Object b;
    public volatile Object c;

    public wx2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (aae) this.c;
                if (obj == tk2.f) {
                    obj = sw6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return sw6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        aae aaeVar = (aae) this.c;
        tk2 tk2Var = tk2.f;
        if (aaeVar != tk2Var) {
            synchronized (this) {
                if (((aae) this.c) != tk2Var) {
                    Object zza = ((aae) this.c).zza();
                    this.b = zza;
                    this.c = tk2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public wx2(byte b) {
        this.a = b;
    }
}
