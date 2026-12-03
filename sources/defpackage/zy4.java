package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class zy4 extends kc9 {
    public final rtb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public by0 n;

    public zy4(rtb rtbVar) {
        this.c = rtbVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override
    public final int b() {
        return 5;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
            if (i == 4) {
                return 4;
            }
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.od9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy4.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View h96Var;
        Context context = viewGroup.getContext();
        rtb rtbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            h96Var = new ej5(context, rtbVar);
                        } else {
                            h96Var = new View(context);
                        }
                    } else {
                        h96Var = new n8(context, rtbVar);
                        h96Var.setPadding(0, 0, 0, ol.M(14.0f));
                    }
                } else {
                    h96Var = new erb(context, rtbVar);
                }
            } else {
                h96Var = new dob(context, rtbVar);
            }
        } else {
            h96Var = new h96(context, rtbVar);
        }
        return my6.h(h96Var, h96Var, -1, -2);
    }
}
