package defpackage;

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class wa implements Comparator {
    public final byte a;

    public wa(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int lambda$initCamera$0;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                return (int) (((hb) obj2).c - ((hb) obj).c);
            case 1:
                return (int) (((hb) obj2).c - ((hb) obj).c);
            case 2:
                zl zlVar = (zl) obj;
                zl zlVar2 = (zl) obj2;
                int i5 = zlVar.b;
                int i6 = zlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = zlVar.c) < (i2 = zlVar2.c)) {
                        return 1;
                    }
                    if (i <= i2) {
                        return 0;
                    }
                }
                return -1;
            case 3:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 4:
                int i7 = (((m80) obj2).e > ((m80) obj).e ? 1 : (((m80) obj2).e == ((m80) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((ye0) obj2).b - ((ye0) obj).b;
            case 6:
                return ((ye0) obj2).b - ((ye0) obj).b;
            case 7:
                return Integer.compare(((ew4) obj2).k, ((ew4) obj).k);
            case 8:
                si0 si0Var = (si0) obj;
                si0 si0Var2 = (si0) obj2;
                int compare = Integer.compare(si0Var.c, si0Var2.c);
                if (compare == 0) {
                    return si0Var.b.compareTo(si0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((t11) obj2).b, ((t11) obj).b);
            case 11:
                return Long.compare(((b81) obj).c, ((b81) obj2).c);
            case 12:
                int i8 = (((w81) obj2).c > ((w81) obj).c ? 1 : (((w81) obj2).c == ((w81) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((y81) obj2).g, ((y81) obj).g);
            case 14:
                int i9 = (((f91) obj2).c > ((f91) obj).c ? 1 : (((f91) obj2).c == ((f91) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ob1) obj2).b, ((ob1) obj).b);
            case 16:
                return Integer.compare(((ob1) obj).c, ((ob1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((cg1) obj2).b, ((cg1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((ug7) obj).f1() - ((ug7) obj2).f1();
            case 21:
                return ((ug7) obj2).f1() - ((ug7) obj).f1();
            case 22:
                return ((ug7) obj2).f1() - ((ug7) obj).f1();
            case 23:
                return ((co9) obj2).a.getTop() - ((co9) obj).a.getTop();
            case 24:
                af2 af2Var = (af2) obj;
                af2 af2Var2 = (af2) obj2;
                float f = af2Var.e;
                float f2 = af2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = af2Var.d) > (i4 = af2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return cm.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int r0 = mj2.r0(tLObject);
                int r02 = mj2.r0(tLObject2);
                if (r0 > r02) {
                    return 1;
                }
                if (r0 < r02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer) - ug7.C1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int r03 = mj2.r0((TLObject) obj);
                int r04 = mj2.r0((TLObject) obj2);
                if (r03 > r04) {
                    return 1;
                }
                if (r03 >= r04) {
                    return 0;
                }
                return -1;
            case 28:
                int i10 = (((TLRPC.TL_contact) obj).user_id > ((TLRPC.TL_contact) obj2).user_id ? 1 : (((TLRPC.TL_contact) obj).user_id == ((TLRPC.TL_contact) obj2).user_id ? 0 : -1));
                if (i10 > 0) {
                    return 1;
                }
                if (i10 >= 0) {
                    return 0;
                }
                return -1;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
