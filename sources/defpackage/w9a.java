package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class w9a implements w7f {
    public final byte a;
    public final z9a b;

    public w9a(z9a z9aVar, byte b) {
        this.a = b;
        this.b = z9aVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                z9a z9aVar = this.b;
                bj7 bj7Var = z9aVar.Y1;
                o4fVar.J = true;
                int M = nm.M(64.0f);
                arrayList.add(d3f.F(nm.M(64.0f)));
                if (z9aVar.T1 || z9aVar.b2) {
                    M += z9aVar.U0(true, arrayList, ki6.M0(2131753859, null), z9aVar.V1, false, false, -1);
                }
                if (!z9aVar.T1) {
                    if (TextUtils.isEmpty(z9aVar.k2) && !z9aVar.b2) {
                        o4fVar.V();
                        d3f c = d3f.c(1, 2131232041, ki6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        o4fVar.U();
                        M += nm.M(50.0f);
                    }
                    if (!z9aVar.b2 && bj7Var != null) {
                        M += z9aVar.U0(true, arrayList, ki6.M0(2131753858, null), bj7Var.c, bj7Var.f, !bj7Var.e, 2);
                    }
                    String M0 = ki6.M0(2131753861, null);
                    ArrayList arrayList2 = z9aVar.W1;
                    if (!z9aVar.o2 && !z9aVar.n2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int U0 = M + z9aVar.U0(false, arrayList, M0, arrayList2, z, z9aVar.m2, 3);
                    String M02 = ki6.M0(2131753860, null);
                    ArrayList arrayList3 = z9aVar.X1;
                    if (!z9aVar.v2 && !z9aVar.u2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    M = U0 + z9aVar.U0(false, arrayList, M02, arrayList3, z2, z9aVar.t2, 4);
                }
                int size = arrayList.size();
                if (!z9aVar.T1 && TextUtils.isEmpty(z9aVar.k2) && !z9aVar.b2) {
                    i = 2;
                } else {
                    i = 1;
                }
                if (size <= i) {
                    if (TextUtils.isEmpty(z9aVar.k2)) {
                        arrayList.add(d32.i(ki6.M0(2131747813, null), ki6.M0(2131747812, null)));
                    } else {
                        String M03 = ki6.M0(2131747812, null);
                        if (z9aVar.k2.length() >= 3) {
                            i2 = 2131747810;
                        } else {
                            i2 = 2131747811;
                        }
                        arrayList.add(d32.i(nm.X2(ki6.a0(null, null, i2, z9aVar.k2)), M03));
                    }
                }
                arrayList.add(d3f.E(null));
                arrayList.add(d3f.F(Math.max(0, nm.M(24.0f) + (((nm.q.y - (nm.M(12.0f) + M)) - nm.m) - a.getCurrentActionBarHeight()))));
                return;
            default:
                kad kadVar = (kad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z9a z9aVar2 = this.b;
                ArrayList arrayList4 = z9aVar2.X1;
                z9aVar2.u2 = false;
                z9aVar2.v2 = false;
                if (kadVar != null) {
                    gj7.w1(z9aVar2.a).q4(kadVar.users, false);
                    ArrayList<frb> arrayList5 = kadVar.results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        frb frbVar = arrayList5.get(i3);
                        i3++;
                        frb frbVar2 = frbVar;
                        if (frbVar2 instanceof grb) {
                            grb grbVar = (grb) frbVar2;
                            if (grbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i4 = z9aVar2.B2;
                                z9aVar2.B2 = i4 - 1;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(z9aVar2.a).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = grbVar.document;
                                tL_message.flags |= 768;
                                arrayList4.add(new xa7(z9aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    z9aVar2.s2 = kadVar.next_offset;
                    if (!arrayList4.isEmpty() && !TextUtils.isEmpty(z9aVar2.s2)) {
                        z3 = true;
                    }
                    z9aVar2.t2 = z3;
                    z9aVar2.i2.O(true);
                    return;
                }
                z9aVar2.i2.O(true);
                return;
        }
    }
}
