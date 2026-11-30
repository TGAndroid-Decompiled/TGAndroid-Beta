package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class xi9 implements q12 {
    public final s12 a;
    public final gj9 b;

    public xi9(gj9 gj9Var, s12 s12Var) {
        this.b = gj9Var;
        this.a = s12Var;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        ep7.f(this.b.getCurrentAccount()).d(vq0Var);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        gj9 gj9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            xk9 xk9Var = gj9Var.Q;
            mk0 mk0Var = xk9Var.j4;
            xk9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof rp6) {
                    xk9 xk9Var2 = gj9Var.Q;
                    if (mk0Var != null) {
                        xk9Var2.S1(mk0Var, (rp6) obj);
                    } else {
                        xk9Var2.d2((rp6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        gj9Var.Q.j4 = null;
        s12Var.a(true);
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
