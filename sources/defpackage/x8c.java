package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x8c implements lhc {
    public final byte a;
    public final e9c b;

    public x8c(e9c e9cVar, byte b) {
        this.a = b;
        this.b = e9cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        e9c e9cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                String[] strArr = e9cVar.Z1;
                arrayList.add(fdc.D(null));
                oecVar.G = true;
                oecVar.V();
                String str2 = e9cVar.V1;
                if (str2 != null) {
                    M0 = u8c.z0(u8c.E0(str2, null, null));
                } else {
                    M0 = ve6.M0(2131754983, null);
                }
                arrayList.add(y8c.i(3, "", M0, null, null));
                arrayList.add(c9c.i(4, e9cVar.R1, e9cVar.b2, new gnb(e9cVar, oecVar, (byte) 5), new up8(e9cVar, (byte) 1), null));
                StringBuilder sb = new StringBuilder();
                sb.append(u8c.E0(e9cVar.W1, null, null));
                if (e9cVar.X1 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = m00.k(new StringBuilder(" ("), strArr[e9cVar.X1], ")");
                }
                sb.append(str);
                arrayList.add(y8c.i(5, "", u8c.z0(sb.toString()), null, new w8c(e9cVar, (byte) 4)));
                arrayList.add(c9c.i(6, e9cVar.T1, false, null, new up8(e9cVar, (byte) 1), null));
                oecVar.U();
                arrayList.add(fdc.D(null));
                oecVar.V();
                arrayList.add(fdc.c(1, 2131232111, ve6.M0(2131743605, null)));
                oecVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e9cVar.c2 = -1;
                o51 o51Var = e9cVar.Q1;
                o51Var.setLoading(false);
                if (tL_error != null) {
                    yo8.u(e9cVar.E, e9cVar.H0, tL_error, false);
                    o51Var.setText(ve6.M0(2131747550, null));
                    o51Var.setOnClickListener(new w8c(e9cVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    e9cVar.T1 = a87.h0(tL_messages_translateResult.result.get(0), false);
                    e9cVar.S1 = false;
                    e9cVar.a2.O(true);
                    return;
                } else {
                    o51Var.setText(ve6.M0(2131747550, null));
                    o51Var.setOnClickListener(new w8c(e9cVar, (byte) 1));
                    return;
                }
        }
    }
}
