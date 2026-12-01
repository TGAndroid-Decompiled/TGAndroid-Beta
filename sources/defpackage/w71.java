package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w71 extends hh8 {
    public qb9 a;
    public final i81 b;

    public w71(i81 i81Var) {
        this.b = i81Var;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        foa foaVar;
        qb9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof foa)) {
                    foaVar = (foa) childAt;
                    break;
                }
                i2++;
            } else {
                foaVar = null;
                break;
            }
        }
        if (foaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        foaVar.getLocationInWindow(iArr);
        oh8 oh8Var = new oh8();
        oh8Var.b = iArr[0];
        oh8Var.c = iArr[1];
        oh8Var.d = this.a;
        ImageReceiver imageReceiver = foaVar.c;
        oh8Var.a = imageReceiver;
        oh8Var.e = imageReceiver.p();
        oh8Var.k = foaVar.getScaleX();
        return oh8Var;
    }
}
