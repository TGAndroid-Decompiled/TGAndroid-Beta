package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z52 implements uu2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public z52(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        v31 v31Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ma8) {
                    ma8 ma8Var = (ma8) view;
                    lq6 photoEntry = ma8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    ma8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                if (view2 instanceof ma8) {
                    ma8 ma8Var2 = (ma8) view2;
                    lq6 photoEntry2 = ma8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    ma8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                r21 r21Var = ((m21) obj2).b.q;
                if (r21Var != null && !z2) {
                    r21Var.b(v31Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
