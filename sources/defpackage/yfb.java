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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yfb implements qic {
    public final byte a;
    public final ohb b;

    public yfb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        hyb hybVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        kgb kgbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        w39 w39Var = null;
        int i2 = 0;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                kn4 kn4Var = ohbVar.s;
                float floatValue = ((Float) obj).floatValue();
                kn4Var.o = floatValue;
                kn4Var.n = kn4.f(floatValue);
                kn4Var.g();
                return;
            case 1:
                kn4 kn4Var2 = ohbVar.s;
                kn4Var2.p = ((Float) obj).floatValue();
                kn4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null) {
                    pl.y2(wdbVar.g0);
                    ohbVar.L1.g0 = bitmap;
                    sfb sfbVar = ohbVar.r0;
                    if (sfbVar != null) {
                        sfbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wdb wdbVar2 = (wdb) obj;
                ohbVar.W(wdbVar2, false);
                int i3 = ohbVar.c;
                xbb O1 = ah7.s1(i3).O1();
                bm6 bm6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                wbb wbbVar = new wbb(O1, wdbVar2);
                boolean z5 = wdbVar2.g;
                long j = wbbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) bm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        bm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(wdbVar2.f), wbbVar);
                } else {
                    O1.c(j, wbbVar, O1.b, false);
                }
                O1.c(j, wbbVar, O1.c, true);
                if (j != ygc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (vh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
                                arrayList2.add(0, (TL_stories.PeerStories) arrayList2.remove(i5));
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
                                if (vh3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
                                    arrayList.add(0, (TL_stories.PeerStories) arrayList.remove(i6));
                                    z = true;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        tL_peerStories.peer = ah7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                wbbVar.d();
                es7.f(i4).k(328, new Object[0]);
                if (wdbVar2.c && !wdbVar2.g) {
                    ah7.s1(i3).O1().w.b(wdbVar2);
                }
                if (wdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(wdbVar2.a).cancelRequest(wdbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                w39 w39Var2 = (w39) obj;
                if (ohbVar.D0 != null) {
                    nz9 nz9Var = ohbVar.E0;
                    if (w39Var2 == null) {
                        str = null;
                    } else {
                        str = w39Var2.a;
                    }
                    nz9Var.setLink(str);
                    chb chbVar = ohbVar.B0;
                    if (chbVar != null) {
                        x39 x39Var = chbVar.c;
                        if (ohbVar.E0.E) {
                            w39Var = (w39) ohbVar.D0.e;
                        }
                        x39Var.b(w39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null) {
                    wdbVar3.I0 = num.intValue();
                    ah7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                x73 x73Var = ohbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                m21 m21Var = new n21(ohbVar.b, new oz((byte) 15)).a;
                WindowManager.LayoutParams layout = m21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ohbVar.r.getWidth();
                    layout.y = (int) (ohbVar.r.getY() + pl.M(56.0f));
                    n21 n21Var = m21Var.a;
                    n21Var.getWindow().setAttributes(n21Var.b);
                }
                m21Var.setTouchable(true);
                new c41(m21Var, x73Var).G(2131624021, 3, pl.P2(qf6.G(intValue, "StoryPeriodPremium", new Object[0]), wtb.Xc, 0, new igb(ohbVar, (byte) 1), x73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (hybVar = ohbVar.a1) != null && hybVar.Q) {
                    hybVar.Q = false;
                    if (hybVar.F && hybVar.h == null) {
                        hybVar.H = true;
                        ayb aybVar = hybVar.a;
                        if (aybVar != null) {
                            aybVar.e1(true);
                        }
                    }
                }
                ohbVar.Y0.x(2, bool.booleanValue());
                ohbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = ohbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                op8.s(animate, f, 120L);
                u31 u31Var = u31.x;
                if (u31Var != null && u31Var.a == 2) {
                    u31Var.l();
                    return;
                }
                return;
            case 8:
                ohbVar.j();
                ohbVar.k();
                ohbVar.g((Runnable) obj);
                return;
            case 9:
                sm2 sm2Var = (sm2) obj;
                chb chbVar2 = ohbVar.B0;
                ohbVar.A0 = sm2Var;
                chbVar2.o(sm2Var);
                ohbVar.J0.setSelected(sm2Var);
                tgb tgbVar = ohbVar.C0;
                if (tgbVar != null) {
                    tgbVar.recordHevc = !ohbVar.B0.i();
                }
                ohbVar.H0.setDrawable(new tm2(sm2Var, false));
                ohbVar.c0(ohbVar.I0, ohbVar.J0.e, true);
                eb9 eb9Var = ohbVar.P0;
                if (ohbVar.B0.i()) {
                    f2 = ohbVar.B0.getFilledProgress();
                }
                eb9Var.e(true, f2);
                bx4 bx4Var = ohbVar.N0;
                if (bx4Var != null) {
                    bx4Var.setMultipleOnClick(ohbVar.B0.i());
                    ohbVar.N0.setMaxCount(Math.min(10, sm2.b() - ohbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                ohbVar.P = true;
                ohbVar.p(true);
                pl.f3(new ho0((qic) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ohbVar.Q1 && !ohbVar.R1) {
                    int intValue2 = num2.intValue();
                    ohbVar.P1 = intValue2;
                    t7a t7aVar = ohbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t7aVar.a(z2, true);
                    if (ohbVar.P1 == 1 && !ohbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ohbVar.i0(z3, true);
                    ohbVar.R0.a(num2.intValue());
                    eb9 eb9Var2 = ohbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    eb9Var2.o0 = -1.0f;
                    eb9Var2.p0 = z4;
                    eb9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        tgb tgbVar2 = ohbVar.C0;
                        if (tgbVar2 != null && tgbVar2.isDual()) {
                            ohbVar.C0.toggleDual();
                        }
                        gk5 gk5Var = ohbVar.m1;
                        if (gk5Var != null) {
                            gk5Var.f(true);
                        }
                        gk5 gk5Var2 = ohbVar.n1;
                        if (gk5Var2 != null) {
                            gk5Var2.f(true);
                        }
                        gk5 gk5Var3 = ohbVar.X0;
                        if (gk5Var3 != null) {
                            gk5Var3.f(true);
                        }
                        ohbVar.B0.o(null);
                        ohbVar.B0.b();
                        ohbVar.J0.setSelected((sm2) null);
                        tgb tgbVar3 = ohbVar.C0;
                        if (tgbVar3 != null) {
                            tgbVar3.recordHevc = !ohbVar.B0.i();
                        }
                    }
                    ohbVar.J0.a(false, true);
                    ohbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                eb9 eb9Var3 = ohbVar.P0;
                eb9Var3.o0 = f3.floatValue();
                eb9Var3.invalidate();
                eb9 eb9Var4 = ohbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                eb9Var4.setVisibility(i);
                ohbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                b61 b61Var = ohbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                b61Var.setVisibility(i7);
                ohbVar.Q0.setAlpha(pl.z1(f3.floatValue(), 0.0f, -1.0f));
                ohbVar.Q0.setScaleX(pl.T1(0.8f, 1.0f, pl.z1(f3.floatValue(), 0.0f, -1.0f)));
                ohbVar.Q0.setScaleY(pl.T1(0.8f, 1.0f, pl.z1(f3.floatValue(), 0.0f, -1.0f)));
                ohbVar.Q0.setTranslationY(pl.W1(pl.z1(f3.floatValue(), 0.0f, -1.0f), pl.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    ohbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (ohbVar.L1 != null) {
                    ehb ehbVar = ohbVar.d1;
                    if (!ehbVar.O1) {
                        ehbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            ohbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            ohbVar.l0(0, false, true);
                            sgb sgbVar = ohbVar.w1;
                            if (sgbVar != null) {
                                sgbVar.G0 = false;
                                sgbVar.S0(0);
                                sgbVar.E0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            ohbVar.l0(0, false, true);
                            sgb sgbVar2 = ohbVar.w1;
                            if (sgbVar2 != null) {
                                sgbVar2.S0(2);
                                sgbVar2.j2 = true;
                                sgbVar2.n0(true);
                                ohbVar.w1.G0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            ohbVar.t();
                            ohbVar.G();
                            sgb sgbVar3 = ohbVar.w1;
                            if (sgbVar3 != null) {
                                sgbVar3.S0(1);
                                sgbVar3.B0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            ohbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            ohbVar.l0(3, false, true);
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
                FrameLayout frameLayout = ohbVar.Z0;
                if (frameLayout != null) {
                    if (ohbVar.h0 == 2) {
                        M = pl.M(68.0f);
                    } else {
                        M = pl.M(64.0f) + (-(pl.M(12.0f) + ohbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                kgb kgbVar2 = ohbVar.e1;
                if (kgbVar2 != null) {
                    int i8 = -(pl.M(24.0f) + ohbVar.d1.getEditTextHeight());
                    hyb hybVar2 = ohbVar.a1;
                    if (hybVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = hybVar2.getContentHeight() - pl.M(5.0f);
                    }
                    kgbVar2.setTranslationY(i8 - contentHeight);
                }
                u31 u31Var2 = u31.x;
                if (u31Var2 != null && u31Var2.a == 2) {
                    u31Var2.l();
                }
                if (ohbVar.d1.p0 && (kgbVar = ohbVar.e1) != null) {
                    kgbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                qfb qfbVar = (qfb) obj;
                wdb wdbVar4 = ohbVar.L1;
                if (wdbVar4 != null) {
                    wdbVar4.E0 = qfbVar;
                }
                ArrayList arrayList3 = ohbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((wdb) obj2).E0 = qfbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                wdb wdbVar5 = ohbVar.L1;
                if (wdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    wdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ohbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((wdb) obj3).v0 = ohbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                wdb wdbVar6 = ohbVar.L1;
                if (wdbVar6 != null) {
                    wdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = ohbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((wdb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                wdb wdbVar7 = ohbVar.L1;
                if (wdbVar7 != null) {
                    Bitmap bitmap3 = wdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ohbVar.L1.g0 = bitmap2;
                    sfb sfbVar2 = ohbVar.r0;
                    if (sfbVar2 != null) {
                        sfbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ohbVar.z0 = (qfb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                t7a t7aVar2 = ohbVar.p0;
                ohbVar.y0 = inputPeer2;
                t7aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                t7a t7aVar3 = ohbVar.p0;
                ohbVar.y0 = inputPeer3;
                t7aVar3.set(inputPeer3);
                return;
        }
    }
}
