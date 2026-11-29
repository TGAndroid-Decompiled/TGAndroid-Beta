package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class xs2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xs2(zv1 zv1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = zv1Var;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((TL_phone.getGroupCallChainBlocks) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                return;
            case 1:
                ye7 ye7Var = (ye7) obj4;
                TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = (TLRPC.TL_messages_setChatAvailableReactions) obj3;
                o92 o92Var = (o92) obj2;
                p92 p92Var = (p92) obj;
                ye7Var.getClass();
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    long j = this.b;
                    TLRPC.ChatFull O0 = ye7Var.O0(j);
                    if (O0 != null) {
                        if (O0 instanceof TLRPC.TL_chatFull) {
                            O0.flags |= 262144;
                        }
                        if (O0 instanceof TLRPC.TL_channelFull) {
                            O0.flags |= 1073741824;
                        }
                        O0.available_reactions = tL_messages_setChatAvailableReactions.available_reactions;
                        ye7Var.getMessagesStorage().P1(O0, false);
                    }
                    hm.c3(new as6(ye7Var, o92Var, j, (byte) 5));
                    return;
                }
                hm.c3(new sa7(p92Var, tL_error, (byte) 9));
                return;
            case 2:
                hm.c3(new qr6(tL_error, (zv1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                hm.c3(new nn1((p9b) obj4, tLObject, this.b, (View) obj3, (n9b) obj2, (ye7) obj, (byte) 5));
                return;
        }
    }

    public xs2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public xs2(ConferenceCall conferenceCall, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
