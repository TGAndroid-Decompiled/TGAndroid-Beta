package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class yn0 implements zx7, tb9, vd {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, glc glcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = glcVar;
    }

    @Override
    public final void f(vb9 vb9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((wqc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void i(by7 by7Var, int i) {
        ej ejVar = (ej) this.c;
        eo0 eo0Var = (eo0) this.d;
        fo0 fo0Var = (fo0) this.e;
        by7 by7Var2 = (by7) this.f;
        try {
            ejVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (by7Var.getTag() != null && by7Var.getTag().equals("DAY")) {
            if (by7Var.getValue() == by7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        by7Var.setMinValue(by7Var.getMinValue() + 1);
                        eo0Var.setMinValue(0);
                    } else {
                        eo0Var.setMinValue(i2 + 1);
                    }
                    fo0Var.setMinValue(0);
                } else {
                    eo0Var.setMinValue(i2);
                    fo0Var.setMinValue(i3);
                }
            } else if (by7Var.getValue() == by7Var.getMaxValue()) {
                eo0Var.setMaxValue(this.a);
                fo0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                eo0Var.setMinValue(0);
                fo0Var.setMinValue(0);
                eo0Var.setMaxValue(23);
                fo0Var.setMaxValue(11);
            }
        }
        if (by7Var.getTag() != null && by7Var.getTag().equals("HOUR") && by7Var2.getValue() == by7Var2.getMinValue()) {
            if (by7Var.getValue() == by7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    fo0Var.setMinValue(0);
                    return;
                } else {
                    fo0Var.setMinValue(i4);
                    return;
                }
            }
            fo0Var.setMinValue(0);
            fo0Var.setMaxValue(11);
        }
    }

    @Override
    public final void m(de deVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        glc glcVar = (glc) this.f;
        int i2 = this.a;
        if (!njc.h(i2).p()) {
            new ys8(new e(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        updateemojistatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new fi(zArr2, glcVar, i2, updateemojistatus, (byte) 8));
    }

    public yn0(ej ejVar, eo0 eo0Var, fo0 fo0Var, int i, int i2, by7 by7Var) {
        this.c = ejVar;
        this.d = eo0Var;
        this.e = fo0Var;
        this.a = i;
        this.b = i2;
        this.f = by7Var;
    }

    public yn0(SparseIntArray sparseIntArray, int i, int i2, wqc wqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = wqcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
