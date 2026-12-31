package defpackage;

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
public final class y82 implements yjf {
    public final byte a;
    public final f92 b;

    public y82(f92 f92Var, byte b) {
        this.a = b;
        this.b = f92Var;
    }

    @Override
    public final void a(Object obj) {
        pn[] pnVarArr;
        vre vreVar;
        long j;
        byte b = this.a;
        f92 f92Var = this.b;
        switch (b) {
            case 0:
                f92Var.a0 = (osd) obj;
                if (!f92Var.L.keySet().equals(f92Var.N.keySet())) {
                    f92Var.l0(false);
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                x82 x82Var = f92Var.e0;
                if (!f92Var.n0()) {
                    int editTextSelectionEnd = f92Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f92Var.h.getText());
                    for (pn pnVar : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                        if (spannableStringBuilder.getSpanEnd(pnVar) == editTextSelectionEnd) {
                            f92Var.L.remove(Long.valueOf(pnVar.documentId));
                            f92Var.M.remove(Long.valueOf(pnVar.documentId));
                            f92Var.b.z(Long.valueOf(pnVar.documentId));
                            if (pnVar.documentId == -1 && (vreVar = f92Var.r) != null) {
                                vreVar.setChecked(false);
                                f92Var.h.setMaxLength(f92Var.R);
                            }
                            if (bool.booleanValue()) {
                                f92Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                pm.r(x82Var);
                                pm.i3(x82Var, 350L);
                                return;
                            }
                            pnVar.setRemoved(new rg7(f92Var, pnVar, editTextSelectionEnd, (byte) 17));
                            f92Var.j0(pnVar);
                            f92Var.l0(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                jxb jxbVar = (jxb) obj;
                if (!f92Var.isFinishing()) {
                    f92Var.s.setLoading(false);
                    if (jxbVar.text.equals("CHAT_NOT_MODIFIED")) {
                        f92Var.finishFragment();
                        return;
                    }
                    ay1 ay1Var = new ay1(f92Var, jxbVar, (byte) 23);
                    if (f92Var.a0 == null) {
                        j = 200;
                    } else {
                        j = 0;
                    }
                    pm.i3(ay1Var, j);
                    return;
                }
                return;
            default:
                f92Var.Y = ((Integer) obj).intValue();
                return;
        }
    }
}
