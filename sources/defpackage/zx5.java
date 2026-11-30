package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zx5 extends LinearLayout {
    public boolean a;
    public final fy5 b;

    public zx5(fy5 fy5Var, Context context) {
        super(context);
        this.b = fy5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        fy5 fy5Var = this.b;
        ArrayList arrayList = fy5Var.s1;
        if (fy5Var.v1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = hl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fy5Var.p1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = fy5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, fy5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (fy5Var.w1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(fy5Var.w1);
                        arrayList.add(size, fy5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
