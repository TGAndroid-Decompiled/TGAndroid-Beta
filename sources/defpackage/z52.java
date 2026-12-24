package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class z52 extends ek6 {
    public final byte E = 0;
    public final tw7 F;

    public z52(ck6 ck6Var, Context context, k0c k0cVar, boolean z) {
        super(k0cVar, context, false, z);
        this.F = ck6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        tw7 tw7Var = this.F;
        switch (b) {
            case 0:
                c62 c62Var = (c62) tw7Var;
                z52 z52Var = c62Var.i0;
                kxa kxaVar = c62Var.N;
                if (kxaVar != null) {
                    kxaVar.setShowSearchProgress(z52Var.w);
                }
                TextView textView = c62Var.M;
                if (textView != null) {
                    textView.setText(wi6.a0(null, null, 2131747762, z52Var.h));
                }
                super.f();
                return;
            default:
                ck6 ck6Var = (ck6) tw7Var;
                kxa kxaVar2 = ck6Var.r;
                if (kxaVar2 != null) {
                    kxaVar2.setShowSearchProgress(ck6Var.T.w);
                }
                TextView textView2 = ck6Var.n;
                if (textView2 != null) {
                    textView2.setText(wi6.a0(null, null, 2131747762, ck6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public z52(c62 c62Var, Context context, k0c k0cVar, boolean z) {
        super(k0cVar, context, z, false);
        this.F = c62Var;
    }
}
