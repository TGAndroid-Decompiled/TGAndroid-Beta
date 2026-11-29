package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class yx2 implements s7e {
    public final byte a;
    public Object b;
    public volatile Object c;

    public yx2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (s7e) this.c;
                if (obj == yk2.f) {
                    obj = te4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return te4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        s7e s7eVar = (s7e) this.c;
        yk2 yk2Var = yk2.f;
        if (s7eVar != yk2Var) {
            synchronized (this) {
                if (((s7e) this.c) != yk2Var) {
                    Object zza = ((s7e) this.c).zza();
                    this.b = zza;
                    this.c = yk2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public yx2(byte b) {
        this.a = b;
    }
}
