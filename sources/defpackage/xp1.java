package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xp1 implements RequestDelegate {
    public final byte a;
    public final hw1 b;
    public final TLRPC.TL_attachMenuBot c;
    public final TLRPC.User d;

    public xp1(hw1 hw1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = tL_attachMenuBot;
        this.d = user;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.User user = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                am.f3(new bq1(hw1Var, tL_error, tL_attachMenuBot, user));
                return;
            default:
                am.f3(new bq1(hw1Var, tL_attachMenuBot, tL_error, user));
                return;
        }
    }
}
