package defpackage;

import android.content.Context;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xh7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;
    public final Object h;

    public xh7(mk7 mk7Var, long j, int i, int i2, long j2, boolean z, so1 so1Var) {
        this.b = mk7Var;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = j2;
        this.g = z;
        this.h = so1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj2;
                g8c g8cVar = (g8c) obj;
                long j = this.c;
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                }
                if (tL_error == null) {
                    qcd qcdVar = (qcd) tLObject;
                    int i = qcdVar.offset;
                    long j2 = this.f;
                    if (i > 0) {
                        mk7Var.W(j2, 0, this.d, this.e, this.g, g8cVar, 0L);
                    }
                    mk7Var.b4(qcdVar.pts, -1, qcdVar.pts_count);
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    messagesStorage.a.b(new cm7(messagesStorage, j2, (byte) 4));
                    return;
                }
                return;
            case 1:
                mk7 mk7Var2 = (mk7) obj2;
                so1 so1Var = (so1) obj;
                if (tL_error == null) {
                    qcd qcdVar2 = (qcd) tLObject;
                    mk7Var2.b4(qcdVar2.pts, -1, qcdVar2.pts_count);
                    mk7Var2.getMessagesStorage().a.b(new aj7(mk7Var2, this.c, this.d, this.e, this.f, qcdVar2, this.g, so1Var));
                    return;
                }
                nm.h3(new yv6(so1Var, (byte) 14));
                return;
            default:
                VoIPGroupNotification.lambda$request$1(this.d, this.c, this.f, this.e, this.g, (Context) obj2, (String) obj, tLObject, tL_error);
                return;
        }
    }

    public xh7(mk7 mk7Var, long j, long j2, int i, int i2, boolean z, g8c g8cVar) {
        this.b = mk7Var;
        this.c = j;
        this.f = j2;
        this.d = i;
        this.e = i2;
        this.g = z;
        this.h = g8cVar;
    }

    public xh7(Context context, int i, long j, String str, long j2, int i2, boolean z) {
        this.d = i;
        this.c = j;
        this.f = j2;
        this.e = i2;
        this.g = z;
        this.b = context;
        this.h = str;
    }
}
