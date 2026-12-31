package defpackage;

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
                mm mmVar = (mm) obj;
                mm mmVar2 = (mm) obj2;
                int i5 = mmVar.b;
                int i6 = mmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = mmVar.c) < (i2 = mmVar2.c)) {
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
                int i7 = (((p80) obj2).e > ((p80) obj).e ? 1 : (((p80) obj2).e == ((p80) obj).e ? 0 : -1));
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
                return Integer.compare(((qq4) obj2).k, ((qq4) obj).k);
            case 8:
                qi0 qi0Var = (qi0) obj;
                qi0 qi0Var2 = (qi0) obj2;
                int compare = Integer.compare(qi0Var.c, qi0Var2.c);
                if (compare == 0) {
                    return qi0Var.b.compareTo(qi0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((b11) obj2).b, ((b11) obj).b);
            case 11:
                return Long.compare(((g71) obj).c, ((g71) obj2).c);
            case 12:
                int i8 = (((a81) obj2).c > ((a81) obj).c ? 1 : (((a81) obj2).c == ((a81) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((c81) obj2).g, ((c81) obj).g);
            case 14:
                int i9 = (((k81) obj2).c > ((k81) obj).c ? 1 : (((k81) obj2).c == ((k81) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((ma1) obj2).b, ((ma1) obj).b);
            case 16:
                return Integer.compare(((ma1) obj).c, ((ma1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((ye1) obj2).b, ((ye1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((z77) obj).j1() - ((z77) obj2).j1();
            case 21:
                return ((z77) obj2).j1() - ((z77) obj).j1();
            case 22:
                return ((z77) obj2).j1() - ((z77) obj).j1();
            case 23:
                return ((rc9) obj2).a.getTop() - ((rc9) obj).a.getTop();
            case 24:
                fc2 fc2Var = (fc2) obj;
                fc2 fc2Var2 = (fc2) obj2;
                float f = fc2Var.e;
                float f2 = fc2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = fc2Var.d) > (i4 = fc2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return pm.A(((n4d) obj).version, ((n4d) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int r0 = ig2.r0(tLObject);
                int r02 = ig2.r0(tLObject2);
                if (r0 > r02) {
                    return 1;
                }
                if (r0 < r02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (z77.G1(((TLRPC.ChannelParticipant) tLObject).peer) - z77.G1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int r03 = ig2.r0((TLObject) obj);
                int r04 = ig2.r0((TLObject) obj2);
                if (r03 > r04) {
                    return 1;
                }
                if (r03 >= r04) {
                    return 0;
                }
                return -1;
            case 28:
                int i10 = (((jub) obj).user_id > ((jub) obj2).user_id ? 1 : (((jub) obj).user_id == ((jub) obj2).user_id ? 0 : -1));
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
