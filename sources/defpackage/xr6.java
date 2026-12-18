package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class xr6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public xr6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        c23 c23Var;
        boolean z2;
        c23 c23Var2;
        jk j;
        String str2;
        ?? r6;
        c23 c23Var3;
        c23 c23Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        yvc yvcVar;
        ?? r3;
        jk j2;
        String obj;
        int indexOf;
        yvc yvcVar2;
        int b2;
        mca mcaVar;
        String str4;
        boolean z6;
        boolean z7;
        float f2 = 0.0f;
        int i2 = 4;
        long j3 = 0;
        String str5 = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str6 = null;
        jk jkVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                tt6 tt6Var = (tt6) this.b;
                HashMap hashMap = tt6Var.L;
                ArrayList arrayList = tt6Var.K;
                rt6 rt6Var = tt6Var.a;
                ?? r5 = tt6Var.b;
                if (!tt6Var.O) {
                    tt6Var.O = true;
                    String i4 = om8.i(rt6Var.getText().toString(), false);
                    rt6Var.setText(i4);
                    if (i4.length() == 0) {
                        tt6.n(tt6Var, null);
                        r5.setHintText(null);
                        tt6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = ep7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            c23Var2 = (c23) fr1.n(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (c23) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        c23Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            c23Var2 = (c23) list.get(0);
                                        }
                                    } else {
                                        c23Var2 = r13;
                                    }
                                    if (c23Var2 != null) {
                                        rt6Var.setText(substring);
                                        str = i4.substring(i2) + r5.getText().toString();
                                        i4 = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                        r13 = 0;
                                        i3 = 1;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                rt6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        c23 c23Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            c23 c23Var6 = (c23) obj3;
                            if (c23Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (c23Var6.c.equals(i4)) {
                                    if (c23Var5 == null || !c23Var5.c.equals(c23Var6.c)) {
                                        i6 = i8;
                                    }
                                    c23Var5 = c23Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && c23Var5 != null && str == null) {
                            str = i4.substring(c23Var5.c.length()) + r5.getText().toString();
                            i4 = c23Var5.c;
                            rt6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            c23Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ep7.e1().getString("phone_code_last_matched_" + i4, null);
                            c23 c23Var7 = (c23) fr1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    c23 c23Var8 = (c23) obj4;
                                    if (Objects.equals(c23Var8.d, string2)) {
                                        c23Var = c23Var8;
                                        b = 0;
                                    }
                                }
                            }
                            c23Var = c23Var7;
                            b = 0;
                        } else {
                            b = 0;
                            c23Var = (c23) list2.get(0);
                        }
                        if (c23Var != null) {
                            tt6Var.N = true;
                            tt6Var.J = c23Var;
                            tt6Var.u(i4, c23Var);
                            tt6Var.I = b;
                        } else {
                            tt6.n(tt6Var, null);
                            r5.setHintText(null);
                            tt6Var.I = (byte) 2;
                        }
                        if (!z) {
                            rt6Var.setSelection(rt6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    tt6Var.O = z2;
                    return;
                }
                return;
            case 3:
                kk kkVar = kk.a;
                hj7 hj7Var = (hj7) this.b;
                EditTextBoldCursor editTextBoldCursor = hj7Var.o1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = jk.i(editable.toString(), kkVar);
                } else {
                    j = jk.j(0L, kkVar);
                }
                hj7Var.B0(j, false, false, true);
                hj7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 4:
                jy7 jy7Var = (jy7) this.b;
                HashMap hashMap2 = jy7Var.u1;
                ArrayList arrayList2 = jy7Var.t1;
                if (!jy7Var.w1) {
                    jy7Var.w1 = true;
                    String i10 = om8.i(jy7Var.G1.getText().toString(), false);
                    jy7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        jy7Var.A0(null);
                        jy7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        c23Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ep7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        c23Var4 = (c23) fr1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    c23 c23Var9 = (c23) obj5;
                                                    if (Objects.equals(c23Var9.d, string3)) {
                                                        c23Var4 = c23Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c23Var4 = (c23) list3.get(0);
                                    }
                                    if (c23Var4 != null) {
                                        jy7Var.G1.setText(substring2);
                                        str2 = i10.substring(i2) + jy7Var.I1.getText().toString();
                                        i10 = substring2;
                                        r6 = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    str2 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str2 = i10.substring(1) + jy7Var.I1.getText().toString();
                                iy7 iy7Var = jy7Var.G1;
                                i10 = i10.substring(0, 1);
                                iy7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        c23 c23Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            c23 c23Var11 = (c23) obj6;
                            if (c23Var11.c.startsWith(i10)) {
                                i12++;
                                if (c23Var11.c.equals(i10)) {
                                    c23Var10 = c23Var11;
                                }
                            }
                        }
                        if (i12 == 1 && c23Var10 != null && str2 == null) {
                            str2 = i10.substring(c23Var10.c.length()) + jy7Var.I1.getText().toString();
                            iy7 iy7Var2 = jy7Var.G1;
                            String str7 = c23Var10.c;
                            iy7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            c23Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ep7.e1().getString("phone_code_last_matched_" + i10, null);
                            c23Var3 = (c23) fr1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        c23 c23Var12 = (c23) obj7;
                                        if (Objects.equals(c23Var12.d, string4)) {
                                            c23Var3 = c23Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            c23Var3 = (c23) list4.get(0);
                        }
                        if (c23Var3 != null) {
                            jy7Var.y1 = true;
                            jy7Var.B0(i10, c23Var3);
                        } else {
                            jy7Var.A0(null);
                            jy7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            iy7 iy7Var3 = jy7Var.G1;
                            iy7Var3.setSelection(iy7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            jy7Var.I1.requestFocus();
                            jy7Var.I1.setText(str2);
                            iy7 iy7Var4 = jy7Var.I1;
                            iy7Var4.setSelection(iy7Var4.length());
                        }
                    }
                    jy7Var.w1 = false;
                    jy7Var.G0();
                    return;
                }
                return;
            case 5:
                pz7 pz7Var = (pz7) this.b;
                if (pz7Var.Q) {
                    pz7Var.T1(editable.toString().trim());
                    return;
                }
                return;
            case 6:
                q88 q88Var = (q88) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!q88Var.v1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    jkVar = jk.i(str5, kk.b);
                }
                if (!z8) {
                    if (jkVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = jkVar.b;
                }
                q88Var.x0(j3);
                return;
            case 7:
                me8 me8Var = (me8) this.b;
                if (me8Var.r.length() == 4 && hwa.q == 0) {
                    me8Var.n(false);
                    return;
                }
                return;
            case 8:
                qo8 qo8Var = ((so8) this.b).w0;
                if (qo8Var != null) {
                    qo8Var.t(editable);
                    return;
                }
                return;
            case 9:
                lw8 lw8Var = (lw8) this.b;
                int length = lw8Var.a.getText().length();
                fo0 fo0Var = lw8Var.L;
                int i15 = lw8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fo0Var.a(z3, true);
                fo0 fo0Var2 = lw8Var.M;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fo0Var2.a(z4, true);
                lw8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 10:
                tca tcaVar = (tca) this.b;
                ImageView imageView = tcaVar.b;
                uu0 uu0Var = tcaVar.d;
                if (uu0Var.length() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (imageView.getAlpha() == 0.0f) {
                    i3 = 0;
                }
                if (i != i3) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (i != 0) {
                        f2 = 1.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
                    if (i != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f);
                    if (i == 0) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                tcaVar.a(uu0Var.getText().toString());
                return;
            case 11:
                return;
            case 12:
                zga zgaVar = (zga) this.b;
                g00 g00Var = zgaVar.h;
                if (g00Var.getText() != null && cm.M3(g00Var.getText(), null).length() != 0) {
                    str3 = g00Var.getText().toString();
                } else {
                    str3 = null;
                }
                zgaVar.J.u(str3, true, true);
                xha xhaVar = zgaVar.n;
                if (xhaVar != null) {
                    xhaVar.P1(null);
                    zgaVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (g00Var != null) {
                    g00Var.clearAnimation();
                    g00Var.animate().translationX(0.0f).setInterpolator(i83.h).start();
                }
                zgaVar.b(false);
                return;
            case 13:
                ((mia) this.b).k2 = editable.toString();
                mia miaVar = (mia) this.b;
                if (!miaVar.T1) {
                    String str8 = miaVar.p2;
                    String str9 = miaVar.k2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((mia) this.b).V0();
                        mia miaVar2 = (mia) this.b;
                        String str10 = miaVar2.k2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        miaVar2.o2 = z5;
                    }
                    mia miaVar3 = (mia) this.b;
                    String str11 = miaVar3.A2;
                    String str12 = miaVar3.k2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((mia) this.b).U0();
                        mia miaVar4 = (mia) this.b;
                        String str13 = miaVar4.k2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ep7.s1(((mia) this.b).a).q4.T.f)) {
                            z8 = true;
                        }
                        miaVar4.v2 = z8;
                    }
                    kia kiaVar = ((mia) this.b).r2;
                    cm.r(kiaVar);
                    cm.g3(kiaVar, 400L);
                    kia kiaVar2 = ((mia) this.b).C2;
                    cm.r(kiaVar2);
                    cm.g3(kiaVar2, 400L);
                }
                ((mia) this.b).i2.O(true);
                return;
            case 14:
                vja vjaVar = (vja) this.b;
                if (!vjaVar.h && (yvcVar = vjaVar.n) != null && editable != null) {
                    yvcVar.a(editable.toString());
                    return;
                }
                return;
            case 15:
                dla dlaVar = (dla) this.b;
                EditTextBoldCursor editTextBoldCursor2 = dlaVar.l1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = jk.i(editable.toString(), dlaVar.x1.a);
                } else {
                    j2 = jk.j(0L, dlaVar.x1.a);
                }
                dlaVar.y0(j2, false, false, true);
                dlaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 16:
                return;
            case 17:
                rrb rrbVar = (rrb) this.b;
                if (!rrbVar.n && (yvcVar2 = rrbVar.r) != null && editable != null) {
                    yvcVar2.a(editable.toString());
                    return;
                }
                return;
            case 18:
                gxb gxbVar = (gxb) this.b;
                exb exbVar = gxbVar.c;
                if (exbVar != null && exbVar.getVisibility() == 0) {
                    gxbVar.e();
                    return;
                }
                return;
            case 19:
                a2c a2cVar = (a2c) this.b;
                if (!a2cVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    ko koVar = a2cVar.h;
                    if (length2 > 16) {
                        koVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        koVar.setText("");
                    }
                    yvc yvcVar3 = a2cVar.w;
                    if (yvcVar3 != null) {
                        yvcVar3.a(trim);
                    }
                    ug7 ug7Var = a2cVar.n;
                    if (ug7Var != null) {
                        ug7Var.M1 = true;
                        a2cVar.c.D3(ug7Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                o9c o9cVar = (o9c) this.b;
                if (!o9cVar.L) {
                    if (o9cVar.a.length() > 0) {
                        String str14 = "https://" + o9cVar.getMessagesController().S2 + "/addtheme/" + ((Object) o9cVar.a.getText());
                        String a0 = on6.a0("ThemeHelpLink", null, 2131743701, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str14, o9cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        o9cVar.d.setText(TextUtils.concat(o9cVar.K, "\n\n", spannableStringBuilder));
                        return;
                    }
                    o9cVar.d.setText(o9cVar.K);
                    return;
                }
                return;
            case 21:
                String trim2 = editable.toString().trim();
                qgc qgcVar = (qgc) this.b;
                String str15 = qgcVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    qgcVar.n = str5;
                } else {
                    qgcVar.n = "";
                }
                if (!str15.equals(str5)) {
                    oe6 oe6Var = new oe6(1, null);
                    oe6Var.a(qgcVar.n);
                    xq9 xq9Var = qgcVar.w;
                    if (xq9Var != null) {
                        xq9Var.b(oe6Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                fjc fjcVar = (fjc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                fjcVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    fjcVar.P = fjcVar.P.substring(1);
                }
                fjcVar.l(true);
                fjcVar.n();
                return;
            case 23:
                c3b c3bVar = ((TwoStepVerificationActivity) this.b).c;
                if (editable.length() > 0) {
                    z8 = true;
                }
                c3bVar.a(z8, true);
                return;
            case 24:
                evc evcVar = (evc) this.b;
                String obj8 = evcVar.O.getText().toString();
                fvc fvcVar = evcVar.P;
                if (fvcVar.m1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = fvcVar.m1.getAdapter().b();
                }
                fvcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (mcaVar = fvcVar.m1) != null) {
                    gn9 adapter = mcaVar.getAdapter();
                    an9 an9Var = fvcVar.o1;
                    if (adapter != an9Var) {
                        mca mcaVar2 = fvcVar.m1;
                        mcaVar2.a2 = false;
                        mcaVar2.b2 = false;
                        mcaVar2.setAdapter(an9Var);
                        mca mcaVar3 = fvcVar.m1;
                        mcaVar3.a2 = true;
                        mcaVar3.b2 = false;
                        if (b2 == 0) {
                            fvcVar.E0(0);
                        }
                    }
                }
                fvcVar.t1.setVisibility(0);
                return;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    jvc jvcVar = usersSelectActivity.h;
                    boolean z9 = jvcVar.n;
                    if (!z9) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z9) {
                            jvcVar.n = true;
                            jvcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(on6.M0(2131747777, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                jvc jvcVar2 = usersSelectActivity.h;
                if (jvcVar2.n) {
                    jvcVar2.n = false;
                    jvcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(on6.M0(2131747833, null));
                return;
            case 26:
                s8d s8dVar = (s8d) this.b;
                s8dVar.n = editable.toString();
                j8d j8dVar = s8dVar.R;
                if (j8dVar != null) {
                    j8dVar.invalidate();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                ((ffd) this.b).K0();
                return;
            default:
                final nfd nfdVar = (nfd) this.b;
                ArrayList arrayList3 = nfdVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = nfdVar.O;
                if (runnable != null) {
                    cm.r(runnable);
                    nfdVar.O = null;
                }
                if (nfdVar.I != 0) {
                    nfdVar.getConnectionsManager().cancelRequest(nfdVar.I, true);
                    nfdVar.I = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                nfdVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                nfdVar.H = str6;
                final int i16 = nfdVar.N + 1;
                nfdVar.N = i16;
                if (!TextUtils.isEmpty(trim3) && nfdVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                nfdVar.P = z6;
                nfdVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                f71 f71Var = nfdVar.d0;
                if (f71Var != null) {
                    if (nfdVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    f71Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && nfdVar.y == null && nfdVar.H == null) {
                    nfdVar.q0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            nfd nfdVar2 = nfdVar;
                            switch (b3) {
                                case 0:
                                    nfdVar2.n0(i16, trim3);
                                    return;
                                default:
                                    nfdVar2.O = null;
                                    ica icaVar = nfdVar2.x;
                                    int i17 = i16;
                                    icaVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new pvc(nfdVar2, i17, (byte) 7));
                                    return;
                            }
                        }
                    };
                    nfdVar.O = runnable2;
                    cm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    nfdVar.a.k3.O(true);
                    final String str16 = nfdVar.H;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                nfd nfdVar2 = nfdVar;
                                switch (b3) {
                                    case 0:
                                        nfdVar2.n0(i16, str16);
                                        return;
                                    default:
                                        nfdVar2.O = null;
                                        ica icaVar = nfdVar2.x;
                                        int i17 = i16;
                                        icaVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new pvc(nfdVar2, i17, (byte) 7));
                                        return;
                                }
                            }
                        };
                        nfdVar.O = runnable3;
                        cm.g3(runnable3, 300L);
                    }
                }
                nfdVar.w0(true);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yr6 yr6Var = (yr6) obj;
                vr6 vr6Var = yr6Var.y;
                if (yr6Var.x) {
                    yr6Var.removeCallbacks(vr6Var);
                    vr6Var.run();
                    return;
                }
                return;
            case 1:
                ys6 ys6Var = (ys6) obj;
                js6 js6Var = ys6Var.x0;
                if (ys6Var.w0) {
                    ys6Var.removeCallbacks(js6Var);
                    js6Var.run();
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                me8 me8Var = (me8) obj;
                LinkedList linkedList = me8Var.c0;
                LinkedList linkedList2 = me8Var.b0;
                Drawable drawable = me8Var.a;
                if (drawable instanceof rt7) {
                    rt7 rt7Var = (rt7) drawable;
                    rt7Var.A = null;
                    rt7Var.A();
                    float f = rt7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        rt7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        rt7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            me8Var.a(rt7Var);
                            return;
                        }
                        linkedList2.offer(new w37(this, z, rt7Var, (byte) 8));
                        linkedList.offer(Boolean.valueOf(z));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                            Runnable runnable = (Runnable) linkedList2.get(i5);
                            if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                arrayList.add(runnable);
                                arrayList2.add(Integer.valueOf(i5));
                            }
                        }
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj2);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj3).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        p7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 12:
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                z2b z2bVar = (z2b) obj;
                z2bVar.s();
                searchListener = z2bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(z2bVar.s);
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
                return;
            case 20:
                o9c o9cVar = (o9c) obj;
                if (!o9cVar.J) {
                    o9cVar.g0(o9cVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return;
            case 27:
                ((had) obj).a(charSequence.toString());
                return;
            case 28:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
