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
public final class yfb implements pic {
    public final byte a;
    public final nhb b;

    public yfb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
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
        jgb jgbVar;
        int contentHeight;
        float M;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        v39 v39Var = null;
        int i2 = 0;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                in4 in4Var = nhbVar.s;
                float floatValue = ((Float) obj).floatValue();
                in4Var.o = floatValue;
                in4Var.n = in4.f(floatValue);
                in4Var.g();
                return;
            case 1:
                in4 in4Var2 = nhbVar.s;
                in4Var2.p = ((Float) obj).floatValue();
                in4Var2.i();
                return;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                vdb vdbVar = nhbVar.L1;
                if (vdbVar != null) {
                    ol.x2(vdbVar.g0);
                    nhbVar.L1.g0 = bitmap;
                    rfb rfbVar = nhbVar.r0;
                    if (rfbVar != null) {
                        rfbVar.J0(bitmap);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                vdb vdbVar2 = (vdb) obj;
                nhbVar.W(vdbVar2, false);
                int i3 = nhbVar.c;
                wbb O1 = yg7.s1(i3).O1();
                zl6 zl6Var = O1.e;
                int i4 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                vbb vbbVar = new vbb(O1, vdbVar2);
                boolean z5 = vdbVar2.g;
                long j = vbbVar.K;
                if (z5) {
                    HashMap hashMap = (HashMap) zl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        zl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(vdbVar2.f), vbbVar);
                } else {
                    O1.c(j, vbbVar, O1.b, false);
                }
                O1.c(j, vbbVar, O1.c, true);
                if (j != xgc.h(i4).n) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList2.size()) {
                            if (uh3.n(((TL_stories.PeerStories) arrayList2.get(i5)).peer) == j) {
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
                                if (uh3.n(((TL_stories.PeerStories) arrayList.get(i6)).peer) == j) {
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
                        tL_peerStories.peer = yg7.s1(i4).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                vbbVar.d();
                ds7.f(i4).k(328, new Object[0]);
                if (vdbVar2.c && !vdbVar2.g) {
                    yg7.s1(i3).O1().w.b(vdbVar2);
                }
                if (vdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(vdbVar2.a).cancelRequest(vdbVar2.e1, true);
                    return;
                }
                return;
            case 4:
                v39 v39Var2 = (v39) obj;
                if (nhbVar.D0 != null) {
                    mz9 mz9Var = nhbVar.E0;
                    if (v39Var2 == null) {
                        str = null;
                    } else {
                        str = v39Var2.a;
                    }
                    mz9Var.setLink(str);
                    bhb bhbVar = nhbVar.B0;
                    if (bhbVar != null) {
                        w39 w39Var = bhbVar.c;
                        if (nhbVar.E0.E) {
                            v39Var = (v39) nhbVar.D0.e;
                        }
                        w39Var.b(v39Var);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                vdb vdbVar3 = nhbVar.L1;
                if (vdbVar3 != null) {
                    vdbVar3.I0 = num.intValue();
                    yg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    return;
                }
                return;
            case 6:
                w73 w73Var = nhbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                l21 l21Var = new m21(nhbVar.b, new nz((byte) 15)).a;
                WindowManager.LayoutParams layout = l21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = nhbVar.r.getWidth();
                    layout.y = (int) (nhbVar.r.getY() + ol.M(56.0f));
                    m21 m21Var = l21Var.a;
                    m21Var.getWindow().setAttributes(m21Var.b);
                }
                l21Var.setTouchable(true);
                new b41(l21Var, w73Var).G(2131624021, 3, ol.O2(of6.G(intValue, "StoryPeriodPremium", new Object[0]), wtb.Xc, 0, new hgb(nhbVar, (byte) 2), w73Var)).k(true);
                return;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (hybVar = nhbVar.a1) != null && hybVar.Q) {
                    hybVar.Q = false;
                    if (hybVar.F && hybVar.h == null) {
                        hybVar.H = true;
                        ayb aybVar = hybVar.a;
                        if (aybVar != null) {
                            aybVar.e1(true);
                        }
                    }
                }
                nhbVar.Y0.x(2, bool.booleanValue());
                nhbVar.Z0.clearAnimation();
                ViewPropertyAnimator animate = nhbVar.Z0.animate();
                if (bool.booleanValue()) {
                    f = 0.0f;
                }
                np8.s(animate, f, 120L);
                t31 t31Var = t31.x;
                if (t31Var != null && t31Var.a == 2) {
                    t31Var.l();
                    return;
                }
                return;
            case 8:
                nhbVar.j();
                nhbVar.k();
                nhbVar.g((Runnable) obj);
                return;
            case 9:
                rm2 rm2Var = (rm2) obj;
                bhb bhbVar2 = nhbVar.B0;
                nhbVar.A0 = rm2Var;
                bhbVar2.o(rm2Var);
                nhbVar.J0.setSelected(rm2Var);
                sgb sgbVar = nhbVar.C0;
                if (sgbVar != null) {
                    sgbVar.recordHevc = !nhbVar.B0.i();
                }
                nhbVar.H0.setDrawable(new sm2(rm2Var, false));
                nhbVar.c0(nhbVar.I0, nhbVar.J0.e, true);
                db9 db9Var = nhbVar.P0;
                if (nhbVar.B0.i()) {
                    f2 = nhbVar.B0.getFilledProgress();
                }
                db9Var.e(true, f2);
                zw4 zw4Var = nhbVar.N0;
                if (zw4Var != null) {
                    zw4Var.setMultipleOnClick(nhbVar.B0.i());
                    nhbVar.N0.setMaxCount(Math.min(10, rm2.b() - nhbVar.B0.getFilledCount()));
                    return;
                }
                return;
            case 10:
                nhbVar.P = true;
                nhbVar.p(true);
                ol.e3(new go0((pic) obj, (byte) 14), 210L);
                return;
            case 11:
                Integer num2 = (Integer) obj;
                if (!nhbVar.Q1 && !nhbVar.R1) {
                    int intValue2 = num2.intValue();
                    nhbVar.P1 = intValue2;
                    s7a s7aVar = nhbVar.p0;
                    if (intValue2 == -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s7aVar.a(z2, true);
                    if (nhbVar.P1 == 1 && !nhbVar.J0.e) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    nhbVar.i0(z3, true);
                    nhbVar.R0.a(num2.intValue());
                    db9 db9Var2 = nhbVar.P0;
                    if (num2.intValue() == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    db9Var2.o0 = -1.0f;
                    db9Var2.p0 = z4;
                    db9Var2.invalidate();
                    if (num2.intValue() == -1) {
                        sgb sgbVar2 = nhbVar.C0;
                        if (sgbVar2 != null && sgbVar2.isDual()) {
                            nhbVar.C0.toggleDual();
                        }
                        ek5 ek5Var = nhbVar.m1;
                        if (ek5Var != null) {
                            ek5Var.f(true);
                        }
                        ek5 ek5Var2 = nhbVar.n1;
                        if (ek5Var2 != null) {
                            ek5Var2.f(true);
                        }
                        ek5 ek5Var3 = nhbVar.X0;
                        if (ek5Var3 != null) {
                            ek5Var3.f(true);
                        }
                        nhbVar.B0.o(null);
                        nhbVar.B0.b();
                        nhbVar.J0.setSelected((rm2) null);
                        sgb sgbVar3 = nhbVar.C0;
                        if (sgbVar3 != null) {
                            sgbVar3.recordHevc = !nhbVar.B0.i();
                        }
                    }
                    nhbVar.J0.a(false, true);
                    nhbVar.m0(true);
                    return;
                }
                return;
            case 12:
                Float f3 = (Float) obj;
                db9 db9Var3 = nhbVar.P0;
                db9Var3.o0 = f3.floatValue();
                db9Var3.invalidate();
                db9 db9Var4 = nhbVar.P0;
                int i7 = 8;
                if (f3.floatValue() <= -1.0f) {
                    i = 8;
                } else {
                    i = 0;
                }
                db9Var4.setVisibility(i);
                nhbVar.P0.setAlpha(Utilities.l(f3.floatValue() + 1.0f));
                a61 a61Var = nhbVar.Q0;
                if (f3.floatValue() < 0.0f) {
                    i7 = 0;
                }
                a61Var.setVisibility(i7);
                nhbVar.Q0.setAlpha(ol.y1(f3.floatValue(), 0.0f, -1.0f));
                nhbVar.Q0.setScaleX(ol.S1(0.8f, 1.0f, ol.y1(f3.floatValue(), 0.0f, -1.0f)));
                nhbVar.Q0.setScaleY(ol.S1(0.8f, 1.0f, ol.y1(f3.floatValue(), 0.0f, -1.0f)));
                nhbVar.Q0.setTranslationY(ol.V1(ol.y1(f3.floatValue(), 0.0f, -1.0f), ol.M(12.0f), 0));
                if (f3.floatValue() < 0.0f) {
                    nhbVar.d(false);
                    return;
                }
                return;
            case 13:
                Integer num3 = (Integer) obj;
                if (nhbVar.L1 != null) {
                    dhb dhbVar = nhbVar.d1;
                    if (!dhbVar.O1) {
                        dhbVar.clearFocus();
                        if (num3.intValue() == 5) {
                            nhbVar.X();
                            return;
                        } else if (num3.intValue() == 0) {
                            nhbVar.l0(0, false, true);
                            rgb rgbVar = nhbVar.w1;
                            if (rgbVar != null) {
                                rgbVar.G0 = false;
                                rgbVar.S0(0);
                                rgbVar.E0(null, true);
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 1) {
                            nhbVar.l0(0, false, true);
                            rgb rgbVar2 = nhbVar.w1;
                            if (rgbVar2 != null) {
                                rgbVar2.S0(2);
                                rgbVar2.j2 = true;
                                rgbVar2.n0(true);
                                nhbVar.w1.G0 = true;
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 2) {
                            nhbVar.t();
                            nhbVar.G();
                            rgb rgbVar3 = nhbVar.w1;
                            if (rgbVar3 != null) {
                                rgbVar3.S0(1);
                                rgbVar3.B0();
                                return;
                            }
                            return;
                        } else if (num3.intValue() == 4) {
                            nhbVar.l0(1, false, true);
                            return;
                        } else if (num3.intValue() == 3) {
                            nhbVar.l0(3, false, true);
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
                FrameLayout frameLayout = nhbVar.Z0;
                if (frameLayout != null) {
                    if (nhbVar.h0 == 2) {
                        M = ol.M(68.0f);
                    } else {
                        M = ol.M(64.0f) + (-(ol.M(12.0f) + nhbVar.d1.getEditTextHeight()));
                    }
                    frameLayout.setTranslationY(M);
                }
                jgb jgbVar2 = nhbVar.e1;
                if (jgbVar2 != null) {
                    int i8 = -(ol.M(24.0f) + nhbVar.d1.getEditTextHeight());
                    hyb hybVar2 = nhbVar.a1;
                    if (hybVar2 == null) {
                        contentHeight = 0;
                    } else {
                        contentHeight = hybVar2.getContentHeight() - ol.M(5.0f);
                    }
                    jgbVar2.setTranslationY(i8 - contentHeight);
                }
                t31 t31Var2 = t31.x;
                if (t31Var2 != null && t31Var2.a == 2) {
                    t31Var2.l();
                }
                if (nhbVar.d1.p0 && (jgbVar = nhbVar.e1) != null) {
                    jgbVar.d(false, true);
                    return;
                }
                return;
            case 15:
                pfb pfbVar = (pfb) obj;
                vdb vdbVar4 = nhbVar.L1;
                if (vdbVar4 != null) {
                    vdbVar4.E0 = pfbVar;
                }
                ArrayList arrayList3 = nhbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        ((vdb) obj2).E0 = pfbVar;
                    }
                    return;
                }
                return;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                vdb vdbVar5 = nhbVar.L1;
                if (vdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    vdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = nhbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i2 < size2) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            ((vdb) obj3).v0 = nhbVar.L1.v0;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 17:
                HashSet hashSet = (HashSet) obj;
                vdb vdbVar6 = nhbVar.L1;
                if (vdbVar6 != null) {
                    vdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = nhbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i2 < size3) {
                            Object obj4 = arrayList5.get(i2);
                            i2++;
                            ((vdb) obj4).w0 = hashSet;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                vdb vdbVar7 = nhbVar.L1;
                if (vdbVar7 != null) {
                    Bitmap bitmap3 = vdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    nhbVar.L1.g0 = bitmap2;
                    rfb rfbVar2 = nhbVar.r0;
                    if (rfbVar2 != null) {
                        rfbVar2.J0(bitmap2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                nhbVar.z0 = (pfb) obj;
                return;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                s7a s7aVar2 = nhbVar.p0;
                nhbVar.y0 = inputPeer2;
                s7aVar2.set(inputPeer2);
                return;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                s7a s7aVar3 = nhbVar.p0;
                nhbVar.y0 = inputPeer3;
                s7aVar3.set(inputPeer3);
                return;
        }
    }
}
