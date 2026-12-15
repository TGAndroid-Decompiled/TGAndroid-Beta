package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class yb8 implements smc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final ov7 d;
    public final Object e;
    public final Object f;

    public yb8(ov7 ov7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ov7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                ((yc8) ov7Var).I0((boolean[]) obj4, this.b, this.c, (vb8) obj3, (v3b) obj, (u11) obj2);
                return;
            default:
                t4b t4bVar = (t4b) ov7Var;
                b25 b25Var = (b25) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    d3b d3bVar = t4bVar.L2;
                    if (d3bVar != null) {
                        if (b25Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        d3bVar.a(this.b, this.c, z);
                    }
                    if (b25Var != null) {
                        bm.f3(new u15(b25Var, (byte) 3));
                        t4bVar.M0 = true;
                    }
                    t4bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
