package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wzb extends n7 {
    public boolean a = false;
    public final b0c b;

    public wzb(b0c b0cVar) {
        this.b = b0cVar;
    }

    @Override
    public final void h() {
        b0c b0cVar = this.b;
        if (b0cVar.a.getVisibility() != 0) {
            b0cVar.a.setVisibility(0);
            b0cVar.a.setAlpha(0.0f);
        }
        b0cVar.r.setVisibility(8);
        b0cVar.d.f();
        b0cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        b0cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new vzb(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        a0c a0cVar = this.b.e;
        if (a0cVar.e != null) {
            Utilities.g.a(a0cVar.e);
            a0cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            a0cVar.c.clear();
            a0cVar.d.clear();
            a0cVar.f();
            a0cVar.h.r.setVisibility(8);
        } else {
            int i = a0cVar.f + 1;
            a0cVar.f = i;
            aq3 aq3Var = Utilities.g;
            zzb zzbVar = new zzb(a0cVar, obj, i, (byte) 0);
            a0cVar.e = zzbVar;
            aq3Var.d(zzbVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new vzb(this, (byte) 1)).start();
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
