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
                xm xmVar = (xm) obj;
                xm xmVar2 = (xm) obj2;
                int i5 = xmVar.b;
                int i6 = xmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = xmVar.c) < (i2 = xmVar2.c)) {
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
                int i7 = (((k90) obj2).e > ((k90) obj).e ? 1 : (((k90) obj2).e == ((k90) obj).e ? 0 : -1));
                if (i7 > 0) {
                    return -1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return 1;
            case 5:
                return ((wf0) obj2).b - ((wf0) obj).b;
            case 6:
                return ((wf0) obj2).b - ((wf0) obj).b;
            case 7:
                return Integer.compare(((cx4) obj2).k, ((cx4) obj).k);
            case 8:
                pj0 pj0Var = (pj0) obj;
                pj0 pj0Var2 = (pj0) obj2;
                int compare = Integer.compare(pj0Var.c, pj0Var2.c);
                if (compare == 0) {
                    return pj0Var.b.compareTo(pj0Var2.b);
                }
                return compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((n21) obj2).b, ((n21) obj).b);
            case 11:
                return Long.compare(((v81) obj).c, ((v81) obj2).c);
            case 12:
                int i8 = (((q91) obj2).c > ((q91) obj).c ? 1 : (((q91) obj2).c == ((q91) obj).c ? 0 : -1));
                if (i8 > 0) {
                    return 1;
                }
                if (i8 >= 0) {
                    return 0;
                }
                return -1;
            case 13:
                return Long.compare(((s91) obj2).g, ((s91) obj).g);
            case 14:
                int i9 = (((aa1) obj2).c > ((aa1) obj).c ? 1 : (((aa1) obj2).c == ((aa1) obj).c ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 15:
                return Integer.compare(((hc1) obj2).b, ((hc1) obj).b);
            case 16:
                return Integer.compare(((hc1) obj).c, ((hc1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((vg1) obj2).b, ((vg1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((vh7) obj).i1() - ((vh7) obj2).i1();
            case 21:
                return ((vh7) obj2).i1() - ((vh7) obj).i1();
            case 22:
                return ((vh7) obj2).i1() - ((vh7) obj).i1();
            case 23:
                return ((pp9) obj2).a.getTop() - ((pp9) obj).a.getTop();
            case 24:
                uf2 uf2Var = (uf2) obj;
                uf2 uf2Var2 = (uf2) obj2;
                float f = uf2Var.e;
                float f2 = uf2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = uf2Var.d) > (i4 = uf2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return an.A(((kcc) obj).version, ((kcc) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int s0 = hk2.s0(tLObject);
                int s02 = hk2.s0(tLObject2);
                if (s0 > s02) {
                    return 1;
                }
                if (s0 < s02) {
                    return -1;
                }
                if (!(tLObject instanceof TLRPC.ChannelParticipant) || !(tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return 0;
                }
                return (int) (vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) - vh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer));
            case 27:
                int s03 = hk2.s0((TLObject) obj);
                int s04 = hk2.s0((TLObject) obj2);
                if (s03 > s04) {
                    return 1;
                }
                if (s03 >= s04) {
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
