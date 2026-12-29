package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xx3 implements w44 {
    public final ay3 a;

    public xx3(ay3 ay3Var) {
        this.a = ay3Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final int d() {
        return 0;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void h(int i) {
        boolean z;
        ay3 ay3Var = this.a;
        if (ay3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            ay3Var.y = z;
            ay3Var.C();
            uwa uwaVar = ay3Var.f;
            if (uwaVar != null) {
                uwaVar.K();
            }
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        ux3 ux3Var = this.a.a;
        if (ux3Var.length() == 0) {
            return false;
        }
        ux3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        ux3 ux3Var = this.a.a;
        int selectionEnd = ux3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oz3.m(str, ux3Var.getPaint().getFontMetricsInt(), false, null, 0);
            ux3Var.setText(ux3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            ux3Var.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void n() {
        ay3 ay3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ay3Var.P, ay3Var.getContext());
        String M0 = fj6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131751992, null);
        alertDialog$Builder.j(fj6.M0(2131752022, null), new uu3(this, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        e eVar = ay3Var.h;
        if (eVar != null) {
            eVar.showDialog(zeVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new dv8((e) new hw0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new dv8(eVar, 11, false));
        }
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        nn nnVar;
        ay3 ay3Var = this.a;
        ux3 ux3Var = ay3Var.a;
        int selectionEnd = ux3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                nnVar = new nn(document, ux3Var.getPaint().getFontMetricsInt());
            } else {
                nnVar = new nn(j, ux3Var.getPaint().getFontMetricsInt());
            }
            nnVar.cacheType = ay3Var.d.c;
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            ux3Var.setText(ux3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            ux3Var.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean y() {
        return this.a.y;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void f(y4f y4fVar) {
    }

    @Override
    public final void m(juc jucVar) {
    }

    @Override
    public final void q(int i) {
    }

    @Override
    public final void r(ArrayList arrayList) {
    }

    @Override
    public final void x(long j) {
    }

    @Override
    public final void z(juc jucVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, oac oacVar, boolean z) {
    }

    @Override
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z, int i) {
    }
}
