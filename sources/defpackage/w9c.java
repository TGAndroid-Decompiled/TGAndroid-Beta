package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class w9c implements kyc {
    public final byte a;
    public final hbc b;

    public w9c(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 0:
                hbcVar.s1 = ((Float) obj).floatValue();
                hbcVar.C0.invalidate();
                hbcVar.f1();
                return;
            case 1:
                hbcVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                hbcVar.Z1 = true;
                hbcVar.u1(true);
                hbcVar.Y1 = false;
                return;
            default:
                hbcVar.g1((ak1) obj);
                return;
        }
    }
}
