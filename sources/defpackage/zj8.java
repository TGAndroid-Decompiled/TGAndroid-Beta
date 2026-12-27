package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class zj8 implements jhe {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final a38 d;
    public final Object e;
    public final Object f;

    public zj8(a38 a38Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = a38Var;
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
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                ((yk8) a38Var).P0((boolean[]) obj4, this.b, this.c, (wj8) obj3, (jdb) obj, (f31) obj2);
                return;
            default:
                geb gebVar = (geb) a38Var;
                g75 g75Var = (g75) obj3;
                String str = (String) obj2;
                ((f31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    pcb pcbVar = gebVar.O2;
                    if (pcbVar != null) {
                        if (g75Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pcbVar.a(this.b, this.c, z);
                    }
                    if (g75Var != null) {
                        an.h3(new y65(g75Var, (byte) 3));
                        gebVar.P0 = true;
                    }
                    gebVar.dismiss();
                    return;
                }
                return;
        }
    }
}
