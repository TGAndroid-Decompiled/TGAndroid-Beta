package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yoc implements dyc {
    public final byte a;
    public final gpc b;

    public yoc(gpc gpcVar, byte b) {
        this.a = b;
        this.b = gpcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        String str;
        byte b = this.a;
        gpc gpcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                String[] strArr = gpcVar.c2;
                arrayList.add(htc.E(null));
                sucVar.J = true;
                sucVar.V();
                String str2 = gpcVar.Y1;
                if (str2 != null) {
                    M0 = voc.B0(voc.G0(str2, null, null));
                } else {
                    M0 = xo6.M0(2131754983, null);
                }
                arrayList.add(zoc.i(3, "", M0, null, null));
                arrayList.add(epc.i(4, gpcVar.U1, gpcVar.e2, new o2c(gpcVar, sucVar, (byte) 6), new g29(gpcVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(voc.G0(gpcVar.Z1, null, null));
                if (gpcVar.a2 == 1 || strArr == null) {
                    str = "";
                } else {
                    str = y50.k(new StringBuilder(" ("), strArr[gpcVar.a2], ")");
                }
                sb.append(str);
                arrayList.add(zoc.i(5, "", voc.B0(sb.toString()), null, new xoc(gpcVar, (byte) 4)));
                arrayList.add(epc.i(6, gpcVar.W1, false, null, new g29(gpcVar, (byte) 2), null));
                sucVar.U();
                arrayList.add(htc.E(null));
                sucVar.V();
                arrayList.add(htc.c(1, 2131232118, xo6.M0(2131743404, null)));
                sucVar.U();
                return;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                gpcVar.f2 = -1;
                f81 f81Var = gpcVar.T1;
                f81Var.setLoading(false);
                if (tL_error != null) {
                    j19.v(gpcVar.H, gpcVar.K0, tL_error, false);
                    f81Var.setText(xo6.M0(2131747393, null));
                    f81Var.setOnClickListener(new xoc(gpcVar, (byte) 0));
                    return;
                } else if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                    gpcVar.W1 = fi7.i0(tL_messages_translateResult.result.get(0), false);
                    gpcVar.V1 = false;
                    gpcVar.d2.O(true);
                    return;
                } else {
                    f81Var.setText(xo6.M0(2131747393, null));
                    f81Var.setOnClickListener(new xoc(gpcVar, (byte) 1));
                    return;
                }
        }
    }
}
