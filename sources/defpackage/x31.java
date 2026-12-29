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
public final class x31 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public x31(int i, int i2, wq2 wq2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = wq2Var;
    }

    @Override
    public final void run() {
        TLRPC.Document e;
        mu muVar;
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                y31 y31Var = (y31) obj2;
                af9 af9Var = (af9) obj;
                e R = LaunchActivity.R();
                long j = af9Var.g;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i4 = t9f.w0;
                if (i3 == 0) {
                    lsb lsbVar = (lsb) zz6.e0(i4).r.get(af9Var.f);
                    if (lsbVar != null) {
                        e = lsbVar.activate_animation;
                    } else {
                        return;
                    }
                } else {
                    e = cn.e(i4, j);
                }
                if (e != null && R != null) {
                    v41 b0 = v41.b0(R);
                    int i5 = y31Var.a.h;
                    if (z) {
                        muVar = new mu(i2, i, R, (byte) 1);
                    } else {
                        muVar = null;
                    }
                    b0.y(i5, e, muVar).k(true);
                    return;
                }
                return;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                ne9 ne9Var = (ne9) obj;
                m8 m8Var = yv1Var.p9;
                if (m8Var != null && yv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    Typeface typeface = nm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        yv1Var.p9.showAtLocation(yv1Var.E0, 51, i2, i);
                        yv1Var.x8(yv1Var.p9);
                        if (z && ne9Var != null) {
                            ne9Var.p(true);
                        }
                        nm.i3(new so1(yv1Var, (byte) 17), 420L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final String str = (String) obj2;
                final wq2 wq2Var = (wq2) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.slug = str;
                final int i6 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                final int i7 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new kfa(tLObject, i6, z2, i7, str, wq2Var));
                    }
                });
                return;
            default:
                oha ohaVar = (oha) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                ohaVar.getMediaDataController().y0(message.dialog_id);
                ohaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ohaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                ohaVar.c0(i2);
                ohaVar.h0(i2, z);
                return;
        }
    }

    public x31(y31 y31Var, af9 af9Var, boolean z, int i, int i2) {
        this.e = y31Var;
        this.f = af9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public x31(yv1 yv1Var, int i, int i2, boolean z, ne9 ne9Var) {
        this.e = yv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = ne9Var;
    }

    public x31(oha ohaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = ohaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
