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
public final class yq9 implements vk9 {
    public final dr9 a;

    public yq9(dr9 dr9Var) {
        this.a = dr9Var;
    }

    @Override
    public final boolean H(wk9 wk9Var) {
        xk0 xk0Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var == null || (xk0Var = dr9Var.y) == null) {
            return false;
        }
        return ((rm9) ar9Var).a.a4(xk0Var, false);
    }

    @Override
    public final void I() {
        xk0 xk0Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && (xk0Var = dr9Var.y) != null) {
            ((rm9) ar9Var).a.a4(xk0Var, true);
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        ar9 ar9Var = this.a.E;
        if (ar9Var != null) {
            rm9 rm9Var = (rm9) ar9Var;
            if (charSequence != null && charSequence.length() > 0) {
                rm9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        xk0 xk0Var;
        dr9 dr9Var = this.a;
        if (dr9Var.y != null) {
            dr9Var.D(editable);
            dr9Var.K();
            dr9.b(dr9Var.y.b, editable);
            dr9Var.B();
            dr9Var.G();
            int i = 0;
            if (dr9Var.m() && !dr9Var.i()) {
                ((TL_iv.pageBlockBlockquote) dr9Var.y.b).collapsed = false;
            }
            dr9Var.H();
            ar9 ar9Var = dr9Var.E;
            if (ar9Var != null) {
                hn9 hn9Var = ((rm9) ar9Var).a;
                ul9 ul9Var = hn9Var.R3;
                if (ul9Var != null) {
                    ul9Var.g();
                }
                hn9Var.p3.onContentChanged();
            }
            ar9 ar9Var2 = dr9Var.E;
            if (ar9Var2 != null) {
                ((rm9) ar9Var2).a.p3.b(dr9Var, dr9.E(editable.toString()));
            }
            String obj = editable.toString();
            xk0 xk0Var2 = dr9Var.y;
            if (xk0Var2 != null && obj != null && xk0Var2.c == 0 && (xk0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && dr9Var.E != null) {
                dr9Var.post(new qd4(this, dr9Var.y, i, (byte) 14));
            } else {
                cr9 r = dr9.r(dr9Var.y, editable.toString());
                if (r != null && dr9Var.E != null) {
                    dr9Var.post(new pa8(this, dr9Var.y, r, (byte) 28));
                }
            }
            if (!dr9Var.W && ((xk0Var = dr9Var.y) == null || !(xk0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            dr9Var.invalidate();
        }
    }

    @Override
    public final void W(wk9 wk9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        wk9 editText;
        Editable text;
        dr9 dr9Var = this.a;
        if (dr9Var.E != null && dr9Var.y != null) {
            String obj = wk9Var.getText().toString();
            ((rm9) dr9Var.E).a.p3.b(dr9Var, null);
            String E = dr9.E(obj);
            if (E != null) {
                ArrayList a = ek9.a(E);
                if (!a.isEmpty()) {
                    dr9Var.C((ek9) a.get(0));
                    return;
                }
            }
            int p = dr9.p(wk9Var.getText().toString());
            if (p != 0) {
                ((rm9) dr9Var.E).c(dr9Var.y, p);
                return;
            }
            cr9 q = dr9.q(dr9Var.y, wk9Var.getText().toString());
            if (q != null) {
                ((rm9) dr9Var.E).d(dr9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((dr9Var.y.b instanceof TL_iv.pageBlockPullquote) && dr9Var.f.length() > 0) {
                dr9Var.f();
            } else {
                ar9 ar9Var = dr9Var.E;
                xk0 xk0Var = dr9Var.y;
                hn9 hn9Var = ((rm9) ar9Var).a;
                ArrayList arrayList = hn9Var.x4;
                oec oecVar = hn9Var.g3;
                ArrayList arrayList2 = hn9Var.t3;
                int indexOf = arrayList2.indexOf(xk0Var);
                if (indexOf >= 0) {
                    ul9 ul9Var = hn9Var.R3;
                    if (ul9Var != null) {
                        ul9Var.d();
                    }
                    View I1 = hn9Var.I1(xk0Var);
                    boolean z3 = I1 instanceof dr9;
                    if (z3) {
                        wk9 editText2 = ((dr9) I1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = dr9.z(xk0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!xk0Var.k.isEmpty()) {
                            ArrayList arrayList3 = xk0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            hn9Var.z4();
                            oecVar.O(false);
                            ul9 ul9Var2 = hn9Var.R3;
                            if (ul9Var2 != null) {
                                ul9Var2.h();
                            }
                            hn9Var.post(new bm9(hn9Var, xk0Var, (byte) 27));
                            return;
                        } else if (xk0Var.c > 0) {
                            hn9Var.v2(indexOf);
                            hn9Var.z4();
                            oecVar.O(false);
                            ul9 ul9Var3 = hn9Var.R3;
                            if (ul9Var3 != null) {
                                ul9Var3.h();
                            }
                            hn9Var.post(new bm9(hn9Var, xk0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    ArrayList arrayList4 = xk0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = gk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) xk0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            hn9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        xk0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    dr9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    dr9.b(pageblockparagraph, subSequence2);
                    int i2 = xk0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    xk0 xk0Var2 = new xk0(pageblockparagraph, xk0Var.c, i2);
                    xk0Var2.e = xk0Var.e;
                    xk0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, xk0Var2);
                    hn9Var.z4();
                    if (z2) {
                        oecVar.O(false);
                        ul9 ul9Var4 = hn9Var.R3;
                        if (ul9Var4 != null) {
                            ul9Var4.h();
                        }
                        hn9Var.post(new bm9(hn9Var, xk0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((dr9) I1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    oecVar.T();
                    hn9Var.w4(i3);
                    int indexOf2 = arrayList.indexOf(xk0Var2);
                    if (indexOf2 < 0) {
                        oecVar.f();
                    } else {
                        gc9 itemAnimator = hn9Var.getItemAnimator();
                        hn9Var.setItemAnimator(null);
                        oecVar.i(indexOf2);
                        if (xk0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            oecVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        hn9Var.post(new cm9(hn9Var, itemAnimator, b));
                    }
                    ul9 ul9Var5 = hn9Var.R3;
                    if (ul9Var5 != null) {
                        ul9Var5.h();
                    }
                    hn9Var.post(new lm9(hn9Var, xk0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        xk0 xk0Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && (xk0Var = dr9Var.y) != null) {
            return ((rm9) ar9Var).a.b4(xk0Var, z);
        }
        return false;
    }

    @Override
    public final void e(wk9 wk9Var) {
        ar9 ar9Var = this.a.E;
        if (ar9Var != null) {
            hn9 hn9Var = ((rm9) ar9Var).a;
            hn9Var.o4(wk9Var);
            hn9Var.p3.g(wk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && dr9Var.y != null) {
            return ((rm9) ar9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        ul9 ul9Var;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && dr9Var.y != null && (ul9Var = ((rm9) ar9Var).a.R3) != null) {
            ul9Var.f(i, i2);
        }
    }

    @Override
    public final void u(wk9 wk9Var, int i, int i2) {
        ar9 ar9Var;
        erb textSelectionHelper;
        dr9 dr9Var = this.a;
        if (!dr9Var.G && i != i2 && (ar9Var = dr9Var.E) != null && (textSelectionHelper = ((rm9) ar9Var).a.getTextSelectionHelper()) != null) {
            dr9Var.post(new tz0(this, wk9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(wk9 wk9Var) {
        xk0 xk0Var;
        ClipData primaryClip;
        int indexOf;
        dr9 dr9Var = this.a;
        ar9 ar9Var = dr9Var.E;
        if (ar9Var != null && (xk0Var = dr9Var.y) != null) {
            hn9 hn9Var = ((rm9) ar9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) hn9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList D4 = hn9Var.D4(on9.z(htmlText, hashMap));
                            if (!D4.isEmpty() && ((D4.size() != 1 || !hn9.H3((xk0) D4.get(0))) && (indexOf = hn9Var.t3.indexOf(xk0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(wk9Var.getSelectionStart(), wk9Var.getSelectionEnd()));
                                boolean R4 = hn9Var.R4(indexOf, indexOf, max, Math.max(max, Math.max(wk9Var.getSelectionStart(), wk9Var.getSelectionEnd())), D4);
                                if (R4 && !hashMap.isEmpty()) {
                                    hn9Var.u3.putAll(hashMap);
                                }
                                return R4;
                            }
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
