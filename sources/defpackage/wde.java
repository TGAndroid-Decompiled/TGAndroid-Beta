package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class wde extends oa {
    public fi0 I;
    public tde M;
    public tde N;
    public int O;
    public boolean P;
    public jhe Q;
    public boolean R;
    public final oo9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jhe w;
    public final krd x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ze S = new ze(this, (byte) 5);

    public wde(oo9 oo9Var, Context context, int i, int i2, boolean z, jhe jheVar, krd krdVar) {
        this.d = oo9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jheVar;
        this.x = krdVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            kce I = lce.I(i);
            if (I == null || !I.g()) {
                return false;
            }
            return true;
        } else if (i != 7 && i != 8 && i != 38 && i != 31 && i != -4 && i != 28 && i != 2 && i != -2) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        lce G = G(pp9Var.b());
        if (i >= 10000) {
            kce I = lce.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 25 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        if (G != null && !G.g) {
            return false;
        }
        return true;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                tde tdeVar = (tde) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(tdeVar.a, tdeVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final lce G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (lce) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i2 < arrayList.size()) {
                tde tdeVar = (tde) arrayList.get(i2);
                if (i >= tdeVar.a && i <= tdeVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return ord.u0(i, this.x);
    }

    public final boolean J(int i) {
        lce G = G(i);
        lce G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        tde tdeVar = this.N;
        if (tdeVar != null) {
            tdeVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        tde tdeVar = this.N;
        tdeVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(tdeVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            oo9 oo9Var = this.d;
            if (oo9Var == null || !oo9Var.h1() || !oo9Var.getSectionsDrawBackground()) {
                if (i < 10000) {
                    switch (i) {
                        case -5:
                        case -3:
                        case 0:
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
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
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                            return true;
                        case -4:
                        case -2:
                        case -1:
                        case 2:
                        case 7:
                        case 8:
                        case 26:
                        case 31:
                        case 38:
                        default:
                            return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void O(boolean z) {
        oo9 oo9Var = this.d;
        if (oo9Var != null && oo9Var.g0()) {
            oo9Var.post(new vc8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(pp9 pp9Var) {
        int i;
        View view = pp9Var.a;
        if (view instanceof hrd) {
            ((hrd) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = qsd.b;
            if (N(pp9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = ord.b5;
                } else {
                    i = ord.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        oo9 oo9Var = this.d;
        if (oo9Var == null || !oo9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            jhe jheVar = this.w;
            if (jheVar != null) {
                jheVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(pp9 pp9Var, boolean z) {
        if (pp9Var != null) {
            View view = pp9Var.a;
            int i = pp9Var.f;
            if (i >= 10000) {
                kce I = lce.I(i);
                if (I != null) {
                    I.a(this.d, view, G(pp9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((ki9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        oo9 oo9Var = this.d;
        if (oo9Var != null) {
            ArrayList arrayList = oo9Var.O2;
            if (arrayList == null) {
                oo9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tde tdeVar = (tde) obj;
                oo9Var.O2.add(Long.valueOf(an.y2(tdeVar.a, tdeVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.H;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.K.clear();
        this.L.clear();
        jhe jheVar = this.w;
        if (jheVar != null) {
            jheVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        tde tdeVar = this.M;
        if (tdeVar != null) {
            tdeVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            tde tdeVar2 = this.M;
            if (tdeVar2.a == tdeVar2.b) {
                this.K.remove(tdeVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        tde tdeVar = this.M;
        tdeVar.b = -1;
        this.K.add(tdeVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        lce G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.pp9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wde.t(pp9, int):void");
    }

    @Override
    public pp9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        it4 or5Var;
        View or5Var2;
        lod lodVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        al2 al2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = ord.b5;
        } else {
            i2 = ord.X5;
        }
        oo9 oo9Var = this.d;
        krd krdVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            kce I = lce.I(i);
            if (I != null) {
                or5Var = I.d(context, oo9Var, this.f, krdVar);
            } else {
                or5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    or5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new k79(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    or5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    or5Var = frameLayout2;
                    break;
                case -2:
                    or5Var = new k79(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        or5Var = new or5(this.e, ord.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        or5Var = new or5(context, krdVar);
                        break;
                    }
                case 1:
                    or5Var2 = new or5(this.e, ord.A6, 17, 15, false, this.x);
                    or5Var = or5Var2;
                    break;
                case 2:
                    or5Var = new s1e(context, krdVar);
                    break;
                case 3:
                    hod hodVar = new hod(context, krdVar);
                    hodVar.setCompactLayout(this.s);
                    or5Var = hodVar;
                    break;
                case 4:
                case 9:
                    lod lodVar2 = new lod(context, krdVar);
                    if (i == 9) {
                        lodVar2.setDrawCheckRipple(true);
                        lodVar = lodVar2;
                        lodVar.d(ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
                        lodVar.setTypeface(an.o());
                        lodVar.setHeight(56);
                    } else {
                        lodVar = lodVar2;
                    }
                    or5Var = lodVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    or5Var = new p48(21, 60, this.x, this.e, z);
                    break;
                case 7:
                case 8:
                default:
                    or5Var = new xod(context, krdVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    qsd.X(textView, ord.A6, null);
                    g19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (qo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = qo6.a0;
                    if (z4) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i10 = i4 | 48;
                    if (z4) {
                        f = 61.0f;
                    } else {
                        f = 23.0f;
                    }
                    if (z4) {
                        f2 = 23.0f;
                    } else {
                        f2 = 61.0f;
                    }
                    frameLayout3.addView(textView, tzg.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    qsd.X(textView2, ord.C6, null);
                    g19.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (qo6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (qo6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, tzg.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    qsd.O(radioButton, ord.a7, ord.b7, null);
                    if (!qo6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, tzg.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    or5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    jfe jfeVar = new jfe(context, 6, i8, false);
                    jfeVar.setSelfAsSavedMessages(true);
                    or5Var = jfeVar;
                    break;
                case 13:
                    or5Var2 = new jfe(6, 0, null, this.e, false, true);
                    or5Var = or5Var2;
                    break;
                case 14:
                    or5Var = new e6b(context, krdVar);
                    break;
                case 15:
                    or5Var = new g6b(context, krdVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    or5Var = new ki9(krdVar, context, z3);
                    break;
                case 17:
                    or5Var = new ji9(context, krdVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new fi0((krd) null);
                    }
                    al2Var = new dlb(this.e, this.f, i - 18, this.I, this.h);
                    or5Var = al2Var;
                    break;
                case 24:
                    or5Var = new hm1(context, krdVar);
                    break;
                case 25:
                    or5Var = new im1(context, krdVar);
                    break;
                case 26:
                    or5 or5Var3 = new or5(this.e, ord.A6, 23, 20, 0, false, false, this.x);
                    or5Var3.setTextSize(20.0f);
                    or5Var = or5Var3;
                    break;
                case 27:
                    otb otbVar = new otb(context, krdVar);
                    otbVar.d(false, false);
                    or5Var = otbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    or5Var = frameLayout;
                    break;
                case 29:
                    or5Var = new f71(context, krdVar);
                    break;
                case 30:
                    or5Var = new mpd(context, krdVar);
                    break;
                case 31:
                    if (oo9Var != null && oo9Var.h1()) {
                        mh5 mh5Var = new mh5(28, krdVar, context);
                        mh5Var.setNoBackground(true);
                        or5Var = mh5Var;
                        break;
                    } else {
                        or5Var = new mh5(context, krdVar);
                        break;
                    }
                case 32:
                    or5Var = new pc9(context, null);
                    break;
                case 33:
                    or5Var = new vl3(context, true);
                    break;
                case 34:
                    it4 it4Var = new it4(context, krdVar);
                    it4Var.setIsSingleCell(true);
                    or5Var = it4Var;
                    break;
                case 35:
                case 36:
                case 37:
                case 41:
                    if (i == 35) {
                        i9 = 4;
                    } else {
                        if (i == 36) {
                            i7 = 6;
                        } else if (i == 37) {
                            i9 = 7;
                        } else if (i != 41) {
                            i7 = 0;
                        }
                        al2 al2Var2 = new al2(i7, 21, this.x, this.e, true);
                        al2Var2.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                        al2Var = al2Var2;
                        or5Var = al2Var;
                        break;
                    }
                    i7 = i9;
                    al2 al2Var22 = new al2(i7, 21, this.x, this.e, true);
                    al2Var22.getCheckBoxRound().b(ord.P6, ord.a7, ord.e7);
                    al2Var = al2Var22;
                    or5Var = al2Var;
                case 38:
                    or5Var = new up2(context, krdVar);
                    break;
                case 39:
                case 40:
                    or5Var = new kod(context);
                    break;
                case 42:
                    or5Var = new or5(this.e, ord.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    or5Var = new fqd(0, krdVar, context);
                    break;
                case 44:
                    or5Var = new wj9(context, false);
                    break;
            }
        }
        if (N(i)) {
            qsd.h(i2, this.S, or5Var);
        }
        return new pp9(or5Var);
    }

    @Override
    public void y(pp9 pp9Var) {
        R(pp9Var, this.R);
        P(pp9Var);
    }
}
