package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class xq1 implements View.OnClickListener {
    public final nb7 a;
    public final ye9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final hw1 f;

    public xq1(hw1 hw1Var, nb7 nb7Var, ye9 ye9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = hw1Var;
        this.a = nb7Var;
        this.b = ye9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        nb7 nb7Var = this.a;
        ArrayList arrayList = nb7Var.b;
        ArrayList arrayList2 = nb7Var.c;
        hw1 hw1Var = this.f;
        if (hw1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    hw1Var.presentFragment(new ProfileActivity(bundle, null));
                    hw1Var.N5(true);
                    return;
                }
                return;
            }
            if (uma.X0 > 0 && hw1Var.m1.getKeyboardHeight() < am.M(20.0f)) {
                e41 t = new m41(x21.a(hw1Var.getParentActivity()), hw1Var.Ha).t(am.V2(jh6.M0(2131748215, null)), null);
                hw1Var.C1 = t;
                t.j = 4000;
                t.j();
                uma.O(uma.X0 - 1);
            }
            ye9 ye9Var = this.b;
            ye9Var.requestLayout();
            this.c.requestLayout();
            ye9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
