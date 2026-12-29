package defpackage;

import java.util.HashMap;
public final class yeg implements t64 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public yeg(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
        }
    }

    @Override
    public final t64 a(Class cls, s08 s08Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                return this;
            case 1:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                return this;
        }
    }
}
