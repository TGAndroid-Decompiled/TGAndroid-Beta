package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
public class wq3 extends jtc {
    public final int T;
    public final int U;
    public final boolean V;
    public final vq3 W;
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
    public final sq3 l0;
    public boolean m0;
    public final jq3 n0;

    public wq3(un9 un9Var, Context context, int i, int i2, boolean z, z6c z6cVar) {
        super(un9Var, context, i, 0, true, null, z6cVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new sq3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new jq3(this, (byte) 1);
        this.w = new nc2(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new vq3(i, new sq3(this, (byte) 1));
        this.c0 = cn.H2(cn.R2(uo6.M0(2131754130, null), -1, 0, new ch0(this, z6cVar, context), null), true);
        O(false);
        i57.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        un9 un9Var = this.d;
        if (!isEmpty) {
            if (this.h0 && !this.f0 && un9Var != null) {
                int i = 0;
                while (true) {
                    if (i >= un9Var.getChildCount()) {
                        break;
                    } else if (un9Var.getChildAt(i) instanceof nt4) {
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
                if (un9Var != null) {
                    for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
                        if (!(un9Var.getChildAt(i2) instanceof nt4)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq3.X(boolean):void");
    }
}
