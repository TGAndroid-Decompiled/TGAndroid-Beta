package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import java.io.OutputStreamWriter;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
public final class zu2 implements Runnable {
    public final byte a;
    public final String b;

    public zu2(r2d r2dVar, String str) {
        this.a = (byte) 9;
        this.b = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Uri parse = Uri.parse(this.b);
                ContentValues contentValues = new ContentValues();
                contentValues.put("last_time_contacted", Long.valueOf(System.currentTimeMillis()));
                a.b.getContentResolver().update(parse, contentValues, null, null);
                return;
            case 1:
                ab4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    OutputStreamWriter outputStreamWriter = yc4.j().a;
                    outputStreamWriter.write(yc4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    yc4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter2 = yc4.j().a;
                    outputStreamWriter2.write(yc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    yc4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter3 = yc4.j().a;
                    outputStreamWriter3.write(yc4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    yc4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (gl.E1(e3)) {
                        LaunchActivity.F(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (g11.a) {
                    yc4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                m45 m45Var = qqe.b;
                if (m45Var != null && str5.equals(m45Var.d)) {
                    qqe.b.c("STORAGE_CANCELED");
                    qqe.b.e();
                    return;
                }
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                ep7.e().k(261, str6);
                return;
            case 8:
                gl.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public zu2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
