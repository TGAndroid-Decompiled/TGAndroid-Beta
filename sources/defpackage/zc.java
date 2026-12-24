package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;
public final class zc extends to9 {
    public final fd c;

    public zc(fd fdVar) {
        this.c = fdVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.V.size();
    }

    @Override
    public final int d(int i) {
        return ((cd) this.c.V.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TL_agent.agentModel agentmodel;
        fd fdVar = this.c;
        cd cdVar = (cd) fdVar.V.get(i);
        View view = vp9Var.a;
        if ((view instanceof ed) && (agentmodel = cdVar.b) != null) {
            ed edVar = (ed) view;
            String str = fdVar.P;
            if (str == null) {
                TL_agent.settings settingsVar = fdVar.y.d;
                if (settingsVar != null) {
                    str = settingsVar.model;
                } else {
                    str = null;
                }
            }
            edVar.a(agentmodel, TextUtils.equals(agentmodel.id, str));
        } else if (cdVar.a == 3 && (view instanceof TextView)) {
            ((TextView) view).setText(cdVar.c);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        Context context = viewGroup.getContext();
        int i2 = l8c.y8;
        fd fdVar = this.c;
        int q1 = l8c.q1(0.5f, l8c.u0(i2, fdVar.d));
        int i3 = 55;
        if (i == 0) {
            view = new ed(fdVar, context);
        } else if (i == 1) {
            view = new dd(fdVar, context);
        } else {
            int i4 = 5;
            if (i == 3) {
                TextView k = dg9.k(context, 1, 13.0f);
                k.setTypeface(cn.o());
                k.setTextColor(q1);
                k.setSingleLine();
                if (!xo6.a0) {
                    i4 = 3;
                }
                k.setGravity(i4 | 80);
                k.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(3.0f));
                i3 = 26;
                view = k;
            } else {
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(q1);
                if (!xo6.a0) {
                    i4 = 3;
                }
                textView.setGravity(i4 | 16);
                textView.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
                textView.setText(xo6.M0(2131754270, null));
                i3 = 48;
                view = textView;
            }
        }
        if (i == 0) {
            M = -2;
        } else {
            M = cn.M(i3);
        }
        view.setLayoutParams(new hp9(-1, M));
        return new vp9(view);
    }
}
