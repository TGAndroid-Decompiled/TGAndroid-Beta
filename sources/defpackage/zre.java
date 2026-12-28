package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zre extends n7 {
    public boolean a = false;
    public final dse b;

    public zre(dse dseVar) {
        this.b = dseVar;
    }

    @Override
    public final void h() {
        dse dseVar = this.b;
        if (dseVar.a.getVisibility() != 0) {
            dseVar.a.setVisibility(0);
            dseVar.a.setAlpha(0.0f);
        }
        dseVar.r.setVisibility(8);
        dseVar.d.f();
        dseVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        dseVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new yre(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        aga agaVar = this.b.e;
        if (((cse) agaVar.h) != null) {
            Utilities.g.a((cse) agaVar.h);
            agaVar.h = null;
        }
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) agaVar.e).clear();
            ((ArrayList) agaVar.f).clear();
            agaVar.f();
            ((dse) agaVar.n).r.setVisibility(8);
        } else {
            int i = agaVar.d + 1;
            agaVar.d = i;
            is3 is3Var = Utilities.g;
            cse cseVar = new cse(agaVar, obj, i, (byte) 0);
            agaVar.h = cseVar;
            is3Var.c(cseVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new yre(this, (byte) 1)).start();
            ((ArrayList) this.b.e.f).clear();
            ((ArrayList) this.b.e.e).clear();
            this.b.e.f();
            this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
            this.a = true;
        } else if (this.a && TextUtils.isEmpty(obj)) {
            h();
        }
    }
}
