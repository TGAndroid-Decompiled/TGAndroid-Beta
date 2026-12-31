package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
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
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
public final class xc extends qb9 {
    public final byte c;
    public final Object d;

    public xc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(rc9 rc9Var, int i) {
        String str;
        z99 z99Var = (z99) this.d;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 3) {
            djc djcVar = (djc) z99Var.S1.get(i - 3);
            b7a b7aVar = (b7a) view;
            b7aVar.setBoost(djcVar);
            b7aVar.c(z99Var.R1.contains(djcVar), false);
        } else if (i2 == 2) {
            xi5 xi5Var = (xi5) view;
            xi5Var.setTextSize(15.0f);
            xi5Var.setPadding(0, 0, 0, pm.M(2.0f));
            xi5Var.setText(rf6.M0(2131753250, null));
        } else if (i2 == 0) {
            y99 y99Var = (y99) view;
            z99Var.V1 = y99Var;
            iqb iqbVar = z99Var.T1;
            aa6 aa6Var = y99Var.e;
            try {
                int b = fp0.b();
                if (iqbVar == null) {
                    str = "";
                } else {
                    str = iqbVar.title;
                }
                SpannableStringBuilder X2 = pm.X2(rf6.G(b, "BoostingReassignBoostTextPluralWithLink", str, "%3$s"));
                SpannableStringBuilder S2 = pm.S2(rf6.M0(2131753275, "BoostingReassignBoostTextLink"), ave.Rc, 2, new fy0(z99Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(X2, "%3$s");
                X2.replace(indexOf, indexOf + 4, (CharSequence) S2);
                aa6Var.setText(X2, TextView.BufferType.EDITABLE);
                aa6Var.post(new uh7(y99Var, indexOf, (byte) 17));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    private final void I(rc9 rc9Var, int i) {
        boolean z;
        int j1;
        boolean z2;
        int j12;
        boolean z3;
        String M0;
        String M02;
        b0a b0aVar = (b0a) this.d;
        bj4 bj4Var = b0aVar.N;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        boolean z4 = false;
        if (i2 == 0) {
            qa5 qa5Var = (qa5) view;
            if (i == b0aVar.s) {
                String M03 = rf6.M0(2131751267, null);
                boolean equals = qa5Var.getText().equals(M03);
                boolean z5 = b0aVar.L;
                if (equals) {
                    if (z5) {
                        M02 = rf6.M0(2131746965, null);
                    } else {
                        M02 = rf6.M0(2131745581, null);
                    }
                    boolean z6 = b0aVar.L;
                    ek ekVar = qa5Var.b;
                    ekVar.c(M02, true, z6);
                    ekVar.setVisibility(0);
                    return;
                }
                if (z5) {
                    M0 = rf6.M0(2131746965, null);
                } else {
                    M0 = rf6.M0(2131745581, null);
                }
                qa5Var.b(M03, M0, new a0a(this));
                return;
            } else if (i == b0aVar.y) {
                qa5Var.b(rf6.M0(2131745893, null), rf6.M0(2131745018, null), new bo8(this, (byte) 21));
                return;
            } else {
                return;
            }
        }
        z77 E = E(i);
        if (E != null) {
            if (b0aVar.M.R() && i >= b0aVar.w && i < b0aVar.x) {
                z = true;
            } else {
                z = false;
            }
            float f = 0.0f;
            if (i2 == 1) {
                yz9 yz9Var = (yz9) view;
                bwe.h(ave.X5, null, yz9Var);
                qia qiaVar = yz9Var.a;
                if (qiaVar.getMessage() == null) {
                    j12 = 0;
                } else {
                    j12 = qiaVar.getMessage().j1();
                }
                qiaVar.c(E, true);
                int j13 = qiaVar.getMessage().j1();
                bj4Var.a = z77.E0(qiaVar.getMessage().k);
                bj4Var.b = j13;
                boolean g = b0aVar.M.g(bj4Var);
                if (j12 == E.j1()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qiaVar.b(g, z3);
                if (j12 == E.j1()) {
                    z4 = true;
                }
                if (qiaVar.S != z) {
                    qiaVar.S = z;
                    if (!z4) {
                        if (z) {
                            f = 1.0f;
                        }
                        qiaVar.T = f;
                    }
                    qiaVar.invalidate();
                }
            } else if (i2 == 2) {
                mia miaVar = (mia) view;
                if (miaVar.getMessage() == null) {
                    j1 = 0;
                } else {
                    j1 = miaVar.getMessage().j1();
                }
                miaVar.f(E, true);
                int j14 = miaVar.getMessage().j1();
                bj4Var.a = z77.E0(miaVar.getMessage().k);
                bj4Var.b = j14;
                boolean g2 = b0aVar.M.g(bj4Var);
                if (j1 == E.j1()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                miaVar.e(g2, z2);
                if (j1 == E.j1()) {
                    z4 = true;
                }
                if (miaVar.h0 != z) {
                    miaVar.h0 = z;
                    if (!z4) {
                        if (z) {
                            f = 1.0f;
                        }
                        miaVar.i0 = f;
                    }
                    miaVar.invalidate();
                }
            }
        }
    }

    private final void J(rc9 rc9Var, int i) {
        boolean z;
        l0a l0aVar;
        ly2 ly2Var;
        float f;
        View view = rc9Var.a;
        n0a n0aVar = (n0a) this.d;
        ArrayList arrayList = n0aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            k0a k0aVar = (k0a) arrayList.get(i);
            m0a m0aVar = (m0a) view;
            p99 p99Var = m0aVar.d;
            boolean z2 = true;
            if (p99Var != null && p99Var.equals(k0aVar.a)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ?? tLObject = new TLObject();
                tLObject.reaction = k0aVar.a.g();
                tLObject.count = k0aVar.b;
                n0a n0aVar2 = m0aVar.s;
                l0a l0aVar2 = new l0a(m0aVar, n0aVar2.a, m0aVar, tLObject, n0aVar2.c);
                m0aVar.a = l0aVar2;
                l0aVar2.E.d(pm.M(29.0f), pm.M(100.0f));
                l0aVar = m0aVar.a;
                l0aVar.p = true;
                l0aVar.R = true;
            } else {
                l0aVar = m0aVar.a;
                l0aVar.v = k0aVar.b;
            }
            m0aVar.d = k0aVar.a;
            if (!z) {
                l0aVar.e = l0aVar.z;
            }
            l0aVar.z = pm.M(44.33f);
            m0aVar.a.t = !TextUtils.isEmpty(k0aVar.c);
            l0a l0aVar3 = m0aVar.a;
            boolean z3 = l0aVar3.t;
            wo woVar = l0aVar3.F;
            if (z3) {
                woVar.t(wx3.m(k0aVar.c, woVar.a.getFontMetricsInt(), false, null, 0), !z, true);
            } else if (woVar != null) {
                woVar.t("", !z, true);
            }
            m0aVar.a.getClass();
            m0aVar.a.E.c(k0aVar.b, !z);
            l0a l0aVar4 = m0aVar.a;
            if (l0aVar4.E != null && (l0aVar4.v > 0 || l0aVar4.t)) {
                float f2 = l0aVar4.z;
                int ceil = (int) Math.ceil(ly2Var.l);
                if (m0aVar.a.t) {
                    f = 4.0f;
                } else {
                    f = 0.0f;
                }
                float M = pm.M(f) + ceil;
                l0a l0aVar5 = m0aVar.a;
                l0aVar4.z = (int) (M + l0aVar5.F.d + f2);
                l0aVar4 = l0aVar5;
            }
            if (z) {
                l0aVar4.e = l0aVar4.z;
            }
            l0aVar4.A = pm.M(28.0f);
            l0a l0aVar6 = m0aVar.a;
            l0aVar6.o = m0aVar.e;
            if (m0aVar.r) {
                l0aVar6.a();
            }
            if (!z) {
                m0aVar.requestLayout();
            }
            m0a m0aVar2 = (m0a) view;
            if (k0aVar.a.h != n0aVar.h) {
                z2 = false;
            }
            m0aVar2.a(z2, false);
        }
    }

    private final void K(defpackage.rc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.K(rc9, int):void");
    }

    private final void L(rc9 rc9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = rc9Var.a;
        i6f i6fVar = (i6f) this.d;
        l6f l6fVar = i6fVar.z0;
        if (d(i) == 1) {
            qa5 qa5Var = (qa5) view;
            if (i == i6fVar.k0) {
                qa5Var.setText(rf6.M0(2131743409, null));
            }
            if (i == i6fVar.n0) {
                qa5Var.setText(rf6.M0(2131745285, null));
            }
        }
        if (d(i) == 2) {
            b5f b5fVar = (b5f) view;
            b5fVar.setTopic((fyb) i6fVar.i0.get(i - i6fVar.l0));
            if (i != i6fVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            b5fVar.d = z2;
        }
        if (d(i) == 3) {
            z77 z77Var = (z77) i6fVar.j0.get(i - i6fVar.o0);
            j6f j6fVar = (j6f) view;
            if (i != i6fVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            j6fVar.e5 = z;
            i2 = ((e) l6fVar).currentAccount;
            long j2 = z77.j2(i2, z77Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            fyb g = l6fVar.s.g(l6fVar.a, j2);
            if (g == null) {
                qe4.b("cant find topic " + j2);
                return;
            }
            j6fVar.d0(g, z77.E0(z77Var.k), z77Var, false, false);
            j6fVar.setTopicIcon(g);
        }
    }

    private final void M(rc9 rc9Var, int i) {
        boolean z;
        int i2;
        z6f z6fVar = (z6f) rc9Var.a;
        y6f y6fVar = (y6f) ((b7f) this.d).a0.get(i);
        b7f b7fVar = z6fVar.s;
        wf0 wf0Var = z6fVar.a;
        y6f y6fVar2 = z6fVar.e;
        if (y6fVar2 != null && y6fVar2.a == y6fVar.a && Objects.equals(y6fVar2.b, y6fVar.b)) {
            z = true;
        } else {
            z = false;
        }
        if (b7fVar.d0 >= 1.0f && b7fVar.n0 == null) {
            z6fVar.setScaleX(1.0f);
            z6fVar.setScaleY(1.0f);
            z6fVar.setAlpha(1.0f);
        }
        z6fVar.e = y6fVar;
        if (!z) {
            wf0Var.setAnimatedEmojiDrawable(null);
            z6fVar.h = null;
            z6fVar.n = 0;
            if (y6fVar.a != 0) {
                z6fVar.f = null;
                wf0Var.setVisibility(0);
                en enVar = new en(3, b7fVar.a, y6fVar.a);
                z6fVar.h = enVar;
                wf0Var.setAnimatedEmojiDrawable(enVar);
            } else {
                if (y6fVar.b.booleanValue()) {
                    i2 = 2131743404;
                } else {
                    i2 = 2131743403;
                }
                z6fVar.f = rf6.M0(i2, null);
                wf0Var.setVisibility(8);
            }
            z6fVar.setContentDescription(z6fVar.f);
        }
        z6fVar.a(z);
        z6fVar.requestLayout();
        z6fVar.invalidate();
    }

    private final rc9 N(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i == 0) {
            frameLayout = new qa5(viewGroup.getContext(), null);
        } else if (i == 1) {
            Context context = viewGroup.getContext();
            ?? frameLayout2 = new FrameLayout(context);
            qia qiaVar = new qia(2, null, context);
            frameLayout2.a = qiaVar;
            qiaVar.r.setVisibility(8);
            frameLayout2.addView(qiaVar);
            frameLayout = frameLayout2;
        } else {
            frameLayout = new mia(0, null, viewGroup.getContext());
        }
        frameLayout.setLayoutParams(new dc9(-1, -2));
        return new rc9(frameLayout);
    }

    private final rc9 O(ViewGroup viewGroup, int i) {
        View view;
        int M;
        zbb zbbVar = (zbb) this.d;
        if (i != 0 && i != 1) {
            view = new scb(zbbVar.getContext(), zbbVar.K0);
        } else {
            view = new View(zbbVar.getContext());
            if (i == 0) {
                M = (pm.q.y + pm.m) - pm.M(306.0f);
            } else {
                M = pm.M(54.0f);
            }
            view.setLayoutParams(new dc9(-1, M));
        }
        return new rc9(view);
    }

    private final rc9 P(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        l6f l6fVar = ((i6f) this.d).z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? j6fVar = new j6f(l6fVar, viewGroup.getContext(), true);
                    z = ((e) l6fVar).inPreviewMode;
                    j6fVar.n0 = z;
                    frameLayout = j6fVar;
                } else {
                    tk4.h("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new b5f(viewGroup.getContext());
            }
        } else {
            frameLayout = new qa5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new dc9(-1, -2));
        return new rc9(frameLayout);
    }

    private final rc9 Q(ViewGroup viewGroup, int i) {
        z6f z6fVar = new z6f((b7f) this.d, viewGroup.getContext());
        z6fVar.setLayoutParams(new dc9(-2, -1));
        return new rc9(z6fVar);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                if (rc9Var.f != 4) {
                    return false;
                }
                return true;
            case 3:
                if (rc9Var.f != 1) {
                    return false;
                }
                return true;
            case 4:
                if (rc9Var.f != 3) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return false;
            case 7:
                if (rc9Var.f != 4) {
                    return false;
                }
                return true;
            case 8:
            case 9:
                return true;
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (rc9Var.f != 2 || rc9Var.b() < vp4Var.l2 || rc9Var.b() > vp4Var.m2) {
                    return false;
                }
                return true;
            case 11:
                int i = rc9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    nz4 nz4Var = (nz4) obj;
                    if (nz4Var.k1 != 0 && nz4Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 12:
                z76 z76Var = (z76) obj;
                int i2 = z76Var.b2;
                if ((i2 == 11 || i2 == 34) && !z76Var.S1) {
                    return false;
                }
                int i3 = rc9Var.f;
                if (i3 != 1 && i3 != 4) {
                    return false;
                }
                return true;
            case 13:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 14:
                return true;
            case 15:
                int i4 = rc9Var.f;
                if (i4 != 0 && i4 != 2) {
                    return false;
                }
                return true;
            case 16:
                if (rc9Var.f != 1) {
                    return false;
                }
                return true;
            case 17:
                if (rc9Var.f != 3) {
                    return false;
                }
                return true;
            case 18:
                int i5 = rc9Var.f;
                if (i5 != 1 && i5 != 2) {
                    return false;
                }
                return true;
            case 19:
                return true;
            case 20:
                return false;
            case 21:
                if (rc9Var.f != 2) {
                    return false;
                }
                return true;
            case 22:
                int i6 = rc9Var.f;
                if (i6 != 3 && i6 != 2) {
                    return false;
                }
                return true;
            case 23:
            default:
                return true;
        }
    }

    public final z77 E(int i) {
        b0a b0aVar = (b0a) this.d;
        int i2 = b0aVar.w;
        if (i >= i2 && i < b0aVar.x) {
            return (z77) b0aVar.e.get(i - i2);
        }
        int i3 = b0aVar.H;
        if (i >= i3 && i < b0aVar.I) {
            return (z77) b0aVar.f.get(i - i3);
        }
        return null;
    }

    public final void R(int i, int i2) {
        int[] iArr = ((zxa) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void S(List list) {
        i47 i47Var = (i47) this.d;
        ArrayList arrayList = i47Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((csb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                } else if (((csb) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                } else {
                    i2++;
                }
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!i47Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        int i = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dd) obj).V.size();
            case 1:
                return 1;
            case 2:
                yf1 yf1Var = (yf1) obj;
                rb9 rb9Var = yf1Var.b;
                ArrayList arrayList = yf1Var.w;
                if (rb9Var != null) {
                    ArrayList arrayList2 = rb9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        rb9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        yf1Var.b.O2.add(Long.valueOf(pm.y2(3, arrayList.size() + 3)));
                    }
                }
                if (arrayList.size() > 0) {
                    i = arrayList.size() + 2;
                }
                return i + 3;
            case 3:
                return ((fa2) obj).l3.R.size() + 2;
            case 4:
                p13 p13Var = (p13) obj;
                if (p13Var.T1) {
                    return p13Var.S1.size() + 3;
                }
                if (p13Var.U1) {
                    return 2;
                }
                return 1;
            case 5:
                if (!((xg3) obj).a2.h()) {
                    return 3;
                }
                return 1;
            case 6:
                return ((bb4) obj).d.size();
            case 7:
                return ((zg4) obj).K;
            case 8:
                hj4 hj4Var = (hj4) obj;
                ArrayList arrayList3 = hj4Var.f;
                if (arrayList3.isEmpty()) {
                    return 0;
                }
                return arrayList3.size() + (!hj4Var.R ? 1 : 0);
            case 9:
                return ((ak4) obj).i3.size();
            case 10:
                return ((vp4) obj).i2;
            case 11:
                ArrayList arrayList4 = ((nz4) obj).m1;
                if (!arrayList4.isEmpty()) {
                    i = arrayList4.size() + 1;
                }
                return i + 1;
            case 12:
                return ((z76) obj).e2;
            case 13:
                i47 i47Var = (i47) obj;
                int size = i47Var.c.size() + (!i47Var.B ? 1 : 0);
                if (!i47Var.c.isEmpty() && i47Var.x) {
                    i = 1;
                }
                return i + size;
            case 14:
                return ((g97) obj).c.size();
            case 15:
                return ((ov7) obj).h;
            case 16:
                return ((sq8) obj).Z1;
            case 17:
                return ((z99) obj).S1.size() + 3;
            case 18:
                return ((b0a) obj).r;
            case 19:
                return ((n0a) obj).r.size();
            case 20:
                return ((zxa) obj).R2.length;
            case 21:
                return ((zbb) obj).l1.size() + 2;
            case 22:
                i6f i6fVar = (i6f) obj;
                if (i6fVar.r0) {
                    return 0;
                }
                return i6fVar.q0;
            case 23:
                return ((b7f) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        mv7 mv7Var;
        switch (this.c) {
            case 15:
                ov7 ov7Var = (ov7) this.d;
                int i2 = ov7Var.H;
                if (i >= i2 && i < ov7Var.I) {
                    mv7Var = (mv7) ov7Var.b.get(i - i2);
                } else {
                    int i3 = ov7Var.n;
                    if (i >= i3 && i < ov7Var.r) {
                        mv7Var = (mv7) ov7Var.a.get(i - i3);
                    } else {
                        mv7Var = null;
                    }
                }
                if (mv7Var != null) {
                    return mv7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ov7Var.y) {
                    return 2L;
                }
                if (i == ov7Var.s) {
                    return 3L;
                }
                if (i == ov7Var.w) {
                    return 4L;
                }
                if (i == ov7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ad) ((dd) obj).V.get(i)).a;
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
                if (i <= ((fa2) obj).l3.R.size()) {
                    return 1;
                }
                return 2;
            case 4:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                if (i != 2) {
                    return 3;
                }
                return 2;
            case 5:
                return i;
            case 6:
                return ((za4) ((bb4) obj).d.get(i)).a;
            case 7:
                if (i != 0) {
                    zg4 zg4Var = (zg4) obj;
                    if (i == zg4Var.R || i == zg4Var.N) {
                        return 2;
                    }
                    if (i == zg4Var.L) {
                        return 3;
                    }
                    if (i >= zg4Var.P && i < zg4Var.Q) {
                        return 4;
                    }
                    if (i == zg4Var.O || i == zg4Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                if (i >= ((hj4) obj).f.size()) {
                    return 3;
                }
                return 0;
            case 9:
            case 14:
            case 19:
            case 20:
            default:
                return super.d(i);
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == vp4Var.j2 || i == vp4Var.n2 || i == vp4Var.r2) {
                    return 1;
                }
                if (i == vp4Var.k2 || i == vp4Var.o2) {
                    return 3;
                }
                return 2;
            case 11:
                if (i == b() - 1) {
                    return 2;
                }
                if (i != 0) {
                    return 1;
                }
                return 0;
            case 12:
                z76 z76Var = (z76) obj;
                if (z76Var.f2 == i) {
                    return 0;
                }
                if (z76Var.g2 == i) {
                    return 2;
                }
                if (z76Var.h2 == i) {
                    return 3;
                }
                if (z76Var.k2 == i) {
                    return 5;
                }
                if (z76Var.l2 == i) {
                    return 6;
                }
                if (z76Var.T1 == i) {
                    return 7;
                }
                if (z76Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = z76Var.o2;
                if (arrayList != null && i >= (i2 = z76Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = z76Var.b2;
                if (i3 == 5 || i3 == 11 || i3 == 34) {
                    return 4;
                }
                return 1;
            case 13:
                i47 i47Var = (i47) obj;
                if (i == 0 && !i47Var.B) {
                    return 2;
                }
                if (i == b() - 1 && !i47Var.c.isEmpty() && i47Var.x) {
                    return 4;
                }
                return 0;
            case 15:
                ov7 ov7Var = (ov7) obj;
                if (i < ov7Var.H || i >= ov7Var.I) {
                    if (i == 0 || i == ov7Var.y) {
                        return 1;
                    }
                    if (i == ov7Var.s) {
                        return 2;
                    }
                    if (i == ov7Var.w || i == ov7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 16:
                sq8 sq8Var = (sq8) obj;
                if (i != sq8Var.a2) {
                    if (i >= sq8Var.b2 && i < sq8Var.c2) {
                        return sq8Var.W0();
                    }
                    if (i >= sq8Var.d2 && i < sq8Var.e2) {
                        return 1;
                    }
                    if (i == sq8Var.f2) {
                        return 2;
                    }
                    if (i == sq8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == sq8Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 17:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                if (i != 2) {
                    return 3;
                }
                return 2;
            case 18:
                b0a b0aVar = (b0a) obj;
                if (i == b0aVar.s || i == b0aVar.y) {
                    return 0;
                }
                z77 E = E(i);
                if (E == null || !E.W3()) {
                    return 1;
                }
                return 2;
            case 21:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return 2;
            case 22:
                i6f i6fVar = (i6f) obj;
                if (i == i6fVar.n0 || i == i6fVar.k0) {
                    return 1;
                }
                if (i >= i6fVar.l0 && i < i6fVar.m0) {
                    return 2;
                }
                if (i >= i6fVar.o0 && i < i6fVar.p0) {
                    return 3;
                }
                return 0;
        }
    }

    @Override
    public final void t(defpackage.rc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        View view;
        int i3;
        int M;
        FrameLayout frameLayout;
        wue wueVar;
        String a0;
        String a02;
        LinearLayout linearLayout;
        View view2;
        View view3;
        View view4;
        cn3 cn3Var;
        FrameLayout frameLayout2;
        FrameLayout sp4Var;
        boolean z;
        View lz4Var;
        FrameLayout nbVar;
        float f;
        int i4;
        FrameLayout frameLayout3;
        int i5;
        FrameLayout frameLayout4;
        x76 x76Var;
        View view5;
        b72 b72Var;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        xi5 xi5Var;
        int intValue;
        int i13;
        rq8 rq8Var;
        View view6;
        byte b = this.c;
        int i14 = 21;
        int i15 = -1;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                dd ddVar = (dd) obj;
                int q1 = ave.q1(0.5f, ave.u0(ave.y8, ddVar.d));
                int i16 = 55;
                if (i == 0) {
                    view = new cd(ddVar, context);
                } else if (i == 1) {
                    view = new bd(ddVar, context);
                } else if (i == 3) {
                    TextView k = dd8.k(context, 1, 13.0f);
                    k.setTypeface(pm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    if (rf6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    k.setGravity(i3 | 80);
                    k.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(3.0f));
                    i16 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    if (rf6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    textView.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    textView.setText(rf6.M0(2131754270, null));
                    i16 = 48;
                    view = textView;
                }
                if (i == 0) {
                    M = -2;
                } else {
                    M = pm.M(i16);
                }
                view.setLayoutParams(new dc9(-1, M));
                return new rc9(view);
            case 1:
                return new rc9(((uy0) obj).R1);
            case 2:
                yf1 yf1Var = (yf1) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return new rc9(new rf1(this, yf1Var.getParentActivity(), yf1Var.getResourceProvider()));
                            }
                            return new rc9(new sf1(yf1Var, yf1Var.getParentActivity()));
                        }
                        return new rc9(new hse(yf1Var.getParentActivity()));
                    }
                    xf1 xf1Var = new xf1(yf1Var, yf1Var.getParentActivity());
                    xf1Var.setTag(-33024);
                    return new rc9(xf1Var);
                }
                return new rc9(new xi5(yf1Var.getParentActivity()));
            case 3:
                fa2 fa2Var = (fa2) obj;
                wue wueVar2 = fa2Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return null;
                        }
                        return new rc9(new hse(12, wueVar2, fa2Var.getContext()));
                    }
                    return new rc9(new rf1(this, fa2Var.getContext(), wueVar2));
                }
                return new rc9(new xi5(fa2Var.getContext(), wueVar2));
            case 4:
                p13 p13Var = (p13) obj;
                Context context2 = viewGroup.getContext();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            boolean z2 = p13Var.V1;
                            ?? t1Var = new t1((byte) 7, context2, false);
                            t1Var.setOrientation(1);
                            ?? imageView = new ImageView(context2);
                            imageView.setAutoRepeat(true);
                            imageView.f(2131624340, 112, 112, null);
                            imageView.d();
                            t1Var.addView(imageView, g2i.t(112, 112, 49, 0, 24, 0, 0));
                            TextView textView2 = new TextView(context2);
                            textView2.setTypeface(pm.o());
                            if (z2) {
                                wueVar = null;
                                a0 = rf6.a0(null, null, 2131744321, new Object[0]);
                            } else {
                                wueVar = null;
                                a0 = rf6.a0(null, null, 2131744318, new Object[0]);
                            }
                            textView2.setText(a0);
                            textView2.setTextSize(1, 20.0f);
                            bwe.X(textView2, ave.A6, wueVar);
                            t1Var.addView(textView2, g2i.t(-2, -2, 1, 0, 14, 0, 7));
                            TextView textView3 = new TextView(context2);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setGravity(1);
                            bwe.X(textView3, ave.d5, null);
                            if (z2) {
                                a02 = rf6.a0(null, null, 2131742866, new Object[0]);
                            } else {
                                a02 = rf6.a0(null, null, 2131742741, new Object[0]);
                            }
                            textView3.setText(a02);
                            textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                            t1Var.addView(textView3, g2i.t(-2, -2, 1, 28, 0, 28, 17));
                            frameLayout = t1Var;
                        } else {
                            frameLayout = new tg5(context2, 1, 0, false);
                        }
                    } else {
                        frameLayout = new xi5(context2, 22);
                    }
                } else {
                    hse hseVar = new hse(context2);
                    bwe.h(ave.U6, p13Var.K0, hseVar);
                    hseVar.setTopPadding(17);
                    hseVar.setBottomPadding(17);
                    frameLayout = hseVar;
                }
                frameLayout.setLayoutParams(new dc9(-1, -2));
                return new rc9(frameLayout);
            case 5:
                xg3 xg3Var = (xg3) obj;
                if (i == 0) {
                    linearLayout = xg3Var.X1;
                } else if (i == 2) {
                    View view7 = xg3Var.Y1;
                    dc9 dc9Var = new dc9(-1, -2);
                    int i17 = xg3Var.v0;
                    ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin = i17;
                    ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin = i17;
                    view7.setLayoutParams(dc9Var);
                    linearLayout = view7;
                } else {
                    ?? hseVar2 = new hse(viewGroup.getContext());
                    hseVar2.setFixedSize(12);
                    int i18 = ave.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(ave.v0(null, i18, false));
                    bwe.x(hseVar2, colorDrawable, i18, null, PorterDuff.Mode.SRC_IN);
                    in2 in2Var = new in2(colorDrawable, ave.Y0(viewGroup.getContext(), 2131231239, ave.V6));
                    in2Var.x = true;
                    hseVar2.setBackgroundDrawable(in2Var);
                    linearLayout = hseVar2;
                }
                return new rc9(linearLayout);
            case 6:
                bb4 bb4Var = (bb4) obj;
                wue wueVar3 = bb4Var.a;
                if (i == 0) {
                    view2 = new i51(bb4Var, bb4Var.getContext());
                } else if (i == 2) {
                    view2 = new gm4(bb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = bb4Var.getContext();
                    ?? frameLayout5 = new FrameLayout(context3);
                    ImageView imageView2 = new ImageView(context3);
                    frameLayout5.c = imageView2;
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout5.addView(imageView2, g2i.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    frameLayout5.a = textView4;
                    textView4.setTypeface(pm.o());
                    bwe.X(textView4, ave.A6, wueVar3);
                    textView4.setTextSize(1, 14.0f);
                    frameLayout5.addView(textView4, g2i.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    frameLayout5.b = textView5;
                    bwe.X(textView5, ave.s6, wueVar3);
                    textView5.setTextSize(1, 14.0f);
                    frameLayout5.addView(textView5, g2i.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = frameLayout5;
                }
                return zo6.j(view2, view2, -1, -2);
            case 7:
                zg4 zg4Var = (zg4) obj;
                if (i == 0) {
                    Activity parentActivity = zg4Var.getParentActivity();
                    ?? frameLayout6 = new FrameLayout(parentActivity);
                    ?? imageView3 = new ImageView(parentActivity);
                    imageView3.f(2131624028, 90, 90, null);
                    imageView3.setScaleType(ImageView.ScaleType.CENTER);
                    imageView3.d();
                    imageView3.setImportantForAccessibility(2);
                    frameLayout6.addView(imageView3, g2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                    ysa ysaVar = new ysa(parentActivity);
                    frameLayout6.a = ysaVar;
                    bwe.X(ysaVar, ave.v6, null);
                    ysaVar.setTextSize(1, 14.0f);
                    ysaVar.setGravity(17);
                    ysaVar.setLines(2);
                    frameLayout6.addView(ysaVar, g2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                    view4 = frameLayout6;
                } else {
                    if (i == 2) {
                        view3 = new hse(zg4Var.getParentActivity());
                    } else if (i == 3) {
                        View yg4Var = new yg4(this, zg4Var.getParentActivity(), zg4Var);
                        yg4Var.setLayoutParams(new dc9(-1, -2));
                        bwe.h(ave.X5, null, yg4Var);
                        view3 = yg4Var;
                    } else if (i == 4) {
                        View tg5Var = new tg5(zg4Var.getParentActivity(), 1, 0, false);
                        bwe.h(ave.X5, null, tg5Var);
                        view4 = tg5Var;
                    } else if (i == 5) {
                        View sp4Var2 = new sp4(zg4Var.getParentActivity());
                        bwe.h(ave.X5, null, sp4Var2);
                        view4 = sp4Var2;
                    } else {
                        view3 = null;
                    }
                    return new rc9(view3);
                }
                view3 = view4;
                return new rc9(view3);
            case 8:
                if (i != 0) {
                    if (i != 3) {
                        ?? qa5Var = new qa5(viewGroup.getContext(), null);
                        qa5Var.setText(rf6.M0(2131745285, null));
                        cn3Var = qa5Var;
                    } else {
                        ?? zm4Var = new zm4(viewGroup.getContext(), null);
                        zm4Var.setIsSingleCell(true);
                        zm4Var.setViewType(1);
                        cn3Var = zm4Var;
                    }
                } else {
                    cn3Var = new cn3((byte) 1, viewGroup.getContext(), true);
                }
                return zo6.j(cn3Var, cn3Var, -1, -2);
            case 9:
                xj4 xj4Var = new xj4(viewGroup.getContext(), ((ak4) obj).r2);
                ?? rc9Var = new rc9(xj4Var);
                rc9Var.v = xj4Var;
                xj4Var.setLayoutParams(new dc9(-2, pm.M(30.0f)));
                return rc9Var;
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (i == 0) {
                    Context context4 = vp4Var.getContext();
                    if (!(vp4Var.T1 instanceof rhd) && vp4Var.U1 == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    up4 up4Var = new up4(vp4Var, context4, z, vp4Var.Z1, vp4Var.X1, vp4Var.Y1);
                    vp4Var.h2 = up4Var;
                    frameLayout2 = up4Var;
                } else {
                    if (i == 1) {
                        sp4Var = new hse(vp4Var.getContext());
                        bwe.h(ave.U6, null, sp4Var);
                    } else if (i == 2) {
                        sp4Var = new tg5(vp4Var.getContext(), 1, 0, false);
                        bwe.h(ave.X5, null, sp4Var);
                    } else if (i == 3) {
                        sp4Var = new sp4(vp4Var.getContext());
                        bwe.h(ave.X5, null, sp4Var);
                    } else {
                        frameLayout2 = null;
                    }
                    frameLayout2 = sp4Var;
                }
                return new rc9(frameLayout2);
            case 11:
                nz4 nz4Var = (nz4) obj;
                if (i == 2) {
                    jz4 jz4Var = new jz4(nz4Var, viewGroup.getContext());
                    jz4Var.setLayoutParams(new dc9(-1, -2));
                    return new rc9(jz4Var);
                }
                if (i == 0) {
                    lz4Var = new mz4(nz4Var, viewGroup.getContext());
                } else {
                    lz4Var = new lz4(nz4Var, viewGroup.getContext());
                }
                lz4Var.setLayoutParams(new dc9(-1, pm.M(44.0f)));
                return new rc9(lz4Var);
            case 12:
                z76 z76Var = (z76) obj;
                Context context5 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        nbVar = new nb(context5, new i6(this, (byte) 8), true, 9);
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 2:
                        int i19 = ave.U6;
                        View igaVar = new iga(context5, ave.u0(i19, z76Var.K0), 0);
                        bwe.h(i19, z76Var.K0, igaVar);
                        nbVar = igaVar;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 3:
                        View xi5Var2 = new xi5(context5);
                        xi5Var2.setPadding(0, 0, 0, pm.M(8.0f));
                        nbVar = xi5Var2;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 4:
                        View tg5Var2 = new tg5(1, 0, z76Var.K0, context5, false, false);
                        int i20 = z76Var.v0;
                        tg5Var2.setPadding(i20, 0, i20, 0);
                        nbVar = tg5Var2;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 5:
                        zm4 zm4Var2 = new zm4(context5, null);
                        if (z76Var.b2 == 2) {
                            i14 = 22;
                        }
                        zm4Var2.setViewType(i14);
                        zm4Var2.setIsSingleCell(true);
                        zm4Var2.setIgnoreHeightCheck(true);
                        zm4Var2.setItemsCount(10);
                        nbVar = zm4Var2;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 6:
                        nbVar = new b72(z76Var.getContext(), (byte) 12);
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 7:
                        FrameLayout frameLayout7 = new FrameLayout(z76Var.getContext());
                        frameLayout7.setPadding(pm.M(6.0f) + z76Var.v0, 0, pm.M(6.0f) + z76Var.v0, 0);
                        TextView textView6 = new TextView(context5);
                        if (z76Var.K2 == null && gd2.N(z76Var.a1())) {
                            z76Var.K2 = new zv5(this, (byte) 7);
                        }
                        int M2 = pm.M(18.0f);
                        int M3 = pm.M(13.0f);
                        if (z76Var.K2 == null) {
                            f = 18.0f;
                        } else {
                            f = 50.0f;
                        }
                        textView6.setPadding(M2, M3, pm.M(f), pm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout7.addView(textView6, g2i.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M4 = pm.M(8.0f);
                        int i21 = ave.Y6;
                        int u0 = ave.u0(i21, z76Var.K0);
                        int i22 = ave.c6;
                        int p = en2.p(ave.u0(i22, z76Var.K0), 76);
                        rq9 h0 = ave.h0(M4, M4, M4, M4, u0, p, p);
                        xve M5 = bwe.M(i21);
                        xve g = bwe.g(i22, 76);
                        wue wueVar4 = z76Var.K0;
                        textView6.setBackground(h0);
                        bwe.j(textView6, h0, M5, g, wueVar4);
                        bwe.X(textView6, ave.A6, z76Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) {
                            public final xc b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view8) {
                                byte b2 = r2;
                                xc xcVar = this.b;
                                switch (b2) {
                                    case 0:
                                        z76 z76Var2 = (z76) xcVar.d;
                                        uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                        return;
                                    case 1:
                                        z76 z76Var3 = (z76) xcVar.d;
                                        pm.g(z76Var3.X0());
                                        z76Var3.dismiss();
                                        return;
                                    case 2:
                                        pm.g(((z76) xcVar.d).X0());
                                        return;
                                    default:
                                        z76 z76Var4 = (z76) xcVar.d;
                                        z76Var4.K2.run();
                                        z76Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        if (z76Var.K2 != null) {
                            ImageView imageView4 = new ImageView(z76Var.getContext());
                            imageView4.setImageResource(2131232393);
                            bwe.s(imageView4, ave.d5, z76Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView4.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                            int M6 = pm.M(20.0f);
                            int p2 = en2.p(ave.u0(i22, z76Var.K0), 76);
                            rq9 h02 = ave.h0(M6, M6, M6, M6, 0, p2, p2);
                            xve g2 = bwe.g(i22, 76);
                            wue wueVar5 = z76Var.K0;
                            imageView4.setBackground(h02);
                            bwe.j(imageView4, h02, null, g2, wueVar5);
                            frameLayout7.addView(imageView4, g2i.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            imageView4.setOnClickListener(new View.OnClickListener(this) {
                                public final xc b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view8) {
                                    byte b2 = r2;
                                    xc xcVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            z76 z76Var2 = (z76) xcVar.d;
                                            uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                            return;
                                        case 1:
                                            z76 z76Var3 = (z76) xcVar.d;
                                            pm.g(z76Var3.X0());
                                            z76Var3.dismiss();
                                            return;
                                        case 2:
                                            pm.g(((z76) xcVar.d).X0());
                                            return;
                                        default:
                                            z76 z76Var4 = (z76) xcVar.d;
                                            z76Var4.K2.run();
                                            z76Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                        }
                        textView6.setText(z76Var.X0());
                        textView6.setGravity(17);
                        frameLayout3 = frameLayout7;
                        nbVar = frameLayout3;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 8:
                        ?? linearLayout2 = new LinearLayout(context5);
                        linearLayout2.setPadding(pm.M(6.0f) + z76Var.v0, 0, pm.M(6.0f) + z76Var.v0, 0);
                        linearLayout2.setOrientation(1);
                        ul6 ul6Var = new ul6(context5);
                        aa6 aa6Var = new aa6(context5, null);
                        if (z76Var.e1()) {
                            i5 = 2131753144;
                        } else {
                            i5 = 2131753145;
                        }
                        SpannableStringBuilder X2 = pm.X2(rf6.M0(i5, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new g41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = z76Var.getContext().getResources().getDrawable(2131232074).mutate();
                        int i23 = ave.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i23, PorterDuff.Mode.SRC_IN));
                        fn2 fn2Var = new fn2(0, mutate);
                        fn2Var.a(i23);
                        fn2Var.c(pm.M(18.0f));
                        fn2Var.I = pm.M(11.0f);
                        fn2Var.r = -pm.M(5.0f);
                        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                        aa6Var.setText(TextUtils.concat(X2, " ", pm.L2(spannableStringBuilder, spannableString, ">")));
                        aa6Var.setTextSize(1, 14.0f);
                        aa6Var.setLineSpacing(pm.M(3.0f), 1.0f);
                        wue wueVar6 = z76Var.K0;
                        if (wueVar6 instanceof j63) {
                            bwe.X(aa6Var, ave.s6, wueVar6);
                        } else {
                            bwe.X(aa6Var, ave.A6, wueVar6);
                        }
                        aa6Var.setGravity(1);
                        aa6Var.setOnClickListener(new View.OnClickListener(this) {
                            public final xc b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view8) {
                                byte b2 = r2;
                                xc xcVar = this.b;
                                switch (b2) {
                                    case 0:
                                        z76 z76Var2 = (z76) xcVar.d;
                                        uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                        return;
                                    case 1:
                                        z76 z76Var3 = (z76) xcVar.d;
                                        pm.g(z76Var3.X0());
                                        z76Var3.dismiss();
                                        return;
                                    case 2:
                                        pm.g(((z76) xcVar.d).X0());
                                        return;
                                    default:
                                        z76 z76Var4 = (z76) xcVar.d;
                                        z76Var4.K2.run();
                                        z76Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        ul6Var.setOnClickListener(new c15(aa6Var, (byte) 23));
                        if (z76Var.f1()) {
                            k61 k61Var = new k61(z76Var.K0, context5, true);
                            k61Var.i(rf6.M0(2131751690, null), false, true);
                            k61Var.setOnClickListener(new View.OnClickListener(this) {
                                public final xc b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view8) {
                                    byte b2 = r2;
                                    xc xcVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            z76 z76Var2 = (z76) xcVar.d;
                                            uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                            return;
                                        case 1:
                                            z76 z76Var3 = (z76) xcVar.d;
                                            pm.g(z76Var3.X0());
                                            z76Var3.dismiss();
                                            return;
                                        case 2:
                                            pm.g(((z76) xcVar.d).X0());
                                            return;
                                        default:
                                            z76 z76Var4 = (z76) xcVar.d;
                                            z76Var4.K2.run();
                                            z76Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                            LinearLayout linearLayout3 = new LinearLayout(context5);
                            linearLayout3.addView(z76Var.A2, g2i.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout3.addView(k61Var, g2i.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout2.addView(linearLayout3, g2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout2.addView(z76Var.z2, g2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout2.addView(ul6Var, g2i.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout2.addView(aa6Var, g2i.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout3 = linearLayout2;
                        nbVar = frameLayout3;
                        i4 = -2;
                        i15 = -1;
                        frameLayout4 = nbVar;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    case 9:
                        x76Var = new u76(z76Var, context5, z76Var.K0);
                        i4 = -2;
                        frameLayout4 = x76Var;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                    default:
                        x76 x76Var2 = new x76(z76Var, context5);
                        z76Var.X1 = x76Var2;
                        x76Var = x76Var2;
                        i4 = -2;
                        frameLayout4 = x76Var;
                        return zo6.j(frameLayout4, frameLayout4, i15, i4);
                }
            case 13:
                i47 i47Var = (i47) obj;
                boolean z3 = i47Var.a;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                view5 = new h47(viewGroup.getContext(), i47Var, z3);
                            } else {
                                e eVar = i47Var.g;
                                ?? yl2Var = new yl2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                                if (i47Var.B) {
                                    bwe.h(ave.X5, eVar.getResourceProvider(), yl2Var);
                                }
                                yl2Var.e(ave.X5, ave.U6, -1);
                                yl2Var.setViewType(15);
                                yl2Var.setMemberRequestButton(z3);
                                yl2Var.setIsSingleCell(true);
                                yl2Var.setItemsCount(1);
                                yl2Var.setTag(-33024);
                                b72Var = yl2Var;
                            }
                        } else {
                            view5 = new View(viewGroup.getContext());
                        }
                    } else {
                        b72 b72Var2 = new b72(viewGroup.getContext(), (byte) 13);
                        b72Var2.setTag(-33024);
                        b72Var = b72Var2;
                    }
                    view5 = b72Var;
                } else {
                    view5 = new View(viewGroup.getContext());
                }
                return new rc9(view5);
            case 14:
                f97 f97Var = new f97(viewGroup.getContext());
                f97Var.setLayoutParams(new dc9(-1, pm.M(50.0f)));
                return new rc9(f97Var);
            case 15:
                wue wueVar7 = ((ov7) obj).f;
                Context context6 = viewGroup.getContext();
                int i24 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            xi5 xi5Var3 = new xi5(context6, wueVar7);
                            bwe.h(ave.X5, wueVar7, xi5Var3);
                            xi5Var = xi5Var3;
                        } else {
                            xi5Var = new iga(context6, (dd8) null);
                        }
                    } else {
                        n23 n23Var = new n23(70, wueVar7, context6);
                        n23Var.d = (byte) 61;
                        bwe.h(ave.X5, wueVar7, n23Var);
                        xi5Var = n23Var;
                    }
                } else {
                    ?? frameLayout8 = new FrameLayout(context6);
                    RadioButton radioButton = new RadioButton(context6);
                    frameLayout8.b = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, wueVar7);
                    boolean z4 = rf6.a0;
                    if (z4) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    int i25 = i6 | 16;
                    int i26 = 20;
                    if (z4) {
                        i7 = 0;
                    } else {
                        i7 = 20;
                    }
                    float f2 = i7;
                    if (!z4) {
                        i26 = 0;
                    }
                    frameLayout8.addView(radioButton, g2i.d(22, 22.0f, i25, f2, 0.0f, i26, 0.0f));
                    xg2 xg2Var = new xg2(24, wueVar7, context6);
                    frameLayout8.c = xg2Var;
                    int i27 = ave.X5;
                    xg2Var.b(-1, i27, ave.e7);
                    xg2Var.setDrawUnchecked(false);
                    xg2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = rf6.a0;
                    if (z5) {
                        i8 = 5;
                    } else {
                        i8 = 3;
                    }
                    int i28 = i8 | 16;
                    int i29 = 18;
                    if (z5) {
                        i9 = 0;
                    } else {
                        i9 = 18;
                    }
                    float f3 = i9;
                    if (!z5) {
                        i29 = 0;
                    }
                    frameLayout8.addView(xg2Var, g2i.d(26, 26.0f, i28, f3, 0.0f, i29, 0.0f));
                    xg2Var.a(true, false);
                    TextView textView7 = new TextView(context6);
                    frameLayout8.a = textView7;
                    bwe.X(textView7, ave.A6, wueVar7);
                    qp8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    if (rf6.a0) {
                        i10 = 5;
                    } else {
                        i10 = 3;
                    }
                    textView7.setGravity(i10 | 16);
                    boolean z6 = rf6.a0;
                    if (z6) {
                        i11 = 5;
                    } else {
                        i11 = 3;
                    }
                    int i30 = i11 | 16;
                    if (z6) {
                        i12 = 23;
                    } else {
                        i12 = 61;
                    }
                    float f4 = i12;
                    if (!z6) {
                        i24 = 23;
                    }
                    frameLayout8.addView(textView7, g2i.d(-2, -2.0f, i30, f4, 0.0f, i24, 0.0f));
                    bwe.h(i27, wueVar7, frameLayout8);
                    xi5Var = frameLayout8;
                }
                return zo6.j(xi5Var, xi5Var, -1, -2);
            case 16:
                Context context7 = viewGroup.getContext();
                sq8 sq8Var = (sq8) obj;
                View Y0 = sq8Var.Y0(context7, i);
                if (Y0 != null) {
                    return zo6.j(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    rq8Var = new rq8(this, context7, sq8Var.K0);
                                } else {
                                    gse gseVar = new gse(context7, sq8Var.K0);
                                    gseVar.setBackground(true);
                                    String M0 = rf6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i31 = ave.Rc;
                                    gseVar.setText(pm.L2(pm.S2(M0, i31, 0, new Runnable(this) {
                                        public final xc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            xc xcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131743609, null));
                                                    return;
                                                default:
                                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131746314, null));
                                                    return;
                                            }
                                        }
                                    }, null), pm.S2(rf6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i31, 0, new Runnable(this) {
                                        public final xc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            xc xcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131743609, null));
                                                    return;
                                                default:
                                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131746314, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    rq8Var = gseVar;
                                }
                            } else {
                                rq8Var = new t1(context7, (byte) 0);
                            }
                        } else {
                            rq8Var = new b72(context7, (byte) 21);
                        }
                    } else {
                        int i32 = ave.U6;
                        iga igaVar2 = new iga(context7, ave.u0(i32, sq8Var.K0), 0);
                        bwe.h(i32, sq8Var.K0, igaVar2);
                        rq8Var = igaVar2;
                    }
                } else {
                    nve nveVar = new nve((byte) 11, context7, this);
                    sq8Var.m2 = nveVar;
                    nveVar.setOrientation(1);
                    View view8 = sq8Var.v2;
                    if (view8 == null) {
                        sq8Var.l2 = new ya4(context7, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i33 = ave.vk;
                        canvas.drawColor(en2.f(0.5f, ave.u0(i33, sq8Var.K0), ave.u0(ave.b5, sq8Var.K0)));
                        sq8Var.l2.setBackgroundBitmap(createBitmap);
                        lv4 lv4Var = sq8Var.l2.b;
                        lv4Var.z = i33;
                        lv4Var.A = ave.uk;
                        lv4Var.b();
                        nveVar.addView(sq8Var.l2, g2i.r(160, 160, 1));
                    } else {
                        if (view8.getParent() != null) {
                            ((ViewGroup) sq8Var.v2.getParent()).removeView(sq8Var.v2);
                        }
                        sq8Var.V0(nveVar);
                    }
                    if (sq8Var.H2 == null) {
                        FrameLayout frameLayout9 = new FrameLayout(context7);
                        sq8Var.H2 = frameLayout9;
                        frameLayout9.setClipChildren(false);
                        Integer num = sq8Var.o2;
                        if (num == null) {
                            intValue = ave.u0(ave.p6, sq8Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        sq8Var.I2 = new aa6[2];
                        for (int i34 = 0; i34 < 2; i34++) {
                            sq8Var.I2[i34] = new kk(context7, sq8Var.K0, (byte) 7);
                            aa6 aa6Var2 = sq8Var.I2[i34];
                            if (i34 == 0) {
                                i13 = 0;
                            } else {
                                i13 = 8;
                            }
                            aa6Var2.setVisibility(i13);
                            sq8Var.I2[i34].setTextSize(1, 16.0f);
                            sq8Var.I2[i34].setTypeface(pm.o());
                            sq8Var.I2[i34].setGravity(1);
                            bwe.X(sq8Var.I2[i34], ave.A6, sq8Var.K0);
                            bwe.G(sq8Var.I2[i34], ave.D6, sq8Var.K0);
                            sq8Var.H2.addView(sq8Var.I2[i34], g2i.c(-2.0f, -1));
                        }
                    }
                    if (sq8Var.H2.getParent() != null) {
                        ((ViewGroup) sq8Var.H2.getParent()).removeView(sq8Var.H2);
                    }
                    nveVar.addView(sq8Var.H2, g2i.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (sq8Var.J2 == null) {
                        aa6 aa6Var3 = new aa6(sq8Var.getContext(), sq8Var.K0);
                        sq8Var.J2 = aa6Var3;
                        aa6Var3.setTextSize(1, 14.0f);
                        sq8Var.J2.setGravity(1);
                        bwe.X(sq8Var.J2, ave.A6, sq8Var.K0);
                        bwe.G(sq8Var.J2, ave.D6, sq8Var.K0);
                    }
                    if (sq8Var.J2.getParent() != null) {
                        ((ViewGroup) sq8Var.J2.getParent()).removeView(sq8Var.J2);
                    }
                    nveVar.addView(sq8Var.J2, g2i.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    sq8Var.a1(false);
                    sq8Var.k2 = new yb(context7, (byte) 5);
                    ju5 ju5Var = new ju5((byte) 17, context7, this);
                    ju5Var.setClipChildren(false);
                    ju5Var.addView(sq8Var.k2);
                    ju5Var.addView(nveVar);
                    ya4 ya4Var = sq8Var.l2;
                    rq8Var = ju5Var;
                    if (ya4Var != null) {
                        ya4Var.setStarParticlesView(sq8Var.k2);
                        rq8Var = ju5Var;
                    }
                }
                rq8Var.setLayoutParams(new dc9(-1, -2));
                sq8Var.U0(i, rq8Var);
                return new rc9(rq8Var);
            case 17:
                z99 z99Var = (z99) obj;
                Context context8 = viewGroup.getContext();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                view6 = new View(context8);
                            } else {
                                view6 = new b7a(context8, true, false, z99Var.K0, true);
                            }
                        } else {
                            view6 = new xi5(context8, 22);
                        }
                    } else {
                        int i35 = ave.U6;
                        View igaVar3 = new iga(context8, ave.v0(null, i35, false), 0);
                        bwe.h(i35, null, igaVar3);
                        view6 = igaVar3;
                    }
                } else {
                    y99 y99Var = new y99(context8);
                    y99Var.a(z99Var.T1, z99Var.R1);
                    view6 = y99Var;
                }
                return zo6.j(view6, view6, -1, -2);
            case 18:
                return N(viewGroup, i);
            case 19:
                n0a n0aVar = (n0a) obj;
                return new rc9(new m0a(n0aVar, n0aVar.getContext()));
            case 20:
                ?? view9 = new View(((zxa) obj).getContext());
                view9.a = 0;
                return new rc9(view9);
            case 21:
                return O(viewGroup, i);
            case 22:
                return P(viewGroup, i);
            case 23:
                return Q(viewGroup, i);
            default:
                i5g i5gVar = (i5g) obj;
                return new rc9(new f5g(i5gVar.I, i5gVar.c));
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        boolean z;
        switch (this.c) {
            case 19:
                n0a n0aVar = (n0a) this.d;
                ArrayList arrayList = n0aVar.r;
                int b = rc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    m0a m0aVar = (m0a) rc9Var.a;
                    if (((k0a) arrayList.get(b)).a.h == n0aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m0aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(rc9 rc9Var, int i) {
    }

    private final void G(rc9 rc9Var, int i) {
    }
}
