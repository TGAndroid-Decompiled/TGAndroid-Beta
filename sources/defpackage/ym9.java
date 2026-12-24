package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ym9 extends to9 {
    public final cn9 c;

    public ym9(cn9 cn9Var) {
        this.c = cn9Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.S1.size() + 3;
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
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String str;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        cn9 cn9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) cn9Var.S1.get(i - 3);
            rla rlaVar = (rla) view;
            rlaVar.setBoost(tL_myBoost);
            rlaVar.c(cn9Var.R1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            xr5 xr5Var = (xr5) view;
            xr5Var.setTextSize(15.0f);
            xr5Var.setPadding(0, 0, 0, cn.M(2.0f));
            xr5Var.setText(xo6.M0(2131753250, null));
        } else if (i2 == 0) {
            bn9 bn9Var = (bn9) view;
            cn9Var.V1 = bn9Var;
            TLRPC.Chat chat = cn9Var.T1;
            vj6 vj6Var = bn9Var.e;
            try {
                int b = nq0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder W2 = cn.W2(xo6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder R2 = cn.R2(xo6.M0(2131753275, "BoostingReassignBoostTextLink"), l8c.Rc, 2, new vz0(cn9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(W2, "%3$s");
                W2.replace(indexOf, indexOf + 4, (CharSequence) R2);
                vj6Var.setText(W2, TextView.BufferType.EDITABLE);
                vj6Var.post(new ds7(bn9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        cn9 cn9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new rla(context, true, false, cn9Var.K0, true);
                    }
                } else {
                    view = new xr5(context, 22);
                }
            } else {
                int i2 = l8c.U6;
                view = new qva(context, l8c.v0(null, i2, false), 0);
                n9c.h(i2, null, view);
            }
        } else {
            bn9 bn9Var = new bn9(context);
            bn9Var.a(cn9Var.R1, cn9Var.T1);
            view = bn9Var;
        }
        return yz6.g(view, view, -1, -2);
    }
}
