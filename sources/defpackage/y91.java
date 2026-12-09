package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y91 implements RequestDelegate {
    public final byte a;
    public final ta1 b;
    public final de c;
    public final HashSet d;
    public final TLRPC.TL_inputGroupCallInviteMessage e;
    public final boolean f;

    public y91(ta1 ta1Var, de deVar, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, byte b) {
        this.a = b;
        this.b = ta1Var;
        this.c = deVar;
        this.d = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.f = z;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ta1 ta1Var = this.b;
                ta1Var.getClass();
                final de deVar = this.c;
                final HashSet hashSet = this.d;
                final TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = this.e;
                final boolean z = this.f;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                ta1Var.i0(deVar, tLObject, hashSet, tL_inputGroupCallInviteMessage, z, tL_error);
                                return;
                            default:
                                ta1Var.h0(deVar, tLObject, hashSet, tL_inputGroupCallInviteMessage, z, tL_error);
                                return;
                        }
                    }
                });
                return;
            default:
                final ta1 ta1Var2 = this.b;
                final de deVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage2 = this.e;
                final boolean z2 = this.f;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                ta1Var2.i0(deVar2, tLObject, hashSet2, tL_inputGroupCallInviteMessage2, z2, tL_error);
                                return;
                            default:
                                ta1Var2.h0(deVar2, tLObject, hashSet2, tL_inputGroupCallInviteMessage2, z2, tL_error);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
