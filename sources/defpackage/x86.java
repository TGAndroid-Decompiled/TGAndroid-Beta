package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x86 extends LinearLayout {
    public boolean a;
    public final d96 b;

    public x86(d96 d96Var, Context context) {
        super(context);
        this.b = d96Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        d96 d96Var = this.b;
        ArrayList arrayList = d96Var.r1;
        if (d96Var.u1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = cn.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) d96Var.o1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = d96Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, d96Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (d96Var.v1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(d96Var.v1);
                        arrayList.add(size, d96Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
