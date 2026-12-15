package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_iv;
public final class xu9 implements uo9 {
    public final cv9 a;

    public xu9(cv9 cv9Var) {
        this.a = cv9Var;
    }

    @Override
    public final void F1(vo9 vo9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        vo9 editText;
        Editable text;
        cv9 cv9Var = this.a;
        if (cv9Var.E != null && cv9Var.y != null) {
            String obj = vo9Var.getText().toString();
            ((qq9) cv9Var.E).a.q3.b(cv9Var, null);
            String E = cv9.E(obj);
            if (E != null) {
                ArrayList a = co9.a(E);
                if (!a.isEmpty()) {
                    cv9Var.C((co9) a.get(0));
                    return;
                }
            }
            int p = cv9.p(vo9Var.getText().toString());
            if (p != 0) {
                ((qq9) cv9Var.E).c(cv9Var.y, p);
                return;
            }
            bv9 q = cv9.q(cv9Var.y, vo9Var.getText().toString());
            if (q != null) {
                ((qq9) cv9Var.E).d(cv9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((cv9Var.y.b instanceof TL_iv.pageBlockPullquote) && cv9Var.f.length() > 0) {
                cv9Var.f();
            } else {
                zu9 zu9Var = cv9Var.E;
                wl0 wl0Var = cv9Var.y;
                gr9 gr9Var = ((qq9) zu9Var).a;
                ArrayList arrayList = gr9Var.y4;
                kjc kjcVar = gr9Var.h3;
                ArrayList arrayList2 = gr9Var.u3;
                int indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf >= 0) {
                    tp9 tp9Var = gr9Var.S3;
                    if (tp9Var != null) {
                        tp9Var.d();
                    }
                    View J1 = gr9Var.J1(wl0Var);
                    boolean z3 = J1 instanceof cv9;
                    if (z3) {
                        vo9 editText2 = ((cv9) J1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = cv9.z(wl0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!wl0Var.k.isEmpty()) {
                            ArrayList arrayList3 = wl0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            gr9Var.A4();
                            kjcVar.O(false);
                            tp9 tp9Var2 = gr9Var.S3;
                            if (tp9Var2 != null) {
                                tp9Var2.h();
                            }
                            gr9Var.post(new bq9(gr9Var, wl0Var, (byte) 27));
                            return;
                        } else if (wl0Var.c > 0) {
                            gr9Var.w2(indexOf);
                            gr9Var.A4();
                            kjcVar.O(false);
                            tp9 tp9Var3 = gr9Var.S3;
                            if (tp9Var3 != null) {
                                tp9Var3.h();
                            }
                            gr9Var.post(new bq9(gr9Var, wl0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    ArrayList arrayList4 = wl0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = eo9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) wl0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            gr9Var.v3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        wl0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    cv9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    cv9.b(pageblockparagraph, subSequence2);
                    int i2 = wl0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    wl0 wl0Var2 = new wl0(pageblockparagraph, wl0Var.c, i2);
                    wl0Var2.e = wl0Var.e;
                    wl0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, wl0Var2);
                    gr9Var.A4();
                    if (z2) {
                        kjcVar.O(false);
                        tp9 tp9Var4 = gr9Var.S3;
                        if (tp9Var4 != null) {
                            tp9Var4.h();
                        }
                        gr9Var.post(new bq9(gr9Var, wl0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((cv9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    kjcVar.T();
                    gr9Var.x4(i3);
                    int indexOf2 = arrayList.indexOf(wl0Var2);
                    if (indexOf2 < 0) {
                        kjcVar.f();
                    } else {
                        kg9 itemAnimator = gr9Var.getItemAnimator();
                        gr9Var.setItemAnimator(null);
                        kjcVar.i(indexOf2);
                        if (wl0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            kjcVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        gr9Var.post(new cq9(gr9Var, itemAnimator, b));
                    }
                    tp9 tp9Var5 = gr9Var.S3;
                    if (tp9Var5 != null) {
                        tp9Var5.h();
                    }
                    gr9Var.post(new lq9(gr9Var, wl0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void I(vo9 vo9Var, int i, int i2) {
        zu9 zu9Var;
        yvb textSelectionHelper;
        cv9 cv9Var = this.a;
        if (!cv9Var.G && i != i2 && (zu9Var = cv9Var.E) != null && (textSelectionHelper = ((qq9) zu9Var).a.getTextSelectionHelper()) != null) {
            cv9Var.post(new q01(this, vo9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean O1(boolean z) {
        wl0 wl0Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && (wl0Var = cv9Var.y) != null) {
            return ((qq9) zu9Var).a.c4(wl0Var, z);
        }
        return false;
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        wl0 wl0Var;
        ClipData primaryClip;
        int indexOf;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && (wl0Var = cv9Var.y) != null) {
            gr9 gr9Var = ((qq9) zu9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) gr9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = gr9Var.E4(nr9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !gr9.I3((wl0) E4.get(0))) && (indexOf = gr9Var.u3.indexOf(wl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(vo9Var.getSelectionStart(), vo9Var.getSelectionEnd()));
                                boolean S4 = gr9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(vo9Var.getSelectionStart(), vo9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    gr9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        zu9 zu9Var = this.a.E;
        if (zu9Var != null) {
            qq9 qq9Var = (qq9) zu9Var;
            if (charSequence != null && charSequence.length() > 0) {
                qq9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void d(vo9 vo9Var) {
        zu9 zu9Var = this.a.E;
        if (zu9Var != null) {
            gr9 gr9Var = ((qq9) zu9Var).a;
            gr9Var.p4(vo9Var);
            gr9Var.q3.r(vo9Var, true);
        }
    }

    @Override
    public final boolean l() {
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && cv9Var.y != null) {
            return ((qq9) zu9Var).a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        wl0 wl0Var;
        cv9 cv9Var = this.a;
        if (cv9Var.y != null) {
            cv9Var.D(editable);
            cv9Var.K();
            cv9.b(cv9Var.y.b, editable);
            cv9Var.B();
            cv9Var.G();
            int i = 0;
            if (cv9Var.m() && !cv9Var.i()) {
                ((TL_iv.pageBlockBlockquote) cv9Var.y.b).collapsed = false;
            }
            cv9Var.H();
            zu9 zu9Var = cv9Var.E;
            if (zu9Var != null) {
                gr9 gr9Var = ((qq9) zu9Var).a;
                tp9 tp9Var = gr9Var.S3;
                if (tp9Var != null) {
                    tp9Var.g();
                }
                gr9Var.q3.onContentChanged();
            }
            zu9 zu9Var2 = cv9Var.E;
            if (zu9Var2 != null) {
                ((qq9) zu9Var2).a.q3.b(cv9Var, cv9.E(editable.toString()));
            }
            String obj = editable.toString();
            wl0 wl0Var2 = cv9Var.y;
            if (wl0Var2 != null && obj != null && wl0Var2.c == 0 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && cv9Var.E != null) {
                cv9Var.post(new pf4(this, cv9Var.y, i, (byte) 14));
            } else {
                bv9 r = cv9.r(cv9Var.y, editable.toString());
                if (r != null && cv9Var.E != null) {
                    cv9Var.post(new aq9(this, cv9Var.y, r, (byte) 3));
                }
            }
            if (!cv9Var.W && ((wl0Var = cv9Var.y) == null || !(wl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            cv9Var.invalidate();
        }
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        wl0 wl0Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var == null || (wl0Var = cv9Var.y) == null) {
            return false;
        }
        return ((qq9) zu9Var).a.b4(wl0Var, false);
    }

    @Override
    public final void v0() {
        wl0 wl0Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && (wl0Var = cv9Var.y) != null) {
            ((qq9) zu9Var).a.b4(wl0Var, true);
        }
    }

    @Override
    public final void z(int i, int i2) {
        tp9 tp9Var;
        cv9 cv9Var = this.a;
        zu9 zu9Var = cv9Var.E;
        if (zu9Var != null && cv9Var.y != null && (tp9Var = ((qq9) zu9Var).a.S3) != null) {
            tp9Var.f(i, i2);
        }
    }
}
