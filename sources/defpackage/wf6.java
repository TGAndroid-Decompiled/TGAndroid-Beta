package defpackage;

import android.graphics.Typeface;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class wf6 implements Comparator {
    public final byte a;

    public wf6(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        switch (this.a) {
            case 0:
            case 2:
                return ((ng6) obj2).c - ((ng6) obj).c;
            case 1:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
            case 3:
                return ((Integer) ((Pair) obj).first).intValue() - ((Integer) ((Pair) obj2).first).intValue();
            case 4:
                TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) obj;
                TLRPC.MessageEntity messageEntity2 = (TLRPC.MessageEntity) obj2;
                int i7 = messageEntity.offset;
                int i8 = messageEntity2.offset;
                if (i7 != i8) {
                    return Integer.compare(i7, i8);
                }
                return Integer.compare(messageEntity2.length, messageEntity.length);
            case 5:
                return Integer.compare(((TLRPC.MessageEntity) obj).offset, ((TLRPC.MessageEntity) obj2).offset);
            case 6:
                int i9 = (t9f.h(((Integer) obj).intValue()).c0 > t9f.h(((Integer) obj2).intValue()).c0 ? 1 : (t9f.h(((Integer) obj).intValue()).c0 == t9f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 7:
                wo5 wo5Var = (wo5) obj;
                wo5 wo5Var2 = (wo5) obj2;
                int compare2 = Integer.compare(wo5Var.b, wo5Var2.b);
                if (compare2 == 0) {
                    return Integer.compare(wo5Var2.d, wo5Var.d);
                }
                return compare2;
            case 8:
                dc7 dc7Var = (dc7) obj;
                dc7 dc7Var2 = (dc7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = dc7Var.j1();
                int j12 = dc7Var2.j1();
                long j = dc7Var.k.grouped_id;
                long j2 = dc7Var2.k.grouped_id;
                if (j1 < 0 && j12 < 0) {
                    if (j != 0 && j == j2) {
                        compare = Integer.compare(j1, j12);
                    } else {
                        return Integer.compare(j12, j1);
                    }
                } else if (j != 0 && j == j2) {
                    compare = Integer.compare(j12, j1);
                } else {
                    return Integer.compare(j1, j12);
                }
                return -compare;
            case 9:
                int i10 = ((TLRPC.MessageEntity) obj).offset;
                int i11 = ((TLRPC.MessageEntity) obj2).offset;
                if (i10 > i11) {
                    return 1;
                }
                if (i10 >= i11) {
                    return 0;
                }
                return -1;
            case 10:
                double d = ((mvc) obj).rating;
                double d2 = ((mvc) obj2).rating;
                if (d > d2) {
                    return -1;
                }
                if (d >= d2) {
                    return 0;
                }
                return 1;
            case 11:
                double d3 = ((mvc) obj).rating;
                double d4 = ((mvc) obj2).rating;
                if (d3 > d4) {
                    return -1;
                }
                if (d3 >= d4) {
                    return 0;
                }
                return 1;
            case 12:
                double d5 = ((mvc) obj).rating;
                double d6 = ((mvc) obj2).rating;
                if (d5 > d6) {
                    return -1;
                }
                if (d5 >= d6) {
                    return 0;
                }
                return 1;
            case 13:
                int i12 = ((TLRPC.MessageEntity) obj).offset;
                int i13 = ((TLRPC.MessageEntity) obj2).offset;
                if (i12 > i13) {
                    return 1;
                }
                if (i12 >= i13) {
                    return 0;
                }
                return -1;
            case 14:
                return Integer.compare(((TLRPC.MessageEntity) obj).offset, ((TLRPC.MessageEntity) obj2).offset);
            case 15:
                return Double.compare(((mvc) obj2).rating, ((mvc) obj).rating);
            case 16:
                int i14 = ((TLRPC.MessageEntity) obj).offset;
                int i15 = ((TLRPC.MessageEntity) obj2).offset;
                if (i14 > i15) {
                    return 1;
                }
                if (i14 >= i15) {
                    return 0;
                }
                return -1;
            case 17:
                return ((String) obj2).length() - ((String) obj).length();
            case 18:
                return ((ub7) obj).a - ((ub7) obj2).a;
            case 19:
                return nm.A(((y1d) obj).pts, ((y1d) obj2).pts);
            case 20:
                rvc rvcVar = (rvc) obj;
                rvc rvcVar2 = (rvc) obj2;
                int Z1 = mk7.Z1(rvcVar);
                int Z12 = mk7.Z1(rvcVar2);
                if (Z1 != Z12) {
                    return nm.A(Z1, Z12);
                }
                if (Z1 == 0) {
                    return nm.A(mk7.X1(rvcVar), mk7.X1(rvcVar2));
                }
                if (Z1 == 1) {
                    if (rvcVar instanceof xyc) {
                        i = ((xyc) rvcVar).qts;
                    } else {
                        i = 0;
                    }
                    if (rvcVar2 instanceof xyc) {
                        i6 = ((xyc) rvcVar2).qts;
                    }
                    return nm.A(i, i6);
                } else if (Z1 != 2) {
                    return 0;
                } else {
                    int i16 = (mk7.W1(rvcVar) > mk7.W1(rvcVar2) ? 1 : (mk7.W1(rvcVar) == mk7.W1(rvcVar2) ? 0 : -1));
                    if (i16 == 0) {
                        return nm.A(mk7.X1(rvcVar), mk7.X1(rvcVar2));
                    }
                    Typeface typeface = nm.a;
                    if (i16 == 0) {
                        return 0;
                    }
                    if (i16 <= 0) {
                        return -1;
                    }
                    return 1;
                }
            case 21:
                return ((dc7) obj2).j1() - ((dc7) obj).j1();
            case 22:
                dc7 dc7Var3 = (dc7) obj;
                dc7 dc7Var4 = (dc7) obj2;
                if (dc7Var3.k.date == dc7Var4.k.date && dc7Var3.j1() >= 0 && dc7Var4.j1() >= 0) {
                    i2 = dc7Var4.j1();
                    i3 = dc7Var3.j1();
                } else {
                    i2 = dc7Var4.k.date;
                    i3 = dc7Var3.k.date;
                }
                return i2 - i3;
            case 23:
                return ((dc7) obj2).j1() - ((dc7) obj).j1();
            case 24:
                uoc uocVar = (uoc) obj;
                uoc uocVar2 = (uoc) obj2;
                int i17 = uocVar.count;
                int i18 = uocVar2.count;
                if (i17 == i18) {
                    return Long.compare(mk7.T1(uocVar2.reaction) ^ Long.MIN_VALUE, mk7.T1(uocVar.reaction) ^ Long.MIN_VALUE);
                }
                return i18 - i17;
            case 25:
                uoc uocVar3 = (uoc) obj;
                uoc uocVar4 = (uoc) obj2;
                int i19 = uocVar3.count;
                int i20 = uocVar4.count;
                if (i19 == i20) {
                    return Long.compare(mk7.T1(uocVar4.reaction) ^ Long.MIN_VALUE, mk7.T1(uocVar3.reaction) ^ Long.MIN_VALUE);
                }
                return i20 - i19;
            case 26:
                int i21 = ((sj7) obj).f;
                int i22 = ((sj7) obj2).f;
                if (i21 > i22) {
                    return 1;
                }
                if (i21 >= i22) {
                    return 0;
                }
                return -1;
            case 27:
                y1d y1dVar = (y1d) obj;
                y1d y1dVar2 = (y1d) obj2;
                if (y1dVar instanceof e2d) {
                    i4 = y1dVar.seq_start;
                } else {
                    i4 = y1dVar.seq;
                }
                if (y1dVar2 instanceof e2d) {
                    i5 = y1dVar2.seq_start;
                } else {
                    i5 = y1dVar2.seq;
                }
                return nm.A(i4, i5);
            case 28:
                return nm.A(((y1d) obj).pts, ((y1d) obj2).pts);
            default:
                return nm.A(((y1d) obj).pts, ((y1d) obj2).pts);
        }
    }

    public wf6(ax7 ax7Var, byte b) {
        this.a = b;
    }
}
