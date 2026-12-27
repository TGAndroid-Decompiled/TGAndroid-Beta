package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class zc extends no9 {
    public final byte c;
    public final Object d;

    public zc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                if (pp9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                if (pp9Var.f != 4) {
                    return false;
                }
                return true;
            case 3:
                if (pp9Var.f != 1) {
                    return false;
                }
                return true;
            case 4:
            case 5:
                return false;
            case 6:
                return true;
            case 7:
                int i = pp9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    d65 d65Var = (d65) this.d;
                    if (d65Var.k1 != 0 && d65Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 8:
                return true;
            case 9:
                int i2 = pp9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 10:
                if (pp9Var.f != 1) {
                    return false;
                }
                return true;
            case 11:
                int i3 = pp9Var.f;
                if (i3 != 1 && i3 != 2) {
                    return false;
                }
                return true;
            case 12:
                return true;
            case 13:
                return false;
            case 14:
            default:
                return true;
        }
    }

    public final vh7 E(int i) {
        yda ydaVar = (yda) this.d;
        int i2 = ydaVar.w;
        if (i >= i2 && i < ydaVar.x) {
            return (vh7) ydaVar.e.get(i - i2);
        }
        int i3 = ydaVar.H;
        if (i >= i3 && i < ydaVar.I) {
            return (vh7) ydaVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((geb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        byte b = this.c;
        int i = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((fd) obj).V.size();
            case 1:
                return 1;
            case 2:
                uh1 uh1Var = (uh1) obj;
                oo9 oo9Var = uh1Var.b;
                ArrayList arrayList = uh1Var.w;
                if (oo9Var != null) {
                    ArrayList arrayList2 = oo9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        oo9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        uh1Var.b.O2.add(Long.valueOf(an.y2(3, arrayList.size() + 3)));
                    }
                }
                if (arrayList.size() > 0) {
                    i = arrayList.size() + 2;
                }
                return i + 3;
            case 3:
                return ((pd2) obj).l3.R.size() + 2;
            case 4:
                if (!((kl3) obj).a2.h()) {
                    return 3;
                }
                return 1;
            case 5:
                return ((ug4) obj).d.size();
            case 6:
                return ((gq4) obj).i3.size();
            case 7:
                ArrayList arrayList3 = ((d65) obj).m1;
                if (!arrayList3.isEmpty()) {
                    i = arrayList3.size() + 1;
                }
                return i + 1;
            case 8:
                return ((fj7) obj).c.size();
            case 9:
                return ((v58) obj).h;
            case 10:
                return ((j29) obj).Z1;
            case 11:
                return ((yda) obj).r;
            case 12:
                return ((mea) obj).r.size();
            case 13:
                return ((geb) obj).R2.length;
            case 14:
                return ((n4e) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        t58 t58Var;
        switch (this.c) {
            case 9:
                v58 v58Var = (v58) this.d;
                int i2 = v58Var.H;
                if (i >= i2 && i < v58Var.I) {
                    t58Var = (t58) v58Var.b.get(i - i2);
                } else {
                    int i3 = v58Var.n;
                    if (i >= i3 && i < v58Var.r) {
                        t58Var = (t58) v58Var.a.get(i - i3);
                    } else {
                        t58Var = null;
                    }
                }
                if (t58Var != null) {
                    return t58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == v58Var.y) {
                    return 2L;
                }
                if (i == v58Var.s) {
                    return 3L;
                }
                if (i == v58Var.w) {
                    return 4L;
                }
                if (i == v58Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((cd) ((fd) obj).V.get(i)).a;
            case 1:
                return i;
            case 2:
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 1;
                    }
                    if (i != 3) {
                        if (i != b() - 1) {
                            return 4;
                        }
                        return 2;
                    }
                }
                return 0;
            case 3:
                if (i == 0) {
                    return 0;
                }
                if (i > ((pd2) obj).l3.R.size()) {
                    return 2;
                }
                return 1;
            case 4:
                return i;
            case 5:
                return ((sg4) ((ug4) obj).d.get(i)).a;
            case 6:
            case 8:
            default:
                return super.d(i);
            case 7:
                if (i == b() - 1) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 9:
                v58 v58Var = (v58) obj;
                if (i < v58Var.H || i >= v58Var.I) {
                    if (i == 0 || i == v58Var.y) {
                        return 1;
                    }
                    if (i == v58Var.s) {
                        return 2;
                    }
                    if (i == v58Var.w || i == v58Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 10:
                j29 j29Var = (j29) obj;
                if (i != j29Var.a2) {
                    if (i >= j29Var.b2 && i < j29Var.c2) {
                        return j29Var.W0();
                    }
                    if (i >= j29Var.d2 && i < j29Var.e2) {
                        return 1;
                    }
                    if (i == j29Var.f2) {
                        return 2;
                    }
                    if (i == j29Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == j29Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 11:
                yda ydaVar = (yda) obj;
                if (i == ydaVar.s || i == ydaVar.y) {
                    return 0;
                }
                vh7 E = E(i);
                if (E != null && E.U3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        bic bicVar;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        byte b;
        int u0;
        float f;
        String d;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i1;
        boolean z8;
        float f2;
        int i12;
        boolean z9;
        float f3;
        String M0;
        String M02;
        boolean z10;
        kea keaVar;
        t23 t23Var;
        float f4;
        int i6;
        byte b2 = this.c;
        String str = "";
        String str2 = null;
        r12 = null;
        t58 t58Var = null;
        boolean z11 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
                fd fdVar = (fd) obj;
                cd cdVar = (cd) fdVar.V.get(i);
                View view = pp9Var.a;
                if ((view instanceof ed) && (bicVar = cdVar.b) != null) {
                    ed edVar = (ed) view;
                    String str3 = fdVar.P;
                    if (str3 != null) {
                        str2 = str3;
                    } else {
                        TL_agent.settings settingsVar = fdVar.y.d;
                        if (settingsVar != null) {
                            str2 = settingsVar.model;
                        }
                    }
                    edVar.a(bicVar, TextUtils.equals(bicVar.id, str2));
                    return;
                } else if (cdVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(cdVar.c);
                    return;
                } else {
                    return;
                }
            case 1:
                return;
            case 2:
                uh1 uh1Var = (uh1) obj;
                long j = uh1Var.y;
                int i7 = pp9Var.f;
                View view2 = pp9Var.a;
                if (i7 != 0) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 == 4) {
                                cgc cgcVar = (cgc) uh1Var.w.get(i - 4);
                                qh1 qh1Var = (qh1) view2;
                                if (cgcVar.editable) {
                                    uh1Var.I = qh1Var;
                                } else if (uh1Var.I == qh1Var) {
                                    uh1Var.I = null;
                                }
                                if (i < b() - 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                qh1Var.a(cgcVar, z, false, uh1Var.y);
                                return;
                            }
                            return;
                        }
                        uh1Var.n = true;
                        oh1 oh1Var = (oh1) view2;
                        uh1Var.H = oh1Var;
                        oh1Var.a.setText(uh1Var.r);
                        uh1Var.n = false;
                        return;
                    }
                    xod xodVar = (xod) view2;
                    if (j != 0) {
                        i3 = 2131752880;
                    } else {
                        i3 = 2131743090;
                    }
                    xodVar.setText(qo6.M0(i3, null));
                    return;
                }
                or5 or5Var = (or5) view2;
                if (i == 0) {
                    if (j != 0) {
                        i2 = 2131752928;
                    } else {
                        i2 = 2131745054;
                    }
                } else {
                    i2 = 2131743091;
                }
                or5Var.setText(qo6.M0(i2, null));
                return;
            case 3:
                pd2 pd2Var = (pd2) obj;
                qd2 qd2Var = pd2Var.l3;
                int i8 = pp9Var.f;
                View view3 = pp9Var.a;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 == 2) {
                            xod xodVar2 = (xod) view3;
                            if (qd2Var.u0) {
                                i5 = 2131752370;
                            } else {
                                i5 = 2131743092;
                            }
                            xodVar2.setText(qo6.M0(i5, null));
                            return;
                        }
                        return;
                    }
                    cgc cgcVar2 = (cgc) qd2Var.R.get(i - 1);
                    qh1 qh1Var2 = (qh1) view3;
                    if (qh1Var2.M) {
                        qd2Var.S = null;
                    }
                    qh1Var2.I = !qd2Var.u0;
                    if (i < qd2Var.R.size()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qh1Var2.a(cgcVar2, z2, false, 0L);
                    if (cgcVar2 != null && cgcVar2.editable) {
                        qd2Var.S = qh1Var2;
                        return;
                    }
                    return;
                }
                or5 or5Var2 = (or5) view3;
                qsd.h(ord.X5, pd2Var.r2, or5Var2);
                if (qd2Var.u0) {
                    i4 = 2131752371;
                } else {
                    i4 = 2131743093;
                }
                or5Var2.setText(qo6.M0(i4, null));
                return;
            case 4:
                return;
            case 5:
                ug4 ug4Var = (ug4) obj;
                ArrayList arrayList = ug4Var.d;
                if (((sg4) arrayList.get(i)).a == 1) {
                    tg4 tg4Var = (tg4) pp9Var.a;
                    tg4Var.c.setColorFilter(new PorterDuffColorFilter(ug4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    tg4Var.c.setImageDrawable(ug4Var.getContext().getDrawable(((sg4) arrayList.get(i)).b));
                    tg4Var.a.setText(((sg4) arrayList.get(i)).c);
                    tg4Var.b.setText(((sg4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 6:
                ((fq4) pp9Var).v.setData((eq4) ((gq4) obj).i3.get(i));
                return;
            case 7:
                int i9 = pp9Var.f;
                View view4 = pp9Var.a;
                if (i9 == 2) {
                    view4.requestLayout();
                    return;
                } else if (i == 0) {
                    b65 b65Var = (b65) view4;
                    v55 v55Var = b65Var.a;
                    d65 d65Var = b65Var.c;
                    int i10 = d65.U1;
                    v55Var.setChecked(d65Var.z0());
                    return;
                } else {
                    z55 z55Var = (z55) ((d65) obj).m1.get(i - 1);
                    a65 a65Var = (a65) view4;
                    vg0 vg0Var = a65Var.b;
                    TextView textView = a65Var.f;
                    TextView textView2 = a65Var.e;
                    v55 v55Var2 = a65Var.a;
                    d65 d65Var2 = a65Var.h;
                    byte b3 = d65Var2.k1;
                    int i11 = d65.U1;
                    HashSet hashSet = d65Var2.n1;
                    if (!hashSet.contains(Long.valueOf(z55Var.a)) && (b3 != 0 || !hashSet.isEmpty() || d65Var2.T1)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    v55Var2.setChecked(z3);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = z55Var.f;
                    c65 c65Var = a65Var.c;
                    if (stargiftattributebackdrop != null) {
                        c65Var.setVisibility(0);
                        vg0Var.setVisibility(8);
                        c65Var.c = z55Var.f;
                        c65Var.a.setShader(null);
                        c65Var.invalidate();
                    } else {
                        c65Var.setVisibility(8);
                        vg0Var.setVisibility(0);
                        TLRPC.Document document = z55Var.e;
                        if (document != null) {
                            vg0Var.k(oz5.b(document), "56_56_firstframe", oz5.c(hk4.y(document.thumbs, an.M(56.0f), false, null, false), document), "56_56", bw3.f(document, ord.U6, 0.3f, null), document);
                        } else {
                            vg0Var.c();
                        }
                    }
                    String str4 = z55Var.b;
                    if (str4 != null) {
                        str = str4;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (z55Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(z55Var.c));
                            spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    a65Var.d.setText(spannableStringBuilder);
                    if (b == 0 && z55Var.k) {
                        textView2.setVisibility(0);
                        textView2.setText(qo6.M0(2131749972, null).toUpperCase());
                        textView2.setTypeface(an.o());
                        textView2.setTextColor(ord.u0(ord.Bi, d65Var2.K0));
                        textView2.setBackground(ord.Z(an.M(4.4f), ord.u0(ord.xi, d65Var2.K0)));
                        textView2.setTranslationY(an.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(z55Var.g)) {
                        textView2.setTypeface(null);
                        textView2.setTranslationY(0.0f);
                        textView2.setVisibility(0);
                        textView2.setText(z55Var.g);
                        Integer num = z55Var.h;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = ord.u0(ord.C6, d65Var2.K0);
                        }
                        textView2.setTextColor(u0);
                        int M = an.M(7.0f);
                        if (z55Var.h != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView2.setBackground(ord.Z(M, ord.q1(f, u0)));
                    } else {
                        textView2.setVisibility(8);
                    }
                    if (b == 0) {
                        textView.setVisibility(0);
                        double d2 = z55Var.i;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = qo6.E(Math.round(d2), ',');
                            } else {
                                double round = Math.round(d2 * 10.0d) / 10.0d;
                                if (round == Math.floor(round)) {
                                    d = Long.toString((long) round);
                                } else {
                                    d = Double.toString(round);
                                }
                            }
                            textView.setText(d);
                            textView.setAlpha(1.0f);
                            return;
                        }
                        textView.setText("—");
                        textView.setAlpha(0.5f);
                        return;
                    }
                    textView.setVisibility(8);
                    return;
                }
            case 8:
                fj7 fj7Var = (fj7) obj;
                ((ej7) pp9Var.a).a((TLObject) fj7Var.c.get(i), ((Integer) fj7Var.b.get(i)).intValue(), false);
                return;
            case 9:
                v58 v58Var = (v58) obj;
                krd krdVar = v58Var.f;
                int i13 = pp9Var.f;
                View view5 = pp9Var.a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            y63 y63Var = (y63) view5;
                            Drawable drawable = y63Var.getContext().getResources().getDrawable(2131232590);
                            Drawable drawable2 = y63Var.getContext().getResources().getDrawable(2131232591);
                            int i14 = ord.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            qsd.x(y63Var, drawable, i14, krdVar, mode);
                            qsd.x(y63Var, drawable2, ord.e7, krdVar, mode);
                            kr2 kr2Var = new kr2(drawable, drawable2);
                            y63Var.a.l(qo6.M0(2131743252, null), false);
                            y63Var.b.setImageDrawable(kr2Var);
                            y63Var.c = false;
                            return;
                        }
                        return;
                    }
                    or5 or5Var3 = (or5) view5;
                    if (i == 0) {
                        or5Var3.setText(qo6.M0(2131743660, null));
                        return;
                    } else if (i == v58Var.y) {
                        or5Var3.setText(qo6.M0(2131743738, null));
                        return;
                    } else {
                        return;
                    }
                }
                u58 u58Var = (u58) view5;
                int i15 = v58Var.H;
                if (i >= i15 && i < v58Var.I) {
                    t58Var = (t58) v58Var.b.get(i - i15);
                }
                int i16 = v58Var.n;
                if (i >= i16 && i < v58Var.r) {
                    t58Var = (t58) v58Var.a.get(i - i16);
                }
                if (t58Var != null) {
                    if (u58Var.e == t58Var) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (t58Var == v58Var.K) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (v58Var.M.get(t58Var.c) != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    u58Var.e = t58Var;
                    u58Var.a.setText(t58Var.f);
                    if (i == v58Var.I - 1) {
                        z11 = false;
                    }
                    u58Var.d = z11;
                    u58Var.b.a(z5, z4);
                    u58Var.c.a(z6, z4);
                    return;
                }
                return;
            case 10:
                View view6 = pp9Var.a;
                j29 j29Var = (j29) obj;
                int i17 = j29Var.d2;
                if (i >= i17 && i < j29Var.e2) {
                    x19 x19Var = (x19) view6;
                    s29 s29Var = (s29) j29Var.R1.get(i - i17);
                    if (i == j29Var.e2 - 1) {
                        z11 = false;
                    }
                    x19Var.a(s29Var, z11);
                    return;
                } else if (i >= j29Var.b2 && i < j29Var.c2) {
                    j29Var.X0(view6);
                    return;
                } else {
                    return;
                }
            case 11:
                yda ydaVar = (yda) obj;
                gp4 gp4Var = ydaVar.N;
                int i18 = pp9Var.f;
                View view7 = pp9Var.a;
                if (i18 == 0) {
                    mh5 mh5Var = (mh5) view7;
                    if (i == ydaVar.s) {
                        String M03 = qo6.M0(2131751267, null);
                        boolean equals = mh5Var.getText().equals(M03);
                        boolean z12 = ydaVar.L;
                        if (equals) {
                            if (z12) {
                                M02 = qo6.M0(2131746998, null);
                            } else {
                                M02 = qo6.M0(2131745614, null);
                            }
                            boolean z13 = ydaVar.L;
                            mk mkVar = mh5Var.b;
                            mkVar.c(M02, true, z13);
                            mkVar.setVisibility(0);
                            return;
                        }
                        if (z12) {
                            M0 = qo6.M0(2131746998, null);
                        } else {
                            M0 = qo6.M0(2131745614, null);
                        }
                        mh5Var.b(M03, M0, new xda(this));
                        return;
                    } else if (i == ydaVar.y) {
                        mh5Var.b(qo6.M0(2131745926, null), qo6.M0(2131745051, null), new pz8(this, (byte) 21));
                        return;
                    } else {
                        return;
                    }
                }
                vh7 E = E(i);
                if (E != null) {
                    if (ydaVar.M.z() && i >= ydaVar.w && i < ydaVar.x) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (i18 == 1) {
                        vda vdaVar = (vda) view7;
                        qsd.h(ord.X5, null, vdaVar);
                        rxa rxaVar = vdaVar.a;
                        if (rxaVar.getMessage() == null) {
                            i12 = 0;
                        } else {
                            i12 = rxaVar.getMessage().i1();
                        }
                        rxaVar.c(E, true);
                        int i19 = rxaVar.getMessage().i1();
                        gp4Var.a = vh7.E0(rxaVar.getMessage().k);
                        gp4Var.b = i19;
                        boolean b4 = ydaVar.M.b(gp4Var);
                        if (i12 == E.i1()) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        rxaVar.b(b4, z9);
                        if (i12 != E.i1()) {
                            z11 = false;
                        }
                        if (rxaVar.S != z7) {
                            rxaVar.S = z7;
                            if (!z11) {
                                if (z7) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                rxaVar.T = f3;
                            }
                            rxaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i18 == 2) {
                        nxa nxaVar = (nxa) view7;
                        if (nxaVar.getMessage() == null) {
                            i1 = 0;
                        } else {
                            i1 = nxaVar.getMessage().i1();
                        }
                        nxaVar.f(E, true);
                        int i110 = nxaVar.getMessage().i1();
                        gp4Var.a = vh7.E0(nxaVar.getMessage().k);
                        gp4Var.b = i110;
                        boolean b5 = ydaVar.M.b(gp4Var);
                        if (i1 == E.i1()) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        nxaVar.e(b5, z8);
                        if (i1 != E.i1()) {
                            z11 = false;
                        }
                        if (nxaVar.h0 != z7) {
                            nxaVar.h0 = z7;
                            if (!z11) {
                                if (z7) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                nxaVar.i0 = f2;
                            }
                            nxaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                View view8 = pp9Var.a;
                mea meaVar = (mea) obj;
                ArrayList arrayList2 = meaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    jea jeaVar = (jea) arrayList2.get(i);
                    lea leaVar = (lea) view8;
                    jm9 jm9Var = leaVar.d;
                    if (jm9Var != null && jm9Var.equals(jeaVar.a)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = jeaVar.a.g();
                        tL_reactionCount.count = jeaVar.b;
                        mea meaVar2 = leaVar.s;
                        kea keaVar2 = new kea(leaVar, meaVar2.a, leaVar, tL_reactionCount, meaVar2.c);
                        leaVar.a = keaVar2;
                        keaVar2.E.d(an.M(29.0f), an.M(100.0f));
                        keaVar = leaVar.a;
                        keaVar.p = true;
                        keaVar.R = true;
                    } else {
                        keaVar = leaVar.a;
                        keaVar.v = jeaVar.b;
                    }
                    leaVar.d = jeaVar.a;
                    if (!z10) {
                        keaVar.e = keaVar.z;
                    }
                    keaVar.z = an.M(44.33f);
                    leaVar.a.t = !TextUtils.isEmpty(jeaVar.c);
                    kea keaVar3 = leaVar.a;
                    boolean z14 = keaVar3.t;
                    hp hpVar = keaVar3.F;
                    if (z14) {
                        hpVar.t(p24.m(jeaVar.c, hpVar.a.getFontMetricsInt(), false, null, 0), !z10, true);
                    } else if (hpVar != null) {
                        hpVar.t("", !z10, true);
                    }
                    leaVar.a.getClass();
                    leaVar.a.E.c(jeaVar.b, !z10);
                    kea keaVar4 = leaVar.a;
                    if (keaVar4.E != null && (keaVar4.v > 0 || keaVar4.t)) {
                        float f5 = keaVar4.z;
                        int ceil = (int) Math.ceil(t23Var.l);
                        if (leaVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = an.M(f4) + ceil;
                        kea keaVar5 = leaVar.a;
                        keaVar4.z = (int) (M2 + keaVar5.F.d + f5);
                        keaVar4 = keaVar5;
                    }
                    if (z10) {
                        keaVar4.e = keaVar4.z;
                    }
                    keaVar4.A = an.M(28.0f);
                    kea keaVar6 = leaVar.a;
                    keaVar6.o = leaVar.e;
                    if (leaVar.r) {
                        keaVar6.a();
                    }
                    if (!z10) {
                        leaVar.requestLayout();
                    }
                    lea leaVar2 = (lea) view8;
                    if (jeaVar.a.h != meaVar.h) {
                        z11 = false;
                    }
                    leaVar2.a(z11, false);
                    return;
                }
                return;
            case 13:
                int[] iArr = ((geb) obj).R2;
                e01 e01Var = (e01) pp9Var.a;
                int i20 = iArr[(iArr.length - 1) - i];
                if (e01Var.a != i20) {
                    e01Var.a = i20;
                    e01Var.requestLayout();
                    return;
                }
                return;
            case 14:
                l4e l4eVar = (l4e) pp9Var.a;
                k4e k4eVar = (k4e) ((n4e) obj).a0.get(i);
                n4e n4eVar = l4eVar.s;
                vg0 vg0Var2 = l4eVar.a;
                k4e k4eVar2 = l4eVar.e;
                if (k4eVar2 == null || k4eVar2.a != k4eVar.a || !Objects.equals(k4eVar2.b, k4eVar.b)) {
                    z11 = false;
                }
                if (n4eVar.d0 >= 1.0f && n4eVar.n0 == null) {
                    l4eVar.setScaleX(1.0f);
                    l4eVar.setScaleY(1.0f);
                    l4eVar.setAlpha(1.0f);
                }
                l4eVar.e = k4eVar;
                if (!z11) {
                    vg0Var2.setAnimatedEmojiDrawable(null);
                    l4eVar.h = null;
                    l4eVar.n = 0;
                    if (k4eVar.a != 0) {
                        l4eVar.f = null;
                        vg0Var2.setVisibility(0);
                        pn pnVar = new pn(3, n4eVar.a, k4eVar.a);
                        l4eVar.h = pnVar;
                        vg0Var2.setAnimatedEmojiDrawable(pnVar);
                    } else {
                        if (k4eVar.b.booleanValue()) {
                            i6 = 2131743440;
                        } else {
                            i6 = 2131743439;
                        }
                        l4eVar.f = qo6.M0(i6, null);
                        vg0Var2.setVisibility(8);
                    }
                    l4eVar.setContentDescription(l4eVar.f);
                }
                l4eVar.a(z11);
                l4eVar.requestLayout();
                l4eVar.invalidate();
                return;
            default:
                ((f3f) pp9Var.a).a = WallpapersListActivity.m0[i];
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        LinearLayout linearLayout;
        View view2;
        View a65Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        or5 or5Var;
        int intValue;
        int i8;
        af6 af6Var;
        View view3;
        View ivaVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 5;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                fd fdVar = (fd) obj;
                int q1 = ord.q1(0.5f, ord.u0(ord.y8, fdVar.d));
                int i11 = 55;
                if (i == 0) {
                    view = new ed(fdVar, context);
                } else if (i == 1) {
                    view = new dd(fdVar, context);
                } else if (i == 3) {
                    TextView k = de9.k(context, 1, 13.0f);
                    k.setTypeface(an.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    if (!qo6.a0) {
                        i10 = 3;
                    }
                    k.setGravity(i10 | 80);
                    k.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(3.0f));
                    i11 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    if (!qo6.a0) {
                        i10 = 3;
                    }
                    textView.setGravity(i10 | 16);
                    textView.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    textView.setText(qo6.M0(2131754270, null));
                    view = textView;
                    i11 = 48;
                }
                if (i == 0) {
                    M = -2;
                } else {
                    M = an.M(i11);
                }
                view.setLayoutParams(new bp9(-1, M));
                return new pp9(view);
            case 1:
                return new pp9(((f01) obj).R1);
            case 2:
                uh1 uh1Var = (uh1) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return new pp9(new nh1(this, uh1Var.getParentActivity(), uh1Var.getResourceProvider()));
                            }
                            return new pp9(new oh1(uh1Var, uh1Var.getParentActivity()));
                        }
                        return new pp9(new xod(uh1Var.getParentActivity()));
                    }
                    th1 th1Var = new th1(uh1Var, uh1Var.getParentActivity());
                    th1Var.setTag(-33024);
                    return new pp9(th1Var);
                }
                return new pp9(new or5(uh1Var.getParentActivity()));
            case 3:
                pd2 pd2Var = (pd2) obj;
                krd krdVar = pd2Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return null;
                        }
                        return new pp9(new xod(12, krdVar, pd2Var.getContext()));
                    }
                    return new pp9(new nh1(this, pd2Var.getContext(), krdVar));
                }
                return new pp9(new or5(pd2Var.getContext(), krdVar));
            case 4:
                kl3 kl3Var = (kl3) obj;
                if (i == 0) {
                    linearLayout = kl3Var.X1;
                } else if (i == 2) {
                    View view4 = kl3Var.Y1;
                    bp9 bp9Var = new bp9(-1, -2);
                    int i12 = kl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin = i12;
                    ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin = i12;
                    view4.setLayoutParams(bp9Var);
                    linearLayout = view4;
                } else {
                    xod xodVar = new xod(viewGroup.getContext());
                    xodVar.setFixedSize(12);
                    int i13 = ord.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(ord.v0(null, i13, false));
                    qsd.x(xodVar, colorDrawable, i13, null, PorterDuff.Mode.SRC_IN);
                    kr2 kr2Var = new kr2(colorDrawable, ord.Y0(viewGroup.getContext(), 2131231239, ord.V6));
                    kr2Var.x = true;
                    xodVar.setBackgroundDrawable(kr2Var);
                    linearLayout = xodVar;
                }
                return new pp9(linearLayout);
            case 5:
                ug4 ug4Var = (ug4) obj;
                krd krdVar2 = ug4Var.a;
                if (i == 0) {
                    view2 = new rg4(ug4Var, ug4Var.getContext());
                } else if (i == 2) {
                    view2 = new os4(ug4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context2 = ug4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context2);
                    ImageView imageView = new ImageView(context2);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, tzg.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context2);
                    frameLayout2.a = textView2;
                    textView2.setTypeface(an.o());
                    qsd.X(textView2, ord.A6, krdVar2);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, tzg.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView3 = new TextView(context2);
                    frameLayout2.b = textView3;
                    qsd.X(textView3, ord.s6, krdVar2);
                    textView3.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView3, tzg.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = frameLayout2;
                }
                return qz6.h(view2, view2, -1, -2);
            case 6:
                dq4 dq4Var = new dq4(viewGroup.getContext(), ((gq4) obj).r2);
                ?? pp9Var = new pp9(dq4Var);
                pp9Var.v = dq4Var;
                dq4Var.setLayoutParams(new bp9(-2, an.M(30.0f)));
                return pp9Var;
            case 7:
                d65 d65Var = (d65) obj;
                if (i == 2) {
                    y55 y55Var = new y55(d65Var, viewGroup.getContext());
                    y55Var.setLayoutParams(new bp9(-1, -2));
                    return new pp9(y55Var);
                }
                if (i == 0) {
                    a65Var = new b65(d65Var, viewGroup.getContext());
                } else {
                    a65Var = new a65(d65Var, viewGroup.getContext());
                }
                a65Var.setLayoutParams(new bp9(-1, an.M(44.0f)));
                return new pp9(a65Var);
            case 8:
                ej7 ej7Var = new ej7(viewGroup.getContext());
                ej7Var.setLayoutParams(new bp9(-1, an.M(50.0f)));
                return new pp9(ej7Var);
            case 9:
                krd krdVar3 = ((v58) obj).f;
                Context context3 = viewGroup.getContext();
                int i14 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            or5 or5Var2 = new or5(context3, krdVar3);
                            qsd.h(ord.X5, krdVar3, or5Var2);
                            or5Var = or5Var2;
                        } else {
                            or5Var = new iva(context3, (de9) null);
                        }
                    } else {
                        y63 y63Var = new y63(70, krdVar3, context3);
                        y63Var.d = (byte) 61;
                        qsd.h(ord.X5, krdVar3, y63Var);
                        or5Var = y63Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context3);
                    RadioButton radioButton = new RadioButton(context3);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    qsd.O(radioButton, ord.a7, ord.b7, krdVar3);
                    boolean z = qo6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    int i15 = i2 | 16;
                    if (z) {
                        i3 = 0;
                    } else {
                        i3 = 20;
                    }
                    float f = i3;
                    if (!z) {
                        i9 = 0;
                    }
                    frameLayout3.addView(radioButton, tzg.d(22, 22.0f, i15, f, 0.0f, i9, 0.0f));
                    wk2 wk2Var = new wk2(24, krdVar3, context3);
                    frameLayout3.c = wk2Var;
                    int i16 = ord.X5;
                    wk2Var.b(-1, i16, ord.e7);
                    wk2Var.setDrawUnchecked(false);
                    wk2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = qo6.a0;
                    if (z2) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i17 = i4 | 16;
                    int i18 = 18;
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 18;
                    }
                    float f2 = i5;
                    if (!z2) {
                        i18 = 0;
                    }
                    frameLayout3.addView(wk2Var, tzg.d(26, 26.0f, i17, f2, 0.0f, i18, 0.0f));
                    wk2Var.a(true, false);
                    TextView textView4 = new TextView(context3);
                    frameLayout3.a = textView4;
                    qsd.X(textView4, ord.A6, krdVar3);
                    g19.x(textView4, 1, 16.0f, 1, 1);
                    textView4.setSingleLine(true);
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    if (qo6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView4.setGravity(i6 | 16);
                    boolean z3 = qo6.a0;
                    if (!z3) {
                        i10 = 3;
                    }
                    int i19 = i10 | 16;
                    if (z3) {
                        i7 = 23;
                    } else {
                        i7 = 61;
                    }
                    float f3 = i7;
                    if (!z3) {
                        i14 = 23;
                    }
                    frameLayout3.addView(textView4, tzg.d(-2, -2.0f, i19, f3, 0.0f, i14, 0.0f));
                    qsd.h(i16, krdVar3, frameLayout3);
                    or5Var = frameLayout3;
                }
                return qz6.h(or5Var, or5Var, -1, -2);
            case 10:
                Context context4 = viewGroup.getContext();
                j29 j29Var = (j29) obj;
                View Y0 = j29Var.Y0(context4, i);
                if (Y0 != null) {
                    return qz6.h(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    view3 = new i29(this, context4, j29Var.K0);
                                } else {
                                    wod wodVar = new wod(context4, j29Var.K0);
                                    wodVar.setBackground(true);
                                    String M0 = qo6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i20 = ord.Rc;
                                    wodVar.setText(an.L2(an.S2(M0, i20, 0, new Runnable(this) {
                                        public final zc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            zc zcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), an.S2(qo6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i20, 0, new Runnable(this) {
                                        public final zc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            zc zcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    af6Var = wodVar;
                                }
                            } else {
                                ivaVar = new t1(context4, (byte) 0);
                            }
                        } else {
                            view3 = new ga2(context4, (byte) 20);
                        }
                        view3.setLayoutParams(new bp9(-1, -2));
                        j29Var.U0(i, view3);
                        return new pp9(view3);
                    }
                    int i21 = ord.U6;
                    ivaVar = new iva(context4, ord.u0(i21, j29Var.K0), 0);
                    qsd.h(i21, j29Var.K0, ivaVar);
                    view3 = ivaVar;
                    view3.setLayoutParams(new bp9(-1, -2));
                    j29Var.U0(i, view3);
                    return new pp9(view3);
                }
                csd csdVar = new csd((byte) 10, context4, this);
                j29Var.m2 = csdVar;
                csdVar.setOrientation(1);
                View view5 = j29Var.v2;
                if (view5 == null) {
                    j29Var.l2 = new qg4(context4, 1, 0, (byte) 3);
                    Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    int i22 = ord.vk;
                    canvas.drawColor(gr2.f(0.5f, ord.u0(i22, j29Var.K0), ord.u0(ord.b5, j29Var.K0)));
                    j29Var.l2.setBackgroundBitmap(createBitmap);
                    a25 a25Var = j29Var.l2.b;
                    a25Var.z = i22;
                    a25Var.A = ord.uk;
                    a25Var.b();
                    csdVar.addView(j29Var.l2, tzg.r(160, 160, 1));
                } else {
                    if (view5.getParent() != null) {
                        ((ViewGroup) j29Var.v2.getParent()).removeView(j29Var.v2);
                    }
                    j29Var.V0(csdVar);
                }
                if (j29Var.H2 == null) {
                    FrameLayout frameLayout4 = new FrameLayout(context4);
                    j29Var.H2 = frameLayout4;
                    frameLayout4.setClipChildren(false);
                    Integer num = j29Var.o2;
                    if (num == null) {
                        intValue = ord.u0(ord.p6, j29Var.K0);
                    } else {
                        intValue = num.intValue();
                    }
                    new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                    j29Var.I2 = new pj6[2];
                    for (int i23 = 0; i23 < 2; i23++) {
                        j29Var.I2[i23] = new w41(context4, j29Var.K0, (byte) 5);
                        pj6 pj6Var = j29Var.I2[i23];
                        if (i23 == 0) {
                            i8 = 0;
                        } else {
                            i8 = 8;
                        }
                        pj6Var.setVisibility(i8);
                        j29Var.I2[i23].setTextSize(1, 16.0f);
                        j29Var.I2[i23].setTypeface(an.o());
                        j29Var.I2[i23].setGravity(1);
                        qsd.X(j29Var.I2[i23], ord.A6, j29Var.K0);
                        qsd.G(j29Var.I2[i23], ord.D6, j29Var.K0);
                        j29Var.H2.addView(j29Var.I2[i23], tzg.c(-2.0f, -1));
                    }
                }
                if (j29Var.H2.getParent() != null) {
                    ((ViewGroup) j29Var.H2.getParent()).removeView(j29Var.H2);
                }
                csdVar.addView(j29Var.H2, tzg.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                if (j29Var.J2 == null) {
                    pj6 pj6Var2 = new pj6(j29Var.getContext(), j29Var.K0);
                    j29Var.J2 = pj6Var2;
                    pj6Var2.setTextSize(1, 14.0f);
                    j29Var.J2.setGravity(1);
                    qsd.X(j29Var.J2, ord.A6, j29Var.K0);
                    qsd.G(j29Var.J2, ord.D6, j29Var.K0);
                }
                if (j29Var.J2.getParent() != null) {
                    ((ViewGroup) j29Var.J2.getParent()).removeView(j29Var.J2);
                }
                csdVar.addView(j29Var.J2, tzg.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                j29Var.a1(false);
                j29Var.k2 = new yb(context4, (byte) 5);
                af6 af6Var2 = new af6((byte) 14, context4, this);
                af6Var2.setClipChildren(false);
                af6Var2.addView(j29Var.k2);
                af6Var2.addView(csdVar);
                qg4 qg4Var = j29Var.l2;
                af6Var = af6Var2;
                if (qg4Var != null) {
                    qg4Var.setStarParticlesView(j29Var.k2);
                    af6Var = af6Var2;
                }
                view3 = af6Var;
                view3.setLayoutParams(new bp9(-1, -2));
                j29Var.U0(i, view3);
                return new pp9(view3);
            case 11:
                if (i == 0) {
                    frameLayout = new mh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    rxa rxaVar = new rxa(2, null, context5);
                    frameLayout5.a = rxaVar;
                    rxaVar.r.setVisibility(8);
                    frameLayout5.addView(rxaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new nxa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new bp9(-1, -2));
                return new pp9(frameLayout);
            case 12:
                mea meaVar = (mea) obj;
                return new pp9(new lea(meaVar, meaVar.getContext()));
            case 13:
                ?? view6 = new View(((geb) obj).getContext());
                view6.a = 0;
                return new pp9(view6);
            case 14:
                l4e l4eVar = new l4e((n4e) obj, viewGroup.getContext());
                l4eVar.setLayoutParams(new bp9(-2, -1));
                return new pp9(l4eVar);
            default:
                j3f j3fVar = (j3f) obj;
                return new pp9(new f3f(j3fVar.I, j3fVar.c));
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z;
        switch (this.c) {
            case 12:
                mea meaVar = (mea) this.d;
                ArrayList arrayList = meaVar.r;
                int b = pp9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    lea leaVar = (lea) pp9Var.a;
                    if (((jea) arrayList.get(b)).a.h == meaVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    leaVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(pp9 pp9Var, int i) {
    }

    private final void G(pp9 pp9Var, int i) {
    }
}
