package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z8c implements ohc {
    public final byte a;
    public final g9c b;

    public z8c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                String[] strArr = g9cVar.Z1;
                arrayList.add(hdc.D(null));
                qecVar.G = true;
                qecVar.V();
                String str2 = g9cVar.V1;
                if (str2 != null) {
                    M0 = w8c.z0(w8c.E0(str2, null, null));
                } else {
                    M0 = ue6.M0(2131754983, null);
                }
                arrayList.add(a9c.i(3, "", M0, null, null));
                arrayList.add(e9c.i(4, g9cVar.R1, g9cVar.b2, new hnb(g9cVar, qecVar, (byte) 5), new vp8(g9cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(w8c.E0(g9cVar.W1, null, null));
                if (g9cVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = m00.k(new StringBuilder(" ("), strArr[g9cVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(a9c.i(5, "", w8c.z0(sb.toString()), null, new y8c(g9cVar, (byte) 4)));
                arrayList.add(e9c.i(6, g9cVar.T1, false, null, new vp8(g9cVar, (byte) 1), null));
                qecVar.U();
                arrayList.add(hdc.D(null));
                qecVar.V();
                arrayList.add(hdc.c(1, 2131232111, ue6.M0(2131743603, null)));
                qecVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                g9cVar.c2 = -1;
                o51 o51Var = g9cVar.Q1;
                o51Var.setLoading(false);
                if (tL_error != null) {
                    zo8.u(g9cVar.E, g9cVar.H0, tL_error, false);
                    o51Var.setText(ue6.M0(2131747548, null));
                    o51Var.setOnClickListener(new y8c(g9cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    g9cVar.T1 = z77.h0(tL_messages_translateResult.result.get(0), false);
                    g9cVar.S1 = false;
                    g9cVar.a2.O(true);
                    return;
                } else {
                    o51Var.setText(ue6.M0(2131747548, null));
                    o51Var.setOnClickListener(new y8c(g9cVar, (byte) 1));
                    return;
                }
        }
    }
}
