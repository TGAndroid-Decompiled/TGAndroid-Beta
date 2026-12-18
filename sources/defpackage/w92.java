package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;
public final class w92 extends an9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public w92(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        tk3 tk3Var = new tk3();
        tk3Var.a = on6.M0(2131743691, null);
        tk3Var.b = on6.M0(2131743683, null);
        tk3Var.c = (byte) 0;
        tk3Var.d = (byte) 0;
        tk3Var.e = true;
        tk3Var.f = false;
        tk3Var.g = (byte) 0;
        tk3Var.h = currentTimeMillis;
        tk3Var.i = false;
        tk3Var.j = false;
        tk3Var.k = 2;
        arrayList.add(tk3Var);
        tk3 tk3Var2 = new tk3();
        tk3Var2.a = on6.M0(2131743690, null);
        tk3Var2.b = on6.M0(2131743682, null);
        tk3Var2.c = (byte) 1;
        tk3Var2.d = (byte) 2;
        tk3Var2.e = false;
        tk3Var2.f = false;
        tk3Var2.g = (byte) 0;
        tk3Var2.h = currentTimeMillis - 3600;
        tk3Var2.i = false;
        tk3Var2.j = false;
        tk3Var2.k = -1;
        arrayList.add(tk3Var2);
        tk3 tk3Var3 = new tk3();
        tk3Var3.a = on6.M0(2131743689, null);
        tk3Var3.b = on6.M0(2131743681, null);
        tk3Var3.c = (byte) 2;
        tk3Var3.d = (byte) 3;
        tk3Var3.e = false;
        tk3Var3.f = true;
        tk3Var3.g = (byte) 0;
        tk3Var3.h = currentTimeMillis - 7200;
        tk3Var3.i = false;
        tk3Var3.j = true;
        tk3Var3.k = -1;
        arrayList.add(tk3Var3);
        tk3 tk3Var4 = new tk3();
        tk3Var4.a = on6.M0(2131743688, null);
        tk3Var4.b = on6.M0(2131743680, null);
        tk3Var4.c = (byte) 3;
        tk3Var4.d = (byte) 0;
        tk3Var4.e = false;
        tk3Var4.f = false;
        tk3Var4.g = (byte) 2;
        tk3Var4.h = currentTimeMillis - 10800;
        tk3Var4.i = false;
        tk3Var4.j = false;
        tk3Var4.k = -1;
        arrayList.add(tk3Var4);
        tk3 tk3Var5 = new tk3();
        tk3Var5.a = on6.M0(2131743687, null);
        tk3Var5.b = on6.M0(2131743679, null);
        tk3Var5.c = (byte) 4;
        tk3Var5.d = (byte) 0;
        tk3Var5.e = false;
        tk3Var5.f = false;
        tk3Var5.g = (byte) 1;
        tk3Var5.h = currentTimeMillis - 14400;
        tk3Var5.i = false;
        tk3Var5.j = false;
        tk3Var5.k = 2;
        arrayList.add(tk3Var5);
        tk3 tk3Var6 = new tk3();
        tk3Var6.a = on6.M0(2131743686, null);
        tk3Var6.b = on6.M0(2131743678, null);
        tk3Var6.c = (byte) 5;
        tk3Var6.d = (byte) 0;
        tk3Var6.e = false;
        tk3Var6.f = false;
        tk3Var6.g = (byte) 0;
        tk3Var6.h = currentTimeMillis - 18000;
        tk3Var6.i = false;
        tk3Var6.j = false;
        tk3Var6.k = -1;
        arrayList.add(tk3Var6);
        tk3 tk3Var7 = new tk3();
        tk3Var7.a = on6.M0(2131743685, null);
        tk3Var7.b = on6.M0(2131743677, null);
        tk3Var7.c = (byte) 6;
        tk3Var7.d = (byte) 0;
        tk3Var7.e = false;
        tk3Var7.f = false;
        tk3Var7.g = (byte) 0;
        tk3Var7.h = currentTimeMillis - 21600;
        tk3Var7.i = true;
        tk3Var7.j = false;
        tk3Var7.k = -1;
        arrayList.add(tk3Var7);
        tk3 tk3Var8 = new tk3();
        tk3Var8.a = on6.M0(2131743684, null);
        tk3Var8.b = on6.M0(2131743676, null);
        tk3Var8.c = (byte) 0;
        tk3Var8.d = (byte) 0;
        tk3Var8.e = false;
        tk3Var8.f = false;
        tk3Var8.g = (byte) 0;
        tk3Var8.h = currentTimeMillis - 25200;
        tk3Var8.i = true;
        tk3Var8.j = false;
        tk3Var8.k = -1;
        arrayList.add(tk3Var8);
    }

    private final void G(defpackage.co9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w92.G(co9, int):void");
    }

    private final void H(co9 co9Var, int i) {
        String a0;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                int i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            yd8 yd8Var = (yd8) view;
                            yd8Var.a.f(2131624336, 100, 100, null);
                            yd8Var.a.d();
                            return;
                        }
                        return;
                    }
                    qq5 qq5Var = (qq5) view;
                    qq5Var.setHeight(46);
                    if (i == passcodeActivity.Q) {
                        qq5Var.setText(on6.M0(2131745447, null));
                        return;
                    } else if (i == passcodeActivity.M) {
                        qq5Var.setText(on6.M0(2131742594, null));
                        return;
                    } else {
                        return;
                    }
                }
                r3c r3cVar = (r3c) view;
                if (i == passcodeActivity.K) {
                    r3cVar.setText(on6.M0(2131747261, null));
                    r3cVar.setBackground(null);
                    r3cVar.getTextView().setGravity(1);
                    return;
                } else if (i == passcodeActivity.L) {
                    r3cVar.setText(on6.M0(2131753783, null));
                    mi6 textView = r3cVar.getTextView();
                    if (on6.a0) {
                        i3 = 5;
                    }
                    textView.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.P) {
                    r3cVar.setText(on6.M0(2131742593, null));
                    mi6 textView2 = r3cVar.getTextView();
                    if (on6.a0) {
                        i3 = 5;
                    }
                    textView2.setGravity(i3);
                    return;
                } else if (i == passcodeActivity.S) {
                    r3cVar.setText(on6.M0(2131745446, null));
                    mi6 textView3 = r3cVar.getTextView();
                    if (on6.a0) {
                        i3 = 5;
                    }
                    textView3.setGravity(i3);
                    return;
                } else {
                    return;
                }
            }
            z4c z4cVar = (z4c) view;
            if (i == PasscodeActivity.h0(passcodeActivity)) {
                z4cVar.b(on6.M0(2131752519, null), true);
                if (hwa.r.isEmpty()) {
                    int i4 = j6c.y6;
                    z4cVar.setTag(Integer.valueOf(i4));
                    m7c.X(z4cVar.getTextView(), i4, null);
                    return;
                }
                int i5 = j6c.A6;
                z4cVar.setTag(Integer.valueOf(i5));
                m7c.X(z4cVar.getTextView(), i5, null);
                return;
            } else if (i == PasscodeActivity.g0(passcodeActivity)) {
                int i6 = hwa.x;
                if (i6 == 0) {
                    a0 = on6.a0("AutoLockDisabled", null, 2131753785, new Object[0]);
                } else if (i6 < 3600) {
                    a0 = on6.a0("AutoLockInTime", null, 2131753784, on6.G(i6 / 60, "Minutes", new Object[0]));
                } else if (i6 < 86400) {
                    a0 = on6.a0("AutoLockInTime", null, 2131753784, on6.G((int) Math.ceil((i6 / 60.0f) / 60.0f), "Hours", new Object[0]));
                } else {
                    a0 = on6.a0("AutoLockInTime", null, 2131753784, on6.G((int) Math.ceil(((i6 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                }
                z4cVar.c(on6.M0(2131753786, null), a0, false, true);
                int i7 = j6c.A6;
                z4cVar.setTag(Integer.valueOf(i7));
                m7c.X(z4cVar.getTextView(), i7, null);
                return;
            } else if (i == PasscodeActivity.i0(passcodeActivity)) {
                z4cVar.b(on6.M0(2131751392, null), false);
                int i8 = j6c.k7;
                z4cVar.setTag(Integer.valueOf(i8));
                m7c.X(z4cVar.getTextView(), i8, null);
                return;
            } else {
                return;
            }
        }
        f3c f3cVar = (f3c) view;
        if (i == PasscodeActivity.j0(passcodeActivity)) {
            f3cVar.f(on6.M0(2131743395, null), hwa.C, false);
        } else if (i == passcodeActivity.R) {
            f3cVar.f(on6.M0(2131745445, null), hwa.z, false);
        } else if (i == passcodeActivity.O) {
            String M0 = on6.M0(2131742682, null);
            if (!c.D(PasscodeActivity.q0(passcodeActivity)).e() || !c.D(PasscodeActivity.r0(passcodeActivity)).U()) {
                z = false;
            }
            f3cVar.f(M0, z, false);
        } else if (i == passcodeActivity.N) {
            f3cVar.f(on6.M0(2131742681, null), c.D(PasscodeActivity.s0(passcodeActivity)).V(), false);
        }
    }

    private final void I(co9 co9Var, int i) {
        ko8 ko8Var = (ko8) this.e;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                un8 un8Var = (un8) view;
                un8Var.setTag(Integer.valueOf(i));
                if (i == ko8Var.H) {
                    un8Var.a(ko8Var.R, on6.M0(2131743634, null));
                    return;
                } else if (i == ko8Var.I) {
                    un8Var.a(ko8Var.S, on6.M0(2131743635, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        vn8 vn8Var = (vn8) view;
        vn8Var.setTag(Integer.valueOf(i));
        if (i == ko8Var.b) {
            vn8Var.a(on6.M0(2131751085, null), 0, ko8Var.K);
        } else if (i == ko8Var.r) {
            vn8Var.a(on6.M0(2131748987, null), -100, ko8Var.T);
        } else if (i == ko8Var.d) {
            vn8Var.a(on6.M0(2131751728, null), -100, ko8Var.M);
        } else if (i == ko8Var.c) {
            vn8Var.a(on6.M0(2131750816, null), -100, ko8Var.L);
        } else if (i == ko8Var.f) {
            vn8Var.a(on6.M0(2131742368, null), -100, ko8Var.N);
        } else if (i == ko8Var.e) {
            vn8Var.a(on6.M0(2131745551, null), -100, ko8Var.O);
        } else if (i == ko8Var.w) {
            vn8Var.a(on6.M0(2131743043, null), 0, ko8Var.V);
        } else if (i == ko8Var.s) {
            vn8Var.a(on6.M0(2131745063, null), -100, ko8Var.U);
        } else if (i == ko8Var.x) {
            vn8Var.a(on6.M0(2131749226, null), 0, ko8Var.W);
        } else if (i == ko8Var.y) {
            vn8Var.a(on6.M0(2131744965, null), 0, ko8Var.b0);
        } else if (i == ko8Var.h) {
            vn8Var.a(on6.M0(2131750805, null), 0, ko8Var.P);
        } else if (i == ko8Var.n) {
            vn8Var.a(on6.M0(2131744891, null), 0, ko8Var.Q);
        }
    }

    private final void J(co9 co9Var, int i) {
        boolean Q0;
        boolean z;
        so8 so8Var = (so8) this.e;
        f07 f07Var = so8Var.N;
        ArrayList arrayList = so8Var.n;
        ArrayList arrayList2 = so8Var.c;
        HashMap hashMap = so8Var.b;
        int i2 = co9Var.f;
        View view = co9Var.a;
        int i3 = -1;
        int i4 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        b3c b3cVar = (b3c) view;
                        if (i < arrayList.size()) {
                            b3cVar.o(2131232341, (CharSequence) arrayList.get(i), false);
                            return;
                        } else {
                            b3cVar.o(2131232108, on6.M0(2131752026, null), false);
                            return;
                        }
                    }
                    return;
                }
                p07 p07Var = (p07) f07Var.e.get(i);
                jwa jwaVar = (jwa) view;
                jwaVar.setPhotoEntry(p07Var);
                jwaVar.b(hashMap.containsKey(Integer.valueOf(p07Var.C)), false);
                jwaVar.setTag(Integer.valueOf(i));
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = so8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        mn8 mn8Var = (mn8) view;
        mn8Var.setItemSize(so8Var.V);
        mn8Var.setUnderColor(j6c.v0(null, so8Var.y0, false));
        xf0 imageView = mn8Var.getImageView();
        mn8Var.setTag(Integer.valueOf(i));
        imageView.r();
        if (f07Var != null) {
            p07 p07Var2 = (p07) f07Var.e.get(i);
            if (arrayList2.size() > 1) {
                z = true;
            } else {
                z = false;
            }
            mn8Var.h(p07Var2, z, true, false, false);
            int i5 = p07Var2.C;
            if (so8Var.e) {
                i3 = arrayList2.indexOf(Integer.valueOf(i5));
            }
            mn8Var.e(i3, hashMap.containsKey(Integer.valueOf(i5)), false);
            Q0 = PhotoViewer.Q0(p07Var2.I);
        } else {
            t07 t07Var = (t07) so8Var.f.get(i);
            mn8Var.i(t07Var);
            mn8Var.getVideoInfoContainer().setVisibility(4);
            if (so8Var.e) {
                i3 = arrayList2.indexOf(t07Var.B);
            }
            mn8Var.e(i3, hashMap.containsKey(t07Var.B), false);
            Q0 = PhotoViewer.Q0(t07Var.g());
        }
        imageView.getImageReceiver().u0(!Q0, true);
        mn8Var.getCheckBox().setVisibility((so8Var.X != 0 || Q0) ? 8 : 8);
    }

    private final void K(co9 co9Var, int i) {
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xo8 xo8Var = (xo8) co9Var.a;
        int M = cm.M(85.0f);
        if (i != 0) {
            i2 = cm.M(6.0f);
        } else {
            i2 = 0;
        }
        xo8Var.f = M;
        ck2 ck2Var = xo8Var.c;
        xf0 xf0Var = xo8Var.a;
        wo8 wo8Var = xo8Var.e;
        xo8Var.h = i2;
        ((FrameLayout.LayoutParams) xo8Var.b.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) xf0Var.getLayoutParams()).rightMargin = i2;
        ((FrameLayout.LayoutParams) wo8Var.getLayoutParams()).rightMargin = i2;
        xf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (obj instanceof p07) {
            p07 p07Var = (p07) obj;
            int i3 = p07Var.C;
            xo8Var.setTag(p07Var);
            wo8Var.setVisibility(4);
            String str = p07Var.c;
            if (str != null) {
                xf0Var.p(str, null, context.getResources().getDrawable(2131232480));
            } else if (p07Var.I != null) {
                xf0Var.s(p07Var.J, p07Var.K, true);
                if (p07Var.b && !p07Var.d()) {
                    wo8Var.setVisibility(0);
                    xo8Var.d.setText(cm.h0(p07Var.E, false, false));
                    xf0Var.p("vthumb://" + i3 + ":" + p07Var.I, null, context.getResources().getDrawable(2131232480));
                } else {
                    StringBuilder m = le9.m(i3, "thumb://", ":");
                    m.append(p07Var.I);
                    xf0Var.p(m.toString(), null, context.getResources().getDrawable(2131232480));
                }
            } else {
                xf0Var.setImageResource(2131232480);
            }
            ck2Var.a.f(-1, true, false);
            ck2Var.setVisibility(0);
        } else if (obj instanceof t07) {
            t07 t07Var = (t07) obj;
            xo8Var.setTag(t07Var);
            xo8Var.setImage(t07Var);
            wo8Var.setVisibility(4);
            ck2Var.a.f(-1, true, false);
            ck2Var.setVisibility(0);
        }
    }

    private final void L(co9 co9Var, int i) {
        boolean z;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i2 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = true;
        switch (i2) {
            case 1:
                z4c z4cVar = (z4c) view;
                m7c.X(z4cVar.getTextView(), j6c.A6, null);
                if (i == ProxyListActivity.g0(proxyListActivity)) {
                    String M0 = on6.M0(2131754384, null);
                    if (proxyListActivity.H == -1) {
                        z2 = false;
                    }
                    z4cVar.b(M0, z2);
                    return;
                } else if (i == proxyListActivity.H) {
                    m7c.X(z4cVar.getTextView(), j6c.j7, null);
                    z4cVar.b(on6.M0(2131751539, null), false);
                    return;
                } else {
                    return;
                }
            case 2:
                qq5 qq5Var = (qq5) view;
                if (i == proxyListActivity.h) {
                    qq5Var.setText(on6.M0(2131746211, null));
                    return;
                }
                return;
            case 3:
                f3c f3cVar = (f3c) view;
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    String M02 = on6.M0(2131743305, null);
                    boolean z3 = proxyListActivity.d;
                    if (proxyListActivity.w == -1) {
                        z2 = false;
                    }
                    f3cVar.f(M02, z3, z2);
                    return;
                } else if (i == proxyListActivity.w) {
                    f3cVar.f(on6.M0(2131743307, null), hwa.W0, true);
                    return;
                } else {
                    return;
                }
            case 4:
                r3c r3cVar = (r3c) view;
                if (i == proxyListActivity.y) {
                    r3cVar.setText(on6.M0(2131746209, null));
                    return;
                }
                return;
            case 5:
                hd9 hd9Var = (hd9) view;
                gwa gwaVar = (gwa) arrayList2.get(i - proxyListActivity.n);
                hd9Var.setProxy(gwaVar);
                if (hwa.x1 == gwaVar) {
                    z = true;
                } else {
                    z = false;
                }
                hd9Var.setChecked(z);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                hd9Var.h = contains;
                hd9Var.f.a(contains, false);
                hd9Var.a(!arrayList.isEmpty(), false);
                return;
            case 6:
                if (i == proxyListActivity.x) {
                    o4b o4bVar = (o4b) view;
                    ArrayList arrayList3 = new ArrayList(id9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        strArr[i3] = on6.a0(null, null, 2131746208, arrayList3.get(i3));
                    }
                    o4bVar.setCallback(new ce8((byte) 19));
                    o4bVar.b(hwa.X0, null, strArr);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void M(co9 co9Var, int i) {
        String str;
        fxb fxbVar = (fxb) co9Var.a;
        gxb gxbVar = (gxb) this.d;
        ArrayList arrayList = gxbVar.x;
        if (arrayList == null) {
            str = null;
        } else {
            str = ((h47) arrayList.get(i)).a;
        }
        int direction = gxbVar.getDirection();
        int i2 = fxb.h;
        fxbVar.a = str;
        if (str != null && str.startsWith("animated_")) {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = fxbVar.b;
                if (!(drawable instanceof rm) || ((rm) drawable).h() != parseLong) {
                    fxbVar.setImageDrawable(rm.m(ztc.w0, parseLong, null, fxbVar.f.d()));
                }
            } catch (Exception unused) {
                fxbVar.setImageDrawable(null);
            }
        } else {
            fxbVar.setImageDrawable(m14.f(str));
        }
        if (fxbVar.d != direction) {
            fxbVar.d = direction;
            fxbVar.requestLayout();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = co9Var.b();
                y92 y92Var = (y92) obj;
                if (b2 != y92Var.J0 && b2 != y92Var.V0 && b2 != y92Var.Q0 && b2 != y92Var.U0 && b2 != y92Var.R0 && b2 != y92Var.W0 && b2 != y92Var.S0 && b2 != y92Var.T0 && b2 != y92Var.X0 && b2 != y92Var.Y0 && b2 != y92Var.c1.b && b2 != y92Var.b1.b && b2 != y92Var.a1) {
                    return false;
                }
                return true;
            case 1:
                int b3 = co9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (b3 != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.h0(dataAutoDownloadActivity) && b3 != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return false;
                }
                return true;
            case 2:
                int b4 = co9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s && b4 != DataSettingsActivity.m0(dataSettingsActivity) && b4 != dataSettingsActivity.w && b4 != DataSettingsActivity.h0(dataSettingsActivity) && b4 != DataSettingsActivity.g0(dataSettingsActivity) && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n && b4 != DataSettingsActivity.k0(dataSettingsActivity) && b4 != DataSettingsActivity.l0(dataSettingsActivity) && b4 != DataSettingsActivity.j0(dataSettingsActivity) && b4 != DataSettingsActivity.i0(dataSettingsActivity)) {
                    return false;
                }
                return true;
            case 3:
            case 4:
                return true;
            case 5:
                if (wz8.G(3)[co9Var.f] != 1) {
                    return false;
                }
                return true;
            case 6:
                int b5 = co9Var.b();
                xt6 xt6Var = (xt6) obj;
                if (b5 != xt6Var.c && b5 != xt6Var.d && b5 != xt6Var.e && b5 != xt6Var.f && b5 != xt6Var.h && b5 != xt6Var.r) {
                    return false;
                }
                return true;
            case 7:
                int b6 = co9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 == notificationsSettingsActivity.y || b6 == notificationsSettingsActivity.H || b6 == notificationsSettingsActivity.I || b6 == notificationsSettingsActivity.O || b6 == notificationsSettingsActivity.Q || b6 == notificationsSettingsActivity.W || b6 == notificationsSettingsActivity.R || b6 == notificationsSettingsActivity.P || b6 == notificationsSettingsActivity.V || b6 == notificationsSettingsActivity.J || b6 == notificationsSettingsActivity.K || b6 == notificationsSettingsActivity.S || b6 == notificationsSettingsActivity.r || b6 == notificationsSettingsActivity.s || b6 == notificationsSettingsActivity.X || b6 == notificationsSettingsActivity.N) {
                    return false;
                }
                return true;
            case 8:
                int b7 = co9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (b7 != PasscodeActivity.j0(passcodeActivity) && b7 != PasscodeActivity.g0(passcodeActivity) && b7 != passcodeActivity.R && b7 != PasscodeActivity.h0(passcodeActivity) && b7 != PasscodeActivity.i0(passcodeActivity) && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                so8 so8Var = (so8) obj;
                if (so8Var.N == null) {
                    if (TextUtils.isEmpty(so8Var.w)) {
                        if (co9Var.f != 3) {
                            return false;
                        }
                    } else if (co9Var.b() >= so8Var.f.size()) {
                        return false;
                    }
                }
                return true;
            case 12:
                return false;
            case 13:
                int b8 = co9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (b8 != ProxyListActivity.h0(proxyListActivity) && b8 != proxyListActivity.w && b8 != ProxyListActivity.g0(proxyListActivity) && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    return false;
                }
                return true;
            case 14:
                if (co9Var.f != 0) {
                    return false;
                }
                return true;
            case 15:
                return true;
            case 16:
                if (co9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final void E() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        boolean K = ProxyListActivity.i0(proxyListActivity).K();
        if (size > 0) {
            ProxyListActivity.j0(proxyListActivity).X(size, K);
            if (!K) {
                ProxyListActivity.k0(proxyListActivity).e0();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
            }
        } else if (K) {
            ProxyListActivity.l0(proxyListActivity).J();
            int i2 = proxyListActivity.n;
            n(i2, proxyListActivity.r - i2, 2);
        }
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i >= i2 && i < proxyListActivity.r) {
            gwa gwaVar = (gwa) proxyListActivity.J.get(i - i2);
            if (arrayList.contains(gwaVar)) {
                arrayList.remove(gwaVar);
            } else {
                arrayList.add(gwaVar);
            }
            h(i, 1);
            E();
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((y92) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((wn4) obj).h.size();
            case 4:
                int size = ((so4) obj).t1.size();
                if (size < 10) {
                    return size + 1;
                }
                return size;
            case 5:
                return ((bt4) obj).I.size();
            case 6:
                return ((xt6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                fn8 fn8Var = (fn8) obj;
                ArrayList arrayList = fn8Var.d;
                if (arrayList == null) {
                    return 0;
                }
                return (int) Math.ceil(arrayList.size() / fn8Var.n);
            case 10:
                return ((ko8) obj).J;
            case 11:
                so8 so8Var = (so8) obj;
                ArrayList arrayList2 = so8Var.n;
                ArrayList arrayList3 = so8Var.f;
                f07 f07Var = so8Var.N;
                if (f07Var == null) {
                    if (arrayList3.isEmpty()) {
                        if (!TextUtils.isEmpty(so8Var.w) || arrayList2.isEmpty()) {
                            return 0;
                        }
                        return arrayList2.size() + 2;
                    }
                    return arrayList3.size() + (!so8Var.s ? 1 : 0);
                }
                return f07Var.e.size();
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ps8 ps8Var = photoViewer.d;
                if (ps8Var == null || ps8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return jp6.g() + 1;
            case 15:
                ArrayList arrayList4 = ((gxb) this.d).x;
                if (arrayList4 == null) {
                    return 0;
                }
                return arrayList4.size();
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((o3d) obj).h.size();
        }
    }

    @Override
    public final long c(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((wn4) obj).p0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                if (i == ProxyListActivity.g0(proxyListActivity)) {
                    return -3L;
                }
                if (i == ProxyListActivity.h0(proxyListActivity)) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.H) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                int i3 = proxyListActivity.n;
                if (i >= i3 && i < proxyListActivity.r) {
                    return ((gwa) proxyListActivity.J.get(i - i3)).hashCode();
                }
                return -7L;
            case 15:
                ArrayList arrayList = ((gxb) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((h47) arrayList.get(i)).a.hashCode();
            case 17:
                i2 = ((l3d) ((o3d) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                y92 y92Var = (y92) obj;
                if (i != y92Var.Q0 && i != y92Var.U0 && i != y92Var.V0 && i != y92Var.R0 && i != y92Var.S0 && i != y92Var.T0 && i != y92Var.W0 && i != y92Var.b1.b && i != y92Var.c1.b) {
                    if (i == y92Var.A0 || i == y92Var.H0 || i == y92Var.L0 || i == y92Var.D0) {
                        return 0;
                    }
                    if (i == y92Var.G0) {
                        return 1;
                    }
                    if (i == y92Var.K0 || i == y92Var.M0 || i == y92Var.F0 || i == y92Var.Z0) {
                        return 2;
                    }
                    if (i == y92Var.J0 || i == y92Var.X0 || i == y92Var.a1) {
                        return 3;
                    }
                    if (i == y92Var.B0) {
                        return 4;
                    }
                    if (i == y92Var.C0) {
                        return 11;
                    }
                    if (i == y92Var.E0) {
                        return 7;
                    }
                    if (i == y92Var.N0 || i == y92Var.O0 || i == y92Var.Y0) {
                        return 6;
                    }
                    if (i == y92Var.P0) {
                        return 8;
                    }
                    if (i != 0) {
                        return 5;
                    }
                    return 9;
                }
                return 10;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                if (i == DataAutoDownloadActivity.g0(dataAutoDownloadActivity)) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                if (i == DataAutoDownloadActivity.k0(dataAutoDownloadActivity)) {
                    return 3;
                }
                if (i != DataAutoDownloadActivity.i0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.l0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.h0(dataAutoDownloadActivity) && i != DataAutoDownloadActivity.j0(dataAutoDownloadActivity)) {
                    return 5;
                }
                return 4;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
                    return 4;
                }
                if (i == dataSettingsActivity.e || i == dataSettingsActivity.h || i == dataSettingsActivity.f || i == DataSettingsActivity.k0(dataSettingsActivity) || i == DataSettingsActivity.l0(dataSettingsActivity) || i == DataSettingsActivity.j0(dataSettingsActivity)) {
                    return 5;
                }
                if (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) {
                    return 6;
                }
                return 1;
            case 3:
            case 4:
                return 0;
            case 5:
                return wz8.F(((ts4) ((bt4) obj).I.get(i)).b);
            case 6:
                xt6 xt6Var = (xt6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == xt6Var.c || i == xt6Var.d || i == xt6Var.e || i == xt6Var.f || i == xt6Var.h) {
                    return 1;
                }
                if (i == xt6Var.n) {
                    return 2;
                }
                if (i == xt6Var.r) {
                    return 3;
                }
                return 4;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i != notificationsSettingsActivity.O && i != notificationsSettingsActivity.Q && i != notificationsSettingsActivity.W && i != notificationsSettingsActivity.K && i != notificationsSettingsActivity.R && i != notificationsSettingsActivity.I && i != notificationsSettingsActivity.y && i != notificationsSettingsActivity.r) {
                    i2 = notificationsSettingsActivity.inappSoundRow;
                    if (i != i2) {
                        i3 = notificationsSettingsActivity.inappVibrateRow;
                        if (i != i3 && i != notificationsSettingsActivity.x) {
                            i4 = notificationsSettingsActivity.inappPreviewRow;
                            if (i != i4) {
                                i5 = notificationsSettingsActivity.contactJoinedRow;
                                if (i != i5) {
                                    i6 = notificationsSettingsActivity.pinnedMessageRow;
                                    if (i != i6 && i != notificationsSettingsActivity.w) {
                                        i7 = notificationsSettingsActivity.badgeNumberMutedRow;
                                        if (i != i7) {
                                            i8 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                            if (i != i8) {
                                                i9 = notificationsSettingsActivity.badgeNumberShowRow;
                                                if (i != i9) {
                                                    i10 = notificationsSettingsActivity.inappPriorityRow;
                                                    if (i != i10) {
                                                        i11 = notificationsSettingsActivity.inchatSoundRow;
                                                        if (i != i11 && i != notificationsSettingsActivity.T) {
                                                            i12 = notificationsSettingsActivity.accountsAllRow;
                                                            if (i != i12) {
                                                                i13 = notificationsSettingsActivity.resetNotificationsRow;
                                                                if (i != i13) {
                                                                    i14 = notificationsSettingsActivity.privateRow;
                                                                    if (i != i14) {
                                                                        i15 = notificationsSettingsActivity.groupRow;
                                                                        if (i != i15) {
                                                                            i16 = notificationsSettingsActivity.channelsRow;
                                                                            if (i != i16) {
                                                                                i17 = notificationsSettingsActivity.storiesRow;
                                                                                if (i != i17) {
                                                                                    i18 = notificationsSettingsActivity.reactionsRow;
                                                                                    if (i != i18) {
                                                                                        if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
                                                                                            return 4;
                                                                                        }
                                                                                        if (i == notificationsSettingsActivity.s) {
                                                                                            return 6;
                                                                                        }
                                                                                        return 5;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return 3;
                                                                }
                                                                return 2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i != PasscodeActivity.j0(passcodeActivity) && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    if (i == PasscodeActivity.h0(passcodeActivity) || i == PasscodeActivity.g0(passcodeActivity) || i == PasscodeActivity.i0(passcodeActivity)) {
                        return 1;
                    }
                    if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                        return 2;
                    }
                    if (i == passcodeActivity.Q || i == passcodeActivity.M) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                }
                return 0;
            case 9:
                return 0;
            case 10:
                ko8 ko8Var = (ko8) obj;
                if (i == ko8Var.H || i == ko8Var.I) {
                    return 1;
                }
                return 0;
            case 11:
                so8 so8Var = (so8) obj;
                ArrayList arrayList = so8Var.f;
                if (so8Var.c0) {
                    return 2;
                }
                if (so8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        if (i != so8Var.n.size()) {
                            return 3;
                        }
                        return 4;
                    } else if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                if (i == ProxyListActivity.g0(proxyListActivity) || i == proxyListActivity.H) {
                    return 1;
                }
                if (i == ProxyListActivity.h0(proxyListActivity) || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i == proxyListActivity.x) {
                    return 6;
                }
                if (i >= proxyListActivity.n && i < proxyListActivity.r) {
                    return 5;
                }
                return 4;
            case 14:
                if (i == 0) {
                    return 1;
                }
                return 0;
            case 15:
            default:
                return super.d(i);
            case 16:
                if (i == ((ArrayList) obj).size()) {
                    return 1;
                }
                return 0;
            case 17:
                return 0;
        }
    }

    @Override
    public final void t(defpackage.co9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w92.t(co9, int):void");
    }

    @Override
    public final void w(co9 co9Var, int i, List list) {
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i2 = co9Var.f;
                View view = co9Var.a;
                if (i2 == 5 && !list.isEmpty()) {
                    hd9 hd9Var = (hd9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != hd9Var.h) {
                        hd9Var.h = contains;
                        hd9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        hd9Var.a(!arrayList.isEmpty(), true);
                        return;
                    }
                    return;
                } else if (co9Var.f == 3 && list.contains(0)) {
                    f3c f3cVar = (f3c) view;
                    if (i == ProxyListActivity.h0(proxyListActivity)) {
                        f3cVar.setChecked(proxyListActivity.d);
                        return;
                    } else if (i == proxyListActivity.w) {
                        f3cVar.setChecked(hwa.W0);
                        return;
                    } else {
                        return;
                    }
                } else {
                    t(co9Var, i);
                    return;
                }
            default:
                super.w(co9Var, i, list);
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        v92 qq5Var;
        o4b o4bVar;
        View auaVar;
        FrameLayout frameLayout;
        m3c m3cVar;
        View qq5Var2;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        f6c f6cVar5;
        View f3cVar;
        un8 un8Var;
        int i2;
        b3c b3cVar;
        View auaVar2;
        FrameLayout frameLayout2;
        View tm6Var;
        byte b = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                y92 y92Var = (y92) obj;
                boolean z = y92Var.M;
                f6c f6cVar6 = y92Var.c;
                switch (i) {
                    case 0:
                        qq5Var = new qq5((Context) obj2, j6c.F6, 21, 15, false, y92Var.c);
                        break;
                    case 1:
                        View auaVar3 = new aua(context, (le9) null);
                        new pq2(new ColorDrawable(j6c.u0(j6c.U6, f6cVar6)), j6c.W0(context, 2131231237, j6c.V6)).x = true;
                        qq5Var = auaVar3;
                        break;
                    case 2:
                        qq5Var = new r3c(context, f6cVar6);
                        break;
                    case 3:
                        qq5Var = new b3c(context, f6cVar6);
                        break;
                    case 4:
                    case 11:
                        s92 s92Var = new s92(this, (Context) obj2, y92Var.a0 ? 1 : 0, y92Var.c, i);
                        if (i == 11 && !z) {
                            s92Var.setTextRight(98);
                            s92Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final w92 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    w92 w92Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((y92) w92Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((y92) w92Var.e).s0(-3);
                                            return;
                                        default:
                                            ((y92) w92Var.e).l0(view, (nx8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        s92Var.e();
                        s92Var.setIconsColor(j6c.i7);
                        s92Var.d(new t92(this, s92Var, i));
                        qq5Var = s92Var;
                        break;
                    case 5:
                    default:
                        v92 v92Var = new v92(this, (Context) obj2, y92Var.a0 ? 1 : 0, new View.OnClickListener(this) {
                            public final w92 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                w92 w92Var = this.b;
                                switch (b2) {
                                    case 0:
                                        ((y92) w92Var.e).s0(-2);
                                        return;
                                    case 1:
                                        ((y92) w92Var.e).s0(-3);
                                        return;
                                    default:
                                        ((y92) w92Var.e).l0(view, (nx8) view.getParent(), true);
                                        return;
                                }
                            }
                        }, y92Var.c);
                        if (!z) {
                            v92Var.setTextRight(140);
                            v92Var.b().setOnClickListener(new wd1(this, v92Var, (byte) 12));
                        }
                        int i3 = j6c.i7;
                        v92Var.setIconsColor(i3);
                        ck2 ck2Var = v92Var.r;
                        if (ck2Var != null) {
                            ck2Var.getCheckBoxBase().i(cm.M(6.0f));
                            CheckBoxBase checkBoxBase = ck2Var.getCheckBoxBase();
                            float f = v92Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        v92Var.getCheckBox().b(-1, i3, j6c.e7);
                        v92Var.d(new h00(this, v92Var, (byte) 2));
                        v92Var.setShowNextButton(true);
                        EditTextBoldCursor textView = v92Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dg(this, v92Var, (byte) 2));
                        textView.setOnKeyListener(new y6(v92Var, (byte) 2));
                        qq5Var = v92Var;
                        break;
                    case 6:
                        qq5Var = new f3c(context, f6cVar6);
                        break;
                    case 7:
                        u92 u92Var = new u92(this, context, y92Var.a0 ? 1 : 0);
                        u92Var.e();
                        if (!z) {
                            u92Var.setTextRight(98);
                            u92Var.b().setOnClickListener(new View.OnClickListener(this) {
                                public final w92 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    w92 w92Var = this.b;
                                    switch (b2) {
                                        case 0:
                                            ((y92) w92Var.e).s0(-2);
                                            return;
                                        case 1:
                                            ((y92) w92Var.e).s0(-3);
                                            return;
                                        default:
                                            ((y92) w92Var.e).l0(view, (nx8) view.getParent(), true);
                                            return;
                                    }
                                }
                            });
                        }
                        u92Var.setIconsColor(j6c.i7);
                        u92Var.d(new h00(this, u92Var, (byte) 1));
                        qq5Var = u92Var;
                        break;
                    case 8:
                        View q92Var = new q92(context, (byte) 0);
                        q92Var.setTag(-33024);
                        qq5Var = q92Var;
                        break;
                    case 9:
                        View wbVar = new wb((byte) 6, context, this);
                        wbVar.setTag(-33024);
                        qq5Var = wbVar;
                        break;
                    case 10:
                        lx8 lx8Var = new lx8(context, f6cVar6);
                        lx8Var.getCheckBox().setIcon(2131232543);
                        qq5Var = lx8Var;
                        break;
                }
                return ny6.g(qq5Var, qq5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    o4bVar = new r3c(context2);
                                } else {
                                    o4bVar = new g38(context2);
                                }
                            } else {
                                o4b o4bVar2 = new o4b(context2, null);
                                o4bVar2.setCallback(new lz2(this, (byte) 12));
                                o4bVar = o4bVar2;
                            }
                        } else {
                            o4bVar = new qq5(context2);
                        }
                    } else {
                        o4bVar = new aua(context2, (le9) null);
                    }
                } else {
                    f3c f3cVar2 = new f3c(context2);
                    f3cVar2.d(j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
                    f3cVar2.setTypeface(cm.o());
                    f3cVar2.setHeight(56);
                    o4bVar = f3cVar2;
                }
                return ny6.g(o4bVar, o4bVar, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        auaVar = new b3c(context3);
                                    } else {
                                        auaVar = new g38(context3);
                                    }
                                } else {
                                    auaVar = new r3c(context3);
                                }
                            } else {
                                auaVar = new f3c(context3);
                            }
                        } else {
                            auaVar = new qq5(context3, 22);
                        }
                    } else {
                        auaVar = new z4c(context3);
                    }
                } else {
                    auaVar = new aua(context3, (le9) null);
                }
                return ny6.g(auaVar, auaVar, -1, -2);
            case 3:
                return new co9(new un4((wn4) obj, (Context) obj2));
            case 4:
                dz0 dz0Var = new dz0(0, null, (Activity) obj2);
                dz0Var.setBackground(null);
                dz0Var.setLayoutParams(new on9(-1, -2));
                return new co9(dz0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = wz8.F(wz8.G(3)[i]);
                if (F != 1) {
                    if (F != 2) {
                        frameLayout = new nd(launchActivity, null);
                    } else {
                        ?? frameLayout3 = new FrameLayout(launchActivity);
                        frameLayout3.setWillNotDraw(false);
                        TextPaint textPaint = new TextPaint(1);
                        frameLayout3.h = textPaint;
                        textPaint.setTextSize(cm.M(16.0f));
                        nfa nfaVar = new nfa(launchActivity);
                        frameLayout3.a = nfaVar;
                        nfaVar.setReportChanges(true);
                        nfaVar.setDelegate(new kn4((Object) frameLayout3));
                        nfaVar.setImportantForAccessibility(2);
                        frameLayout3.addView(nfaVar, zdf.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                        frameLayout = frameLayout3;
                    }
                } else {
                    frameLayout = new qq5(launchActivity);
                }
                frameLayout.setLayoutParams(new on9(-1, -2));
                return new co9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                m3cVar = new r3c(context4);
                            } else {
                                View z4cVar = new z4c(context4);
                                m7c.h(j6c.X5, null, z4cVar);
                                m3cVar = z4cVar;
                            }
                        } else {
                            m3cVar = new aua(context4, (le9) null);
                        }
                    } else {
                        m3c m3cVar2 = new m3c(context4);
                        m3cVar2.setMultilineDetail(true);
                        m7c.h(j6c.X5, null, m3cVar2);
                        m3cVar = m3cVar2;
                    }
                } else {
                    View qq5Var3 = new qq5(context4);
                    m7c.h(j6c.X5, null, qq5Var3);
                    m3cVar = qq5Var3;
                }
                return ny6.g(m3cVar, m3cVar, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    f6cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new qq5(context5, f6cVar);
                } else if (i == 1) {
                    f6cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new f3c(context5, f6cVar2);
                } else if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                f6cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                                qq5Var2 = new r3c(context5, f6cVar5);
                            } else {
                                f6cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                                qq5Var2 = new z4c(0, f6cVar4, context5);
                            }
                        } else {
                            qq5Var2 = new aua(context5, (le9) null);
                        }
                    } else {
                        Context context6 = (Context) obj2;
                        f6cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                        qq5Var2 = new g38(context6, 21, 64, true, f6cVar3);
                    }
                } else {
                    qq5Var2 = new m3c(context5);
                }
                return new co9(qq5Var2);
            case 8:
                Context context7 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                f3cVar = new r3c(context7);
                            } else {
                                f3cVar = new yd8(context7);
                                f3cVar.setTag(-33024);
                            }
                        } else {
                            f3cVar = new qq5(context7);
                        }
                    } else {
                        f3cVar = new z4c(context7);
                    }
                } else {
                    f3cVar = new f3c(context7);
                }
                return new co9(f3cVar);
            case 9:
                Context context8 = (Context) obj2;
                ?? frameLayout4 = new FrameLayout(context8);
                frameLayout4.e = new Paint();
                frameLayout4.b = new f07[4];
                frameLayout4.a = new to8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    frameLayout4.a[i4] = new to8((vo8) frameLayout4, context8);
                    frameLayout4.addView(frameLayout4.a[i4]);
                    frameLayout4.a[i4].setVisibility(4);
                    frameLayout4.a[i4].setTag(Integer.valueOf(i4));
                    frameLayout4.a[i4].setOnClickListener(new k67(frameLayout4, (byte) 19));
                }
                frameLayout4.setDelegate(new td8(this, (byte) 5));
                return new co9(frameLayout4);
            case 10:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    f6c f6cVar7 = ((ko8) obj).M0;
                    ?? frameLayout5 = new FrameLayout(context9);
                    frameLayout5.e = new zi7(frameLayout5, (byte) 8);
                    TextView textView2 = new TextView(context9);
                    frameLayout5.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    frameLayout5.addView(textView2, zdf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    frameLayout5.b = textView3;
                    m7c.X(textView3, j6c.ig, f6cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    frameLayout5.addView(textView3, zdf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ?? view = new View(context9);
                    Paint paint = new Paint();
                    view.a = paint;
                    Paint paint2 = new Paint(1);
                    view.b = paint2;
                    view.c = cm.M(16.0f);
                    view.d = 0;
                    view.e = 0.0f;
                    view.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    frameLayout5.c = view;
                    frameLayout5.addView(view, zdf.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    frameLayout5.setSeekBarDelegate(new td8(this, (byte) 6));
                    un8Var = frameLayout5;
                } else {
                    un8 un8Var2 = new un8(context9);
                    un8Var2.setOnClickListener(new k67(this, (byte) 17));
                    un8Var = un8Var2;
                }
                return new co9(un8Var);
            case 11:
                so8 so8Var = (so8) obj;
                boolean z2 = so8Var.v0;
                Context context10 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                wu3 wu3Var = new wu3(context10, null);
                                wu3Var.setForceDarkTheme(z2);
                                b3cVar = wu3Var;
                            } else {
                                b3c b3cVar2 = new b3c(23, context10, true);
                                b3cVar2.setLayoutParams(new on9(-1, -2));
                                b3cVar = b3cVar2;
                                if (z2) {
                                    m7c.W(b3cVar2.a, so8Var.z0, null);
                                    m7c.s(b3cVar2.e, j6c.ah, null, PorterDuff.Mode.MULTIPLY);
                                    b3cVar = b3cVar2;
                                }
                            }
                        } else {
                            b3cVar = new jwa(1, null, context10);
                        }
                    } else {
                        ViewGroup frameLayout6 = new FrameLayout(context10);
                        frameLayout6.setLayoutParams(new on9(-1, -2));
                        RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                        radialProgressView.setProgressColor(-11371101);
                        frameLayout6.addView(radialProgressView, zdf.c(-1.0f, -1));
                        b3cVar = frameLayout6;
                    }
                } else {
                    mn8 mn8Var = new mn8(context10, null);
                    mn8Var.setDelegate(new po8(this));
                    FrameLayout checkFrame = mn8Var.getCheckFrame();
                    if (so8Var.X != 0) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    checkFrame.setVisibility(i2);
                    b3cVar = mn8Var;
                }
                return new co9(b3cVar);
            case 12:
                Context context11 = (Context) obj2;
                ?? frameLayout7 = new FrameLayout(context11);
                frameLayout7.setWillNotDraw(false);
                xf0 xf0Var = new xf0(context11);
                frameLayout7.a = xf0Var;
                xf0Var.setRoundRadius(cm.M(4.0f));
                frameLayout7.addView(xf0Var, zdf.c(-1.0f, -1));
                FrameLayout frameLayout8 = new FrameLayout(context11);
                frameLayout7.b = frameLayout8;
                frameLayout7.addView(frameLayout8, zdf.e(42, 42, 53));
                wo8 wo8Var = new wo8(context11);
                frameLayout7.e = wo8Var;
                wo8Var.setWillNotDraw(false);
                wo8Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
                frameLayout7.addView(wo8Var, zdf.e(-1, 16, 83));
                wo8Var.addView(nk4.l(context11, 2131231471), zdf.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                frameLayout7.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wo8Var.addView(textView4, zdf.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ck2 ck2Var2 = new ck2(24, null, context11);
                frameLayout7.c = ck2Var2;
                ck2Var2.setDrawBackgroundAsArc(11);
                ck2Var2.b(j6c.Q9, j6c.R9, j6c.P9);
                frameLayout7.addView(ck2Var2, zdf.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ck2Var2.setVisibility(0);
                frameLayout7.setFocusable(true);
                frameLayout8.setOnClickListener(new k67(this, (byte) 21));
                return new co9(frameLayout7);
            case 13:
                Context context12 = (Context) obj2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 6) {
                                        auaVar2 = new hd9((ProxyListActivity) obj, context12);
                                        m7c.h(j6c.X5, null, auaVar2);
                                    } else {
                                        auaVar2 = new o4b(context12, null);
                                        m7c.h(j6c.X5, null, auaVar2);
                                    }
                                } else {
                                    auaVar2 = new r3c(context12);
                                }
                            } else {
                                auaVar2 = new f3c(context12);
                                m7c.h(j6c.X5, null, auaVar2);
                            }
                        } else {
                            auaVar2 = new qq5(context12);
                            m7c.h(j6c.X5, null, auaVar2);
                        }
                    } else {
                        auaVar2 = new z4c(context12);
                        m7c.h(j6c.X5, null, auaVar2);
                    }
                } else {
                    auaVar2 = new aua(context12, (le9) null);
                }
                return ny6.g(auaVar2, auaVar2, -1, -2);
            case 14:
                Context context13 = (Context) obj2;
                j1b j1bVar = (j1b) obj;
                if (i != 0) {
                    FrameLayout d79Var = new d79(context13, (byte) 7);
                    d79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    j1bVar.n1 = textView5;
                    m7c.X(textView5, j6c.D5, j1bVar.K0);
                    j1bVar.n1.setTextSize(1, 14.0f);
                    j1bVar.n1.setGravity(17);
                    j1bVar.n1.setPadding(0, 0, 0, cm.M(8.0f));
                    d79Var.addView(j1bVar.n1, zdf.c(40.0f, -1));
                    frameLayout2 = d79Var;
                } else {
                    frameLayout2 = new g1b(54, j1bVar.K0, context13, false);
                }
                return new co9(frameLayout2);
            case 15:
                return new co9(new fxb((gxb) obj, ((gxb) obj2).getContext()));
            case 16:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    tm6Var = new yk3(context14, false);
                } else {
                    tm6Var = new tm6(context14);
                }
                tm6Var.setLayoutParams(new on9(-1, -2));
                return new co9(tm6Var);
            default:
                return new co9(new m3d((o3d) obj, (Context) obj2));
        }
    }

    @Override
    public final void y(co9 co9Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                y92 y92Var = (y92) obj;
                ww8 ww8Var = y92Var.C1;
                boolean z = y92Var.M;
                int i3 = co9Var.f;
                View view = co9Var.a;
                CharSequence charSequence = "";
                if (i3 == 4) {
                    nx8 nx8Var = (nx8) view;
                    nx8Var.setTag(1);
                    CharSequence charSequence2 = y92Var.f0;
                    if (charSequence2 != null) {
                        charSequence = charSequence2;
                    }
                    if (z) {
                        i2 = 2131743573;
                    } else {
                        i2 = 2131746054;
                    }
                    nx8Var.o(charSequence, on6.M0(i2, null), true);
                    nx8Var.setTag(null);
                    y92Var.w0(co9Var.b(), view);
                    return;
                } else if (i3 == 11) {
                    nx8 nx8Var2 = (nx8) view;
                    nx8Var2.setTag(1);
                    CharSequence charSequence3 = y92Var.g0;
                    if (charSequence3 != null) {
                        charSequence = charSequence3;
                    }
                    nx8Var2.o(charSequence, on6.M0(2131746055, null), false);
                    nx8Var2.setTag(null);
                    nx8Var2.e.a(ww8Var.b(-2), false);
                    y92Var.w0(co9Var.b(), view);
                    return;
                } else if (i3 == 5) {
                    int b2 = co9Var.b();
                    nx8 nx8Var3 = (nx8) view;
                    nx8Var3.setTag(1);
                    nx8Var3.a.a(y92Var.q0, false);
                    int i4 = b2 - y92Var.I0;
                    CharSequence charSequence4 = y92Var.c0[i4];
                    if (z) {
                        i = 2131743575;
                    } else {
                        i = 2131747380;
                    }
                    nx8Var3.o(charSequence4, on6.M0(i, null), true);
                    nx8Var3.setTag(null);
                    if (y92Var.z0 == b2) {
                        EditTextBoldCursor textView = nx8Var3.getTextView();
                        textView.requestFocus();
                        y92Var.d.v(textView);
                        y92Var.z0 = -1;
                    }
                    if (!z) {
                        nx8Var3.e.a(ww8Var.b(i4), false);
                    }
                    y92Var.w0(b2, view);
                    return;
                } else if (i3 == 7) {
                    nx8 nx8Var4 = (nx8) view;
                    nx8Var4.setTag(1);
                    CharSequence charSequence5 = y92Var.h0;
                    if (charSequence5 != null) {
                        charSequence = charSequence5;
                    }
                    nx8Var4.o(charSequence, on6.M0(2131754467, null), false);
                    nx8Var4.setTag(null);
                    if (!z) {
                        nx8Var4.e.a(ww8Var.b(-3), false);
                    }
                    y92Var.w0(co9Var.b(), view);
                    return;
                } else {
                    return;
                }
            case 2:
                if (co9Var.f == 3) {
                    f3c f3cVar = (f3c) co9Var.a;
                    int b3 = co9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 == dataSettingsActivity.I) {
                        f3cVar.setChecked(hwa.z0);
                        return;
                    } else if (b3 == dataSettingsActivity.H) {
                        f3cVar.setChecked(hwa.w0);
                        return;
                    } else if (b3 == dataSettingsActivity.J) {
                        f3cVar.setChecked(hwa.x0);
                        return;
                    } else if (b3 == dataSettingsActivity.K) {
                        f3cVar.setChecked(hwa.y0);
                        return;
                    } else if (b3 == dataSettingsActivity.N) {
                        boolean z2 = hwa.a;
                        f3cVar.setChecked(fk6.e(2048));
                        return;
                    } else if (b3 == dataSettingsActivity.O) {
                        boolean z3 = hwa.a;
                        f3cVar.setChecked(fk6.e(1024));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (co9Var.f == 3) {
                    f3c f3cVar2 = (f3c) co9Var.a;
                    int b4 = co9Var.b();
                    if (b4 == ProxyListActivity.h0(proxyListActivity)) {
                        f3cVar2.setChecked(proxyListActivity.d);
                        return;
                    } else if (b4 == proxyListActivity.w) {
                        f3cVar2.setChecked(hwa.W0);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(co9 co9Var) {
        switch (this.c) {
            case 0:
                y92 y92Var = (y92) this.e;
                int i = co9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((nx8) co9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (y92Var.a0) {
                            p92 p92Var = y92Var.R;
                            if (p92Var != null) {
                                p92Var.f();
                            }
                            y92Var.n0(true);
                        }
                        y92Var.v1 = null;
                        textView.clearFocus();
                        y92Var.d.j(textView);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public w92(bt4 bt4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = bt4Var;
        this.d = launchActivity;
    }

    public w92(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public w92(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
