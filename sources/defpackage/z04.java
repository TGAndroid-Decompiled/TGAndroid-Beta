package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class z04 extends zf9 {
    public final j14 c;

    public z04(j14 j14Var) {
        this.c = j14Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        if (j14Var.y1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = v04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (v04Var.c.length > 1) {
                size = Math.min(j14Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    @Override
    public final int b() {
        ?? r1;
        int i;
        int min;
        ArrayList arrayList;
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        if (!wkc.h(j14Var.a).p() && (arrayList = v04Var.b) != null && arrayList.size() == 1 && xa7.W3((TLRPC.TL_messages_stickerSet) v04Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        j14Var.y1 = r1;
        int i2 = r1 + 1;
        if (v04Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = v04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(v04Var.f.t1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, v04Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        j14 j14Var = this.c;
        v04 v04Var = j14Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (j14Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = v04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (v04Var.c.length > 1) {
                size = Math.min(j14Var.t1.J << 1, size);
            }
            int i5 = size + 1 + i4;
            if (i3 == i5) {
                return 4;
            }
            i4 = i5 + 1;
            i2++;
        }
    }

    @Override
    public final void t(defpackage.bh9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z04.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        j14 j14Var = this.c;
        if (i == 0) {
            view = j14Var.j1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(j14Var.getContext());
                view3.a = new st5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = j14Var.getContext();
                    if (j14Var.k1.c.length > 1) {
                        z = false;
                    }
                    view2 = new f14(j14Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(j14Var.getContext());
                } else if (i == 4) {
                    view2 = new View(j14Var.getContext());
                    int i2 = vxb.wf;
                    Pattern pattern = j14.L1;
                    xyb.h(i2, j14Var.H0, view2);
                    ng9 ng9Var = new ng9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) ng9Var).topMargin = bm.M(14.0f);
                    view2.setLayoutParams(ng9Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new bh9(view);
    }
}
