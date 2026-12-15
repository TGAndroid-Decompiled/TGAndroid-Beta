package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class yuc implements n4 {
    public final avc a;

    public yuc(avc avcVar) {
        this.a = avcVar;
    }

    public final void a() {
        avc avcVar = this.a;
        if (avcVar.p0 == 17) {
            Intent intent = new Intent(avcVar.b, VoIPService.class);
            intent.putExtra("user_id", avcVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", avcVar.U0);
            intent.putExtra("can_video_call", avcVar.U0);
            intent.putExtra("account", avcVar.a);
            try {
                avcVar.b.startService(intent);
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        } else if (avcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            avcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            avcVar.i(new tlc(this, (byte) 15));
        }
    }

    public final void b() {
        avc avcVar = this.a;
        if (avcVar.p0 == 17) {
            avcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            avcVar.u0.b();
        }
    }
}
