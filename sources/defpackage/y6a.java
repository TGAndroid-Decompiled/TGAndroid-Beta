package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y6a implements Runnable {
    public final byte a;
    public final r7a b;

    public y6a(r7a r7aVar, byte b) {
        this.a = b;
        this.b = r7aVar;
    }

    @Override
    public final void run() {
        String str;
        Bitmap bitmap;
        byte b = this.a;
        r7a r7aVar = this.b;
        switch (b) {
            case 0:
                r7aVar.e();
                return;
            case 1:
                LaunchActivity launchActivity = r7aVar.a;
                Typeface typeface = cm.a;
                if (Settings.canDrawOverlays(launchActivity) && !v7a.e()) {
                    v7a.f(launchActivity);
                    return;
                }
                return;
            case 2:
                TextView textView = r7aVar.x;
                if (!r7aVar.x0 && !r7aVar.M0) {
                    if (dg2.w(14, r7aVar.d)) {
                        textView.setText(cm.V2(on6.M0(2131747773, null)));
                    } else {
                        TLRPC.Chat chat = r7aVar.d;
                        if (chat != null) {
                            str = chat.title;
                        } else {
                            str = "";
                        }
                        textView.setText(on6.a0(null, null, 2131747772, str));
                    }
                    r7aVar.w.setVisibility(8);
                    textView.setAlpha(0.0f);
                    textView.setVisibility(0);
                    wz8.t(textView.animate(), 1.0f, 150L);
                    return;
                }
                return;
            case 3:
                if (!r7aVar.M0) {
                    cm.g3(r7aVar.Q0, 2000L);
                    if (r7aVar.x0 && !r7aVar.W && !r7aVar.L0 && r7aVar.v0 && fk6.e(512) && (bitmap = r7aVar.n.getBitmap(4, 4)) != null) {
                        int b2 = r7a.b(0, bitmap);
                        int b3 = r7a.b(2, bitmap);
                        bitmap.recycle();
                        int i = r7aVar.C0;
                        int i2 = r7aVar.D0;
                        if (i != b2 || i2 != b3) {
                            if (i == 0) {
                                i = b2 & 16777215;
                            }
                            r7aVar.E0 = i;
                            if (i2 == 0) {
                                i2 = b3 & 16777215;
                            }
                            r7aVar.F0 = i2;
                            r7aVar.G0 = b2;
                            r7aVar.H0 = b3;
                            r7aVar.I0 = SystemClock.uptimeMillis();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                r7aVar.q();
                return;
            case 5:
                r7aVar.dismiss();
                return;
            case 6:
                r7aVar.d0 = false;
                r7aVar.k(!r7aVar.q0, true);
                return;
            case 7:
                if (r7aVar.N.L) {
                    r7aVar.j();
                    return;
                } else {
                    r7aVar.k(false, true);
                    return;
                }
            default:
                r7a r7aVar2 = r7a.T0;
                r7aVar.u();
                return;
        }
    }
}
