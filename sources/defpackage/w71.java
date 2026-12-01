package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w71 extends kh8 {
    public tb9 a;
    public final i81 b;

    public w71(i81 i81Var) {
        this.b = i81Var;
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ioa ioaVar;
        tb9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof ioa)) {
                    ioaVar = (ioa) childAt;
                    break;
                }
                i2++;
            } else {
                ioaVar = null;
                break;
            }
        }
        if (ioaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        ioaVar.getLocationInWindow(iArr);
        rh8 rh8Var = new rh8();
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = this.a;
        ImageReceiver imageReceiver = ioaVar.c;
        rh8Var.a = imageReceiver;
        rh8Var.e = imageReceiver.p();
        rh8Var.k = ioaVar.getScaleX();
        return rh8Var;
    }
}
