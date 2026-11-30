package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class x44 {
    public final ArrayList a = new ArrayList();
    public final ik6 b = new ik6();
    public final ik6 c = new ik6();

    public final void a(TL_ephemeral.EphemeralMessage ephemeralMessage, TLRPC.TL_message tL_message, a77 a77Var) {
        long B0 = a77.B0(tL_message);
        this.a.add(ephemeralMessage);
        ik6 ik6Var = this.b;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) ik6Var.f(B0);
        if (tL_messages_messages == null) {
            tL_messages_messages = new TLRPC.TL_messages_messages();
            ik6Var.k(B0, tL_messages_messages);
        }
        tL_messages_messages.messages.add(tL_message);
        ik6 ik6Var2 = this.c;
        ArrayList arrayList = (ArrayList) ik6Var2.f(B0);
        if (arrayList == null) {
            arrayList = se4.t(ik6Var2, B0);
        }
        arrayList.add(a77Var);
    }
}
