package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xn0 implements sz7, ne9, vd {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public xn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, cqc cqcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = cqcVar;
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        ej ejVar = (ej) this.c;
        do0 do0Var = (do0) this.d;
        eo0 eo0Var = (eo0) this.e;
        uz7 uz7Var2 = (uz7) this.f;
        try {
            ejVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (uz7Var.getTag() != null && uz7Var.getTag().equals("DAY")) {
            if (uz7Var.getValue() == uz7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        uz7Var.setMinValue(uz7Var.getMinValue() + 1);
                        do0Var.setMinValue(0);
                    } else {
                        do0Var.setMinValue(i2 + 1);
                    }
                    eo0Var.setMinValue(0);
                } else {
                    do0Var.setMinValue(i2);
                    eo0Var.setMinValue(i3);
                }
            } else if (uz7Var.getValue() == uz7Var.getMaxValue()) {
                do0Var.setMaxValue(this.a);
                eo0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                do0Var.setMinValue(0);
                eo0Var.setMinValue(0);
                do0Var.setMaxValue(23);
                eo0Var.setMaxValue(11);
            }
        }
        if (uz7Var.getTag() != null && uz7Var.getTag().equals("HOUR") && uz7Var2.getValue() == uz7Var2.getMinValue()) {
            if (uz7Var.getValue() == uz7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    eo0Var.setMinValue(0);
                    return;
                } else {
                    eo0Var.setMinValue(i4);
                    return;
                }
            }
            eo0Var.setMinValue(0);
            eo0Var.setMaxValue(11);
        }
    }

    @Override
    public final void i(pe9 pe9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((yvc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        cqc cqcVar = (cqc) this.f;
        int i2 = this.a;
        if (!znc.h(i2).p()) {
            new lv8(new e(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = new TLMethod_account_updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        tLMethod_account_updateEmojiStatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateEmojiStatus, new fi(zArr2, cqcVar, i2, tLMethod_account_updateEmojiStatus, (byte) 8));
    }

    public xn0(ej ejVar, do0 do0Var, eo0 eo0Var, int i, int i2, uz7 uz7Var) {
        this.c = ejVar;
        this.d = do0Var;
        this.e = eo0Var;
        this.a = i;
        this.b = i2;
        this.f = uz7Var;
    }

    public xn0(SparseIntArray sparseIntArray, int i, int i2, yvc yvcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = yvcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
