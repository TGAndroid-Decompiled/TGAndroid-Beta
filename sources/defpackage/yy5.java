package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yy5 extends LinearLayout {
    public boolean a;
    public final ez5 b;

    public yy5(ez5 ez5Var, Context context) {
        super(context);
        this.b = ez5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        ez5 ez5Var = this.b;
        ArrayList arrayList = ez5Var.o1;
        if (ez5Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = gl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ez5Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = ez5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, ez5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (ez5Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(ez5Var.s1);
                        arrayList.add(size, ez5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
