package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w3f extends p7 {
    public boolean a = false;
    public final a4f b;

    public w3f(a4f a4fVar) {
        this.b = a4fVar;
    }

    @Override
    public final void h() {
        a4f a4fVar = this.b;
        if (a4fVar.a.getVisibility() != 0) {
            a4fVar.a.setVisibility(0);
            a4fVar.a.setAlpha(0.0f);
        }
        a4fVar.r.setVisibility(8);
        a4fVar.d.f();
        a4fVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        a4fVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new v3f(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        mba mbaVar = this.b.e;
        if (((z3f) mbaVar.h) != null) {
            Utilities.g.a((z3f) mbaVar.h);
            mbaVar.h = null;
        }
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) mbaVar.e).clear();
            ((ArrayList) mbaVar.f).clear();
            mbaVar.f();
            ((a4f) mbaVar.n).r.setVisibility(8);
        } else {
            int i = mbaVar.d + 1;
            mbaVar.d = i;
            tq3 tq3Var = Utilities.g;
            z3f z3fVar = new z3f(mbaVar, obj, i, (byte) 0);
            mbaVar.h = z3fVar;
            tq3Var.c(z3fVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new v3f(this, (byte) 1)).start();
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
