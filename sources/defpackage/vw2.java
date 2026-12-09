package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vw2 implements RequestDelegate {
    public final byte a;
    public final sx2 b;

    public vw2(sx2 sx2Var, byte b) {
        this.a = b;
        this.b = sx2Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sx2 sx2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sx2 sx2Var2 = sx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    sx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    sx2Var2.H = (byte) 2;
                                } else {
                                    sx2Var2.H = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    sx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    sx2Var2.G = (byte) 2;
                                } else {
                                    sx2Var2.G = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        bm.f3(new ug2(sx2Var, tL_help_inviteText, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sx2 sx2Var2 = sx2Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    sx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    sx2Var2.H = (byte) 2;
                                } else {
                                    sx2Var2.H = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                            default:
                                if (tL_error2 == null) {
                                    sx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    sx2Var2.G = (byte) 2;
                                } else {
                                    sx2Var2.G = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
