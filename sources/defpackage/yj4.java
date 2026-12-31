package defpackage;

import org.telegram.tgnet.TLObject;
public final class yj4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final qic e;
    public TLObject f;
    public wj4 g;
    public boolean h;

    public yj4(int i, int i2, String str) {
        this.h = true;
        this.a = i;
        this.c = str;
        this.e = null;
        this.d = i2;
    }

    public final boolean a() {
        byte b = this.d;
        if (b == 0 || b == 1 || b == 2 || b == 3 || b == 5) {
            return true;
        }
        return false;
    }

    public final boolean b(yj4 yj4Var) {
        if (this.d != yj4Var.d) {
            if (a() && yj4Var.a()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public yj4(int i, int i2, qic qicVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = qicVar;
        this.d = i3;
    }
}
