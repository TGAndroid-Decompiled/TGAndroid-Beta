package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y42 implements au2 {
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
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof id8) {
                    id8 id8Var = (id8) view;
                    if (id8Var.getPhotoEntry() != null && id8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    id8Var.g(z, Float.valueOf(250.0f));
                    if (id8Var.getPhotoEntry() != null && id8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    id8Var.setHighQuality(z2);
                    if (id8Var.getPhotoEntry() != null) {
                        j = id8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    id8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                s8d s8dVar = (s8d) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof m0a) {
                    ((m0a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof m0a) {
                    ((m0a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
