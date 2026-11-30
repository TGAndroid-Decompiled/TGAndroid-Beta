package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ww5 extends LinearLayout {
    public boolean a;
    public final cx5 b;

    public ww5(cx5 cx5Var, Context context) {
        super(context);
        this.b = cx5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        cx5 cx5Var = this.b;
        ArrayList arrayList = cx5Var.s1;
        if (cx5Var.v1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = gl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cx5Var.p1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = cx5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, cx5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (cx5Var.w1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(cx5Var.w1);
                        arrayList.add(size, cx5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
