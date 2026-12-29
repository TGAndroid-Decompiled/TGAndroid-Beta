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
public final class wv9 implements vp9 {
    public final bw9 a;

    public wv9(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override
    public final void C1(wp9 wp9Var) {
        int length;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        boolean z2;
        byte b;
        int i;
        wp9 editText;
        Editable text;
        bw9 bw9Var = this.a;
        if (bw9Var.H != null && bw9Var.y != null) {
            String obj = wp9Var.getText().toString();
            ((pr9) bw9Var.H).a.s3.c(bw9Var, null);
            String E = bw9.E(obj);
            if (E != null) {
                ArrayList a = ep9.a(E);
                if (!a.isEmpty()) {
                    bw9Var.C((ep9) a.get(0));
                    return;
                }
            }
            int p = bw9.p(wp9Var.getText().toString());
            if (p != 0) {
                ((pr9) bw9Var.H).c(bw9Var.y, p);
                return;
            }
            aw9 q = bw9.q(bw9Var.y, wp9Var.getText().toString());
            if (q != null) {
                ((pr9) bw9Var.H).d(bw9Var.y, q.a, q.b, q.c, q.d, q.e);
            } else if ((bw9Var.y.b instanceof TL_iv.pageBlockPullquote) && bw9Var.f.length() > 0) {
                bw9Var.f();
            } else {
                yv9 yv9Var = bw9Var.H;
                nm0 nm0Var = bw9Var.y;
                fs9 fs9Var = ((pr9) yv9Var).a;
                ArrayList arrayList = fs9Var.A4;
                f8f f8fVar = fs9Var.j3;
                ArrayList arrayList2 = fs9Var.w3;
                int indexOf = arrayList2.indexOf(nm0Var);
                if (indexOf >= 0) {
                    uq9 uq9Var = fs9Var.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    View L1 = fs9Var.L1(nm0Var);
                    boolean z3 = L1 instanceof bw9;
                    if (z3) {
                        wp9 editText2 = ((bw9) L1).getEditText();
                        Editable text2 = editText2.getText();
                        length = editText2.getSelectionEnd();
                        spannableStringBuilder = text2;
                    } else {
                        SpannableStringBuilder z4 = bw9.z(nm0Var.b);
                        length = z4.length();
                        spannableStringBuilder = z4;
                    }
                    if (length < 0 || length > spannableStringBuilder.length()) {
                        length = spannableStringBuilder.length();
                    }
                    if (spannableStringBuilder.length() == 0) {
                        if (!nm0Var.k.isEmpty()) {
                            ArrayList arrayList3 = nm0Var.k;
                            arrayList3.remove(arrayList3.size() - 1);
                            fs9Var.C4();
                            f8fVar.O(false);
                            uq9 uq9Var2 = fs9Var.U3;
                            if (uq9Var2 != null) {
                                uq9Var2.h();
                            }
                            fs9Var.post(new br9(fs9Var, nm0Var, (byte) 27));
                            return;
                        } else if (nm0Var.c > 0) {
                            fs9Var.y2(indexOf);
                            fs9Var.C4();
                            f8fVar.O(false);
                            uq9 uq9Var3 = fs9Var.U3;
                            if (uq9Var3 != null) {
                                uq9Var3.h();
                            }
                            fs9Var.post(new br9(fs9Var, nm0Var, (byte) 28));
                            return;
                        }
                    }
                    CharSequence subSequence = spannableStringBuilder.subSequence(0, length);
                    CharSequence subSequence2 = spannableStringBuilder.subSequence(length, spannableStringBuilder.length());
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    ArrayList arrayList4 = nm0Var.k;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                        long a2 = gp9.a();
                        TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) nm0Var.b).caption;
                        if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                            z = true;
                            fs9Var.x3.put(Long.valueOf(a2), richText);
                        } else {
                            z = true;
                        }
                        arrayList4.add(Long.valueOf(a2));
                        pageBlock = new TL_iv.pageBlockParagraph();
                        nm0Var.b = pageBlock;
                        z2 = z;
                    } else {
                        z = true;
                        z2 = false;
                    }
                    bw9.b(pageBlock, subSequence);
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    bw9.b(pageblockparagraph, subSequence2);
                    int i2 = nm0Var.d;
                    if (i2 > 0) {
                        i2++;
                    }
                    nm0 nm0Var2 = new nm0(pageblockparagraph, nm0Var.c, i2);
                    nm0Var2.e = nm0Var.e;
                    nm0Var2.k.addAll(arrayList4);
                    int i3 = indexOf + 1;
                    arrayList2.add(i3, nm0Var2);
                    fs9Var.C4();
                    if (z2) {
                        f8fVar.O(false);
                        uq9 uq9Var4 = fs9Var.U3;
                        if (uq9Var4 != null) {
                            uq9Var4.h();
                        }
                        fs9Var.post(new br9(fs9Var, nm0Var2, (byte) 29));
                        return;
                    }
                    if (z3 && (text = (editText = ((bw9) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                        editText.m2 = z;
                        text.delete(length, text.length());
                        editText.m2 = false;
                    }
                    f8fVar.T();
                    fs9Var.z4(i3);
                    int indexOf2 = arrayList.indexOf(nm0Var2);
                    if (indexOf2 < 0) {
                        f8fVar.f();
                    } else {
                        lh9 itemAnimator = fs9Var.getItemAnimator();
                        fs9Var.setItemAnimator(null);
                        f8fVar.i(indexOf2);
                        if (nm0Var.d > 0 && (i = indexOf2 + 1) < arrayList.size()) {
                            b = 1;
                            f8fVar.m(i, (arrayList.size() - indexOf2) - 1);
                        } else {
                            b = 1;
                        }
                        fs9Var.post(new cr9(fs9Var, itemAnimator, b));
                    }
                    uq9 uq9Var5 = fs9Var.U3;
                    if (uq9Var5 != null) {
                        uq9Var5.h();
                    }
                    fs9Var.post(new kr9(fs9Var, nm0Var2, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void D(wp9 wp9Var, int i, int i2) {
        yv9 yv9Var;
        yje textSelectionHelper;
        bw9 bw9Var = this.a;
        if (!bw9Var.J && i != i2 && (yv9Var = bw9Var.H) != null && (textSelectionHelper = ((pr9) yv9Var).a.getTextSelectionHelper()) != null) {
            bw9Var.post(new z01(this, wp9Var, i2, textSelectionHelper, i, (byte) 6));
        }
    }

    @Override
    public final boolean F1(boolean z) {
        nm0 nm0Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && (nm0Var = bw9Var.y) != null) {
            return ((pr9) yv9Var).a.e4(nm0Var, z);
        }
        return false;
    }

    @Override
    public final void I0(CharSequence charSequence) {
        yv9 yv9Var = this.a.H;
        if (yv9Var != null) {
            pr9 pr9Var = (pr9) yv9Var;
            if (charSequence != null && charSequence.length() > 0) {
                pr9Var.a.D4(charSequence.toString());
            }
        }
    }

    @Override
    public final boolean M(wp9 wp9Var) {
        nm0 nm0Var;
        ClipData primaryClip;
        int indexOf;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && (nm0Var = bw9Var.y) != null) {
            fs9 fs9Var = ((pr9) yv9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) fs9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = fs9Var.G4(ms9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !fs9.K3((nm0) G4.get(0))) && (indexOf = fs9Var.w3.indexOf(nm0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(wp9Var.getSelectionStart(), wp9Var.getSelectionEnd()));
                                boolean U4 = fs9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(wp9Var.getSelectionStart(), wp9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    fs9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public final void a(wp9 wp9Var) {
        yv9 yv9Var = this.a.H;
        if (yv9Var != null) {
            fs9 fs9Var = ((pr9) yv9Var).a;
            fs9Var.r4(wp9Var);
            fs9Var.s3.L(wp9Var, true);
        }
    }

    @Override
    public final boolean h() {
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && bw9Var.y != null) {
            return ((pr9) yv9Var).a.e5();
        }
        return false;
    }

    @Override
    public final void i1(Editable editable) {
        nm0 nm0Var;
        bw9 bw9Var = this.a;
        if (bw9Var.y != null) {
            bw9Var.D(editable);
            bw9Var.K();
            bw9.b(bw9Var.y.b, editable);
            bw9Var.B();
            bw9Var.G();
            int i = 0;
            if (bw9Var.m() && !bw9Var.j()) {
                ((TL_iv.pageBlockBlockquote) bw9Var.y.b).collapsed = false;
            }
            bw9Var.H();
            yv9 yv9Var = bw9Var.H;
            if (yv9Var != null) {
                fs9 fs9Var = ((pr9) yv9Var).a;
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.g();
                }
                fs9Var.s3.onContentChanged();
            }
            yv9 yv9Var2 = bw9Var.H;
            if (yv9Var2 != null) {
                ((pr9) yv9Var2).a.s3.c(bw9Var, bw9.E(editable.toString()));
            }
            String obj = editable.toString();
            nm0 nm0Var2 = bw9Var.y;
            if (nm0Var2 != null && obj != null && nm0Var2.c == 0 && (nm0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i != 0 && bw9Var.H != null) {
                bw9Var.post(new lg4(this, bw9Var.y, i, (byte) 14));
            } else {
                aw9 r = bw9.r(bw9Var.y, editable.toString());
                if (r != null && bw9Var.H != null) {
                    bw9Var.post(new e49(this, bw9Var.y, r, (byte) 12));
                }
            }
            if (!bw9Var.c0 && ((nm0Var = bw9Var.y) == null || !(nm0Var.b instanceof TL_iv.pageBlockPullquote))) {
                return;
            }
            bw9Var.invalidate();
        }
    }

    @Override
    public final boolean p0(wp9 wp9Var) {
        nm0 nm0Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var == null || (nm0Var = bw9Var.y) == null) {
            return false;
        }
        return ((pr9) yv9Var).a.d4(nm0Var, false);
    }

    @Override
    public final void q0() {
        nm0 nm0Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && (nm0Var = bw9Var.y) != null) {
            ((pr9) yv9Var).a.d4(nm0Var, true);
        }
    }

    @Override
    public final void x(int i, int i2) {
        uq9 uq9Var;
        bw9 bw9Var = this.a;
        yv9 yv9Var = bw9Var.H;
        if (yv9Var != null && bw9Var.y != null && (uq9Var = ((pr9) yv9Var).a.U3) != null) {
            uq9Var.f(i, i2);
        }
    }
}
