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
public final class xj6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public xj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        ry2 ry2Var;
        boolean z2;
        ry2 ry2Var2;
        oj j;
        String str2;
        ?? r6;
        ry2 ry2Var3;
        ry2 ry2Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        ngc ngcVar;
        ?? r3;
        oj j2;
        String obj;
        int indexOf;
        ngc ngcVar2;
        int b2;
        yz9 yz9Var;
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
        oj ojVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                zj6 zj6Var = (zj6) this.b;
                HashMap hashMap = zj6Var.I;
                ArrayList arrayList = zj6Var.H;
                wj6 wj6Var = zj6Var.a;
                ?? r5 = zj6Var.b;
                if (!zj6Var.L) {
                    zj6Var.L = true;
                    String h = ka8.h(wj6Var.getText().toString(), false);
                    wj6Var.setText(h);
                    if (h.length() == 0) {
                        zj6.n(zj6Var, null);
                        r5.setHintText(null);
                        zj6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (h.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = h.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = ef7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            ry2Var2 = (ry2) dp1.m(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    r13 = (ry2) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        ry2Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            ry2Var2 = (ry2) list.get(0);
                                        }
                                    } else {
                                        ry2Var2 = r13;
                                    }
                                    if (ry2Var2 != null) {
                                        wj6Var.setText(substring);
                                        str = h.substring(i2) + r5.getText().toString();
                                        h = substring;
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
                                str = h.substring(1) + r5.getText().toString();
                                h = h.substring(0, 1);
                                wj6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        ry2 ry2Var5 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            ry2 ry2Var6 = (ry2) obj3;
                            if (ry2Var6.c.startsWith(h)) {
                                int i7 = i5 + 1;
                                if (ry2Var6.c.equals(h)) {
                                    if (ry2Var5 == null || !ry2Var5.c.equals(ry2Var6.c)) {
                                        i5 = i7;
                                    }
                                    ry2Var5 = ry2Var6;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && ry2Var5 != null && str == null) {
                            str = h.substring(ry2Var5.c.length()) + r5.getText().toString();
                            h = ry2Var5.c;
                            wj6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            ry2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ef7.e1().getString("phone_code_last_matched_" + h, null);
                            ry2 ry2Var7 = (ry2) dp1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    ry2 ry2Var8 = (ry2) obj4;
                                    if (Objects.equals(ry2Var8.d, string2)) {
                                        ry2Var = ry2Var8;
                                        b = 0;
                                    }
                                }
                            }
                            ry2Var = ry2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            ry2Var = (ry2) list2.get(0);
                        }
                        if (ry2Var != null) {
                            zj6Var.K = true;
                            zj6Var.G = ry2Var;
                            zj6Var.u(h, ry2Var);
                            zj6Var.F = b;
                        } else {
                            zj6.n(zj6Var, null);
                            r5.setHintText(null);
                            zj6Var.F = (byte) 2;
                        }
                        if (!z) {
                            wj6Var.setSelection(wj6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    zj6Var.L = z2;
                    return;
                }
                return;
            case 1:
                pj pjVar = pj.a;
                j97 j97Var = (j97) this.b;
                EditTextBoldCursor editTextBoldCursor = j97Var.p1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = oj.i(editable.toString(), pjVar);
                } else {
                    j = oj.j(0L, pjVar);
                }
                j97Var.H0(j, false, false, true);
                j97Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                eo7 eo7Var = (eo7) this.b;
                HashMap hashMap2 = eo7Var.v1;
                ArrayList arrayList2 = eo7Var.u1;
                if (!eo7Var.x1) {
                    eo7Var.x1 = true;
                    String h2 = ka8.h(eo7Var.H1.getText().toString(), false);
                    eo7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        eo7Var.G0(null);
                        eo7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = h2.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        ry2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ef7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        ry2Var4 = (ry2) dp1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    ry2 ry2Var9 = (ry2) obj5;
                                                    if (Objects.equals(ry2Var9.d, string3)) {
                                                        ry2Var4 = ry2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ry2Var4 = (ry2) list3.get(0);
                                    }
                                    if (ry2Var4 != null) {
                                        eo7Var.H1.setText(substring2);
                                        str2 = h2.substring(i2) + eo7Var.J1.getText().toString();
                                        h2 = substring2;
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
                                str2 = h2.substring(1) + eo7Var.J1.getText().toString();
                                do7 do7Var = eo7Var.H1;
                                h2 = h2.substring(0, 1);
                                do7Var.setText(h2);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        ry2 ry2Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            ry2 ry2Var11 = (ry2) obj6;
                            if (ry2Var11.c.startsWith(h2)) {
                                i10++;
                                if (ry2Var11.c.equals(h2)) {
                                    ry2Var10 = ry2Var11;
                                }
                            }
                        }
                        if (i10 == 1 && ry2Var10 != null && str2 == null) {
                            str2 = h2.substring(ry2Var10.c.length()) + eo7Var.J1.getText().toString();
                            do7 do7Var2 = eo7Var.H1;
                            String str7 = ry2Var10.c;
                            do7Var2.setText(str7);
                            h2 = str7;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            ry2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ef7.e1().getString("phone_code_last_matched_" + h2, null);
                            ry2Var3 = (ry2) dp1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        ry2 ry2Var12 = (ry2) obj7;
                                        if (Objects.equals(ry2Var12.d, string4)) {
                                            ry2Var3 = ry2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            ry2Var3 = (ry2) list4.get(0);
                        }
                        if (ry2Var3 != null) {
                            eo7Var.z1 = true;
                            eo7Var.H0(h2, ry2Var3);
                        } else {
                            eo7Var.G0(null);
                            eo7Var.J1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            do7 do7Var3 = eo7Var.H1;
                            do7Var3.setSelection(do7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            eo7Var.J1.requestFocus();
                            eo7Var.J1.setText(str2);
                            do7 do7Var4 = eo7Var.J1;
                            do7Var4.setSelection(do7Var4.length());
                        }
                    }
                    eo7Var.x1 = false;
                    eo7Var.M0();
                    return;
                }
                return;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                if (ep7Var.M) {
                    ep7Var.U0(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                sw7 sw7Var = (sw7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!sw7Var.w1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    ojVar = oj.i(str5, pj.b);
                }
                if (!z8) {
                    if (ojVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = ojVar.b;
                }
                sw7Var.E0(j3);
                return;
            case 5:
                k28 k28Var = (k28) this.b;
                if (k28Var.r.length() == 4 && qia.q == 0) {
                    k28Var.n(false);
                    return;
                }
                return;
            case 6:
                oc8 oc8Var = ((qc8) this.b).t0;
                if (oc8Var != null) {
                    oc8Var.l(editable);
                    return;
                }
                return;
            case 7:
                ik8 ik8Var = (ik8) this.b;
                int length = ik8Var.a.getText().length();
                fm0 fm0Var = ik8Var.I;
                int i13 = ik8Var.y;
                if (length > (i13 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fm0Var.a(z3, true);
                fm0 fm0Var2 = ik8Var.J;
                if (length > i13) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fm0Var2.a(z4, true);
                ik8Var.f.l(Integer.toString(i13 - length), false);
                return;
            case 8:
                tz9 tz9Var = (tz9) this.b;
                ImageView imageView = tz9Var.b;
                xs0 xs0Var = tz9Var.d;
                if (xs0Var.length() > 0) {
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
                tz9Var.a(xs0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                w3a w3aVar = (w3a) this.b;
                py pyVar = w3aVar.h;
                if (pyVar.getText() != null && hl.K3(pyVar.getText(), null).length() != 0) {
                    str3 = pyVar.getText().toString();
                } else {
                    str3 = null;
                }
                w3aVar.G.v(str3, true, true);
                t4a t4aVar = w3aVar.n;
                if (t4aVar != null) {
                    t4aVar.L1(null);
                    w3aVar.n.M1(TextUtils.isEmpty(str3), true);
                }
                if (pyVar != null) {
                    pyVar.clearAnimation();
                    pyVar.animate().translationX(0.0f).setInterpolator(v43.h).start();
                }
                w3aVar.b(false);
                return;
            case 11:
                ((j5a) this.b).l2 = editable.toString();
                j5a j5aVar = (j5a) this.b;
                if (!j5aVar.U1) {
                    String str8 = j5aVar.q2;
                    String str9 = j5aVar.l2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((j5a) this.b).b1();
                        j5a j5aVar2 = (j5a) this.b;
                        String str10 = j5aVar2.l2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        j5aVar2.p2 = z5;
                    }
                    j5a j5aVar3 = (j5a) this.b;
                    String str11 = j5aVar3.B2;
                    String str12 = j5aVar3.l2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((j5a) this.b).a1();
                        j5a j5aVar4 = (j5a) this.b;
                        String str13 = j5aVar4.l2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ef7.s1(((j5a) this.b).a).l4.Q.f)) {
                            z8 = true;
                        }
                        j5aVar4.w2 = z8;
                    }
                    h5a h5aVar = ((j5a) this.b).s2;
                    hl.r(h5aVar);
                    hl.e3(h5aVar, 400L);
                    h5a h5aVar2 = ((j5a) this.b).D2;
                    hl.r(h5aVar2);
                    hl.e3(h5aVar2, 400L);
                }
                ((j5a) this.b).j2.O(true);
                return;
            case 12:
                t6a t6aVar = (t6a) this.b;
                if (!t6aVar.h && (ngcVar = t6aVar.n) != null && editable != null) {
                    ngcVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                z7a z7aVar = (z7a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = z7aVar.m1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = oj.i(editable.toString(), z7aVar.y1.a);
                } else {
                    j2 = oj.j(0L, z7aVar.y1.a);
                }
                z7aVar.F0(j2, false, false, true);
                z7aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                rdb rdbVar = (rdb) this.b;
                if (!rdbVar.n && (ngcVar2 = rdbVar.r) != null && editable != null) {
                    ngcVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                xib xibVar = (xib) this.b;
                vib vibVar = xibVar.c;
                if (vibVar != null && vibVar.getVisibility() == 0) {
                    xibVar.e();
                    return;
                }
                return;
            case 17:
                pnb pnbVar = (pnb) this.b;
                if (!pnbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    in inVar = pnbVar.n;
                    if (length2 > 16) {
                        inVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        inVar.setText("");
                    }
                    ngc ngcVar3 = pnbVar.x;
                    if (ngcVar3 != null) {
                        ngcVar3.a(trim);
                    }
                    a77 a77Var = pnbVar.r;
                    if (a77Var != null) {
                        a77Var.M1 = true;
                        pnbVar.d.z3(a77Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                vub vubVar = (vub) this.b;
                if (!vubVar.I) {
                    if (vubVar.a.length() > 0) {
                        String str14 = "https://" + vubVar.getMessagesController().N2 + "/addtheme/" + ((Object) vubVar.a.getText());
                        String a0 = xd6.a0("ThemeHelpLink", null, 2131743826, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, vubVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        vubVar.d.setText(TextUtils.concat(vubVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    vubVar.d.setText(vubVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                u1c u1cVar = (u1c) this.b;
                String str15 = u1cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    u1cVar.n = str5;
                } else {
                    u1cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    x46 x46Var = new x46(1, null);
                    x46Var.a(u1cVar.n);
                    ne9 ne9Var = u1cVar.w;
                    if (ne9Var != null) {
                        ne9Var.b(x46Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                l4c l4cVar = (l4c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                l4cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    l4cVar.M = l4cVar.M.substring(1);
                }
                l4cVar.l(true);
                l4cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                rac racVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    hl.r(racVar);
                    racVar.run();
                    return;
                }
                return;
            case 22:
                ufc ufcVar = (ufc) this.b;
                String obj8 = ufcVar.L.getText().toString();
                vfc vfcVar = ufcVar.M;
                if (vfcVar.n1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = vfcVar.n1.getAdapter().b();
                }
                vfcVar.H0(obj8);
                if (TextUtils.isEmpty(obj8) && (yz9Var = vfcVar.n1) != null) {
                    xa9 adapter = yz9Var.getAdapter();
                    qa9 qa9Var = vfcVar.p1;
                    if (adapter != qa9Var) {
                        yz9 yz9Var2 = vfcVar.n1;
                        yz9Var2.X1 = false;
                        yz9Var2.Y1 = false;
                        yz9Var2.setAdapter(qa9Var);
                        yz9 yz9Var3 = vfcVar.n1;
                        yz9Var3.X1 = true;
                        yz9Var3.Y1 = false;
                        if (b2 == 0) {
                            vfcVar.K0(0);
                        }
                    }
                }
                vfcVar.u1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    zfc zfcVar = usersSelectActivity.h;
                    boolean z9 = zfcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            zfcVar.n = true;
                            zfcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(xd6.M0(2131747890, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                zfc zfcVar2 = usersSelectActivity.h;
                if (zfcVar2.n) {
                    zfcVar2.n = false;
                    zfcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(xd6.M0(2131747946, null));
                return;
            case 24:
                wrc wrcVar = (wrc) this.b;
                wrcVar.n = editable.toString();
                orc orcVar = wrcVar.L;
                if (orcVar != null) {
                    orcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((kyc) this.b).B0();
                return;
            case 27:
                final syc sycVar = (syc) this.b;
                ArrayList arrayList3 = sycVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = sycVar.L;
                if (runnable != null) {
                    hl.r(runnable);
                    sycVar.L = null;
                }
                if (sycVar.F != 0) {
                    sycVar.getConnectionsManager().cancelRequest(sycVar.F, true);
                    sycVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                sycVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                sycVar.E = str6;
                final int i14 = sycVar.K + 1;
                sycVar.K = i14;
                if (!TextUtils.isEmpty(trim3) && sycVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                sycVar.M = z6;
                sycVar.x.g(null, true, false, false, false, 0L, false, 0, i14);
                d51 d51Var = sycVar.a0;
                if (d51Var != null) {
                    if (sycVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    d51Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && sycVar.y == null && sycVar.E == null) {
                    sycVar.i0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            syc sycVar2 = sycVar;
                            switch (b3) {
                                case 0:
                                    sycVar2.f0(i14, trim3);
                                    return;
                                default:
                                    sycVar2.L = null;
                                    jz9 jz9Var = sycVar2.x;
                                    int i15 = i14;
                                    jz9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i15, 0L, new gxc(sycVar2, i15, (byte) 1));
                                    return;
                            }
                        }
                    };
                    sycVar.L = runnable2;
                    hl.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    sycVar.a.g3.O(true);
                    final String str16 = sycVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                syc sycVar2 = sycVar;
                                switch (b3) {
                                    case 0:
                                        sycVar2.f0(i14, str16);
                                        return;
                                    default:
                                        sycVar2.L = null;
                                        jz9 jz9Var = sycVar2.x;
                                        int i15 = i14;
                                        jz9Var.h(str16, true, false, false, false, false, 0L, false, 0, i15, 0L, new gxc(sycVar2, i15, (byte) 1));
                                        return;
                                }
                            }
                        };
                        sycVar.L = runnable3;
                        hl.e3(runnable3, 300L);
                    }
                }
                sycVar.o0(true);
                return;
            case 28:
                azc azcVar = (azc) this.b;
                if (azcVar.K && !TextUtils.equals(editable, azcVar.L)) {
                    azcVar.K = false;
                }
                azcVar.p0();
                return;
            default:
                mzc mzcVar = (mzc) this.b;
                if (mzcVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && mzcVar.b()) {
                    mzcVar.setError(false);
                }
                mzcVar.e();
                mzcVar.d();
                if (mzcVar.a.hasFocus()) {
                    mzcVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = mzcVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                k28 k28Var = (k28) this.b;
                LinkedList linkedList = k28Var.W;
                LinkedList linkedList2 = k28Var.V;
                Drawable drawable = k28Var.a;
                if (drawable instanceof sj7) {
                    sj7 sj7Var = (sj7) drawable;
                    sj7Var.C = null;
                    sj7Var.x();
                    float f = sj7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        sj7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        sj7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            k28Var.a(sj7Var);
                            return;
                        }
                        linkedList2.offer(new bu6(this, z, sj7Var, (byte) 7));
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
                            Object obj = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj2).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
            case 7:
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
                return;
            case 9:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                cpa cpaVar = (cpa) obj;
                cpaVar.m();
                n7 j = cpa.j(cpaVar);
                if (j != null) {
                    j.l(cpaVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                vub vubVar = (vub) obj;
                if (!vubVar.G) {
                    vubVar.Y(vubVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                return;
            case 25:
                ((ktc) obj).a(charSequence.toString());
                return;
            case 26:
            case 27:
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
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
