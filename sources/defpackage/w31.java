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
public final class w31 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public w31(int i, int i2, vq2 vq2Var, String str, boolean z) {
        this.e = str;
        this.b = i;
        this.d = z;
        this.c = i2;
        this.f = vq2Var;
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
                x31 x31Var = (x31) obj2;
                id9 id9Var = (id9) obj;
                e R = LaunchActivity.R();
                long j = id9Var.g;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i4 = b6f.w0;
                if (i3 == 0) {
                    dqb dqbVar = (dqb) sy6.e0(i4).r.get(id9Var.f);
                    if (dqbVar != null) {
                        e = dqbVar.activate_animation;
                    } else {
                        return;
                    }
                } else {
                    e = cn.e(i4, j);
                }
                if (e != null && R != null) {
                    u41 b0 = u41.b0(R);
                    int i5 = x31Var.a.h;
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
                vc9 vc9Var = (vc9) obj;
                m8 m8Var = yv1Var.p9;
                if (m8Var != null && yv1Var.fragmentView != null && !m8Var.isShowing()) {
                    Activity parentActivity = yv1Var.getParentActivity();
                    Typeface typeface = nm.a;
                    if (parentActivity != null && !parentActivity.isDestroyed() && !parentActivity.isFinishing()) {
                        yv1Var.p9.showAtLocation(yv1Var.E0, 51, i2, i);
                        yv1Var.x8(yv1Var.p9);
                        if (z && vc9Var != null) {
                            vc9Var.p(true);
                        }
                        nm.i3(new qo1(yv1Var, (byte) 22), 420L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final String str = (String) obj2;
                final vq2 vq2Var = (vq2) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.slug = str;
                final int i6 = this.b;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                final int i7 = this.c;
                final boolean z2 = this.d;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        nm.h3(new rda(tLObject, i6, z2, i7, str, vq2Var));
                    }
                });
                return;
            default:
                vfa vfaVar = (vfa) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                vfaVar.getMediaDataController().y0(message.dialog_id);
                vfaVar.getNotificationCenter().k(21, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                vfaVar.getNotificationCenter().k(22, Integer.valueOf(i2), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i), Boolean.valueOf(z));
                vfaVar.c0(i2);
                vfaVar.h0(i2, z);
                return;
        }
    }

    public w31(x31 x31Var, id9 id9Var, boolean z, int i, int i2) {
        this.e = x31Var;
        this.f = id9Var;
        this.d = z;
        this.b = i;
        this.c = i2;
    }

    public w31(yv1 yv1Var, int i, int i2, boolean z, vc9 vc9Var) {
        this.e = yv1Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.f = vc9Var;
    }

    public w31(vfa vfaVar, TLRPC.Message message, int i, int i2, boolean z) {
        this.e = vfaVar;
        this.f = message;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
