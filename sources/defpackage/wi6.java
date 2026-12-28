package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wi6 implements b8f, re {
    public final byte a;
    public final pj6 b;

    public wi6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pj6 pj6Var = this.b;
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = d3fVar.d;
        if (i != 1 && d3fVar.c != pj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131752637, null);
                alertDialog$Builder.a.X = ki6.M0(2131752638, null);
                alertDialog$Builder.j(ki6.M0(2131745885, null), new wi6(pj6Var, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                pj6Var.showDialog(alertDialog$Builder.a);
            }
        } else if (pj6Var.x != null && d3fVar.c != pj6Var.f) {
            pj6Var.x = null;
            pj6Var.a.j3.O(true);
        } else {
            qj6 qj6Var = new qj6(8);
            t0c t0cVar = pj6Var.x;
            if (t0cVar != null) {
                ?? tLObject = new TLObject();
                tLObject.address = pj6Var.y;
                t0c t0cVar2 = pj6Var.x;
                tLObject.geo_point = t0cVar2;
                qj6Var.L0 = tLObject;
                t0cVar = t0cVar2;
            }
            qj6Var.P0 = new ix3(pj6Var, qj6Var, (byte) 25);
            if (t0cVar == null && !TextUtils.isEmpty(pj6Var.y)) {
                ze zeVar = new ze(3, null, pj6Var.getParentActivity());
                zeVar.m0 = false;
                zeVar.r(200L);
                Utilities.g.b(new ui6(pj6Var, qj6Var, zeVar));
                return;
            }
            pj6Var.presentFragment(qj6Var);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 1:
                pj6Var.j0();
                return;
            case 2:
                pj6Var.finishFragment();
                return;
            default:
                pj6Var.b.b(true);
                rzc c2 = pj6Var.getMessagesController().c2(pj6Var.getUserConfig().e());
                TLMethod<?> tLMethod = new TLMethod<>();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                pj6Var.getConnectionsManager().sendRequest(tLMethod, new dj6(pj6Var, (byte) 1));
                return;
        }
    }
}
