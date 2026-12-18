package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class y34 extends an9 {
    public final h44 c;

    public y34(h44 h44Var) {
        this.c = h44Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        if (h44Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = u34Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (u34Var.c.length > 1) {
                size = Math.min(h44Var.w1.J << 1, size);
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
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        if (!ztc.h(h44Var.a).p() && (arrayList = u34Var.b) != null && arrayList.size() == 1 && ug7.Z3((TLRPC.TL_messages_stickerSet) u34Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        h44Var.B1 = r1;
        int i2 = r1 + 1;
        if (u34Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = u34Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(u34Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, u34Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        h44 h44Var = this.c;
        u34 u34Var = h44Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (h44Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = u34Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (u34Var.c.length > 1) {
                size = Math.min(h44Var.w1.J << 1, size);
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
    public final void t(defpackage.co9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y34.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        h44 h44Var = this.c;
        if (i == 0) {
            view = h44Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(h44Var.getContext());
            } else if (i == 2) {
                Context context = h44Var.getContext();
                if (h44Var.n1.c.length > 1) {
                    z = false;
                }
                view = new d44(h44Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(h44Var.getContext());
            } else if (i == 4) {
                view2 = new View(h44Var.getContext());
                int i2 = j6c.wf;
                Pattern pattern = h44.O1;
                m7c.h(i2, h44Var.K0, view2);
                on9 on9Var = new on9(-1, cm.h1());
                ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(14.0f);
                view2.setLayoutParams(on9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new co9(view);
    }
}
