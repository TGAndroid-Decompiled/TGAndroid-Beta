package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wx3 implements v44 {
    public final zx3 a;

    public wx3(zx3 zx3Var) {
        this.a = zx3Var;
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
        zx3 zx3Var = this.a;
        if (zx3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            zx3Var.y = z;
            zx3Var.C();
            zua zuaVar = zx3Var.f;
            if (zuaVar != null) {
                zuaVar.K();
            }
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        tx3 tx3Var = this.a.a;
        if (tx3Var.length() == 0) {
            return false;
        }
        tx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        tx3 tx3Var = this.a.a;
        int selectionEnd = tx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = nz3.m(str, tx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            tx3Var.setText(tx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            tx3Var.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void n() {
        zx3 zx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zx3Var.P, zx3Var.getContext());
        String M0 = ki6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751992, null);
        alertDialog$Builder.j(ki6.M0(2131752022, null), new tu3(this, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        e eVar = zx3Var.h;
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
            new lt8((e) new hw0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new lt8(eVar, 11, false));
        }
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        nn nnVar;
        zx3 zx3Var = this.a;
        tx3 tx3Var = zx3Var.a;
        int selectionEnd = tx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                nnVar = new nn(document, tx3Var.getPaint().getFontMetricsInt());
            } else {
                nnVar = new nn(j, tx3Var.getPaint().getFontMetricsInt());
            }
            nnVar.cacheType = zx3Var.d.c;
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            tx3Var.setText(tx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            tx3Var.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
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
    public final void f(g1f g1fVar) {
    }

    @Override
    public final void m(rrc rrcVar) {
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
    public final void z(rrc rrcVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, x7c x7cVar, boolean z) {
    }

    @Override
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, int i) {
    }
}
