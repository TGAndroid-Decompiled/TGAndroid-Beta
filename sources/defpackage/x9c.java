package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x9c extends p7 {
    public boolean a = false;
    public final cac b;

    public x9c(cac cacVar) {
        this.b = cacVar;
    }

    @Override
    public final void h() {
        cac cacVar = this.b;
        if (cacVar.a.getVisibility() != 0) {
            cacVar.a.setVisibility(0);
            cacVar.a.setAlpha(0.0f);
        }
        cacVar.r.setVisibility(8);
        cacVar.d.f();
        cacVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        cacVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new w9c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        bac bacVar = this.b.e;
        if (bacVar.e != null) {
            Utilities.g.a(bacVar.e);
            bacVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            bacVar.c.clear();
            bacVar.d.clear();
            bacVar.f();
            bacVar.h.r.setVisibility(8);
        } else {
            int i = bacVar.f + 1;
            bacVar.f = i;
            wr3 wr3Var = Utilities.g;
            aac aacVar = new aac(bacVar, obj, i, (byte) 0);
            bacVar.e = aacVar;
            wr3Var.c(aacVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new w9c(this, (byte) 1)).start();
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
