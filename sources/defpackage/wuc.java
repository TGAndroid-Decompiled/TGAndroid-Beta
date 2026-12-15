package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class wuc implements n4 {
    public final yuc a;

    public wuc(yuc yucVar) {
        this.a = yucVar;
    }

    public final void a() {
        yuc yucVar = this.a;
        if (yucVar.p0 == 17) {
            Intent intent = new Intent(yucVar.b, VoIPService.class);
            intent.putExtra("user_id", yucVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", yucVar.U0);
            intent.putExtra("can_video_call", yucVar.U0);
            intent.putExtra("account", yucVar.a);
            try {
                yucVar.b.startService(intent);
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        } else if (yucVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            yucVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            yucVar.i(new toc(this, (byte) 14));
        }
    }

    public final void b() {
        yuc yucVar = this.a;
        if (yucVar.p0 == 17) {
            yucVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            yucVar.u0.b();
        }
    }
}
