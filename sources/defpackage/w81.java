package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w81 extends ul8 {
    public gg9 a;
    public final j91 b;

    public w81(j91 j91Var) {
        this.b = j91Var;
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wsa wsaVar;
        gg9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.T(childAt) == i && (childAt instanceof wsa)) {
                    wsaVar = (wsa) childAt;
                    break;
                }
                i2++;
            } else {
                wsaVar = null;
                break;
            }
        }
        if (wsaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        wsaVar.getLocationInWindow(iArr);
        bm8 bm8Var = new bm8();
        bm8Var.b = iArr[0];
        bm8Var.c = iArr[1];
        bm8Var.d = this.a;
        ImageReceiver imageReceiver = wsaVar.c;
        bm8Var.a = imageReceiver;
        bm8Var.e = imageReceiver.p();
        bm8Var.k = wsaVar.getScaleX();
        return bm8Var;
    }
}
