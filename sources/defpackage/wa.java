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
                zm zmVar = (zm) obj;
                zm zmVar2 = (zm) obj2;
                int i5 = zmVar.b;
                int i6 = zmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = zmVar.c) < (i2 = zmVar2.c)) {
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
                int i7 = (((m90) obj2).e > ((m90) obj).e ? 1 : (((m90) obj2).e == ((m90) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((yf0) obj2).b - ((yf0) obj).b;
            case 6:
                return ((yf0) obj2).b - ((yf0) obj).b;
            case 7:
                return Integer.compare(((gx4) obj2).k, ((gx4) obj).k);
            case 8:
                sj0 sj0Var = (sj0) obj;
                sj0 sj0Var2 = (sj0) obj2;
                int compare = Integer.compare(sj0Var.c, sj0Var2.c);
                if (compare == 0) {
                    return sj0Var.b.compareTo(sj0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((r21) obj2).b, ((r21) obj).b);
            case 11:
                return Long.compare(((z81) obj).c, ((z81) obj2).c);
            case 12:
                int i8 = (((u91) obj2).c > ((u91) obj).c ? 1 : (((u91) obj2).c == ((u91) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((w91) obj2).g, ((w91) obj).g);
            case 14:
                int i9 = (((ea1) obj2).c > ((ea1) obj).c ? 1 : (((ea1) obj2).c == ((ea1) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((lc1) obj2).b, ((lc1) obj).b);
            case 16:
                return Integer.compare(((lc1) obj).c, ((lc1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((zg1) obj2).b, ((zg1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((qh7) obj).i1() - ((qh7) obj2).i1();
            case 21:
                return ((qh7) obj2).i1() - ((qh7) obj).i1();
            case 22:
                return ((qh7) obj2).i1() - ((qh7) obj).i1();
            case 23:
                return ((vo9) obj2).a.getTop() - ((vo9) obj).a.getTop();
            case 24:
                bg2 bg2Var = (bg2) obj;
                bg2 bg2Var2 = (bg2) obj2;
                float f = bg2Var.e;
                float f2 = bg2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = bg2Var.d) > (i4 = bg2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return cn.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int r0 = ok2.r0(tLObject);
                int r02 = ok2.r0(tLObject2);
                if (r0 > r02) {
                    return 1;
                }
                if (r0 < r02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) - qh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int r03 = ok2.r0((TLObject) obj);
                int r04 = ok2.r0((TLObject) obj2);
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
