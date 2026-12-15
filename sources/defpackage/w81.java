package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w81 extends ol8 {
    public ag9 a;
    public final j91 b;

    public w81(j91 j91Var) {
        this.b = j91Var;
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qsa qsaVar;
        ag9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.T(childAt) == i && (childAt instanceof qsa)) {
                    qsaVar = (qsa) childAt;
                    break;
                }
                i2++;
            } else {
                qsaVar = null;
                break;
            }
        }
        if (qsaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        qsaVar.getLocationInWindow(iArr);
        vl8 vl8Var = new vl8();
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = this.a;
        ImageReceiver imageReceiver = qsaVar.c;
        vl8Var.a = imageReceiver;
        vl8Var.e = imageReceiver.p();
        vl8Var.k = qsaVar.getScaleX();
        return vl8Var;
    }
}
