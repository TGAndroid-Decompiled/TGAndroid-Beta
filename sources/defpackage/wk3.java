package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class wk3 extends ccc {
    public final int Q;
    public final int R;
    public final boolean S;
    public final vk3 T;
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
    public final rk3 i0;
    public boolean j0;
    public final ik3 k0;

    public wk3(l99 l99Var, Context context, int i, int i2, boolean z, kqb kqbVar) {
        super(l99Var, context, i, 0, true, null, kqbVar);
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.i0 = new rk3(this, (byte) 0);
        this.j0 = true;
        this.k0 = new ik3(this, (byte) 1);
        this.w = new t82(this, (byte) 19);
        this.Q = i;
        this.R = i2;
        this.S = z;
        this.T = new vk3(i, new rk3(this, (byte) 1));
        this.Z = gl.E2(gl.O2(sc6.M0(2131754162, null), -1, 0, new he0(this, kqbVar, context), null), true);
        O(false);
        ot6.d0(i).P0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        l99 l99Var = this.d;
        if (!isEmpty) {
            if (this.e0 && !this.c0 && l99Var != null) {
                int i = 0;
                while (true) {
                    if (i >= l99Var.getChildCount()) {
                        break;
                    } else if (l99Var.getChildAt(i) instanceof pl4) {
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
                if (l99Var != null) {
                    for (int i2 = 0; i2 < l99Var.getChildCount(); i2++) {
                        if (!(l99Var.getChildAt(i2) instanceof pl4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk3.X(boolean):void");
    }
}
