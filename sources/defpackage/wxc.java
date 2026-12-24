package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class wxc implements cqc {
    public final byte a;
    public final Object b;

    public wxc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        jmc jmcVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((hyc) obj2).v(true);
                return;
            case 1:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 2:
                ((q1d) ((yja) obj2).e).n(obj);
                return;
            case 3:
                bm.g3(new c5d((x6d) obj2, (TLRPC.UserFull) obj, (byte) 4));
                return;
            case 4:
                b7d b7dVar = (b7d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (b7dVar.a != b) {
                    b7dVar.a = b;
                    b7dVar.Z(b7dVar.getParentActivity());
                    b7dVar.d0();
                    ud6 ud6Var = b7dVar.h;
                    if (b7dVar.s != null) {
                        V = wi6.V(null, null, 2131742563, Integer.valueOf(b));
                    } else {
                        V = wi6.V(null, null, 2131742561, Integer.valueOf(b));
                    }
                    ud6Var.setText(V);
                    return;
                }
                return;
            case 5:
                ubd ubdVar = (ubd) obj2;
                ubdVar.r = ((ArrayList) obj).size();
                za zaVar = ubdVar.a;
                if (zaVar != null && (jmcVar = zaVar.g3) != null && zaVar.H) {
                    jmcVar.O(true);
                    return;
                }
                return;
            default:
                jhd jhdVar = (jhd) obj2;
                if (((s46) obj) == s46.d && ((b2 = jhdVar.s) == 2 || b2 == 3)) {
                    jhdVar.s = (byte) 1;
                }
                jhdVar.h.run();
                return;
        }
    }
}
