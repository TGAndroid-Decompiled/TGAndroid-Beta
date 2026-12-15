package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class zn0 implements ny7, pc9, vd {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, zmc zmcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = zmcVar;
    }

    @Override
    public final void f(rc9 rc9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((psc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void k(py7 py7Var, int i) {
        ej ejVar = (ej) this.c;
        fo0 fo0Var = (fo0) this.d;
        go0 go0Var = (go0) this.e;
        py7 py7Var2 = (py7) this.f;
        try {
            ejVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (py7Var.getTag() != null && py7Var.getTag().equals("DAY")) {
            if (py7Var.getValue() == py7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        py7Var.setMinValue(py7Var.getMinValue() + 1);
                        fo0Var.setMinValue(0);
                    } else {
                        fo0Var.setMinValue(i2 + 1);
                    }
                    go0Var.setMinValue(0);
                } else {
                    fo0Var.setMinValue(i2);
                    go0Var.setMinValue(i3);
                }
            } else if (py7Var.getValue() == py7Var.getMaxValue()) {
                fo0Var.setMaxValue(this.a);
                go0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                fo0Var.setMinValue(0);
                go0Var.setMinValue(0);
                fo0Var.setMaxValue(23);
                go0Var.setMaxValue(11);
            }
        }
        if (py7Var.getTag() != null && py7Var.getTag().equals("HOUR") && py7Var2.getValue() == py7Var2.getMinValue()) {
            if (py7Var.getValue() == py7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    go0Var.setMinValue(0);
                    return;
                } else {
                    go0Var.setMinValue(i4);
                    return;
                }
            }
            go0Var.setMinValue(0);
            go0Var.setMaxValue(11);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        zmc zmcVar = (zmc) this.f;
        int i2 = this.a;
        if (!glc.h(i2).p()) {
            new st8(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new fi(zArr2, zmcVar, i2, updateemojistatus, (byte) 8));
    }

    public zn0(ej ejVar, fo0 fo0Var, go0 go0Var, int i, int i2, py7 py7Var) {
        this.c = ejVar;
        this.d = fo0Var;
        this.e = go0Var;
        this.a = i;
        this.b = i2;
        this.f = py7Var;
    }

    public zn0(SparseIntArray sparseIntArray, int i, int i2, psc pscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = pscVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}
