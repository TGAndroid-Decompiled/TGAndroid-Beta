package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class x99 extends tb9 {
    public final ba9 c;

    public x99(ba9 ba9Var) {
        this.c = ba9Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.P1.size() + 3;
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
    public final void t(zc9 zc9Var, int i) {
        String str;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        ba9 ba9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ba9Var.P1.get(i - 3);
            a8a a8aVar = (a8a) view;
            a8aVar.setBoost(tL_myBoost);
            a8aVar.c(ba9Var.O1.contains(tL_myBoost), false);
        } else if (i2 == 2) {
            li5 li5Var = (li5) view;
            li5Var.setTextSize(15.0f);
            li5Var.setPadding(0, 0, 0, gl.M(2.0f));
            li5Var.setText(ue6.M0(2131753280, null));
        } else if (i2 == 0) {
            aa9 aa9Var = (aa9) view;
            ba9Var.S1 = aa9Var;
            TLRPC.Chat chat = ba9Var.Q1;
            t96 t96Var = aa9Var.e;
            try {
                int b = zn0.b();
                if (chat == null) {
                    str = "";
                } else {
                    str = chat.title;
                }
                SpannableStringBuilder T2 = gl.T2(ue6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder O2 = gl.O2(ue6.M0(2131753305, "BoostingReassignBoostTextLink"), etb.Xc, 2, new lx0(ba9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                t96Var.setText(T2, TextView.BufferType.EDITABLE);
                t96Var.post(new xh7(aa9Var, indexOf, (byte) 13));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ba9 ba9Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        view = new View(context);
                    } else {
                        view = new a8a(context, true, false, ba9Var.H0, true);
                    }
                } else {
                    view = new li5(context, 22);
                }
            } else {
                int i2 = etb.a7;
                view = new pha(context, etb.w0(null, i2, false), 0);
                cub.h(i2, null, view);
            }
        } else {
            aa9 aa9Var = new aa9(context);
            aa9Var.a(ba9Var.O1, ba9Var.Q1);
            view = aa9Var;
        }
        return rw6.h(view, view, -1, -2);
    }
}
