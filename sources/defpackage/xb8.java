package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class xb8 implements qmc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final nv7 d;
    public final Object e;
    public final Object f;

    public xb8(nv7 nv7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = nv7Var;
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
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                ((xc8) nv7Var).I0((boolean[]) obj4, this.b, this.c, (ub8) obj3, (u3b) obj, (u11) obj2);
                return;
            default:
                s4b s4bVar = (s4b) nv7Var;
                a25 a25Var = (a25) obj3;
                String str = (String) obj2;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    c3b c3bVar = s4bVar.L2;
                    if (c3bVar != null) {
                        if (a25Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c3bVar.a(this.b, this.c, z);
                    }
                    if (a25Var != null) {
                        bm.f3(new t15(a25Var, (byte) 3));
                        s4bVar.M0 = true;
                    }
                    s4bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
