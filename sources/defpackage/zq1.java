package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class zq1 implements View.OnClickListener {
    public final zb7 a;
    public final hf9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final kw1 f;

    public zq1(kw1 kw1Var, zb7 zb7Var, hf9 hf9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = kw1Var;
        this.a = zb7Var;
        this.b = hf9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        zb7 zb7Var = this.a;
        ArrayList arrayList = zb7Var.b;
        ArrayList arrayList2 = zb7Var.c;
        kw1 kw1Var = this.f;
        if (kw1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    kw1Var.presentFragment(new ProfileActivity(bundle, null));
                    kw1Var.M5(true);
                    return;
                }
                return;
            }
            if (bna.X0 > 0 && kw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(kw1Var.getParentActivity()), kw1Var.Da).t(bm.V2(kh6.M0(2131748223, null)), null);
                kw1Var.C1 = t;
                t.j = 4000;
                t.j();
                bna.O(bna.X0 - 1);
            }
            hf9 hf9Var = this.b;
            hf9Var.requestLayout();
            this.c.requestLayout();
            hf9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
