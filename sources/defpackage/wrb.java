package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class wrb implements gfc {
    public final byte a;
    public final ftb b;

    public wrb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.p1 = ((Float) obj).floatValue();
                ftbVar.z0.invalidate();
                ftbVar.W0();
                return;
            case 1:
                ftbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                ftbVar.W1 = true;
                ftbVar.l1(true);
                ftbVar.V1 = false;
                return;
            default:
                ftbVar.X0((yg1) obj);
                return;
        }
    }
}
