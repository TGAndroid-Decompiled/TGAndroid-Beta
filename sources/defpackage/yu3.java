package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_resolveStarGiftOffer;
import org.telegram.ui.ActionBar.e;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
public final class yu3 implements NativeLifecycleLock.NativePointerCallable, vd, NativeLifecycleLock.NativeCallable {
    public final int a;
    public final int b;
    public final Object c;

    public yu3(int i, int i2, Object obj) {
        this.c = obj;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final Object call() {
        Boolean lambda$startRtcEventLog$39;
        lambda$startRtcEventLog$39 = ((PeerConnection) this.c).lambda$startRtcEventLog$39(this.a, this.b);
        return lambda$startRtcEventLog$39;
    }

    @Override
    public final void u(de deVar, int i) {
        r11 h = deVar.h(-1, true, true);
        h.d();
        TLMethod_payments_resolveStarGiftOffer tLMethod_payments_resolveStarGiftOffer = new TLMethod_payments_resolveStarGiftOffer();
        tLMethod_payments_resolveStarGiftOffer.offer_msg_id = this.a;
        int i2 = this.b;
        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_payments_resolveStarGiftOffer, new f(i2, (e) this.c, h, deVar));
    }

    public yu3(int i, int i2, e eVar) {
        this.a = i;
        this.b = i2;
        this.c = eVar;
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$insertDtmf$1;
        lambda$insertDtmf$1 = DtmfSender.lambda$insertDtmf$1((String) this.c, this.a, this.b, j);
        return lambda$insertDtmf$1;
    }
}
