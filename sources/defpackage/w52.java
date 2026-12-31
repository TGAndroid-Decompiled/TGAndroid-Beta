package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class w52 extends ei8 {
    public final ChatAttachAlertPhotoLayout a;

    public w52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, bmf bmfVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.N;
        n52 n52Var2 = chatAttachAlertPhotoLayout.T;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (s12Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < s12Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            ds6 w0 = chatAttachAlertPhotoLayout.w0(i);
            if (w0 != null && !chatAttachAlertPhotoLayout.n0(w0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.D0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(w0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
                        z = true;
                    } else {
                        w0.s = null;
                        z = false;
                    }
                    w0.s = bmfVar;
                    int childCount = n52Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = n52Var2.getChildAt(i3);
                        if ((childAt instanceof id8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                                ((id8) childAt).e(e0, z, false);
                            } else {
                                ((id8) childAt).e(-1, z, false);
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
                        if ((childAt2 instanceof id8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((s12Var.n1 instanceof wu1) && s12Var.a3) {
                                ((id8) childAt2).e(e0, z, false);
                            } else {
                                ((id8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    s12Var.m1(i2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override
    public final boolean O() {
        s12 s12Var = this.a.d;
        if (s12Var != null && s12Var.r1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ds6 w0 = this.a.w0(i);
        if (w0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ds6 w0 = this.a.w0(i);
        if (w0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(w0.C))) {
            return true;
        }
        return false;
    }
}
