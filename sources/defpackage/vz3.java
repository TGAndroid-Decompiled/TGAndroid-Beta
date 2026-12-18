package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vz3 implements j74 {
    public final yz3 a;

    public vz3(yz3 yz3Var) {
        this.a = yz3Var;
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
    public final boolean d() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void j(int i) {
        boolean z;
        yz3 yz3Var = this.a;
        if (yz3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            yz3Var.y = z;
            yz3Var.C();
            l4b l4bVar = yz3Var.f;
            if (l4bVar != null) {
                l4bVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        sz3 sz3Var = this.a.a;
        if (sz3Var.length() == 0) {
            return false;
        }
        sz3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        sz3 sz3Var = this.a.a;
        int selectionEnd = sz3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = m14.m(str, sz3Var.getPaint().getFontMetricsInt(), false, null, 0);
            sz3Var.setText(sz3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            sz3Var.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void n() {
        yz3 yz3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yz3Var.P, yz3Var.getContext());
        String M0 = on6.M0(2131752027, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752028, null);
        alertDialog$Builder.j(on6.M0(2131752058, null), new lz2(this, (byte) 29));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        e eVar = yz3Var.h;
        if (eVar != null) {
            eVar.showDialog(eeVar);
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
            new m09((e) new nw0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new m09(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        cn cnVar;
        yz3 yz3Var = this.a;
        sz3 sz3Var = yz3Var.a;
        int selectionEnd = sz3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                cnVar = new cn(document, sz3Var.getPaint().getFontMetricsInt());
            } else {
                cnVar = new cn(j, sz3Var.getPaint().getFontMetricsInt());
            }
            cnVar.cacheType = yz3Var.d.c;
            spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
            sz3Var.setText(sz3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            sz3Var.setSelection(length, length);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void g(epc epcVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void y(long j) {
    }

    @Override
    public final void e(Object obj, Object obj2) {
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, int i) {
    }
}
