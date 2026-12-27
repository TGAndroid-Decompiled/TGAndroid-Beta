package defpackage;

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;
public final class wqe implements n4 {
    public final yqe a;

    public wqe(yqe yqeVar) {
        this.a = yqeVar;
    }

    public final void a() {
        yqe yqeVar = this.a;
        if (yqeVar.s0 == 17) {
            Intent intent = new Intent(yqeVar.b, VoIPService.class);
            intent.putExtra("user_id", yqeVar.d.id);
            intent.putExtra("is_outgoing", true);
            intent.putExtra("start_incall_activity", false);
            intent.putExtra("video_call", yqeVar.X0);
            intent.putExtra("can_video_call", yqeVar.X0);
            intent.putExtra("account", yqeVar.a);
            try {
                yqeVar.b.startService(intent);
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        } else if (yqeVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            yqeVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else if (VoIPService.getSharedState() != null) {
            yqeVar.i(new g8e(this, (byte) 29));
        }
    }

    public final void b() {
        yqe yqeVar = this.a;
        if (yqeVar.s0 == 17) {
            yqeVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            yqeVar.x0.b();
        }
    }
}
