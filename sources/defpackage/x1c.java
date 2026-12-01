package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x1c extends n7 {
    public boolean a = false;
    public final c2c b;

    public x1c(c2c c2cVar) {
        this.b = c2cVar;
    }

    @Override
    public final void h() {
        c2c c2cVar = this.b;
        if (c2cVar.a.getVisibility() != 0) {
            c2cVar.a.setVisibility(0);
            c2cVar.a.setAlpha(0.0f);
        }
        c2cVar.r.setVisibility(8);
        c2cVar.d.f();
        c2cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        c2cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new w1c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        b2c b2cVar = this.b.e;
        if (b2cVar.e != null) {
            Utilities.g.a(b2cVar.e);
            b2cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            b2cVar.c.clear();
            b2cVar.d.clear();
            b2cVar.f();
            b2cVar.h.r.setVisibility(8);
        } else {
            int i = b2cVar.f + 1;
            b2cVar.f = i;
            zp3 zp3Var = Utilities.g;
            a2c a2cVar = new a2c(b2cVar, obj, i, (byte) 0);
            b2cVar.e = a2cVar;
            zp3Var.d(a2cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new w1c(this, (byte) 1)).start();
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
