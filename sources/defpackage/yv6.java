package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class yv6 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final long c;
    public final long d;
    public final Object e;

    public yv6(sy6 sy6Var, long j, long j2, ArrayList arrayList) {
        this.a = (byte) 1;
        this.b = sy6Var;
        this.c = j;
        this.d = j2;
        this.e = arrayList;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        long j2;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sy6 sy6Var = (sy6) obj2;
                int[] iArr = (int[]) obj;
                sy6Var.getClass();
                for (int i3 = 0; i3 < 9; i3++) {
                    if (iArr[i3] < 0) {
                        iArr[i3] = 0;
                    }
                }
                boolean z = tLObject instanceof Vector;
                long j3 = this.c;
                long j4 = this.d;
                if (z) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    int i4 = 0;
                    while (i4 < size) {
                        rdd rddVar = (rdd) vector.objects.get(i4);
                        agc agcVar = rddVar.filter;
                        if (agcVar instanceof ggc) {
                            i2 = 0;
                        } else if (agcVar instanceof cgc) {
                            i2 = 1;
                        } else {
                            if (agcVar instanceof jgc) {
                                i = 2;
                            } else if (agcVar instanceof kgc) {
                                i = 3;
                            } else if (agcVar instanceof egc) {
                                i = 4;
                            } else if (agcVar instanceof dgc) {
                                i = 5;
                            } else if (agcVar instanceof hgc) {
                                i = 6;
                            } else if (agcVar instanceof lgc) {
                                i = 7;
                            } else if (agcVar instanceof igc) {
                                i = 8;
                            } else {
                                j = j3;
                                j2 = j4;
                                i4++;
                                j3 = j;
                                j4 = j2;
                            }
                            i2 = i;
                        }
                        int i5 = rddVar.count;
                        iArr[i2] = i5;
                        long j5 = j3;
                        long j6 = j4;
                        sy6Var.M1(i2, i5, j5, j6);
                        j = j5;
                        j2 = j6;
                        i4++;
                        j3 = j;
                        j4 = j2;
                    }
                }
                nm.h3(new xv6(sy6Var, j3, j4, iArr, (byte) 2));
                return;
            case 1:
                sy6 sy6Var2 = (sy6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                long j7 = this.d;
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    sy6.P1(pcdVar.messages);
                    if (!pcdVar.messages.isEmpty()) {
                        sy6Var2.getMessagesController().O0(Long.valueOf(this.c));
                        xt5.T(pcdVar.messages);
                        sy6Var2.n(pcdVar.messages, pcdVar.users, pcdVar.chats, false, false);
                        sy6Var2.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList2 = pcdVar.messages;
                        if (!arrayList2.isEmpty()) {
                            sy6Var2.getMessagesStorage().a.b(new ti6(sy6Var2, arrayList2, j7, (byte) 2));
                            return;
                        }
                        return;
                    }
                }
                sy6Var2.getMessagesStorage().j2(j7, arrayList, false, -1, 0, false, null);
                return;
            case 2:
                c3b c3bVar = (c3b) obj2;
                d8f d8fVar = (d8f) obj;
                if (tLObject instanceof ezc) {
                    gj7.w1(c3bVar.a).f4((ezc) tLObject, false);
                }
                nm.h3(new ab5(c3bVar, d8fVar, tL_error, tLObject, this.c, this.d));
                return;
            default:
                nm.h3(new z05((tte) obj2, tLObject, (TLRPC.TL_forumTopic) obj, this.c, this.d, (byte) 1));
                return;
        }
    }

    public yv6(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = j2;
    }
}
