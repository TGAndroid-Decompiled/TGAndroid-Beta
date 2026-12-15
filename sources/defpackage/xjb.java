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
public final class xjb implements qmc {
    public final byte a;
    public final nlb b;

    public xjb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        String str;
        k2c k2cVar;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        jkb jkbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        n79 n79Var = null;
        int i2 = 0;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                mo4 mo4Var = nlbVar.s;
                float floatValue = ((Float) obj).floatValue();
                mo4Var.o = floatValue;
                mo4Var.n = mo4.f(floatValue);
                mo4Var.g();
                return;
            case 1:
                mo4 mo4Var2 = nlbVar.s;
                mo4Var2.p = ((Float) obj).floatValue();
                mo4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                whb whbVar = nlbVar.L1;
                if (whbVar != null) {
                    bm.z2(whbVar.g0);
                    nlbVar.L1.g0 = bitmap;
                    rjb rjbVar = nlbVar.r0;
                    if (rjbVar != null) {
                        rjbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                whb whbVar2 = (whb) obj;
                nlbVar.W(whbVar2, false);
                int i3 = nlbVar.c;
                yfb O1 = ij7.s1(i3).O1();
                ro6 ro6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                xfb xfbVar = new xfb(O1, whbVar2);
                boolean z5 = whbVar2.g;
                long j = xfbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) ro6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        ro6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(whbVar2.f), xfbVar);
                } else {
                    O1.c(j, xfbVar, O1.b, false);
                }
                O1.c(j, xfbVar, O1.c, true);
                if (j != wkc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (ri3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (ri3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = ij7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                xfbVar.d();
                ov7.f(i4).k(330, new Object[0]);
                if (whbVar2.c && !whbVar2.g) {
                    ij7.s1(i3).O1().w.b(whbVar2);
                }
                if (whbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(whbVar2.a).cancelRequest(whbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                n79 n79Var2 = (n79) obj;
                if (nlbVar.D0 != null) {
                    x2a x2aVar = nlbVar.E0;
                    if (n79Var2 == null) {
                        str = null;
                    } else {
                        str = n79Var2.a;
                    }
                    x2aVar.setLink(str);
                    blb blbVar = nlbVar.B0;
                    if (blbVar != null) {
                        o79 o79Var = blbVar.c;
                        if (nlbVar.E0.E) {
                            n79Var = (n79) nlbVar.D0.d;
                        }
                        o79Var.b(n79Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null) {
                    whbVar3.I0 = num.intValue();
                    ij7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                s83 s83Var = nlbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                w21 w21Var = new x21(nlbVar.b, new zz((byte) 15)).a;
                WindowManager.LayoutParams layout = w21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nlbVar.r.getWidth();
                    layout.y = (int) (nlbVar.r.getY() + bm.M(56.0f));
                    x21 x21Var = w21Var.a;
                    x21Var.getWindow().setAttributes(x21Var.b);
                }
                w21Var.setTouchable(true);
                new m41(w21Var, s83Var).G(2131624021, 3, bm.Q2(fi6.G(intValue, "StoryPeriodPremium", new Object[0]), vxb.Rc, 0, new hkb(nlbVar, (byte) 1), s83Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (k2cVar = nlbVar.a1) != null && k2cVar.Q) {
                    k2cVar.Q = false;
                    if (k2cVar.F && k2cVar.h == null) {
                        k2cVar.H = true;
                        e2c e2cVar = k2cVar.a;
                        if (e2cVar != null) {
                            e2cVar.Q(true);
                        }
                    }
                }
                nlbVar.Y0.x(2, bool.booleanValue());
                nlbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = nlbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                zs8.t(animate, f, 120L);
                e41 e41Var = e41.x;
                if (e41Var != null && e41Var.a == 2) {
                    e41Var.l();
                    return;
                }
                return;
            case 8:
                nlbVar.j();
                nlbVar.k();
                nlbVar.g((Runnable) obj);
                return;
            case 9:
                mn2 mn2Var = (mn2) obj;
                blb blbVar2 = nlbVar.B0;
                nlbVar.A0 = mn2Var;
                blbVar2.o(mn2Var);
                nlbVar.J0.setSelected(mn2Var);
                skb skbVar = nlbVar.C0;
                if (skbVar != null) {
                    skbVar.recordHevc = !nlbVar.B0.i();
                }
                nlbVar.H0.setDrawable(new nn2(mn2Var, false));
                nlbVar.c0(nlbVar.I0, nlbVar.J0.e, true);
                se9 se9Var = nlbVar.P0;
                if (nlbVar.B0.i()) {
                    f2 = nlbVar.B0.getFilledProgress();
                }
                se9Var.e(true, f2);
                fy4 fy4Var = nlbVar.N0;
                if (fy4Var != null) {
                    fy4Var.setMultipleOnClick(nlbVar.B0.i());
                    nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                nlbVar.P = true;
                nlbVar.p(true);
                bm.g3(new so0((qmc) obj, (byte) 13), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nlbVar.Q1 && !nlbVar.R1) {
                    int intValue2 = num2.intValue();
                    nlbVar.P1 = intValue2;
                    dba dbaVar = nlbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dbaVar.a(z2, true);
                    if (nlbVar.P1 == 1 && !nlbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    nlbVar.i0(z3, true);
                    nlbVar.R0.a(num2.intValue());
                    se9 se9Var2 = nlbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    se9Var2.o0 = -1.0f;
                    se9Var2.p0 = z4;
                    se9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        skb skbVar2 = nlbVar.C0;
                        if (skbVar2 != null && skbVar2.isDual()) {
                            nlbVar.C0.toggleDual();
                        }
                        sm5 sm5Var = nlbVar.m1;
                        if (sm5Var != null) {
                            sm5Var.f(true);
                        }
                        sm5 sm5Var2 = nlbVar.n1;
                        if (sm5Var2 != null) {
                            sm5Var2.f(true);
                        }
                        sm5 sm5Var3 = nlbVar.X0;
                        if (sm5Var3 != null) {
                            sm5Var3.f(true);
                        }
                        nlbVar.B0.o(null);
                        nlbVar.B0.b();
                        nlbVar.J0.setSelected((mn2) null);
                        skb skbVar3 = nlbVar.C0;
                        if (skbVar3 != null) {
                            skbVar3.recordHevc = !nlbVar.B0.i();
                        }
                    }
                    nlbVar.J0.a(false, true);
                    nlbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                se9 se9Var3 = nlbVar.P0;
                se9Var3.o0 = f3.floatValue();
                se9Var3.invalidate();
                se9 se9Var4 = nlbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                se9Var4.setVisibility(i);
                nlbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                o61 o61Var = nlbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                o61Var.setVisibility(i7);
                nlbVar.Q0.setAlpha(bm.A1(f3.floatValue(), 0.0f, -1.0f));
                nlbVar.Q0.setScaleX(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                nlbVar.Q0.setScaleY(bm.U1(0.8f, 1.0f, bm.A1(f3.floatValue(), 0.0f, -1.0f)));
                nlbVar.Q0.setTranslationY(bm.X1(bm.A1(f3.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    nlbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (nlbVar.L1 != null) {
                    dlb dlbVar = nlbVar.d1;
                    if (!dlbVar.O1) {
                        dlbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            nlbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            nlbVar.l0(0, false, true);
                            rkb rkbVar = nlbVar.w1;
                            if (rkbVar != null) {
                                rkbVar.n0 = false;
                                rkbVar.L0(0);
                                rkbVar.x0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            nlbVar.l0(0, false, true);
                            rkb rkbVar2 = nlbVar.w1;
                            if (rkbVar2 != null) {
                                rkbVar2.L0(2);
                                rkbVar2.Q1 = true;
                                rkbVar2.f0(true);
                                nlbVar.w1.n0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            nlbVar.t();
                            nlbVar.G();
                            rkb rkbVar3 = nlbVar.w1;
                            if (rkbVar3 != null) {
                                rkbVar3.L0(1);
                                rkbVar3.t0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            nlbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            nlbVar.l0(3, false, true);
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
                FrameLayout frameLayout = nlbVar.Z0;
                if (frameLayout != null) {
                    if (nlbVar.h0 == 2) {
                        M = bm.M(68.0f);
                    } else {
                        M = bm.M(64.0f) + (-(bm.M(12.0f) + nlbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                jkb jkbVar2 = nlbVar.e1;
                if (jkbVar2 != null) {
                    int i8 = -(bm.M(24.0f) + nlbVar.d1.getEditTextHeight());
                    k2c k2cVar2 = nlbVar.a1;
                    if (k2cVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = k2cVar2.getContentHeight() - bm.M(5.0f);
                    }
                    jkbVar2.setTranslationY(i8 - contentHeight);
                }
                e41 e41Var2 = e41.x;
                if (e41Var2 != null && e41Var2.a == 2) {
                    e41Var2.l();
                }
                if (nlbVar.d1.p0 && (jkbVar = nlbVar.e1) != null) {
                    jkbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                pjb pjbVar = (pjb) obj;
                whb whbVar4 = nlbVar.L1;
                if (whbVar4 != null) {
                    whbVar4.E0 = pjbVar;
                }
                ArrayList arrayList3 = nlbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((whb) obj2).E0 = pjbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                whb whbVar5 = nlbVar.L1;
                if (whbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    whbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = nlbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((whb) obj3).v0 = nlbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                whb whbVar6 = nlbVar.L1;
                if (whbVar6 != null) {
                    whbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nlbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((whb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                whb whbVar7 = nlbVar.L1;
                if (whbVar7 != null) {
                    Bitmap bitmap3 = whbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nlbVar.L1.g0 = bitmap2;
                    rjb rjbVar2 = nlbVar.r0;
                    if (rjbVar2 != null) {
                        rjbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                nlbVar.z0 = (pjb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                dba dbaVar2 = nlbVar.p0;
                nlbVar.y0 = inputPeer2;
                dbaVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                dba dbaVar3 = nlbVar.p0;
                nlbVar.y0 = inputPeer3;
                dbaVar3.set(inputPeer3);
                return;
        }
    }
}
