package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y0e extends p7 {
    public boolean a = false;
    public final d1e b;

    public y0e(d1e d1eVar) {
        this.b = d1eVar;
    }

    @Override
    public final void h() {
        d1e d1eVar = this.b;
        if (d1eVar.a.getVisibility() != 0) {
            d1eVar.a.setVisibility(0);
            d1eVar.a.setAlpha(0.0f);
        }
        d1eVar.r.setVisibility(8);
        d1eVar.d.f();
        d1eVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        d1eVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new x0e(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        c1e c1eVar = this.b.e;
        if (c1eVar.e != null) {
            Utilities.g.a(c1eVar.e);
            c1eVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            c1eVar.c.clear();
            c1eVar.d.clear();
            c1eVar.f();
            c1eVar.h.r.setVisibility(8);
        } else {
            int i = c1eVar.f + 1;
            c1eVar.f = i;
            jv3 jv3Var = Utilities.g;
            b1e b1eVar = new b1e(c1eVar, obj, i, (byte) 0);
            c1eVar.e = b1eVar;
            jv3Var.c(b1eVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new x0e(this, (byte) 1)).start();
            this.b.e.d.clear();
            this.b.e.c.clear();
            this.b.e.f();
            this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
            this.a = true;
        } else if (this.a && TextUtils.isEmpty(obj)) {
            h();
        }
    }
}
