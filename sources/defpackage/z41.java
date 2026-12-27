package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z41 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public z41(int i, int i2, kt2 kt2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = kt2Var;
    }

    @Override
    public final void run() {
        TLRPC.Document e;
        av avVar;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                a51 a51Var = (a51) obj2;
                jm9 jm9Var = (jm9) obj;
                e R = LaunchActivity.R();
                long j = jm9Var.g;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i4 = mfe.w0;
                if (i3 == 0) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i4).r.get(jm9Var.f);
                    if (tL_availableReaction != null) {
                        e = tL_availableReaction.activate_animation;
                    } else {
                        return;
                    }
                } else {
                    e = pn.e(i4, j);
                }
                if (e != null && R != null) {
                    x51 b0 = x51.b0(R);
                    int i5 = a51Var.a.h;
                    if (z) {
                        avVar = new av(i2, i, R, (byte) 1);
                    } else {
                        avVar = null;
                    }
                    b0.y(i5, e, avVar).k(true);
                    return;
                }
                return;
            case 1:
                rx1 rx1Var = (rx1) obj2;
                vl9 vl9Var = (vl9) obj;
                o8 o8Var = rx1Var.p9;
                if (o8Var != null && rx1Var.fragmentView != null && !o8Var.isShowing()) {
                    Activity parentActivity = rx1Var.getParentActivity();
                    Typeface typeface = an.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        rx1Var.p9.showAtLocation(rx1Var.E0, 51, i2, i);
                        rx1Var.x8(rx1Var.p9);
                        if (z && vl9Var != null) {
                            vl9Var.p(true);
                        }
                        an.i3(new bq1(rx1Var, (byte) 23), 420L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final String str = (String) obj2;
                final kt2 kt2Var = (kt2) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.slug = str;
                final int i6 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                final int i7 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        an.h3(new sna(tLObject, i6, z2, i7, str, kt2Var));
                    }
                });
                return;
            default:
                wpa wpaVar = (wpa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                wpaVar.getMediaDataController().y0(message.dialog_id);
                wpaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                wpaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                wpaVar.c0(i2);
                wpaVar.h0(i2, z);
                return;
        }
    }

    public z41(a51 a51Var, jm9 jm9Var, boolean z, int i, int i2) {
        this.e = a51Var;
        this.f = jm9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public z41(rx1 rx1Var, int i, int i2, boolean z, vl9 vl9Var) {
        this.e = rx1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = vl9Var;
    }

    public z41(wpa wpaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = wpaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
