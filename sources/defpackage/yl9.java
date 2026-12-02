package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class yl9 implements q22 {
    public final w22 a;
    public final hm9 b;

    public yl9(hm9 hm9Var, w22 w22Var) {
        this.b = hm9Var;
        this.a = w22Var;
    }

    @Override
    public final void n(p1 p1Var) {
        es7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        hm9 hm9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            yn9 yn9Var = hm9Var.Q;
            jl0 jl0Var = yn9Var.j4;
            yn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ls6) {
                    yn9 yn9Var2 = hm9Var.Q;
                    if (jl0Var != null) {
                        yn9Var2.W1(jl0Var, (ls6) obj);
                    } else {
                        yn9Var2.h2((ls6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        hm9Var.Q.j4 = null;
        w22Var.W(true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
