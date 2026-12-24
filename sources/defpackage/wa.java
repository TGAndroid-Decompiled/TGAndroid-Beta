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
                yl ylVar = (yl) obj;
                yl ylVar2 = (yl) obj2;
                int i5 = ylVar.b;
                int i6 = ylVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = ylVar.c) < (i2 = ylVar2.c)) {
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
                int i7 = (((b80) obj2).e > ((b80) obj).e ? 1 : (((b80) obj2).e == ((b80) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((ne0) obj2).b - ((ne0) obj).b;
            case 6:
                return ((ne0) obj2).b - ((ne0) obj).b;
            case 7:
                return Integer.compare(((is4) obj2).k, ((is4) obj).k);
            case 8:
                gi0 gi0Var = (gi0) obj;
                gi0 gi0Var2 = (gi0) obj2;
                int compare = Integer.compare(gi0Var.c, gi0Var2.c);
                if (compare == 0) {
                    return gi0Var.b.compareTo(gi0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((a11) obj2).b, ((a11) obj).b);
            case 11:
                return Long.compare(((h71) obj).c, ((h71) obj2).c);
            case 12:
                int i8 = (((c81) obj2).c > ((c81) obj).c ? 1 : (((c81) obj2).c == ((c81) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((e81) obj2).g, ((e81) obj).g);
            case 14:
                int i9 = (((l81) obj2).c > ((l81) obj).c ? 1 : (((l81) obj2).c == ((l81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ua1) obj2).b, ((ua1) obj).b);
            case 16:
                return Integer.compare(((ua1) obj).c, ((ua1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((hf1) obj2).b, ((hf1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((fc7) obj).i1() - ((fc7) obj2).i1();
            case 21:
                return ((fc7) obj2).i1() - ((fc7) obj).i1();
            case 22:
                return ((fc7) obj2).i1() - ((fc7) obj).i1();
            case 23:
                return ((cj9) obj2).a.getTop() - ((cj9) obj).a.getTop();
            case 24:
                wd2 wd2Var = (wd2) obj;
                wd2 wd2Var2 = (wd2) obj2;
                float f = wd2Var.e;
                float f2 = wd2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = wd2Var.d) > (i4 = wd2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return bm.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = ji2.k0(tLObject);
                int k02 = ji2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer) - fc7.F1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int k03 = ji2.k0((TLObject) obj);
                int k04 = ji2.k0((TLObject) obj2);
                if (k03 > k04) {
                    return 1;
                }
                if (k03 >= k04) {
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
