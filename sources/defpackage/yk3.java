package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class yk3 extends jdc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final xk3 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public boolean X;
    public boolean Y;
    public final SpannableStringBuilder Z;
    public int a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final tk3 i0;
    public boolean j0;
    public final lk3 k0;

    public yk3(ra9 ra9Var, Context context, int i, int i2, boolean z, trb trbVar) {
        super(ra9Var, context, i, 0, true, null, trbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new tk3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new lk3(this, (byte) 1);
        this.w = new u82(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new xk3(i, new tk3(this, (byte) 1));
        this.Z = hl.E2(hl.O2(xd6.M0(2131754162, null), -1, 0, new he0(this, trbVar, context), null), true);
        O(false);
        qu6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        ra9 ra9Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && ra9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= ra9Var.getChildCount()) {
                        break;
                    } else if (ra9Var.getChildAt(i) instanceof ul4) {
                        if (this.e0 && !this.c0 && !TextUtils.isEmpty(this.h0)) {
                            X(true);
                        }
                    } else {
                        i++;
                    }
                }
            }
        } else {
            if (!this.j0) {
                if (ra9Var != null) {
                    for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
                        if (!(ra9Var.getChildAt(i2) instanceof ul4)) {
                        }
                    }
                }
            }
            this.T.a();
            break;
        }
        this.j0 = false;
    }

    public final void X(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk3.X(boolean):void");
    }
}
