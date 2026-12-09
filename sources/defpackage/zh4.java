package defpackage;

import org.telegram.tgnet.tl.TL_chatlists;
public final class zh4 implements glc {
    public final byte a;
    public final zi4 b;

    public zh4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                zi4Var.finishFragment();
                return;
            case 1:
            case 3:
                zi4Var.s0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
            case 2:
            default:
                zi4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                return;
        }
    }
}
