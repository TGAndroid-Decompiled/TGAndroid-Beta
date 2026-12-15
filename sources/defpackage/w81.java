package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w81 extends rl8 {
    public dg9 a;
    public final j91 b;

    public w81(j91 j91Var) {
        this.b = j91Var;
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        tsa tsaVar;
        dg9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.T(childAt) == i && (childAt instanceof tsa)) {
                    tsaVar = (tsa) childAt;
                    break;
                }
                i2++;
            } else {
                tsaVar = null;
                break;
            }
        }
        if (tsaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        tsaVar.getLocationInWindow(iArr);
        yl8 yl8Var = new yl8();
        yl8Var.b = iArr[0];
        yl8Var.c = iArr[1];
        yl8Var.d = this.a;
        ImageReceiver imageReceiver = tsaVar.c;
        yl8Var.a = imageReceiver;
        yl8Var.e = imageReceiver.p();
        yl8Var.k = tsaVar.getScaleX();
        return yl8Var;
    }
}
