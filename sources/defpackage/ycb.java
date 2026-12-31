package defpackage;

import android.graphics.Bitmap;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class ycb implements yjf {
    public final byte a;
    public final neb b;

    public ycb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        oze ozeVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        kdb kdbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        l39 l39Var = null;
        int i2 = 0;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                xm4 xm4Var = nebVar.s;
                float floatValue = ((Float) obj).floatValue();
                xm4Var.o = floatValue;
                xm4Var.n = xm4.f(floatValue);
                xm4Var.g();
                return;
            case 1:
                xm4 xm4Var2 = nebVar.s;
                xm4Var2.p = ((Float) obj).floatValue();
                xm4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null) {
                    pm.A2(bbbVar.g0);
                    nebVar.O1.g0 = bitmap;
                    tcb tcbVar = nebVar.u0;
                    if (tcbVar != null) {
                        tcbVar.K0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bbb bbbVar2 = (bbb) obj;
                nebVar.W(bbbVar2, false);
                int i3 = nebVar.c;
                t8b S1 = gg7.w1(i3).S1();
                bm6 bm6Var = S1.e;
                int i4 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                s8b s8bVar = new s8b(S1, bbbVar2);
                boolean z5 = bbbVar2.g;
                long j = s8bVar.N;
                if (z5) {
                    HashMap hashMap = (HashMap) bm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        bm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(bbbVar2.f), s8bVar);
                } else {
                    S1.c(j, s8bVar, S1.b, false);
                }
                S1.c(j, s8bVar, S1.c, true);
                if (j != zhf.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (nth.n(((qnc) arrayList2.get(i5)).peer) == j) {
                                arrayList2.add(0, (qnc) arrayList2.remove(i5));
                                z = true;
                            } else {
                                i5++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList.size()) {
                                if (nth.n(((qnc) arrayList.get(i6)).peer) == j) {
                                    arrayList.add(0, (qnc) arrayList.remove(i6));
                                    z = true;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        qnc qncVar = new qnc();
                        qncVar.peer = gg7.w1(i4).C1(j);
                        S1.d0(j, qncVar);
                        arrayList2.add(0, qncVar);
                        S1.Q(j);
                    }
                }
                s8bVar.d();
                ws7.f(i4).k(334, new Object[0]);
                if (bbbVar2.c && !bbbVar2.g) {
                    gg7.w1(i3).S1().w.b(bbbVar2);
                }
                if (bbbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(bbbVar2.a).cancelRequest(bbbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                l39 l39Var2 = (l39) obj;
                if (nebVar.G0 != null) {
                    ey9 ey9Var = nebVar.H0;
                    if (l39Var2 == null) {
                        str = null;
                    } else {
                        str = l39Var2.a;
                    }
                    ey9Var.setLink(str);
                    ceb cebVar = nebVar.E0;
                    if (cebVar != null) {
                        m39 m39Var = cebVar.c;
                        if (nebVar.H0.H) {
                            l39Var = (l39) nebVar.G0.d;
                        }
                        m39Var.b(l39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null) {
                    bbbVar3.I0 = num.intValue();
                    gg7.g1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                j63 j63Var = nebVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                v21 v21Var = new w21(nebVar.b, new k00((byte) 15)).a;
                WindowManager.LayoutParams layout = v21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nebVar.r.getWidth();
                    layout.y = (int) (nebVar.r.getY() + pm.M(56.0f));
                    w21 w21Var = v21Var.a;
                    w21Var.getWindow().setAttributes(w21Var.b);
                }
                v21Var.setTouchable(true);
                new j41(v21Var, j63Var).G(2131624021, 3, pm.S2(rf6.G(intValue, "StoryPeriodPremium", new Object[0]), ave.Rc, 0, new idb(nebVar, (byte) 1), j63Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (ozeVar = nebVar.d1) != null && ozeVar.T) {
                    ozeVar.T = false;
                    if (ozeVar.I && ozeVar.h == null) {
                        ozeVar.K = true;
                        hze hzeVar = ozeVar.a;
                        if (hzeVar != null) {
                            hzeVar.U(true);
                        }
                    }
                }
                nebVar.b1.x(2, bool.booleanValue());
                nebVar.c1.clearAnimation();
                ViewPropertyAnimator animate = nebVar.c1.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                qp8.t(animate, f, 120L);
                c41 c41Var = c41.x;
                if (c41Var != null && c41Var.a == 2) {
                    c41Var.l();
                    return;
                }
                return;
            case 8:
                nebVar.j();
                nebVar.k();
                nebVar.g((Runnable) obj);
                return;
            case 9:
                il2 il2Var = (il2) obj;
                ceb cebVar2 = nebVar.E0;
                nebVar.D0 = il2Var;
                cebVar2.o(il2Var);
                nebVar.M0.setSelected(il2Var);
                tdb tdbVar = nebVar.F0;
                if (tdbVar != null) {
                    tdbVar.recordHevc = !nebVar.E0.i();
                }
                nebVar.K0.setDrawable(new jl2(il2Var, false));
                nebVar.c0(nebVar.L0, nebVar.M0.e, true);
                ka9 ka9Var = nebVar.S0;
                if (nebVar.E0.i()) {
                    f2 = nebVar.E0.getFilledProgress();
                }
                ka9Var.e(true, f2);
                uw4 uw4Var = nebVar.Q0;
                if (uw4Var != null) {
                    uw4Var.setMultipleOnClick(nebVar.E0.i());
                    nebVar.Q0.setMaxCount(Math.min(10, il2.b() - nebVar.E0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                nebVar.S = true;
                nebVar.p(true);
                pm.i3(new ap0((yjf) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nebVar.T1 && !nebVar.U1) {
                    int intValue2 = num2.intValue();
                    nebVar.S1 = intValue2;
                    e6a e6aVar = nebVar.s0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e6aVar.a(z2, true);
                    if (nebVar.S1 == 1 && !nebVar.M0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    nebVar.i0(z3, true);
                    nebVar.U0.a(num2.intValue());
                    ka9 ka9Var2 = nebVar.S0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ka9Var2.r0 = -1.0f;
                    ka9Var2.s0 = z4;
                    ka9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        tdb tdbVar2 = nebVar.F0;
                        if (tdbVar2 != null && tdbVar2.isDual()) {
                            nebVar.F0.toggleDual();
                        }
                        wj5 wj5Var = nebVar.p1;
                        if (wj5Var != null) {
                            wj5Var.f(true);
                        }
                        wj5 wj5Var2 = nebVar.q1;
                        if (wj5Var2 != null) {
                            wj5Var2.f(true);
                        }
                        wj5 wj5Var3 = nebVar.a1;
                        if (wj5Var3 != null) {
                            wj5Var3.f(true);
                        }
                        nebVar.E0.o(null);
                        nebVar.E0.b();
                        nebVar.M0.setSelected((il2) null);
                        tdb tdbVar3 = nebVar.F0;
                        if (tdbVar3 != null) {
                            tdbVar3.recordHevc = !nebVar.E0.i();
                        }
                    }
                    nebVar.M0.a(false, true);
                    nebVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                ka9 ka9Var3 = nebVar.S0;
                ka9Var3.r0 = f3.floatValue();
                ka9Var3.invalidate();
                ka9 ka9Var4 = nebVar.S0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                ka9Var4.setVisibility(i);
                nebVar.S0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                k61 k61Var = nebVar.T0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                k61Var.setVisibility(i7);
                nebVar.T0.setAlpha(pm.B1(f3.floatValue(), 0.0f, -1.0f));
                nebVar.T0.setScaleX(pm.V1(0.8f, 1.0f, pm.B1(f3.floatValue(), 0.0f, -1.0f)));
                nebVar.T0.setScaleY(pm.V1(0.8f, 1.0f, pm.B1(f3.floatValue(), 0.0f, -1.0f)));
                nebVar.T0.setTranslationY(pm.Y1(pm.B1(f3.floatValue(), 0.0f, -1.0f), pm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    nebVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (nebVar.O1 != null) {
                    eeb eebVar = nebVar.g1;
                    if (!eebVar.R1) {
                        eebVar.clearFocus();
                        if (num3.intValue() == 5) {
                            nebVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            nebVar.l0(0, false, true);
                            sdb sdbVar = nebVar.z1;
                            if (sdbVar != null) {
                                sdbVar.q0 = false;
                                sdbVar.L0(0);
                                sdbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            nebVar.l0(0, false, true);
                            sdb sdbVar2 = nebVar.z1;
                            if (sdbVar2 != null) {
                                sdbVar2.L0(2);
                                sdbVar2.V1 = true;
                                sdbVar2.f0(true);
                                nebVar.z1.q0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            nebVar.t();
                            nebVar.G();
                            sdb sdbVar3 = nebVar.z1;
                            if (sdbVar3 != null) {
                                sdbVar3.L0(1);
                                sdbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            nebVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            nebVar.l0(3, false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                Integer num4 = (Integer) obj;
                FrameLayout frameLayout = nebVar.c1;
                if (frameLayout != null) {
                    if (nebVar.k0 == 2) {
                        M = pm.M(68.0f);
                    } else {
                        M = pm.M(64.0f) + (-(pm.M(12.0f) + nebVar.g1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                kdb kdbVar2 = nebVar.h1;
                if (kdbVar2 != null) {
                    int i8 = -(pm.M(24.0f) + nebVar.g1.getEditTextHeight());
                    oze ozeVar2 = nebVar.d1;
                    if (ozeVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = ozeVar2.getContentHeight() - pm.M(5.0f);
                    }
                    kdbVar2.setTranslationY(i8 - contentHeight);
                }
                c41 c41Var2 = c41.x;
                if (c41Var2 != null && c41Var2.a == 2) {
                    c41Var2.l();
                }
                if (nebVar.g1.s0 && (kdbVar = nebVar.h1) != null) {
                    kdbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                rcb rcbVar = (rcb) obj;
                bbb bbbVar4 = nebVar.O1;
                if (bbbVar4 != null) {
                    bbbVar4.E0 = rcbVar;
                }
                ArrayList arrayList3 = nebVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((bbb) obj2).E0 = rcbVar;
                    }
                    return;
                }
                return;
            case 16:
                h4c h4cVar = (h4c) obj;
                bbb bbbVar5 = nebVar.O1;
                h4c h4cVar2 = h4cVar;
                if (bbbVar5 != null) {
                    if (h4cVar == null) {
                        h4cVar2 = new TLObject();
                    }
                    bbbVar5.v0 = h4cVar2;
                    ArrayList arrayList4 = nebVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((bbb) obj3).v0 = nebVar.O1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                bbb bbbVar6 = nebVar.O1;
                if (bbbVar6 != null) {
                    bbbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nebVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((bbb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                bbb bbbVar7 = nebVar.O1;
                if (bbbVar7 != null) {
                    Bitmap bitmap3 = bbbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nebVar.O1.g0 = bitmap2;
                    tcb tcbVar2 = nebVar.u0;
                    if (tcbVar2 != null) {
                        tcbVar2.K0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                nebVar.C0 = (rcb) obj;
                return;
            case 20:
                h4c h4cVar3 = (h4c) obj;
                e6a e6aVar2 = nebVar.s0;
                nebVar.B0 = h4cVar3;
                e6aVar2.set(h4cVar3);
                return;
            default:
                h4c h4cVar4 = (h4c) obj;
                e6a e6aVar3 = nebVar.s0;
                nebVar.B0 = h4cVar4;
                e6aVar3.set(h4cVar4);
                return;
        }
    }
}
