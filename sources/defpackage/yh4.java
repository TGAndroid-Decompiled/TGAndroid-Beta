package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class yh4 implements xkc {
    public final byte a;
    public final yi4 b;

    public yh4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                yi4Var.finishFragment();
                return;
            case 1:
            case 3:
                yi4Var.t0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                yi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
