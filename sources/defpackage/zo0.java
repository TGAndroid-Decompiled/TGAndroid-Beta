package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class zo0 implements pic {
    public final byte a;
    public final ip0 b;

    public zo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                ip0Var.V = (xh1) obj;
                return;
            default:
                ol.d3(new w30(ip0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                return;
        }
    }
}
