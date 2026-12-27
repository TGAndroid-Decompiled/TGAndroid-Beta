package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class z44 extends no9 {
    public final i54 c;

    public z44(i54 i54Var) {
        this.c = i54Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        if (i54Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = v44Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (v44Var.c.length > 1) {
                size = Math.min(i54Var.w1.J << 1, size);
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
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        if (!mfe.h(i54Var.a).p() && (arrayList = v44Var.b) != null && arrayList.size() == 1 && vh7.g4((TLRPC.TL_messages_stickerSet) v44Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        i54Var.B1 = r1;
        int i2 = r1 + 1;
        if (v44Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = v44Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(v44Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, v44Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        i54 i54Var = this.c;
        v44 v44Var = i54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (i54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = v44Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (v44Var.c.length > 1) {
                size = Math.min(i54Var.w1.J << 1, size);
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
    public final void t(defpackage.pp9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z44.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        i54 i54Var = this.c;
        if (i == 0) {
            view = i54Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(i54Var.getContext());
            } else if (i == 2) {
                Context context = i54Var.getContext();
                if (i54Var.n1.c.length > 1) {
                    z = false;
                }
                view = new e54(i54Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(i54Var.getContext());
            } else if (i == 4) {
                view2 = new View(i54Var.getContext());
                int i2 = ord.wf;
                Pattern pattern = i54.O1;
                qsd.h(i2, i54Var.K0, view2);
                bp9 bp9Var = new bp9(-1, an.i1());
                ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(14.0f);
                view2.setLayoutParams(bp9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new pp9(view);
    }
}
