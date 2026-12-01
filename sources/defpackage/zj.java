package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.concurrent.Executor;
import org.telegram.messenger.a;
public final class zj extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public zj(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        KeyEvent a;
        switch (this.a) {
            case 0:
                ak akVar = (ak) this.b;
                akVar.c.execute(new yj(akVar, (byte) 2));
                return;
            case 1:
                ((xo) this.b).k();
                return;
            case 2:
                g00 g00Var = (g00) this.b;
                if (!isInitialStickyBroadcast()) {
                    g00Var.n(d00.b(context, intent, (a00) g00Var.w, (AudioDeviceInfo) g00Var.s, g00Var.m()));
                    return;
                }
                return;
            case 3:
                no1 no1Var = new no1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((p42) this.b).K.postDelayed(no1Var, 1000L);
                    return;
                } else {
                    no1Var.run();
                    return;
                }
            case 4:
                ((tr3) this.b).g();
                return;
            case 5:
                if (r11.a) {
                    ae4.b("file system changed");
                }
                kc5 kc5Var = new kc5(this, (byte) 13);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    gl.e3(kc5Var, 1000L);
                    return;
                } else {
                    kc5Var.run();
                    return;
                }
            case 6:
                if (intent.getStringExtra("mode") != null) {
                    str = intent.getStringExtra("mode");
                } else {
                    str = "toggle";
                }
                if (intent.getStringExtra("style") != null) {
                    str2 = intent.getStringExtra("style");
                } else {
                    str2 = "reveal";
                }
                gl.d3(new vv5(this, str, str2, (byte) 10));
                return;
            case 7:
                a.d.post(new ac6(this, (byte) 4));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((tx6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = une.a(intent)) != null) {
                    ((cs6) ((uh4) ((u17) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((cx2) this.b).b).execute(new dc7(this, context, (byte) 28));
                return;
            case 11:
                ((dg3) this.b).c();
                return;
            case 12:
                try {
                    ((IntentSender) this.b).sendIntent(context, 0, null, null, null);
                    return;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
            default:
                if ("org.telegram.utils.pip.ACTION".equals(intent.getAction())) {
                    amb ambVar = (amb) this.b;
                    aj8 aj8Var = ambVar.f;
                    if (aj8Var == null) {
                        aj8Var = ambVar.e;
                    }
                    if (aj8Var != null) {
                        aj8Var.a.D0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
