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
public final class zq9 implements wk9 {
    public final er9 a;

    public zq9(er9 er9Var) {
        this.a = er9Var;
    }

    @Override
    public final boolean H(xk9 xk9Var) {
        xk0 xk0Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var == null || (xk0Var = er9Var.y) == null) {
            return false;
        }
        return ((sm9) br9Var).a.a4(xk0Var, false);
    }

    @Override
    public final void I() {
        xk0 xk0Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && (xk0Var = er9Var.y) != null) {
            ((sm9) br9Var).a.a4(xk0Var, true);
        }
    }

    @Override
    public final void P(CharSequence charSequence) {
        br9 br9Var = this.a.E;
        if (br9Var != null) {
            sm9 sm9Var = (sm9) br9Var;
            if (charSequence != null && charSequence.length() > 0) {
                sm9Var.a.A4(charSequence.toString());
            }
        }
    }

    @Override
    public final void T(Editable editable) {
        xk0 xk0Var;
        er9 er9Var = this.a;
        if (er9Var.y != null) {
            er9Var.D(editable);
            er9Var.K();
            er9.b(er9Var.y.b, editable);
            er9Var.B();
            er9Var.G();
            int i = 0;
            if (er9Var.m() && !er9Var.i()) {
                ((TL_iv.pageBlockBlockquote) er9Var.y.b).collapsed = false;
            }
            er9Var.H();
            br9 br9Var = er9Var.E;
            if (br9Var != null) {
                in9 in9Var = ((sm9) br9Var).a;
                vl9 vl9Var = in9Var.R3;
                if (vl9Var != null) {
                    vl9Var.g();
                }
                in9Var.p3.onContentChanged();
            }
            br9 br9Var2 = er9Var.E;
            if (br9Var2 != null) {
                ((sm9) br9Var2).a.p3.b(er9Var, er9.E(editable.toString()));
            }
            String obj = editable.toString();
            xk0 xk0Var2 = er9Var.y;
            if (xk0Var2 != null && obj != null && xk0Var2.c == 0 && (xk0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && er9Var.E != null) {
                er9Var.post(new pd4(this, er9Var.y, i, (byte) 14));
            } else {
                dr9 r = er9.r(er9Var.y, editable.toString());
                if (r != null && er9Var.E != null) {
                    er9Var.post(new la8(this, er9Var.y, r, (byte) 29));
                }
            }
            if (!er9Var.W && ((xk0Var = er9Var.y) == null || !(xk0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            er9Var.invalidate();
        }
    }

    @Override
    public final void W(xk9 xk9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        xk9 editText;
        Editable text;
        er9 er9Var = this.a;
        if (er9Var.E != null && er9Var.y != null) {
            String obj = xk9Var.getText().toString();
            ((sm9) er9Var.E).a.p3.b(er9Var, null);
            String E = er9.E(obj);
            if (E != null) {
                ArrayList a = fk9.a(E);
                if (!a.isEmpty()) {
                    er9Var.C((fk9) a.get(0));
                    return;
                }
            }
            int p = er9.p(xk9Var.getText().toString());
            if (p != 0) {
                ((sm9) er9Var.E).c(er9Var.y, p);
                return;
            }
            dr9 q = er9.q(er9Var.y, xk9Var.getText().toString());
            if (q != null) {
                ((sm9) er9Var.E).d(er9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((er9Var.y.b instanceof TL_iv.pageBlockPullquote) && er9Var.f.length() > 0) {
                er9Var.f();
            } else {
                br9 br9Var = er9Var.E;
                xk0 xk0Var = er9Var.y;
                in9 in9Var = ((sm9) br9Var).a;
                ArrayList arrayList = in9Var.x4;
                qec qecVar = in9Var.g3;
                ArrayList arrayList2 = in9Var.t3;
                int indexOf = arrayList2.indexOf(xk0Var);
                if (indexOf >= 0) {
                    vl9 vl9Var = in9Var.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    View I1 = in9Var.I1(xk0Var);
                    boolean z3 = I1 instanceof er9;
                    if (z3) {
                        xk9 editText2 = ((er9) I1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = er9.z(xk0Var.b);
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
                            in9Var.z4();
                            qecVar.O(false);
                            vl9 vl9Var2 = in9Var.R3;
                            if (vl9Var2 != null) {
                                vl9Var2.h();
                            }
                            in9Var.post(new cm9(in9Var, xk0Var, (byte) 27));
                            return;
                        } else if (xk0Var.c > 0) {
                            in9Var.v2(indexOf);
                            in9Var.z4();
                            qecVar.O(false);
                            vl9 vl9Var3 = in9Var.R3;
                            if (vl9Var3 != null) {
                                vl9Var3.h();
                            }
                            in9Var.post(new cm9(in9Var, xk0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    ArrayList arrayList4 = xk0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = hk9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) xk0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            in9Var.u3.put(Long.valueOf(a2), richText);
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
                    er9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    er9.b(pageblockparagraph, subSequence2);
                    int i2 = xk0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    xk0 xk0Var2 = new xk0(pageblockparagraph, xk0Var.c, i2);
                    xk0Var2.e = xk0Var.e;
                    xk0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, xk0Var2);
                    in9Var.z4();
                    if (z2) {
                        qecVar.O(false);
                        vl9 vl9Var4 = in9Var.R3;
                        if (vl9Var4 != null) {
                            vl9Var4.h();
                        }
                        in9Var.post(new cm9(in9Var, xk0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((er9) I1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    qecVar.T();
                    in9Var.w4(i3);
                    int indexOf2 = arrayList.indexOf(xk0Var2);
                    if (indexOf2 < 0) {
                        qecVar.f();
                    } else {
                        hc9 itemAnimator = in9Var.getItemAnimator();
                        in9Var.setItemAnimator(null);
                        qecVar.i(indexOf2);
                        if (xk0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            qecVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        in9Var.post(new dm9(in9Var, itemAnimator, b));
                    }
                    vl9 vl9Var5 = in9Var.R3;
                    if (vl9Var5 != null) {
                        vl9Var5.h();
                    }
                    in9Var.post(new mm9(in9Var, xk0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean Y(boolean z) {
        xk0 xk0Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && (xk0Var = er9Var.y) != null) {
            return ((sm9) br9Var).a.b4(xk0Var, z);
        }
        return false;
    }

    @Override
    public final void e(xk9 xk9Var) {
        br9 br9Var = this.a.E;
        if (br9Var != null) {
            in9 in9Var = ((sm9) br9Var).a;
            in9Var.o4(xk9Var);
            in9Var.p3.g(xk9Var, true);
        }
    }

    @Override
    public final boolean h() {
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && er9Var.y != null) {
            return ((sm9) br9Var).a.b5();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        vl9 vl9Var;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && er9Var.y != null && (vl9Var = ((sm9) br9Var).a.R3) != null) {
            vl9Var.f(i, i2);
        }
    }

    @Override
    public final void u(xk9 xk9Var, int i, int i2) {
        br9 br9Var;
        grb textSelectionHelper;
        er9 er9Var = this.a;
        if (!er9Var.G && i != i2 && (br9Var = er9Var.E) != null && (textSelectionHelper = ((sm9) br9Var).a.getTextSelectionHelper()) != null) {
            er9Var.post(new tz0(this, xk9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean z(xk9 xk9Var) {
        xk0 xk0Var;
        ClipData primaryClip;
        int indexOf;
        er9 er9Var = this.a;
        br9 br9Var = er9Var.E;
        if (br9Var != null && (xk0Var = er9Var.y) != null) {
            in9 in9Var = ((sm9) br9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) in9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList D4 = in9Var.D4(pn9.z(htmlText, hashMap));
                            if (!D4.isEmpty() && ((D4.size() != 1 || !in9.H3((xk0) D4.get(0))) && (indexOf = in9Var.t3.indexOf(xk0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(xk9Var.getSelectionStart(), xk9Var.getSelectionEnd()));
                                boolean R4 = in9Var.R4(indexOf, indexOf, max, Math.max(max, Math.max(xk9Var.getSelectionStart(), xk9Var.getSelectionEnd())), D4);
                                if (R4 && !hashMap.isEmpty()) {
                                    in9Var.u3.putAll(hashMap);
                                }
                                return R4;
                            }
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
