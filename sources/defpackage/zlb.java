package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class zlb extends z91 {
    @Override
    public final void e(int i, Object obj, jhe jheVar) {
        at7.b0(i).a.b(new p89(i, (Integer) obj, (e) jheVar, (byte) 21));
    }

    @Override
    public final void f(int i, Object obj, long j, y91 y91Var) {
        TLMethod<?> tLMethod;
        Integer num = (Integer) obj;
        if (num.intValue() == 1) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.hash = (int) j;
            tLMethod = tLMethod2;
        } else if (num.intValue() == 2) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.hash = (int) j;
            tLMethod = tLMethod3;
        } else if (num.intValue() == 3) {
            ?? tLMethod4 = new TLMethod();
            tLMethod4.hash = (int) j;
            tLMethod = tLMethod4;
        } else {
            ?? tLMethod5 = new TLMethod();
            tLMethod5.hash = (int) j;
            tLMethod = tLMethod5;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new gp7(y91Var, (byte) 2));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        at7.b0(i).a.b(new p89(i, (TLRPC.TL_messages_emojiGroups) obj2, (Integer) obj, (byte) 22));
    }
}
