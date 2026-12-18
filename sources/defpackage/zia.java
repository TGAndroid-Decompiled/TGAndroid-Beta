package defpackage;

import org.telegram.tgnet.TLObject;
public final class zia implements Runnable {
    public final byte a = 0;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final c8 f;
    public final boolean h;
    public final c8 n;
    public final c8 r;
    public final Object s;

    public zia(c8 c8Var, reb rebVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = rebVar;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        c8 c8Var = this.r;
        c8 c8Var2 = this.n;
        boolean z = this.h;
        c8 c8Var3 = this.f;
        c8 c8Var4 = this.e;
        c8 c8Var5 = this.d;
        c8 c8Var6 = this.c;
        Object obj = this.s;
        c8 c8Var7 = this.b;
        switch (b) {
            case 0:
                reb rebVar = ((aja) obj).c.S1;
                if (rebVar.e) {
                    i = 2131750122;
                } else {
                    i = 2131750123;
                }
                String M0 = on6.M0(i, null);
                if (rebVar.e) {
                    i2 = 2131231902;
                } else {
                    i2 = 2131231900;
                }
                c8Var7.k(M0, i2, null);
                c8Var6.setChecked(TLObject.hasFlag(rebVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(rebVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(rebVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(rebVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(rebVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(rebVar.g, 512));
                    return;
                }
                return;
            default:
                reb rebVar2 = (reb) obj;
                if (c8Var7 != null) {
                    if (rebVar2.e) {
                        i3 = 2131750122;
                    } else {
                        i3 = 2131750123;
                    }
                    String M02 = on6.M0(i3, null);
                    if (rebVar2.e) {
                        i4 = 2131231902;
                    } else {
                        i4 = 2131231900;
                    }
                    c8Var7.k(M02, i4, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(rebVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(rebVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(rebVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(rebVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(rebVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(rebVar2.g, 512));
                    return;
                }
                return;
        }
    }

    public zia(aja ajaVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = ajaVar;
        this.b = c8Var;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }
}
