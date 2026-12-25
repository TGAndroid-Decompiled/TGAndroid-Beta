package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yl9 extends tn9 {
    public final cm9 c;

    public yl9(cm9 cm9Var) {
        this.c = cm9Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 3) {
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
    public final void t(vo9 vo9Var, int i) {
        String str;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        cm9 cm9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) cm9Var.S1.get(i - 3);
            qka qkaVar = (qka) view;
            qkaVar.setBoost(tL_myBoost);
            qkaVar.c(cm9Var.R1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            tr5 tr5Var = (tr5) view;
            tr5Var.setTextSize(15.0f);
            tr5Var.setPadding(0, 0, 0, cn.M(2.0f));
            tr5Var.setText(uo6.M0(2131753250, null));
        } else if (i2 == 0) {
            bm9 bm9Var = (bm9) view;
            cm9Var.V1 = bm9Var;
            TLRPC.Chat chat = cm9Var.T1;
            tj6 tj6Var = bm9Var.e;
            try {
                int b = mq0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder W2 = cn.W2(uo6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder R2 = cn.R2(uo6.M0(2131753275, "BoostingReassignBoostTextLink"), d7c.Rc, 2, new uz0(cm9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(W2, "%3$s");
                W2.replace(indexOf, indexOf + 4, (CharSequence) R2);
                tj6Var.setText(W2, TextView.BufferType.EDITABLE);
                tj6Var.post(new pr7(bm9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        cm9 cm9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new qka(context, true, false, cm9Var.K0, true);
                    }
                } else {
                    view = new tr5(context, 22);
                }
            } else {
                int i2 = d7c.U6;
                view = new qua(context, d7c.v0(null, i2, false), 0);
                f8c.h(i2, null, view);
            }
        } else {
            bm9 bm9Var = new bm9(context);
            bm9Var.a(cm9Var.R1, cm9Var.T1);
            view = bm9Var;
        }
        return jz6.h(view, view, -1, -2);
    }
}
