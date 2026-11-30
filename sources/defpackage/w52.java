package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class w52 extends gg8 {
    public final ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, nic nicVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.r;
        n52 n52Var2 = chatAttachAlertPhotoLayout.F;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var.P3 < 0 || ChatAttachAlertPhotoLayout.z1.size() < s12Var.P3 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.x1;
            uq6 e0 = chatAttachAlertPhotoLayout.e0(i);
            if (e0 != null && !chatAttachAlertPhotoLayout.Z(e0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.z1.size() + 1 <= chatAttachAlertPhotoLayout.j0()) {
                    int Q = chatAttachAlertPhotoLayout.Q(e0, -1);
                    if (Q == -1) {
                        Q = ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
                        z = true;
                    } else {
                        e0.s = null;
                        z = false;
                    }
                    e0.s = nicVar;
                    int childCount = n52Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = n52Var2.getChildAt(i3);
                        if ((childAt instanceof ib8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                                ((ib8) childAt).b(Q, z, false);
                            } else {
                                ((ib8) childAt).b(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = n52Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = n52Var.getChildAt(i4);
                        if ((childAt2 instanceof ib8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                                ((ib8) childAt2).b(Q, z, false);
                            } else {
                                ((ib8) childAt2).b(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    s12Var.G1(i2);
                    return Q;
                }
            }
        }
        return -1;
    }

    @Override
    public final int G() {
        return ChatAttachAlertPhotoLayout.z1.size();
    }

    @Override
    public final boolean O() {
        s12 s12Var = this.a.b;
        if (s12Var != null && s12Var.c2) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        uq6 e0 = this.a.e0(i);
        if (e0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(e0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.A1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.a.z0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.z1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        uq6 e0 = this.a.e0(i);
        if (e0 != null && ChatAttachAlertPhotoLayout.z1.containsKey(Integer.valueOf(e0.C))) {
            return true;
        }
        return false;
    }
}
