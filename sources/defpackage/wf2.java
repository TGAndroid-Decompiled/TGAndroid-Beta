package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class wf2 implements kfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public wf2(c cVar, String str, rfc rfcVar) {
        this.a = (byte) 18;
        this.b = str;
        this.c = rfcVar;
    }

    private final void b(Object obj, Object obj2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        db5 db5Var = (db5) this.b;
        be2 be2Var = (be2) this.c;
        Boolean bool = (Boolean) obj;
        HashSet hashSet = (HashSet) obj2;
        be2 be2Var2 = db5Var.T2;
        if (be2Var2 != null && (groupCall = be2Var2.b) != null) {
            String str = groupCall.invite_link;
            int size = hashSet.size();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            HashSet hashSet2 = new HashSet();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long longValue = l.longValue();
                db5Var.T2.a(longValue);
                TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                inviteconferencecallparticipant.call = tL_inputGroupCall;
                TLRPC.GroupCall groupCall2 = db5Var.T2.b;
                tL_inputGroupCall.id = groupCall2.id;
                tL_inputGroupCall.access_hash = groupCall2.access_hash;
                ye7 t1 = ye7.t1(db5Var.a);
                inviteconferencecallparticipant.user_id = t1.r1(t1.Y1(l));
                inviteconferencecallparticipant.video = bool.booleanValue();
                ConnectionsManager.getInstance(db5Var.a).sendRequest(inviteconferencecallparticipant, new ys0(db5Var, longValue, hashSet2, atomicInteger, size, be2Var, str));
            }
            db5Var.E0(true);
            if (bool.booleanValue() && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(false) != 1) {
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.setMicMute(false, false, true);
                sharedInstance.switchToSpeaker();
                db5Var.M1(true, true);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r23, java.lang.Object r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.a(java.lang.Object, java.lang.Object):void");
    }

    public wf2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
