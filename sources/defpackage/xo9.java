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
public final class xo9 implements ui9 {
    public final cp9 a;

    public xo9(cp9 cp9Var) {
        this.a = cp9Var;
    }

    @Override
    public final boolean E(vi9 vi9Var) {
        ml0 ml0Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var == null || (ml0Var = cp9Var.y) == null) {
            return false;
        }
        return ((rk9) zo9Var).a.W3(ml0Var, false);
    }

    @Override
    public final void F() {
        ml0 ml0Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && (ml0Var = cp9Var.y) != null) {
            ((rk9) zo9Var).a.W3(ml0Var, true);
        }
    }

    @Override
    public final void K(CharSequence charSequence) {
        zo9 zo9Var = this.a.E;
        if (zo9Var != null) {
            rk9 rk9Var = (rk9) zo9Var;
            if (charSequence != null && charSequence.length() > 0) {
                rk9Var.a.w4(charSequence.toString());
            }
        }
    }

    @Override
    public final void M(Editable editable) {
        ml0 ml0Var;
        cp9 cp9Var = this.a;
        if (cp9Var.y != null) {
            cp9Var.D(editable);
            cp9Var.K();
            cp9.b(cp9Var.y.b, editable);
            cp9Var.B();
            cp9Var.G();
            int i = 0;
            if (cp9Var.m() && !cp9Var.i()) {
                ((TL_iv.pageBlockBlockquote) cp9Var.y.b).collapsed = false;
            }
            cp9Var.H();
            zo9 zo9Var = cp9Var.E;
            if (zo9Var != null) {
                hl9 hl9Var = ((rk9) zo9Var).a;
                uj9 uj9Var = hl9Var.R3;
                if (uj9Var != null) {
                    uj9Var.g();
                }
                hl9Var.p3.onContentChanged();
            }
            zo9 zo9Var2 = cp9Var.E;
            if (zo9Var2 != null) {
                ((rk9) zo9Var2).a.p3.b(cp9Var, cp9.E(editable.toString()));
            }
            String obj = editable.toString();
            ml0 ml0Var2 = cp9Var.y;
            if (ml0Var2 != null && obj != null && ml0Var2.c == 0 && (ml0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && cp9Var.E != null) {
                cp9Var.post(new vc4(this, cp9Var.y, i, (byte) 14));
            } else {
                bp9 r = cp9.r(cp9Var.y, editable.toString());
                if (r != null && cp9Var.E != null) {
                    cp9Var.post(new bd8(this, cp9Var.y, r, (byte) 23));
                }
            }
            if (!cp9Var.W && ((ml0Var = cp9Var.y) == null || !(ml0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            cp9Var.invalidate();
        }
    }

    @Override
    public final void P(vi9 vi9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        vi9 editText;
        Editable text;
        cp9 cp9Var = this.a;
        if (cp9Var.E != null && cp9Var.y != null) {
            String obj = vi9Var.getText().toString();
            ((rk9) cp9Var.E).a.p3.b(cp9Var, null);
            String E = cp9.E(obj);
            if (E != null) {
                ArrayList a = ci9.a(E);
                if (!a.isEmpty()) {
                    cp9Var.C((ci9) a.get(0));
                    return;
                }
            }
            int p = cp9.p(vi9Var.getText().toString());
            if (p != 0) {
                ((rk9) cp9Var.E).c(cp9Var.y, p);
                return;
            }
            bp9 q = cp9.q(cp9Var.y, vi9Var.getText().toString());
            if (q != null) {
                ((rk9) cp9Var.E).d(cp9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((cp9Var.y.b instanceof TL_iv.pageBlockPullquote) && cp9Var.f.length() > 0) {
                cp9Var.f();
            } else {
                zo9 zo9Var = cp9Var.E;
                ml0 ml0Var = cp9Var.y;
                hl9 hl9Var = ((rk9) zo9Var).a;
                ArrayList arrayList = hl9Var.x4;
                ncc nccVar = hl9Var.g3;
                ArrayList arrayList2 = hl9Var.t3;
                int indexOf = arrayList2.indexOf(ml0Var);
                if (indexOf >= 0) {
                    uj9 uj9Var = hl9Var.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    View E1 = hl9Var.E1(ml0Var);
                    boolean z3 = E1 instanceof cp9;
                    if (z3) {
                        vi9 editText2 = ((cp9) E1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = cp9.z(ml0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!ml0Var.k.isEmpty()) {
                            ArrayList arrayList3 = ml0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            hl9Var.v4();
                            nccVar.O(false);
                            uj9 uj9Var2 = hl9Var.R3;
                            if (uj9Var2 != null) {
                                uj9Var2.h();
                            }
                            hl9Var.post(new bk9(hl9Var, ml0Var, (byte) 27));
                            return;
                        } else if (ml0Var.c > 0) {
                            hl9Var.r2(indexOf);
                            hl9Var.v4();
                            nccVar.O(false);
                            uj9 uj9Var3 = hl9Var.R3;
                            if (uj9Var3 != null) {
                                uj9Var3.h();
                            }
                            hl9Var.post(new bk9(hl9Var, ml0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    ArrayList arrayList4 = ml0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = ei9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) ml0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            hl9Var.u3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        ml0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    cp9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    cp9.b(pageblockparagraph, subSequence2);
                    int i2 = ml0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    ml0 ml0Var2 = new ml0(pageblockparagraph, ml0Var.c, i2);
                    ml0Var2.e = ml0Var.e;
                    ml0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, ml0Var2);
                    hl9Var.v4();
                    if (z2) {
                        nccVar.O(false);
                        uj9 uj9Var4 = hl9Var.R3;
                        if (uj9Var4 != null) {
                            uj9Var4.h();
                        }
                        hl9Var.post(new bk9(hl9Var, ml0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((cp9) E1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.j2 = z;
                        text.delete(length, text.length());
                        editText.j2 = false;
                    }
                    nccVar.T();
                    hl9Var.s4(i3);
                    int indexOf2 = arrayList.indexOf(ml0Var2);
                    if (indexOf2 < 0) {
                        nccVar.f();
                    } else {
                        fa9 itemAnimator = hl9Var.getItemAnimator();
                        hl9Var.setItemAnimator(null);
                        nccVar.i(indexOf2);
                        if (ml0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            nccVar.l(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        hl9Var.post(new ck9(hl9Var, itemAnimator, b));
                    }
                    uj9 uj9Var5 = hl9Var.R3;
                    if (uj9Var5 != null) {
                        uj9Var5.h();
                    }
                    hl9Var.post(new lk9(hl9Var, ml0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean S(boolean z) {
        ml0 ml0Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && (ml0Var = cp9Var.y) != null) {
            return ((rk9) zo9Var).a.X3(ml0Var, z);
        }
        return false;
    }

    @Override
    public final void e(vi9 vi9Var) {
        zo9 zo9Var = this.a.E;
        if (zo9Var != null) {
            hl9 hl9Var = ((rk9) zo9Var).a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override
    public final boolean h() {
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && cp9Var.y != null) {
            return ((rk9) zo9Var).a.X4();
        }
        return false;
    }

    @Override
    public final void m(int i, int i2) {
        uj9 uj9Var;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && cp9Var.y != null && (uj9Var = ((rk9) zo9Var).a.R3) != null) {
            uj9Var.f(i, i2);
        }
    }

    @Override
    public final void q(vi9 vi9Var, int i, int i2) {
        zo9 zo9Var;
        cpb textSelectionHelper;
        cp9 cp9Var = this.a;
        if (!cp9Var.G && i != i2 && (zo9Var = cp9Var.E) != null && (textSelectionHelper = ((rk9) zo9Var).a.getTextSelectionHelper()) != null) {
            cp9Var.post(new h01(this, vi9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean v(vi9 vi9Var) {
        ml0 ml0Var;
        ClipData primaryClip;
        int indexOf;
        cp9 cp9Var = this.a;
        zo9 zo9Var = cp9Var.E;
        if (zo9Var != null && (ml0Var = cp9Var.y) != null) {
            hl9 hl9Var = ((rk9) zo9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) hl9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList z4 = hl9Var.z4(ol9.z(htmlText, hashMap));
                            if (!z4.isEmpty() && ((z4.size() != 1 || !hl9.D3((ml0) z4.get(0))) && (indexOf = hl9Var.t3.indexOf(ml0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(vi9Var.getSelectionStart(), vi9Var.getSelectionEnd()));
                                boolean N4 = hl9Var.N4(indexOf, indexOf, max, Math.max(max, Math.max(vi9Var.getSelectionStart(), vi9Var.getSelectionEnd())), z4);
                                if (N4 && !hashMap.isEmpty()) {
                                    hl9Var.u3.putAll(hashMap);
                                }
                                return N4;
                            }
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
