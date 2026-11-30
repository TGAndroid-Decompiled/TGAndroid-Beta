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
                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                if (view instanceof ba8) {
                    ba8 ba8Var = (ba8) view;
                    if (ba8Var.getPhotoEntry() != null && ba8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ba8Var.c(z, Float.valueOf(250.0f));
                    if (ba8Var.getPhotoEntry() != null && ba8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ba8Var.setHighQuality(z2);
                    if (ba8Var.getPhotoEntry() != null) {
                        j = ba8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.v1.size() <= 1) {
                        z3 = false;
                    }
                    ba8Var.f(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof yy9) {
                    ((yy9) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof yy9) {
                    ((yy9) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
