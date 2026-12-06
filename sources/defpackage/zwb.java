package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class zwb implements mkc {
    public final byte a;
    public final jyb b;

    public zwb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.p1 = ((Float) obj).floatValue();
                jybVar.z0.invalidate();
                jybVar.X0();
                return;
            case 1:
                jybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                jybVar.W1 = true;
                jybVar.m1(true);
                jybVar.V1 = false;
                return;
            default:
                jybVar.Y0((di1) obj);
                return;
        }
    }
}
