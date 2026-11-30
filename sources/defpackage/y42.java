package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y42 implements yt2 {
    public final byte a;

    public y42(byte b) {
        this.a = b;
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        long j;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ib8) {
                    ib8 ib8Var = (ib8) view;
                    if (ib8Var.getPhotoEntry() != null && ib8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ib8Var.c(z, Float.valueOf(250.0f));
                    if (ib8Var.getPhotoEntry() != null && ib8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ib8Var.setHighQuality(z2);
                    if (ib8Var.getPhotoEntry() != null) {
                        j = ib8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.z1.size() <= 1) {
                        z3 = false;
                    }
                    ib8Var.f(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof f0a) {
                    ((f0a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof f0a) {
                    ((f0a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
