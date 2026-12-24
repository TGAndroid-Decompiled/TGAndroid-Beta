package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class yq3 extends suc {
    public final int T;
    public final int U;
    public final boolean V;
    public final xq3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final uq3 l0;
    public boolean m0;
    public final lq3 n0;

    public yq3(uo9 uo9Var, Context context, int i, int i2, boolean z, h8c h8cVar) {
        super(uo9Var, context, i, 0, true, null, h8cVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new uq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new lq3(this, (byte) 1);
        this.w = new pc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new xq3(i, new uq3(this, (byte) 1));
        this.c0 = cn.H2(cn.R2(xo6.M0(2131754130, null), -1, 0, new ch0(this, h8cVar, context), null), true);
        O(false);
        x57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        uo9 uo9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && uo9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= uo9Var.getChildCount()) {
                        break;
                    } else if (uo9Var.getChildAt(i) instanceof pt4) {
                        if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                            X(true);
                        }
                    } else {
                        i++;
                    }
                }
            }
        } else {
            if (!this.m0) {
                if (uo9Var != null) {
                    for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                        if (!(uo9Var.getChildAt(i2) instanceof pt4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        this.m0 = false;
    }

    public final void X(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq3.X(boolean):void");
    }
}
