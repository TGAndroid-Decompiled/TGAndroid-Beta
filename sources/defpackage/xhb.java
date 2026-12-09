package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xhb implements glc {
    public final byte a;
    public final fib b;

    public xhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                kib kibVar = fibVar.a0;
                kibVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = kibVar.q1;
                hashSet.clear();
                if (kibVar.A1 && kibVar.w1) {
                    kibVar.w1 = false;
                }
                glc glcVar = kibVar.M1;
                if (glcVar != null) {
                    glcVar.a(kibVar.i1);
                }
                rib ribVar = kibVar.N1;
                if (ribVar != null) {
                    ribVar.a(new HashSet(hashSet));
                }
                fibVar.h(true);
                return;
            case 1:
                kib kibVar2 = fibVar.a0;
                int i = kib.T1;
                kibVar2.B0(new iib(5, kibVar2.a, (ArrayList) obj), new vd8(kibVar2, (byte) 1), false);
                return;
            case 2:
                kib kibVar3 = fibVar.a0;
                HashSet hashSet2 = kibVar3.q1;
                hashSet2.add(Integer.valueOf(((leb) obj).a));
                fibVar.h(true);
                rib ribVar2 = kibVar3.N1;
                if (ribVar2 != null) {
                    ribVar2.a(new HashSet(hashSet2));
                    return;
                }
                return;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                fibVar.J = str;
                fibVar.h(false);
                return;
        }
    }
}
