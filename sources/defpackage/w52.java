package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class w52 extends ye8 {
    public final ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, fhc fhcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        o52 o52Var = chatAttachAlertPhotoLayout.r;
        o52 o52Var2 = chatAttachAlertPhotoLayout.F;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var.P3 < 0 || ChatAttachAlertPhotoLayout.v1.size() < s12Var.P3 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.t1;
            rp6 c0 = chatAttachAlertPhotoLayout.c0(i);
            if (c0 != null && !chatAttachAlertPhotoLayout.X(c0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.v1.size() + 1 <= chatAttachAlertPhotoLayout.h0()) {
                    int Q = chatAttachAlertPhotoLayout.Q(c0, -1);
                    if (Q == -1) {
                        Q = ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(c0.C));
                        z = true;
                    } else {
                        c0.s = null;
                        z = false;
                    }
                    c0.s = fhcVar;
                    int childCount = o52Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = o52Var2.getChildAt(i3);
                        if ((childAt instanceof ba8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                                ((ba8) childAt).b(Q, z, false);
                            } else {
                                ((ba8) childAt).b(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = o52Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = o52Var.getChildAt(i4);
                        if ((childAt2 instanceof ba8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                                ((ba8) childAt2).b(Q, z, false);
                            } else {
                                ((ba8) childAt2).b(-1, z, false);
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
        return ChatAttachAlertPhotoLayout.v1.size();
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
        boolean z = ChatAttachAlertPhotoLayout.t1;
        rp6 c0 = this.a.c0(i);
        if (c0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.w1.indexOf(Integer.valueOf(c0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.w1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        this.a.y0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.v1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        rp6 c0 = this.a.c0(i);
        if (c0 != null && ChatAttachAlertPhotoLayout.v1.containsKey(Integer.valueOf(c0.C))) {
            return true;
        }
        return false;
    }
}
