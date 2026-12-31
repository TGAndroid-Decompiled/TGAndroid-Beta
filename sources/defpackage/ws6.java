package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class ws6 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final long d;
    public final Object e;

    public ws6(cw6 cw6Var, long j, long j2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.b = cw6Var;
        this.c = j;
        this.d = j2;
        this.e = arrayList;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                long j = this.d;
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    cw6.P1(pndVar.messages);
                    if (!pndVar.messages.isEmpty()) {
                        cw6Var.getMessagesController().O0(Long.valueOf(this.c));
                        sq5.T(pndVar.messages);
                        cw6Var.n(pndVar.messages, pndVar.users, pndVar.chats, false, false);
                        cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                        ArrayList<fac> arrayList2 = pndVar.messages;
                        if (!arrayList2.isEmpty()) {
                            cw6Var.getMessagesStorage().a.b(new ag6(cw6Var, arrayList2, j, (byte) 2));
                            return;
                        }
                        return;
                    }
                }
                cw6Var.getMessagesStorage().k2(j, arrayList, false, -1, 0, false, null);
                return;
            case 1:
                cw6 cw6Var2 = (cw6) obj2;
                int[] iArr = (int[]) obj;
                cw6Var2.getClass();
                for (int i2 = 0; i2 < 9; i2++) {
                    if (iArr[i2] < 0) {
                        iArr[i2] = 0;
                    }
                }
                boolean z = tLObject instanceof Vector;
                long j2 = this.c;
                long j3 = this.d;
                if (z) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        uod uodVar = (uod) vector.objects.get(i3);
                        qic qicVar = uodVar.filter;
                        if (qicVar instanceof wic) {
                            i = 0;
                        } else if (qicVar instanceof sic) {
                            i = 1;
                        } else if (qicVar instanceof zic) {
                            i = 2;
                        } else if (qicVar instanceof ajc) {
                            i = 3;
                        } else if (qicVar instanceof uic) {
                            i = 4;
                        } else if (qicVar instanceof tic) {
                            i = 5;
                        } else if (qicVar instanceof xic) {
                            i = 6;
                        } else if (qicVar instanceof bjc) {
                            i = 7;
                        } else if (qicVar instanceof yic) {
                            i = 8;
                        }
                        int i4 = uodVar.count;
                        iArr[i] = i4;
                        long j4 = j2;
                        long j5 = j3;
                        cw6Var2.M1(i, i4, j4, j5);
                        j2 = j4;
                        j3 = j5;
                    }
                }
                pm.h3(new dt6(cw6Var2, j2, j3, iArr, (byte) 2));
                return;
            case 2:
                zxa zxaVar = (zxa) obj2;
                yjf yjfVar = (yjf) obj;
                if (tLObject instanceof g8d) {
                    gg7.w1(zxaVar.a).d4((g8d) tLObject, false);
                }
                pm.h3(new i85(zxaVar, yjfVar, jxbVar, tLObject, this.c, this.d));
                return;
            default:
                pm.h3(new ky4((r5f) obj2, tLObject, (fyb) obj, this.c, this.d, (byte) 1));
                return;
        }
    }

    public ws6(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = j2;
    }
}
