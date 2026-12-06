package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class w98 implements fkc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final ut7 d;
    public final Object e;
    public final Object f;

    public w98(ut7 ut7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ut7Var;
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
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ((wa8) ut7Var).H0((boolean[]) obj4, this.b, this.c, (t98) obj3, (p1b) obj, (p11) obj2);
                return;
            default:
                m2b m2bVar = (m2b) ut7Var;
                f05 f05Var = (f05) obj3;
                String str = (String) obj2;
                ((p11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    y0b y0bVar = m2bVar.I2;
                    if (y0bVar != null) {
                        if (f05Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        y0bVar.b(this.b, this.c, z);
                    }
                    if (f05Var != null) {
                        ul.e3(new yz4(f05Var, (byte) 3));
                        m2bVar.M0 = true;
                    }
                    m2bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
